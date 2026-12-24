package com.example.firebase

import android.content.Context
import com.example.R
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

private fun sanitizeDocId(raw: String): String {
    val cleaned = raw.replace(Regex("[^a-zA-Z0-9_\\-]"), "_").take(120)
    return cleaned.ifBlank { "item_default" }
}

class NyayaUserRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private fun requireUserId(): String =
        auth.currentUser?.uid
            ?: throw IllegalStateException("User must be signed in with Google to access cloud library.")

    fun observeBookmarks(userId: String): Flow<List<BookmarkEntry>> = flow {
        val path = "users/$userId/bookmarks"
        emitAll(
            db.collection("users").document(userId).collection("bookmarks")
                .snapshots()
                .map { snap ->
                    snap.toObjects(
                        BookmarkEntry::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    ).sortedByDescending { it.updatedAt?.seconds ?: 0L }
                }
                .catch { error ->
                    logStreamErrorIfActive(userId, path, error)
                    throw error
                }
        )
    }

    fun observeHistory(userId: String): Flow<List<ReadingHistoryEntry>> = flow {
        val path = "users/$userId/history"
        emitAll(
            db.collection("users").document(userId).collection("history")
                .snapshots()
                .map { snap ->
                    snap.toObjects(
                        ReadingHistoryEntry::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    ).sortedByDescending { it.updatedAt?.seconds ?: 0L }
                }
                .catch { error ->
                    logStreamErrorIfActive(userId, path, error)
                    throw error
                }
        )
    }

    fun observeQuizAttempts(userId: String): Flow<List<QuizAttemptEntry>> = flow {
        val path = "users/$userId/quiz_attempts"
        emitAll(
            db.collection("users").document(userId).collection("quiz_attempts")
                .snapshots()
                .map { snap ->
                    snap.toObjects(
                        QuizAttemptEntry::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    ).sortedByDescending { it.createdAt?.seconds ?: 0L }
                }
                .catch { error ->
                    logStreamErrorIfActive(userId, path, error)
                    throw error
                }
        )
    }

    fun observeTutorNotes(userId: String): Flow<List<TutorNoteEntry>> = flow {
        val path = "users/$userId/tutor_notes"
        emitAll(
            db.collection("users").document(userId).collection("tutor_notes")
                .snapshots()
                .map { snap ->
                    snap.toObjects(
                        TutorNoteEntry::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    ).sortedByDescending { it.updatedAt?.seconds ?: 0L }
                }
                .catch { error ->
                    logStreamErrorIfActive(userId, path, error)
                    throw error
                }
        )
    }

    private fun logStreamErrorIfActive(uid: String, path: String, error: Throwable) {
        val firestoreError = generateSequence(error) { it.cause }
            .filterIsInstance<FirebaseFirestoreException>()
            .firstOrNull()
        if (firestoreError == null && error is CancellationException) return
        val exceptionToLog = firestoreError ?: (error as? Exception)
        if (exceptionToLog != null && auth.currentUser?.uid == uid) {
            handleFirestoreError(exceptionToLog, OperationType.LIST, path)
        }
    }

    suspend fun toggleBookmark(
        itemId: String,
        itemType: LegalItemType,
        title: String,
        subtitle: String,
        citation: String,
        currentlyBookmarked: Boolean
    ): Result<Boolean> {
        val safeId = sanitizeDocId(itemId)
        var docPath = "users/${auth.currentUser?.uid ?: "unauth"}/bookmarks/$safeId"
        return try {
            val uid = requireUserId()
            val ref = db.collection("users").document(uid)
                .collection("bookmarks").document(safeId)
            docPath = ref.path
            if (currentlyBookmarked) {
                ref.delete().await()
                Result.success(false)
            } else {
                val payload = mapOf(
                    "userId" to uid,
                    "itemId" to safeId,
                    "itemType" to itemType.name,
                    "title" to title.trim().take(200).ifBlank { "Legal Item" },
                    "subtitle" to subtitle.trim().take(300),
                    "citation" to citation.trim().take(120),
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                ref.set(payload).await()
                Result.success(true)
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }

    suspend fun recordView(
        itemId: String,
        itemType: LegalItemType,
        title: String,
        subtitle: String,
        citation: String
    ): Result<Unit> {
        val safeId = sanitizeDocId(itemId)
        var docPath = "users/${auth.currentUser?.uid ?: "unauth"}/history/$safeId"
        return try {
            val uid = requireUserId()
            val ref = db.collection("users").document(uid)
                .collection("history").document(safeId)
            docPath = ref.path
            val existing = ref.get().await()
            val safeTitle = title.trim().take(200).ifBlank { "Legal Item" }
            val safeSubtitle = subtitle.trim().take(300)
            val safeCitation = citation.trim().take(120)
            if (existing.exists()) {
                val currentCount = (existing.getLong("viewCount") ?: 1L).coerceIn(1L, 99999L)
                ref.update(
                    mapOf(
                        "title" to safeTitle,
                        "subtitle" to safeSubtitle,
                        "citation" to safeCitation,
                        "viewCount" to (currentCount + 1L),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                ref.set(
                    mapOf(
                        "userId" to uid,
                        "itemId" to safeId,
                        "itemType" to itemType.name,
                        "title" to safeTitle,
                        "subtitle" to safeSubtitle,
                        "citation" to safeCitation,
                        "viewCount" to 1L,
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }

    suspend fun clearHistory(entries: List<ReadingHistoryEntry>): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauth"}/history"
        return try {
            val uid = requireUserId()
            docPath = "users/$uid/history"
            val batch = db.batch()
            entries.take(400).forEach { entry ->
                if (entry.id.isNotBlank()) {
                    batch.delete(
                        db.collection("users").document(uid)
                            .collection("history").document(entry.id)
                    )
                }
            }
            batch.commit().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }

    suspend fun saveQuizAttempt(
        quizId: String,
        quizTitle: String,
        score: Int,
        totalQuestions: Int
    ): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauth"}/quiz_attempts"
        return try {
            val uid = requireUserId()
            val ref = db.collection("users").document(uid)
                .collection("quiz_attempts").document()
            docPath = ref.path
            val safeTotal = totalQuestions.coerceIn(1, 500)
            val safeScore = score.coerceIn(0, safeTotal)
            ref.set(
                mapOf(
                    "userId" to uid,
                    "quizId" to sanitizeDocId(quizId),
                    "quizTitle" to quizTitle.trim().take(200).ifBlank { "Quiz" },
                    "score" to safeScore.toLong(),
                    "totalQuestions" to safeTotal.toLong(),
                    "createdAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun saveTutorNote(question: String, answer: String): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauth"}/tutor_notes"
        return try {
            val uid = requireUserId()
            val ref = db.collection("users").document(uid)
                .collection("tutor_notes").document()
            docPath = ref.path
            val safeQ = question.trim().take(500).ifBlank { "Legal Question" }
            val safeA = answer.trim().take(12000).ifBlank { "Educational note" }
            ref.set(
                mapOf(
                    "userId" to uid,
                    "question" to safeQ,
                    "answer" to safeA,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deleteTutorNote(noteId: String): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauth"}/tutor_notes/$noteId"
        return try {
            val uid = requireUserId()
            require(noteId.isNotBlank())
            val ref = db.collection("users").document(uid)
                .collection("tutor_notes").document(noteId)
            docPath = ref.path
            ref.delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }
}
