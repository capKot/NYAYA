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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Balance
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Gavel
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.BharatiyaCodesData
import com.example.data.ConstitutionArticle
import com.example.data.ConstitutionData
import com.example.data.HypotheticalsAndNewsData
import com.example.data.IndianStatute
import com.example.data.LandmarkCasesData
import com.example.data.LandmarkJudgment
import com.example.data.StatuteSection
import com.example.ui.components.ActiveDetailItem
import com.example.ui.components.CitationPill
import com.example.ui.components.LawStatusPill
import com.example.ui.components.NyayaArtworkBanner
import com.example.ui.components.SectionHeading
import com.example.ui.components.VerifiedSourceFooter
import com.example.ui.theme.LocalNyayaColors

@Composable
fun HomeScreen(
    isDarkMode: Boolean,
    onToggleTheme: () -> Unit,
    onNavigateExplore: (Int) -> Unit,
    onNavigateTutor: (Int) -> Unit,
    onNavigateStudent: () -> Unit,
    onNavigateNews: () -> Unit,
    onOpenDetail: (ActiveDetailItem) -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }

    val matchingArticles by remember(searchQuery) {
        derivedStateOf {
            val q = searchQuery.trim().lowercase()
            if (q.isEmpty()) emptyList()
            else ConstitutionData.articles.filter {
                it.title.lowercase().contains(q) ||
                    "article ${it.number}".contains(q) ||
                    it.number.lowercase().contains(q) ||
                    it.simpleExplanation.lowercase().contains(q) ||
                    it.category.lowercase().contains(q)
            }
        }
    }

    val matchingSections by remember(searchQuery) {
        derivedStateOf {
            val q = searchQuery.trim().lowercase()
            if (q.isEmpty()) emptyList()
            else BharatiyaCodesData.statutes.flatMap { st ->
                st.sections.filter { sec ->
                    st.shortName.lowercase().contains(q) ||
                        st.fullName.lowercase().contains(q) ||
                        sec.sectionNumber.lowercase().contains(q) ||
                        sec.title.lowercase().contains(q) ||
                        sec.explanation.lowercase().contains(q) ||
                        (sec.correspondingOldLaw?.lowercase()?.contains(q) == true)
                }.map { st to it }
            }
        }
    }

    val matchingCases by remember(searchQuery) {
        derivedStateOf {
            val q = searchQuery.trim().lowercase()
            if (q.isEmpty()) emptyList()
            else LandmarkCasesData.judgments.filter {
                it.caseName.lowercase().contains(q) ||
                    it.tag.lowercase().contains(q) ||
                    it.citation.lowercase().contains(q) ||
                    it.finalJudgment.lowercase().contains(q)
            }
        }
    }

    val popularArticles = remember { ConstitutionData.articles.filter { it.isPopular } }
    val recentStatutes = remember { BharatiyaCodesData.statutes.take(4) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // Editorial Top Bar & Hero Banner
        item {
            Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "NYAYA",
                            style = MaterialTheme.typography.displaySmall,
                            color = LocalNyayaColors.current.goldAccent
                        )
                        Text(
                            text = "The Indian Law Explorer",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(
                        onClick = onToggleTheme,
                        modifier = Modifier.testTag("theme_toggle_button")
                    ) {
                        Icon(
                            imageVector = if (isDarkMode) Icons.Outlined.LightMode else Icons.Outlined.DarkMode,
                            contentDescription = if (isDarkMode) "Switch to Ivory Light Mode" else "Switch to Dark Navy Mode",
                            tint = LocalNyayaColors.current.goldAccent
                        )
                    }
                }

                Spacer(Modifier.height(14.dp))

                // Hero Banner
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(190.dp)
                        .clip(RoundedCornerShape(20.dp))
                ) {
                    NyayaArtworkBanner(
                        drawableRes = R.drawable.img_hero_constitution,
                        contentDescription = "Indian Constitution and Supreme Court twilight dome",
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.horizontalGradient(
                                    listOf(
                                        Color(0xE6070F1E),
                                        Color(0xA60B1528),
                                        Color(0x330B1528)
                                    )
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(18.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        CitationPill("SATYAMEVA JAYATE · EST. 1950")
                        Column {
                            Text(
                                text = "Constitutional Wisdom.\nModern Criminal & Civil Codes.",
                                style = MaterialTheme.typography.headlineMedium,
                                color = Color(0xFFF8F4EA)
                            )
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = "India Code · Supreme Court · e-Gazette",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFE3C789)
                            )
                        }
                    }
                }

                Spacer(Modifier.height(14.dp))

                // Global Search Bar
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = {
                        Text(
                            text = stringResource(R.string.search_placeholder),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Rounded.Search,
                            contentDescription = "Search Indian law",
                            tint = LocalNyayaColors.current.goldAccent
                        )
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(Icons.Rounded.Close, contentDescription = "Clear search")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surfaceContainer,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainer,
                        focusedBorderColor = LocalNyayaColors.current.goldAccent,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("global_search_input")
                )
            }
        }

        if (searchQuery.isNotBlank()) {
            val hasResults = matchingArticles.isNotEmpty() || matchingSections.isNotEmpty() || matchingCases.isNotEmpty()
            item {
                Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                    Text(
                        text = if (hasResults) "Search Results for \"$searchQuery\"" else "No exact matches found for \"$searchQuery\"",
                        style = MaterialTheme.typography.titleMedium,
                        color = LocalNyayaColors.current.goldAccent
                    )
                    if (!hasResults) {
                        Spacer(Modifier.height(6.dp))
                        Text(
                            "Try searching \"Article 21\", \"BNS\", \"Murder\", \"Puttaswamy\", \"Contract\", or \"66A\".",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            if (matchingArticles.isNotEmpty()) {
                items(matchingArticles, key = { it.id }) { art ->
                    SearchArticleCard(art, Modifier.padding(horizontal = 16.dp)) {
                        onOpenDetail(ActiveDetailItem.Article(art))
                    }
                }
            }
            if (matchingSections.isNotEmpty()) {
                items(matchingSections, key = { it.second.id }) { pair ->
                    SearchSectionCard(pair.first, pair.second, Modifier.padding(horizontal = 16.dp)) {
                        onOpenDetail(ActiveDetailItem.Statute(pair.first, pair.second))
                    }
                }
            }
            if (matchingCases.isNotEmpty()) {
                items(matchingCases, key = { it.id }) { c ->
                    SearchCaseCard(c, Modifier.padding(horizontal = 16.dp)) {
                        onOpenDetail(ActiveDetailItem.Judgment(c))
                    }
                }
            }
        } else {
            // Quick Access Legal Hub Grid
            item {
                Column(modifier = Modifier.padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                        QuickHubTile(Icons.Rounded.AccountBalance, "Constitution", "Preamble & Articles", Modifier.weight(1f)) { onNavigateExplore(0) }
                        QuickHubTile(Icons.Rounded.Balance, "Legal Codes", "BNS · BNSS · Civil", Modifier.weight(1f)) { onNavigateExplore(1) }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                        QuickHubTile(Icons.Rounded.Gavel, "Judgments", "Landmark SC Cases", Modifier.weight(1f)) { onNavigateExplore(2) }
                        QuickHubTile(Icons.Rounded.AutoAwesome, "AI Legal Tutor", "Ask Gemini Tutor", Modifier.weight(1f)) { onNavigateTutor(0) }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                        QuickHubTile(Icons.Rounded.Psychology, "What If?", "Legal Scenarios", Modifier.weight(1f)) { onNavigateTutor(1) }
                        QuickHubTile(Icons.Rounded.School, "Student Zone", "BA LLB · Quizzes", Modifier.weight(1f), onClick = onNavigateStudent)
                    }
                }
            }

            // Featured Landmark Judgments
            item {
                Column {
                    SectionHeading(
                        eyebrow = "Supreme Court of India",
                        title = "Landmark Judgments",
                        actionLabel = "View all",
                        onAction = { onNavigateExplore(2) },
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                    Spacer(Modifier.height(10.dp))
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(LandmarkCasesData.judgments.take(5), key = { it.id }) { judgment ->
                            Card(
                                onClick = { onOpenDetail(ActiveDetailItem.Judgment(judgment)) },
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                                border = BorderStroke(1.dp, LocalNyayaColors.current.goldAccent.copy(alpha = 0.25f)),
                                modifier = Modifier
                                    .width(268.dp)
                                    .testTag("home_case_${judgment.id}")
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        CitationPill(judgment.year)
                                        Text(
                                            judgment.tag,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = LocalNyayaColors.current.goldAccent
                                        )
                                    }
                                    Spacer(Modifier.height(10.dp))
                                    Text(
                                        judgment.caseName,
                                        style = MaterialTheme.typography.titleLarge,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Spacer(Modifier.height(6.dp))
                                    Text(
                                        judgment.finalJudgment,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 3,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Popular Constitutional Articles
            item {
                Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                    SectionHeading(
                        eyebrow = "Core Provisions",
                        title = "Popular Articles",
                        actionLabel = "All Articles",
                        onAction = { onNavigateExplore(0) }
                    )
                    Spacer(Modifier.height(10.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        popularArticles.forEach { art ->
                            SearchArticleCard(art) { onOpenDetail(ActiveDetailItem.Article(art)) }
                        }
                    }
                }
            }

            // Recently Updated Legislation
            item {
                Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                    SectionHeading(
                        eyebrow = "Enacted & Superseded",
                        title = "Recently Updated Codes",
                        actionLabel = "Library",
                        onAction = { onNavigateExplore(1) }
                    )
                    Spacer(Modifier.height(10.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        recentStatutes.forEach { statute ->
                            Card(
                                onClick = {
                                    statute.sections.firstOrNull()?.let {
                                        onOpenDetail(ActiveDetailItem.Statute(statute, it))
                                    } ?: onNavigateExplore(1)
                                },
                                shape = RoundedCornerShape(14.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                            Text(statute.shortName, style = MaterialTheme.typography.titleMedium, color = LocalNyayaColors.current.goldAccent)
                                            LawStatusPill(statute.status)
                                        }
                                        Spacer(Modifier.height(4.dp))
                                        Text(statute.fullName, style = MaterialTheme.typography.bodyMedium)
                                        Text(statute.statusNote, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                    }
                                    Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                }
            }

            // Important Legal Developments
            item {
                Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                    SectionHeading(
                        eyebrow = "Verified Briefs",
                        title = "Legal Developments",
                        actionLabel = "News",
                        onAction = onNavigateNews
                    )
                    Spacer(Modifier.height(10.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        HypotheticalsAndNewsData.developments.take(3).forEach { dev ->
                            Card(
                                onClick = onNavigateNews,
                                shape = RoundedCornerShape(14.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                        CitationPill(dev.category)
                                        Text(dev.source, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                    }
                                    Spacer(Modifier.height(6.dp))
                                    Text(dev.title, style = MaterialTheme.typography.titleMedium)
                                    Spacer(Modifier.height(4.dp))
                                    Text(dev.summary, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 2, overflow = TextOverflow.Ellipsis)
                                }
                            }
                        }
                    }
                }
            }
        }

        item {
            VerifiedSourceFooter(modifier = Modifier.padding(horizontal = 16.dp))
        }
    }
}

@Composable
private fun QuickHubTile(
    icon: ImageVector,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceContainer,
        border = BorderStroke(1.dp, LocalNyayaColors.current.goldAccent.copy(alpha = 0.22f)),
        modifier = modifier.testTag("hub_${title.lowercase().replace(" ", "_")}")
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = LocalNyayaColors.current.goldAccent, modifier = Modifier.size(20.dp))
            }
            Spacer(Modifier.width(10.dp))
            Column {
                Text(title, style = MaterialTheme.typography.titleSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
        }
    }
}

@Composable
fun SearchArticleCard(
    article: ConstitutionArticle,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceContainer,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("article_card_${article.id}")
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.width(56.dp)
            ) {
                Column(
                    modifier = Modifier.padding(vertical = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("ART", style = MaterialTheme.typography.labelSmall, color = LocalNyayaColors.current.goldAccent)
                    Text(article.number, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onPrimaryContainer)
                }
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(article.title, style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(2.dp))
                Text(
                    article.simpleExplanation,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
fun SearchSectionCard(
    statute: IndianStatute,
    section: StatuteSection,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceContainer,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                CitationPill("${statute.shortName} · ${section.sectionNumber}")
                LawStatusPill(statute.status)
            }
            Spacer(Modifier.height(6.dp))
            Text(section.title, style = MaterialTheme.typography.titleMedium)
            Text(
                section.explanation,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun SearchCaseCard(
    judgment: LandmarkJudgment,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceContainer,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                CitationPill(judgment.citation)
                LawStatusPill(judgment.status)
            }
            Spacer(Modifier.height(6.dp))
            Text(judgment.caseName, style = MaterialTheme.typography.titleMedium)
            Text(
                judgment.finalJudgment,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
