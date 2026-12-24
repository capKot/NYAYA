package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.outlined.BookmarkAdd
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.ai.AiLegalTutorViewModel
import com.example.ai.TutorMessage
import com.example.ai.TutorStatus
import com.example.data.HypotheticalsAndNewsData
import com.example.ui.components.ActiveDetailItem
import com.example.ui.components.CitationPill
import com.example.ui.components.DisclaimerBanner
import com.example.ui.components.copyLegalReference
import com.example.ui.theme.LocalNyayaColors

@Composable
fun TutorScreen(
    selectedTab: Int,
    onSelectTab: (Int) -> Unit,
    tutorViewModel: AiLegalTutorViewModel,
    onSaveNote: (String, String) -> Unit,
    onOpenDetail: (ActiveDetailItem) -> Unit,
    onToast: (String) -> Unit
) {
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
                Text("Legal Lab", style = MaterialTheme.typography.displaySmall)
                Text(
                    "AI Legal Tutor & What If? Scenario Simulator",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            if (selectedTab == 0) {
                IconButton(
                    onClick = { tutorViewModel.resetConversation() },
                    modifier = Modifier.testTag("tutor_reset_button")
                ) {
                    Icon(Icons.Rounded.Refresh, contentDescription = "Reset tutor conversation", tint = LocalNyayaColors.current.goldAccent)
                }
            }
        }

        PrimaryTabRow(
            selectedTabIndex = selectedTab,
            containerColor = MaterialTheme.colorScheme.background,
            contentColor = LocalNyayaColors.current.goldAccent
        ) {
            Tab(
                selected = selectedTab == 0,
                onClick = { onSelectTab(0) },
                text = { Text("AI Legal Tutor", style = MaterialTheme.typography.labelLarge) },
                modifier = Modifier.testTag("tutor_tab_ai")
            )
            Tab(
                selected = selectedTab == 1,
                onClick = { onSelectTab(1) },
                text = { Text("What If? Scenarios", style = MaterialTheme.typography.labelLarge) },
                modifier = Modifier.testTag("tutor_tab_hypotheticals")
            )
        }

        if (selectedTab == 0) {
            AiTutorChatPane(tutorViewModel, onSaveNote, onToast)
        } else {
            WhatIfSimulatorPane(onOpenDetail)
        }
    }
}

@Composable
private fun AiTutorChatPane(
    tutorViewModel: AiLegalTutorViewModel,
    onSaveNote: (String, String) -> Unit,
    onToast: (String) -> Unit
) {
    val messages by tutorViewModel.messages.collectAsStateWithLifecycle()
    val status by tutorViewModel.status.collectAsStateWithLifecycle()
    var inputText by remember { mutableStateOf("") }
    val listState = rememberLazyListState()
    val context = LocalContext.current

    val suggestedPrompts = remember {
        listOf(
            "Explain Article 21",
            "Difference between BNS and IPC",
            "Doctrine of Basic Structure",
            "What is judicial review?",
            "Ingredients of a contract"
        )
    }

    LaunchedEffect(messages.size, messages.lastOrNull()?.text?.length) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.lastIndex)
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            state = listState,
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f)
        ) {
            item {
                DisclaimerBanner(stringResource(R.string.ai_disclaimer))
            }
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(suggestedPrompts) { prompt ->
                        AssistChip(
                            onClick = { tutorViewModel.askQuestion(prompt) },
                            label = { Text(prompt, style = MaterialTheme.typography.bodySmall) },
                            leadingIcon = {
                                Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp), tint = LocalNyayaColors.current.goldAccent)
                            },
                            modifier = Modifier.testTag("prompt_chip_${prompt.take(12).lowercase().replace(" ", "_")}")
                        )
                    }
                }
            }

            items(messages, key = { it.id }) { msg ->
                TutorMessageBubble(
                    message = msg,
                    onCopy = { copyLegalReference(context, "AI Tutor Answer", msg.text, onToast) },
                    onSave = {
                        onSaveNote(
                            msg.questionPrompt.ifBlank { "Indian Law Explanation" },
                            msg.text
                        )
                    }
                )
            }

            if (status == TutorStatus.Loading) {
                item {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(8.dp)) {
                        CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp, color = LocalNyayaColors.current.goldAccent)
                        Spacer(Modifier.width(10.dp))
                        Text("Consulting Indian constitutional & statutory principles…", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }

            if (status is TutorStatus.Error) {
                item {
                    val err = (status as TutorStatus.Error).message
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.error.copy(alpha = 0.14f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.45f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(err, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error, modifier = Modifier.weight(1f))
                            TextButton(onClick = { tutorViewModel.clearError() }) { Text("Dismiss") }
                        }
                    }
                }
            }
        }

        // Composer
        Surface(
            color = MaterialTheme.colorScheme.surfaceContainer,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    placeholder = { Text("Ask any Indian law question…") },
                    maxLines = 3,
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = LocalNyayaColors.current.goldAccent,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("tutor_input")
                )
                Spacer(Modifier.width(8.dp))
                val busy = status == TutorStatus.Loading || status == TutorStatus.Streaming
                Surface(
                    onClick = {
                        val q = inputText
                        inputText = ""
                        tutorViewModel.askQuestion(q)
                    },
                    enabled = !busy && inputText.isNotBlank(),
                    shape = RoundedCornerShape(12.dp),
                    color = LocalNyayaColors.current.goldAccent,
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("tutor_send_button")
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            Icons.AutoMirrored.Rounded.Send,
                            contentDescription = "Send question",
                            tint = MaterialTheme.colorScheme.surfaceContainerLowest
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TutorMessageBubble(
    message: TutorMessage,
    onCopy: () -> Unit,
    onSave: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = if (message.isUser) Alignment.End else Alignment.Start
    ) {
        Surface(
            shape = RoundedCornerShape(
                topStart = 16.dp,
                topEnd = 16.dp,
                bottomStart = if (message.isUser) 16.dp else 4.dp,
                bottomEnd = if (message.isUser) 4.dp else 16.dp
            ),
            color = if (message.isUser) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceContainer,
            border = BorderStroke(
                1.dp,
                if (message.isUser) LocalNyayaColors.current.goldAccent.copy(alpha = 0.4f) else MaterialTheme.colorScheme.outlineVariant
            ),
            modifier = Modifier.fillMaxWidth(if (message.isUser) 0.85f else 0.96f)
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = if (message.isUser) "YOU" else "NYAYA AI TUTOR",
                    style = MaterialTheme.typography.labelSmall,
                    color = LocalNyayaColors.current.goldAccent
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = message.text,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                if (!message.isUser && message.id != "welcome" && !message.id.startsWith("welcome_reset")) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 6.dp),
                        horizontalArrangement = Arrangement.End
                    ) {
                        IconButton(onClick = onCopy) {
                            Icon(Icons.Outlined.ContentCopy, contentDescription = "Copy response", modifier = Modifier.size(18.dp), tint = LocalNyayaColors.current.goldAccent)
                        }
                        IconButton(onClick = onSave) {
                            Icon(Icons.Outlined.BookmarkAdd, contentDescription = "Save to Tutor Notes", modifier = Modifier.size(18.dp), tint = LocalNyayaColors.current.goldAccent)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun WhatIfSimulatorPane(onOpenDetail: (ActiveDetailItem) -> Unit) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            DisclaimerBanner(stringResource(R.string.hypothetical_disclaimer))
        }
        items(HypotheticalsAndNewsData.hypotheticals, key = { it.id }) { hyp ->
            Card(
                onClick = { onOpenDetail(ActiveDetailItem.Hypothetical(hyp)) },
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                border = BorderStroke(1.dp, LocalNyayaColors.current.goldAccent.copy(alpha = 0.25f)),
                modifier = Modifier.testTag("hypothetical_${hyp.id}")
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    CitationPill(hyp.category)
                    Spacer(Modifier.height(8.dp))
                    Text(hyp.question, style = MaterialTheme.typography.titleLarge)
                    Spacer(Modifier.height(6.dp))
                    Text(hyp.scenarioSummary, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(Modifier.height(10.dp))
                    Text(
                        "Explore provisions, arguments, precedents & outcomes →",
                        style = MaterialTheme.typography.labelLarge,
                        color = LocalNyayaColors.current.goldAccent
                    )
                }
            }
        }
    }
}
