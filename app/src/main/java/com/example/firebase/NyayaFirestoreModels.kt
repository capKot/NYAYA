package com.example.firebase

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

enum class LegalItemType(val label: String) {
    ARTICLE("Constitution"),
    STATUTE_SECTION("Statute"),
    JUDGMENT("Judgment"),
    HYPOTHETICAL("Hypothetical"),
    NOTE("Tutor Note");

    companion object {
        fun safeValueOf(raw: String): LegalItemType =
            entries.firstOrNull { it.name == raw } ?: ARTICLE
    }
}

@Keep
@IgnoreExtraProperties
data class BookmarkEntry(
    @DocumentId val id: String = "",
    val userId: String = "",
    val itemId: String = "",
    val itemType: String = LegalItemType.ARTICLE.name,
    val title: String = "",
    val subtitle: String = "",
    val citation: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class ReadingHistoryEntry(
    @DocumentId val id: String = "",
    val userId: String = "",
    val itemId: String = "",
    val itemType: String = LegalItemType.ARTICLE.name,
    val title: String = "",
    val subtitle: String = "",
    val citation: String = "",
    val viewCount: Long = 1L,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class QuizAttemptEntry(
    @DocumentId val id: String = "",
    val userId: String = "",
    val quizId: String = "",
    val quizTitle: String = "",
    val score: Long = 0L,
    val totalQuestions: Long = 1L,
    @ServerTimestamp val createdAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class TutorNoteEntry(
    @DocumentId val id: String = "",
    val userId: String = "",
    val question: String = "",
    val answer: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)
