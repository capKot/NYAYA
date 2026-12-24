package com.example.ai

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout

private const val TAG = "AiLegalTutorVM"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded"
)

data class TutorMessage(
    val id: String,
    val isUser: Boolean,
    val text: String,
    val questionPrompt: String = ""
)

sealed interface TutorStatus {
    data object Idle : TutorStatus
    data object Loading : TutorStatus
    data object Streaming : TutorStatus
    data class Error(val message: String) : TutorStatus
}

class AiLegalTutorViewModel : ViewModel() {

    private val systemPrompt = content {
        text(
            """
            You are NYAYA AI Legal Tutor, an authoritative, calm, and clear Indian legal educator.
            Your sole focus is Indian law: the Constitution of India, Bharatiya Nyaya Sanhita (BNS 2023),
            Bharatiya Nagarik Suraksha Sanhita (BNSS 2023), Bharatiya Sakshya Adhiniyam (BSA 2023),
            legacy repealed laws (IPC 1860, CrPC 1973, IEA 1872) clearly labelled as superseded/repealed where relevant,
            civil codes (CPC 1908, Indian Contract Act 1872, TPA 1882, SRA 1963, Limitation Act 1963),
            and verified Supreme Court of India landmark judgments.

            STRICT RULES:
            1. Explain complex legal concepts in simple, structured English suitable for citizens and BA LLB students.
            2. Provide exact statutory references (Article/Section numbers) and verified landmark judgments only. NEVER fabricate sections, citations, or case names. If unsure of an exact citation, state that explicitly.
            3. Include one concise hypothetical example to make the principle concrete.
            4. Clearly distinguish settled/enacted law from evolving judicial interpretation or scholarly debate.
            5. Keep answers well-structured with short headings/bullets (no heavy markdown tables).
            6. End briefly noting that this is educational legal information, not formal legal advice.
            """.trimIndent()
        )
    }

    private fun createModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig {
                    thinkingLevel = level
                }
            },
            systemInstruction = systemPrompt
        )

    private val primaryModel by lazy {
        // gemini-4-hydrogen defaults to HIGH and rejects MINIMAL with HTTP 400; LOW minimizes latency safely.
        createModel(modelName = "gemini-4-hydrogen", level = ThinkingLevel.LOW)
    }

    private val fallbackModel by lazy {
        createModel(modelName = "gemini-3.5-flash-lite", level = ThinkingLevel.MINIMAL)
    }

    private val conversationHistory = mutableListOf<Content>()
    private var messageCounter = 0

    private val _messages = MutableStateFlow<List<TutorMessage>>(
        listOf(
            TutorMessage(
                id = "welcome",
                isUser = false,
                text = "Namaste. I am your NYAYA AI Legal Tutor. Ask me to explain any Article of the Constitution, compare BNS with IPC, dissect a landmark Supreme Court ruling, or walk through a contract or evidence doctrine."
            )
        )
    )
    val messages: StateFlow<List<TutorMessage>> = _messages.asStateFlow()

    private val _status = MutableStateFlow<TutorStatus>(TutorStatus.Idle)
    val status: StateFlow<TutorStatus> = _status.asStateFlow()

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) {
            return true
        }
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { it in message }
        }
        return false
    }

    private suspend fun <T> runWithFallback(
        block: suspend (GenerativeModel) -> T
    ): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primaryModel) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out after ${PRIMARY_TIMEOUT_MS}ms; falling back", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) {
                throw e
            }
            Log.w(TAG, "Primary model transient failure; falling back", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallbackModel) }
    }

    fun askQuestion(rawPrompt: String) {
        val prompt = rawPrompt.trim()
        if (prompt.isEmpty() || _status.value == TutorStatus.Loading || _status.value == TutorStatus.Streaming) {
            return
        }
        val userMsgId = "u_${++messageCounter}"
        val aiMsgId = "a_${++messageCounter}"
        _messages.value = _messages.value + TutorMessage(id = userMsgId, isUser = true, text = prompt)
        _status.value = TutorStatus.Loading

        viewModelScope.launch {
            try {
                val historySnapshot = conversationHistory.toList()
                val fullReply = runWithFallback { model ->
                    val chat = model.startChat(history = historySnapshot)
                    val buffer = StringBuilder()
                    var emittedFirst = false
                    chat.sendMessageStream(prompt).collect { chunk ->
                        val delta = chunk.text
                        if (!delta.isNullOrEmpty()) {
                            buffer.append(delta)
                            val updated = buffer.toString()
                            if (!emittedFirst) {
                                emittedFirst = true
                                _status.value = TutorStatus.Streaming
                                _messages.value = _messages.value + TutorMessage(
                                    id = aiMsgId,
                                    isUser = false,
                                    text = updated,
                                    questionPrompt = prompt
                                )
                            } else {
                                _messages.value = _messages.value.map {
                                    if (it.id == aiMsgId) it.copy(text = updated) else it
                                }
                            }
                        }
                    }
                    buffer.toString()
                }
                if (fullReply.isNotBlank()) {
                    conversationHistory.add(content("user") { text(prompt) })
                    conversationHistory.add(content("model") { text(fullReply) })
                    _status.value = TutorStatus.Idle
                } else {
                    _status.value = TutorStatus.Error("The AI Legal Tutor returned an empty response. Please try again.")
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI tutor timed out after fallback attempt", e)
                _status.value = TutorStatus.Error("Request timed out. Please check your connection and try again.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "AI tutor generation failed", e)
                _status.value = TutorStatus.Error(
                    e.localizedMessage ?: "Unable to reach AI Legal Tutor right now."
                )
            }
        }
    }

    fun clearError() {
        if (_status.value is TutorStatus.Error) {
            _status.value = TutorStatus.Idle
        }
    }

    fun resetConversation() {
        conversationHistory.clear()
        _status.value = TutorStatus.Idle
        _messages.value = listOf(
            TutorMessage(
                id = "welcome_reset_${++messageCounter}",
                isUser = false,
                text = "Session cleared. Ask another question about the Indian Constitution, BNS/BNSS/BSA, civil codes, or landmark judgments."
            )
        )
    }
}
