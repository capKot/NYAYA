package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.ConstitutionArticle
import com.example.data.IndianStatute
import com.example.data.LandmarkJudgment
import com.example.data.LegalHypothetical
import com.example.data.StatuteSection
import com.example.data.SubjectNote
import com.example.ui.theme.LocalNyayaColors

sealed interface ActiveDetailItem {
    data class Article(val item: ConstitutionArticle) : ActiveDetailItem
    data class Statute(val statute: IndianStatute, val section: StatuteSection) : ActiveDetailItem
    data class Judgment(val item: LandmarkJudgment) : ActiveDetailItem
    data class Hypothetical(val item: LegalHypothetical) : ActiveDetailItem
    data class StudyNote(val item: SubjectNote) : ActiveDetailItem
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun LegalDetailBottomSheet(
    active: ActiveDetailItem,
    isBookmarked: Boolean,
    onToggleBookmark: () -> Unit,
    onDismiss: () -> Unit,
    onToast: (String) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val context = LocalContext.current

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surfaceContainer,
        contentColor = MaterialTheme.colorScheme.onSurface,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 32.dp)
        ) {
            when (active) {
                is ActiveDetailItem.Article -> {
                    val a = active.item
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                            CitationPill("Article ${a.number}")
                            Text(a.part, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            CopyAndShareRow(
                                citation = a.citation,
                                shareTitle = "Article ${a.number} – ${a.title}",
                                shareBody = "Article ${a.number}: ${a.title}\n\n${a.originalText}\n\nExplanation: ${a.simpleExplanation}\nCitation: ${a.citation}",
                                context = context,
                                onToast = onToast
                            )
                            BookmarkActionButton(isBookmarked, onToggleBookmark, "detail_bookmark_btn")
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(a.title, style = MaterialTheme.typography.headlineLarge)
                    Text(a.category, style = MaterialTheme.typography.bodySmall, color = LocalNyayaColors.current.goldAccent)

                    DetailSectionBlock("Constitutional Text") {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLowest,
                            border = BorderStroke(1.dp, LocalNyayaColors.current.goldAccent.copy(alpha = 0.25f))
                        ) {
                            Text(
                                text = a.originalText,
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier.padding(14.dp)
                            )
                        }
                    }
                    DetailSectionBlock("Simple English Explanation") {
                        Text(a.simpleExplanation, style = MaterialTheme.typography.bodyLarge)
                    }
                    DetailSectionBlock("Practical Examples") {
                        BulletListBlock(a.practicalExamples)
                    }
                    DetailSectionBlock("Related Articles") {
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            a.relatedArticles.forEach { CitationPill(it) }
                        }
                    }
                    DetailSectionBlock("Relevant Supreme Court Judgments") {
                        BulletListBlock(a.landmarkJudgments, accent = LocalNyayaColors.current.enacted)
                    }
                    Spacer(Modifier.height(16.dp))
                    Text("Last verified: ${a.lastVerified} · India Code", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }

                is ActiveDetailItem.Statute -> {
                    val s = active.statute
                    val sec = active.section
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                            CitationPill(s.shortName)
                            LawStatusPill(s.status)
                        }
                        Row {
                            CopyAndShareRow(
                                citation = sec.citation,
                                shareTitle = "${s.shortName} – ${sec.sectionNumber}",
                                shareBody = "${s.fullName}\n${sec.sectionNumber}: ${sec.title}\n\n${sec.explanation}\nExample: ${sec.example}\nCitation: ${sec.citation}",
                                context = context,
                                onToast = onToast
                            )
                            BookmarkActionButton(isBookmarked, onToggleBookmark, "detail_bookmark_btn")
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    Text("${sec.sectionNumber}: ${sec.title}", style = MaterialTheme.typography.headlineLarge)
                    Text(s.fullName, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    sec.correspondingOldLaw?.let {
                        Spacer(Modifier.height(8.dp))
                        CitationPill("Crosswalk: $it")
                    }
                    DetailSectionBlock("Legislative Status") {
                        Text(s.statusNote, style = MaterialTheme.typography.bodyMedium)
                    }
                    DetailSectionBlock("Explanation") {
                        Text(sec.explanation, style = MaterialTheme.typography.bodyLarge)
                    }
                    DetailSectionBlock("Practical Illustration") {
                        Text(sec.example, style = MaterialTheme.typography.bodyMedium)
                    }
                    if (sec.relatedJudgments.isNotEmpty()) {
                        DetailSectionBlock("Key Judgments") {
                            BulletListBlock(sec.relatedJudgments, accent = LocalNyayaColors.current.enacted)
                        }
                    }
                    Spacer(Modifier.height(16.dp))
                    Text("Source: ${s.source} · Verified ${s.lastVerified}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }

                is ActiveDetailItem.Judgment -> {
                    val j = active.item
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                            CitationPill(j.year)
                            LawStatusPill(j.status)
                        }
                        Row {
                            CopyAndShareRow(
                                citation = "${j.caseName}, ${j.citation}",
                                shareTitle = j.caseName,
                                shareBody = "${j.caseName} (${j.citation})\n${j.court} · ${j.bench}\n\nHeld: ${j.finalJudgment}\nPrinciples: ${j.principlesEstablished.joinToString("; ")}",
                                context = context,
                                onToast = onToast
                            )
                            BookmarkActionButton(isBookmarked, onToggleBookmark, "detail_bookmark_btn")
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(j.caseName, style = MaterialTheme.typography.headlineLarge)
                    Text("${j.citation} · ${j.bench}", style = MaterialTheme.typography.labelMedium, color = LocalNyayaColors.current.goldAccent)
                    DetailSectionBlock("Background") {
                        Text(j.background, style = MaterialTheme.typography.bodyMedium)
                    }
                    DetailSectionBlock("Facts") {
                        Text(j.facts, style = MaterialTheme.typography.bodyMedium)
                    }
                    DetailSectionBlock("Legal Questions") {
                        BulletListBlock(j.legalQuestions)
                    }
                    DetailSectionBlock("Arguments") {
                        BulletListBlock(j.arguments, accent = LocalNyayaColors.current.amended)
                    }
                    DetailSectionBlock("Final Judgment") {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLowest,
                            border = BorderStroke(1.dp, LocalNyayaColors.current.goldAccent.copy(alpha = 0.35f))
                        ) {
                            Text(j.finalJudgment, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(14.dp))
                        }
                    }
                    DetailSectionBlock("Principles Established") {
                        BulletListBlock(j.principlesEstablished, accent = LocalNyayaColors.current.enacted)
                    }
                    DetailSectionBlock("Constitutional Provisions") {
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            j.constitutionalProvisions.forEach { CitationPill(it) }
                        }
                    }
                    DetailSectionBlock("Practical Significance") {
                        Text(j.practicalSignificance, style = MaterialTheme.typography.bodyMedium)
                    }
                }

                is ActiveDetailItem.Hypothetical -> {
                    val h = active.item
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CitationPill(h.category)
                        BookmarkActionButton(isBookmarked, onToggleBookmark, "detail_bookmark_btn")
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(h.question, style = MaterialTheme.typography.headlineLarge)
                    Spacer(Modifier.height(10.dp))
                    DisclaimerBanner(stringResource(R.string.hypothetical_disclaimer))
                    DetailSectionBlock("Scenario Setup") {
                        Text(h.scenarioSummary, style = MaterialTheme.typography.bodyLarge)
                    }
                    DetailSectionBlock("Relevant Legal Provisions") {
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            h.provisions.forEach { CitationPill(it) }
                        }
                    }
                    DetailSectionBlock("Constitutional & Legal Principles") {
                        BulletListBlock(h.constitutionalPrinciples)
                    }
                    DetailSectionBlock("Possible Arguments") {
                        BulletListBlock(h.possibleArguments, accent = LocalNyayaColors.current.amended)
                    }
                    DetailSectionBlock("Relevant Precedents") {
                        BulletListBlock(h.relevantJudgments, accent = LocalNyayaColors.current.enacted)
                    }
                    DetailSectionBlock("Possible Legal Outcomes (Illustrative)") {
                        BulletListBlock(h.possibleOutcomes)
                    }
                }

                is ActiveDetailItem.StudyNote -> {
                    val n = active.item
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CitationPill("${n.semester} · ${n.code}")
                        Row {
                            CopyAndShareRow(
                                citation = "${n.subject} (${n.code})",
                                shareTitle = "${n.subject} Study Notes",
                                shareBody = "${n.subject} (${n.semester})\n\nKey Notes:\n${n.summaryNotes}\n\nExam Questions:\n${n.examQuestions.joinToString("\n- ", "- ")}\n\nCase Briefs: ${n.keyCaseBriefs.joinToString(", ")}",
                                context = context,
                                onToast = onToast
                            )
                            BookmarkActionButton(isBookmarked, onToggleBookmark, "detail_bookmark_btn")
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(n.subject, style = MaterialTheme.typography.headlineLarge)
                    DetailSectionBlock("Core Syllabus Topics") {
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            n.topics.forEach { CitationPill(it) }
                        }
                    }
                    DetailSectionBlock("Revision Summary Notes") {
                        Text(n.summaryNotes, style = MaterialTheme.typography.bodyLarge)
                    }
                    DetailSectionBlock("Important Examination Questions") {
                        BulletListBlock(n.examQuestions)
                    }
                    DetailSectionBlock("Essential Case Briefs") {
                        BulletListBlock(n.keyCaseBriefs, accent = LocalNyayaColors.current.enacted)
                    }
                }
            }
        }
    }
}
