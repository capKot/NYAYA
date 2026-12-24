package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.LegalQuiz
import com.example.data.StudentZoneData
import com.example.ui.components.ActiveDetailItem
import com.example.ui.components.CitationPill
import com.example.ui.components.NyayaArtworkBanner
import com.example.ui.theme.LocalNyayaColors

@Composable
fun StudentZoneScreen(
    onSaveQuizAttempt: (quizId: String, quizTitle: String, score: Int, total: Int) -> Unit,
    onOpenDetail: (ActiveDetailItem) -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("BA LLB Sem 1", "Dictionary", "Quizzes")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
            Text("Law Student Zone", style = MaterialTheme.typography.displaySmall)
            Text(
                "BA LLB syllabus, case briefs, Latin maxims & mock examinations",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        PrimaryTabRow(
            selectedTabIndex = selectedTab,
            containerColor = MaterialTheme.colorScheme.background,
            contentColor = LocalNyayaColors.current.goldAccent
        ) {
            tabs.forEachIndexed { idx, label ->
                Tab(
                    selected = selectedTab == idx,
                    onClick = { selectedTab = idx },
                    text = { Text(label, style = MaterialTheme.typography.labelLarge, maxLines = 1) },
                    modifier = Modifier.testTag("student_tab_$idx")
                )
            }
        }

        when (selectedTab) {
            0 -> SemesterDashboardTab(onOpenDetail)
            1 -> LegalDictionaryTab()
            else -> QuizzesAndMocksTab(onSaveQuizAttempt)
        }
    }
}

@Composable
private fun SemesterDashboardTab(onOpenDetail: (ActiveDetailItem) -> Unit) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(145.dp)
                    .clip(RoundedCornerShape(18.dp))
            ) {
                NyayaArtworkBanner(
                    drawableRes = R.drawable.img_law_library_desk,
                    contentDescription = "Law library study desk with brass scales and leather volumes",
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Brush.horizontalGradient(listOf(Color(0xDC070F1E), Color(0x660B1528))))
                )
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(16.dp)
                ) {
                    Text("BA LLB (Hons.) · First Semester", style = MaterialTheme.typography.labelMedium, color = Color(0xFFE3C789))
                    Text("Foundation Dashboard", style = MaterialTheme.typography.headlineMedium, color = Color(0xFFF8F4EA))
                    Text("5 core subjects · Notes, exam questions & case briefs", style = MaterialTheme.typography.bodySmall, color = Color(0xFFDDE2EE))
                }
            }
        }

        items(StudentZoneData.subjects, key = { it.id }) { subject ->
            Card(
                onClick = { onOpenDetail(ActiveDetailItem.StudyNote(subject)) },
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                border = BorderStroke(1.dp, LocalNyayaColors.current.goldAccent.copy(alpha = 0.25f)),
                modifier = Modifier.testTag("subject_${subject.id}")
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CitationPill(subject.code)
                        Text("${subject.progressPercent}% syllabus", style = MaterialTheme.typography.labelMedium, color = LocalNyayaColors.current.goldAccent)
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(subject.subject, style = MaterialTheme.typography.titleLarge)
                    Spacer(Modifier.height(6.dp))
                    LinearProgressIndicator(
                        progress = { subject.progressPercent / 100f },
                        color = LocalNyayaColors.current.goldAccent,
                        trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp))
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "${subject.topics.size} units · ${subject.examQuestions.size} exam prompts · ${subject.keyCaseBriefs.size} briefs",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun LegalDictionaryTab() {
    var query by remember { mutableStateOf("") }
    val filtered = remember(query) {
        val q = query.trim().lowercase()
        if (q.isEmpty()) StudentZoneData.dictionary
        else StudentZoneData.dictionary.filter {
            it.term.lowercase().contains(q) || it.definition.lowercase().contains(q)
        }
    }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                placeholder = { Text("Search Latin maxims & legal terms…") },
                leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null, tint = LocalNyayaColors.current.goldAccent) },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.surfaceContainer,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainer
                ),
                modifier = Modifier.fillMaxWidth()
            )
        }
        items(filtered, key = { it.term }) { entry ->
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(entry.term, style = MaterialTheme.typography.titleLarge, color = LocalNyayaColors.current.goldAccent)
                    }
                    Text(entry.origin, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(Modifier.height(6.dp))
                    Text(entry.definition, style = MaterialTheme.typography.bodyMedium)
                    Spacer(Modifier.height(4.dp))
                    Text("Example: ${entry.example}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}

@Composable
private fun QuizzesAndMocksTab(
    onSaveQuizAttempt: (quizId: String, quizTitle: String, score: Int, total: Int) -> Unit
) {
    var activeQuiz by remember { mutableStateOf<LegalQuiz?>(null) }

    val quiz = activeQuiz
    if (quiz != null) {
        ActiveQuizRunner(
            quiz = quiz,
            onFinish = { score ->
                onSaveQuizAttempt(quiz.id, quiz.title, score, quiz.questions.size)
            },
            onExit = { activeQuiz = null }
        )
        return
    }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        items(StudentZoneData.quizzes, key = { it.id }) { q ->
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                border = BorderStroke(1.dp, LocalNyayaColors.current.goldAccent.copy(alpha = 0.3f))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    CitationPill(if (q.isMockExam) "MOCK EXAMINATION" else "MCQ PRACTICE")
                    Spacer(Modifier.height(8.dp))
                    Text(q.title, style = MaterialTheme.typography.headlineMedium)
                    Spacer(Modifier.height(4.dp))
                    Text(q.subtitle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(Modifier.height(12.dp))
                    Button(
                        onClick = { activeQuiz = q },
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = LocalNyayaColors.current.goldAccent,
                            contentColor = MaterialTheme.colorScheme.surfaceContainerLowest
                        ),
                        modifier = Modifier.testTag("start_quiz_${q.id}")
                    ) {
                        Text("Start Assessment")
                    }
                }
            }
        }
    }
}

@Composable
private fun ActiveQuizRunner(
    quiz: LegalQuiz,
    onFinish: (Int) -> Unit,
    onExit: () -> Unit
) {
    var index by remember(quiz.id) { mutableIntStateOf(0) }
    var selectedOption by remember(quiz.id, index) { mutableStateOf<Int?>(null) }
    var score by remember(quiz.id) { mutableIntStateOf(0) }
    var completed by remember(quiz.id) { mutableStateOf(false) }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        if (completed) {
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                    border = BorderStroke(1.5.dp, LocalNyayaColors.current.goldAccent.copy(alpha = 0.55f))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            Icons.Rounded.CheckCircle,
                            contentDescription = "Assessment completed",
                            tint = LocalNyayaColors.current.enacted,
                            modifier = Modifier.padding(bottom = 12.dp)
                        )
                        Text("Assessment Complete", style = MaterialTheme.typography.headlineLarge)
                        Spacer(Modifier.height(6.dp))
                        Text(
                            "$score / ${quiz.questions.size}",
                            style = MaterialTheme.typography.displayLarge,
                            color = LocalNyayaColors.current.goldAccent
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            "Your score has been saved to your Student Record in Library.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(18.dp))
                        Button(
                            onClick = onExit,
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = LocalNyayaColors.current.goldAccent,
                                contentColor = MaterialTheme.colorScheme.surfaceContainerLowest
                            )
                        ) {
                            Text("Back to Quizzes")
                        }
                    }
                }
            }
        } else {
            val q = quiz.questions[index]
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CitationPill("Q ${index + 1} / ${quiz.questions.size}")
                    OutlinedButton(onClick = onExit) { Text("Exit") }
                }
                Spacer(Modifier.height(12.dp))
                Text(q.prompt, style = MaterialTheme.typography.headlineMedium)
            }

            items(q.options.size) { optIdx ->
                val isSelected = selectedOption == optIdx
                val isCorrect = optIdx == q.correctIndex
                val borderColor = when {
                    selectedOption == null -> MaterialTheme.colorScheme.outline
                    isCorrect -> LocalNyayaColors.current.enacted
                    isSelected -> LocalNyayaColors.current.repealed
                    else -> MaterialTheme.colorScheme.outlineVariant
                }
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (isSelected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f) else MaterialTheme.colorScheme.surfaceContainer,
                    border = BorderStroke(1.5.dp, borderColor),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(enabled = selectedOption == null) {
                            selectedOption = optIdx
                            if (optIdx == q.correctIndex) score++
                        }
                        .testTag("quiz_option_$optIdx")
                ) {
                    Text(
                        text = q.options[optIdx],
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(14.dp)
                    )
                }
            }

            if (selectedOption != null) {
                item {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLowest,
                        border = BorderStroke(1.dp, LocalNyayaColors.current.goldAccent.copy(alpha = 0.35f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = if (selectedOption == q.correctIndex) "Correct!" else "Review Explanation",
                                style = MaterialTheme.typography.titleSmall,
                                color = if (selectedOption == q.correctIndex) LocalNyayaColors.current.enacted else LocalNyayaColors.current.amended
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(q.explanation, style = MaterialTheme.typography.bodyMedium)
                            Spacer(Modifier.height(4.dp))
                            Text(q.citation, style = MaterialTheme.typography.labelMedium, color = LocalNyayaColors.current.goldAccent)
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                    Button(
                        onClick = {
                            if (index < quiz.questions.lastIndex) {
                                index++
                            } else {
                                completed = true
                                onFinish(score)
                            }
                        },
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = LocalNyayaColors.current.goldAccent,
                            contentColor = MaterialTheme.colorScheme.surfaceContainerLowest
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(if (index < quiz.questions.lastIndex) "Next Question" else "Complete & Save Score")
                    }
                }
            }
        }
    }
}
