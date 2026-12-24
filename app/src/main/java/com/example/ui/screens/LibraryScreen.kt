package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.History
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.HypotheticalsAndNewsData
import com.example.firebase.BookmarkEntry
import com.example.firebase.LegalItemType
import com.example.firebase.QuizAttemptEntry
import com.example.firebase.ReadingHistoryEntry
import com.example.firebase.TutorNoteEntry
import com.example.ui.DataState
import com.example.ui.NyayaUserViewModel
import com.example.ui.components.CitationPill
import com.example.ui.components.CopyAndShareRow
import com.example.ui.components.LawStatusPill
import com.example.ui.components.VerifiedSourceFooter
import com.example.ui.theme.LocalNyayaColors

@Composable
fun LibraryScreen(
    selectedTab: Int,
    onSelectTab: (Int) -> Unit,
    userEmail: String?,
    isDarkMode: Boolean,
    onToggleTheme: () -> Unit,
    onSignOut: () -> Unit,
    userViewModel: NyayaUserViewModel,
    onOpenById: (itemId: String, itemType: LegalItemType) -> Unit,
    onToast: (String) -> Unit
) {
    val tabs = listOf("Bookmarks", "History", "AI Notes", "Scores", "Legal News")
    val bookmarksState by userViewModel.bookmarks.collectAsStateWithLifecycle()
    val historyState by userViewModel.history.collectAsStateWithLifecycle()
    val notesState by userViewModel.tutorNotes.collectAsStateWithLifecycle()
    val scoresState by userViewModel.quizAttempts.collectAsStateWithLifecycle()
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text("My Library & News", style = MaterialTheme.typography.displaySmall)
                Text(
                    userEmail ?: "Synced Indian Legal Workspace",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Row {
                IconButton(onClick = onToggleTheme, modifier = Modifier.testTag("lib_theme_toggle")) {
                    Icon(
                        if (isDarkMode) Icons.Outlined.LightMode else Icons.Outlined.DarkMode,
                        contentDescription = "Toggle light or dark theme",
                        tint = LocalNyayaColors.current.goldAccent
                    )
                }
                IconButton(onClick = onSignOut, modifier = Modifier.testTag("sign_out_button")) {
                    Icon(
                        Icons.AutoMirrored.Rounded.Logout,
                        contentDescription = "Sign out",
                        tint = LocalNyayaColors.current.goldAccent
                    )
                }
            }
        }

        PrimaryScrollableTabRow(
            selectedTabIndex = selectedTab,
            edgePadding = 16.dp,
            containerColor = MaterialTheme.colorScheme.background,
            contentColor = LocalNyayaColors.current.goldAccent
        ) {
            tabs.forEachIndexed { idx, label ->
                Tab(
                    selected = selectedTab == idx,
                    onClick = { onSelectTab(idx) },
                    text = { Text(label, style = MaterialTheme.typography.labelLarge, maxLines = 1) },
                    modifier = Modifier.testTag("library_tab_$idx")
                )
            }
        }

        when (selectedTab) {
            0 -> BookmarksTab(bookmarksState, userViewModel, onOpenById)
            1 -> HistoryTab(historyState, userViewModel, onOpenById)
            2 -> TutorNotesTab(notesState, userViewModel, context, onToast)
            3 -> QuizScoresTab(scoresState)
            else -> LegalNewsTab()
        }
    }
}

@Composable
private fun BookmarksTab(
    state: DataState<List<BookmarkEntry>>,
    vm: NyayaUserViewModel,
    onOpenById: (String, LegalItemType) -> Unit
) {
    StateListWrapper(state, emptyTitle = "No bookmarks yet", emptyHint = "Tap the bookmark icon on any Article, Statute, Judgment, or Note to save it here.") { items ->
        LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(items, key = { it.id }) { bm ->
                val type = LegalItemType.safeValueOf(bm.itemType)
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.clickable { onOpenById(bm.itemId, type) }
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            CitationPill(type.label)
                            Spacer(Modifier.height(6.dp))
                            Text(bm.title, style = MaterialTheme.typography.titleMedium)
                            Text(bm.citation, style = MaterialTheme.typography.bodySmall, color = LocalNyayaColors.current.goldAccent)
                        }
                        IconButton(onClick = { vm.toggleBookmark(bm.itemId, type, bm.title, bm.subtitle, bm.citation) }) {
                            Icon(Icons.Outlined.DeleteOutline, contentDescription = "Remove bookmark", tint = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun HistoryTab(
    state: DataState<List<ReadingHistoryEntry>>,
    vm: NyayaUserViewModel,
    onOpenById: (String, LegalItemType) -> Unit
) {
    StateListWrapper(state, emptyTitle = "Reading history is empty", emptyHint = "Every Article, Section, Judgment, and Scenario you read is tracked here.") { items ->
        LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(onClick = { vm.clearHistory() }) {
                        Text("Clear History", color = LocalNyayaColors.current.goldAccent)
                    }
                }
            }
            items(items, key = { it.id }) { h ->
                val type = LegalItemType.safeValueOf(h.itemType)
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.clickable { onOpenById(h.itemId, type) }
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(h.title, style = MaterialTheme.typography.titleMedium)
                            Text(h.citation, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        CitationPill("${h.viewCount}x")
                    }
                }
            }
        }
    }
}

@Composable
private fun TutorNotesTab(
    state: DataState<List<TutorNoteEntry>>,
    vm: NyayaUserViewModel,
    context: android.content.Context,
    onToast: (String) -> Unit
) {
    StateListWrapper(state, emptyTitle = "No saved AI Tutor notes", emptyHint = "Tap the save icon on any NYAYA AI Legal Tutor response to build your personal revision notebook.") { items ->
        LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(items, key = { it.id }) { note ->
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                    border = BorderStroke(1.dp, LocalNyayaColors.current.goldAccent.copy(alpha = 0.25f))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(note.question, style = MaterialTheme.typography.titleMedium, color = LocalNyayaColors.current.goldAccent)
                        Spacer(Modifier.height(6.dp))
                        Text(note.answer, style = MaterialTheme.typography.bodySmall, maxLines = 6, overflow = TextOverflow.Ellipsis)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            CopyAndShareRow(
                                citation = note.answer,
                                shareTitle = note.question,
                                shareBody = "Q: ${note.question}\n\n${note.answer}",
                                context = context,
                                onToast = onToast
                            )
                            IconButton(onClick = { vm.deleteTutorNote(note.id) }) {
                                Icon(Icons.Outlined.DeleteOutline, contentDescription = "Delete note", tint = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun QuizScoresTab(state: DataState<List<QuizAttemptEntry>>) {
    StateListWrapper(state, emptyTitle = "No quiz scores yet", emptyHint = "Complete a practice sprint or BA LLB Mock Exam inside the Student tab.") { items ->
        LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(items, key = { it.id }) { attempt ->
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(attempt.quizTitle, style = MaterialTheme.typography.titleMedium)
                            Text("Recorded attempt", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        CitationPill("${attempt.score} / ${attempt.totalQuestions}")
                    }
                }
            }
        }
    }
}

@Composable
private fun LegalNewsTab() {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        items(HypotheticalsAndNewsData.developments, key = { it.id }) { dev ->
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                border = BorderStroke(1.dp, LocalNyayaColors.current.goldAccent.copy(alpha = 0.25f))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                        CitationPill(dev.category)
                        LawStatusPill(dev.status)
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(dev.title, style = MaterialTheme.typography.titleLarge)
                    Spacer(Modifier.height(4.dp))
                    Text("${dev.source} · ${dev.date}", style = MaterialTheme.typography.bodySmall, color = LocalNyayaColors.current.goldAccent)
                    Spacer(Modifier.height(6.dp))
                    Text(dev.summary, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(Modifier.height(6.dp))
                    Text(dev.citation, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
        item {
            VerifiedSourceFooter()
        }
    }
}

@Composable
private fun <T> StateListWrapper(
    state: DataState<List<T>>,
    emptyTitle: String,
    emptyHint: String,
    content: @Composable (List<T>) -> Unit
) {
    when (state) {
        DataState.Loading -> Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            CircularProgressIndicator(color = LocalNyayaColors.current.goldAccent)
        }
        is DataState.Error -> Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(state.message, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.error)
        }
        is DataState.Success -> {
            if (state.data.isEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        if (emptyTitle.contains("History", ignoreCase = true)) Icons.Rounded.History else Icons.Rounded.BookmarkBorder,
                        contentDescription = null,
                        tint = LocalNyayaColors.current.goldAccent,
                        modifier = Modifier.size(40.dp)
                    )
                    Spacer(Modifier.height(10.dp))
                    Text(emptyTitle, style = MaterialTheme.typography.headlineSmall)
                    Spacer(Modifier.height(4.dp))
                    Text(emptyHint, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            } else {
                content(state.data)
            }
        }
    }
}
