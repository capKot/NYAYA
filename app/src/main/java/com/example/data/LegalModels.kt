package com.example.data

enum class LawStatus(val label: String) {
    ENACTED("Enacted"),
    AMENDED("Amended"),
    REPEALED("Repealed"),
    HISTORICAL("Historical")
}

enum class StatuteCategory(val label: String) {
    CRIMINAL("Criminal Law"),
    CIVIL("Civil Law"),
    OTHER("Other Laws")
}

data class ConstitutionPart(
    val partNumber: String,
    val title: String,
    val articlesRange: String,
    val summary: String
)

data class ConstitutionalAmendment(
    val number: String,
    val year: String,
    val title: String,
    val significance: String,
    val articlesAffected: String
)

data class ConstitutionArticle(
    val id: String,
    val number: String,
    val title: String,
    val part: String,
    val category: String,
    val originalText: String,
    val simpleExplanation: String,
    val practicalExamples: List<String>,
    val relatedArticles: List<String>,
    val landmarkJudgments: List<String>,
    val citation: String = "Art. $number, Constitution of India",
    val isPopular: Boolean = false,
    val lastVerified: String = "24 Dec 2026"
)

data class StatuteSection(
    val id: String,
    val statuteId: String,
    val sectionNumber: String,
    val title: String,
    val explanation: String,
    val example: String,
    val correspondingOldLaw: String? = null,
    val relatedJudgments: List<String> = emptyList(),
    val citation: String
)

data class IndianStatute(
    val id: String,
    val shortName: String,
    val fullName: String,
    val year: String,
    val category: StatuteCategory,
    val status: LawStatus,
    val statusNote: String,
    val summary: String,
    val source: String,
    val lastVerified: String,
    val sections: List<StatuteSection>
)

data class LandmarkJudgment(
    val id: String,
    val caseName: String,
    val citation: String,
    val year: String,
    val court: String,
    val bench: String,
    val status: LawStatus,
    val tag: String,
    val background: String,
    val facts: String,
    val legalQuestions: List<String>,
    val arguments: List<String>,
    val finalJudgment: String,
    val principlesEstablished: List<String>,
    val constitutionalProvisions: List<String>,
    val practicalSignificance: String,
    val lastVerified: String = "24 Dec 2026"
)

data class LegalHypothetical(
    val id: String,
    val question: String,
    val category: String,
    val scenarioSummary: String,
    val provisions: List<String>,
    val constitutionalPrinciples: List<String>,
    val possibleArguments: List<String>,
    val relevantJudgments: List<String>,
    val possibleOutcomes: List<String>
)

data class LegalDevelopment(
    val id: String,
    val title: String,
    val category: String,
    val date: String,
    val source: String,
    val summary: String,
    val status: LawStatus,
    val citation: String
)

data class SubjectNote(
    val id: String,
    val semester: String,
    val subject: String,
    val code: String,
    val progressPercent: Int,
    val topics: List<String>,
    val summaryNotes: String,
    val examQuestions: List<String>,
    val keyCaseBriefs: List<String>
)

data class LegalDictionaryTerm(
    val term: String,
    val origin: String,
    val definition: String,
    val example: String
)

data class QuizQuestion(
    val id: String,
    val prompt: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val citation: String
)

data class LegalQuiz(
    val id: String,
    val title: String,
    val subtitle: String,
    val isMockExam: Boolean,
    val questions: List<QuizQuestion>
)
