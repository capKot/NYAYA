package com.example.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firebase.BookmarkEntry
import com.example.firebase.LegalItemType
import com.example.firebase.NyayaUserRepository
import com.example.firebase.QuizAttemptEntry
import com.example.firebase.ReadingHistoryEntry
import com.example.firebase.TutorNoteEntry
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface DataState<out T> {
    data object Loading : DataState<Nothing>
    data class Success<T>(val data: T) : DataState<T>
    data class Error(val message: String) : DataState<Nothing>
}

class NyayaUserViewModel(
    private val repository: NyayaUserRepository,
    private val currentUserId: String
) : ViewModel() {

    private companion object {
        const val TAG = "NyayaUserVM"
        const val STOP_TIMEOUT_MS = 5000L
    }

    val bookmarks: StateFlow<DataState<List<BookmarkEntry>>> = repository.observeBookmarks(currentUserId)
        .map<List<BookmarkEntry>, DataState<List<BookmarkEntry>>> { DataState.Success(it) }
        .catch { error -> emitOrRethrow(error, "Failed to load bookmarks") }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), DataState.Loading)

    val history: StateFlow<DataState<List<ReadingHistoryEntry>>> = repository.observeHistory(currentUserId)
        .map<List<ReadingHistoryEntry>, DataState<List<ReadingHistoryEntry>>> { DataState.Success(it) }
        .catch { error -> emitOrRethrow(error, "Failed to load reading history") }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), DataState.Loading)

    val quizAttempts: StateFlow<DataState<List<QuizAttemptEntry>>> = repository.observeQuizAttempts(currentUserId)
        .map<List<QuizAttemptEntry>, DataState<List<QuizAttemptEntry>>> { DataState.Success(it) }
        .catch { error -> emitOrRethrow(error, "Failed to load quiz history") }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), DataState.Loading)

    val tutorNotes: StateFlow<DataState<List<TutorNoteEntry>>> = repository.observeTutorNotes(currentUserId)
        .map<List<TutorNoteEntry>, DataState<List<TutorNoteEntry>>> { DataState.Success(it) }
        .catch { error -> emitOrRethrow(error, "Failed to load saved tutor notes") }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), DataState.Loading)

    private val _toastMessage = MutableStateFlow<String?>(null)
    val toastMessage: StateFlow<String?> = _toastMessage

    private suspend fun <T> kotlinx.coroutines.flow.FlowCollector<DataState<T>>.emitOrRethrow(
        error: Throwable,
        fallbackMessage: String
    ) {
        val firestoreError = generateSequence(error) { it.cause }
            .filterIsInstance<FirebaseFirestoreException>()
            .firstOrNull()
        if (firestoreError == null && error is CancellationException) throw error
        val rootError = firestoreError ?: error
        Log.w(TAG, fallbackMessage, rootError)
        emit(DataState.Error(rootError.localizedMessage ?: fallbackMessage))
    }

    fun consumeToast() {
        _toastMessage.value = null
    }

    fun isBookmarked(itemId: String): Boolean {
        val current = (bookmarks.value as? DataState.Success)?.data ?: return false
        return current.any { it.itemId == itemId || it.id == itemId }
    }

    fun toggleBookmark(
        itemId: String,
        itemType: LegalItemType,
        title: String,
        subtitle: String,
        citation: String
    ) {
        val wasSaved = isBookmarked(itemId)
        viewModelScope.launch {
            val result = repository.toggleBookmark(
                itemId = itemId,
                itemType = itemType,
                title = title,
                subtitle = subtitle,
                citation = citation,
                currentlyBookmarked = wasSaved
            )
            result.onSuccess { nowSaved ->
                _toastMessage.value = if (nowSaved) "Saved to Bookmarks" else "Removed from Bookmarks"
            }.onFailure { err ->
                _toastMessage.value = err.localizedMessage ?: "Unable to update bookmark"
            }
        }
    }

    fun recordView(
        itemId: String,
        itemType: LegalItemType,
        title: String,
        subtitle: String,
        citation: String
    ) {
        viewModelScope.launch {
            repository.recordView(itemId, itemType, title, subtitle, citation)
        }
    }

    fun clearHistory() {
        val entries = (history.value as? DataState.Success)?.data ?: return
        if (entries.isEmpty()) return
        viewModelScope.launch {
            repository.clearHistory(entries)
                .onSuccess { _toastMessage.value = "Reading history cleared" }
                .onFailure { _toastMessage.value = it.localizedMessage ?: "Could not clear history" }
        }
    }

    fun saveQuizAttempt(quizId: String, quizTitle: String, score: Int, totalQuestions: Int) {
        viewModelScope.launch {
            repository.saveQuizAttempt(quizId, quizTitle, score, totalQuestions)
                .onSuccess { _toastMessage.value = "Score saved to Student Record ($score/$totalQuestions)" }
                .onFailure { _toastMessage.value = it.localizedMessage ?: "Could not save quiz score" }
        }
    }

    fun saveTutorNote(question: String, answer: String) {
        viewModelScope.launch {
            repository.saveTutorNote(question, answer)
                .onSuccess { _toastMessage.value = "Saved to AI Tutor Notes" }
                .onFailure { _toastMessage.value = it.localizedMessage ?: "Could not save note" }
        }
    }

    fun deleteTutorNote(noteId: String) {
        viewModelScope.launch {
            repository.deleteTutorNote(noteId)
                .onSuccess { _toastMessage.value = "Note deleted" }
                .onFailure { _toastMessage.value = it.localizedMessage ?: "Could not delete note" }
        }
    }
}
