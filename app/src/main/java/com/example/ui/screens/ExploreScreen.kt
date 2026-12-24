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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.BharatiyaCodesData
import com.example.data.ConstitutionData
import com.example.data.LandmarkCasesData
import com.example.data.LawStatus
import com.example.data.StatuteCategory
import com.example.ui.components.ActiveDetailItem
import com.example.ui.components.CitationPill
import com.example.ui.components.LawStatusPill
import com.example.ui.components.NyayaArtworkBanner
import com.example.ui.components.SectionHeading
import com.example.ui.theme.LocalNyayaColors

@Composable
fun ExploreScreen(
    selectedTab: Int,
    onSelectTab: (Int) -> Unit,
    onOpenDetail: (ActiveDetailItem) -> Unit
) {
    val tabs = listOf("Constitution", "Legal Codes", "Judgments")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
            Text("Explore Indian Law", style = MaterialTheme.typography.displaySmall)
            Text(
                "Encyclopedia, statutory library & Supreme Court repository",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        PrimaryTabRow(
            selectedTabIndex = selectedTab,
            containerColor = MaterialTheme.colorScheme.background,
            contentColor = LocalNyayaColors.current.goldAccent
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { onSelectTab(index) },
                    text = { Text(title, style = MaterialTheme.typography.labelLarge, maxLines = 1) },
                    modifier = Modifier.testTag("explore_tab_${title.lowercase().replace(" ", "_")}")
                )
            }
        }

        when (selectedTab) {
            0 -> ConstitutionExplorerTab(onOpenDetail)
            1 -> CodesLibraryTab(onOpenDetail)
            else -> JudgmentsExplorerTab(onOpenDetail)
        }
    }
}

@Composable
private fun ConstitutionExplorerTab(onOpenDetail: (ActiveDetailItem) -> Unit) {
    var subView by remember { mutableIntStateOf(0) }
    var query by remember { mutableStateOf("") }
    val views = listOf("Articles", "Preamble", "Parts", "Amendments")

    val filteredArticles = remember(query) {
        val q = query.trim().lowercase()
        if (q.isEmpty()) ConstitutionData.articles
        else ConstitutionData.articles.filter {
            it.number.lowercase().contains(q) ||
                it.title.lowercase().contains(q) ||
                it.category.lowercase().contains(q) ||
                it.simpleExplanation.lowercase().contains(q)
        }
    }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(views.size) { idx ->
                    FilterChip(
                        selected = subView == idx,
                        onClick = { subView = idx },
                        label = { Text(views[idx]) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                        ),
                        modifier = Modifier.testTag("const_chip_${views[idx].lowercase()}")
                    )
                }
            }
        }

        when (subView) {
            0 -> {
                item {
                    OutlinedTextField(
                        value = query,
                        onValueChange = { query = it },
                        placeholder = { Text("Filter Articles (e.g. 21, Speech, Judiciary)") },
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
                items(filteredArticles, key = { it.id }) { art ->
                    SearchArticleCard(art) { onOpenDetail(ActiveDetailItem.Article(art)) }
                }
            }
            1 -> {
                item {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        border = BorderStroke(1.5.dp, LocalNyayaColors.current.goldAccent.copy(alpha = 0.5f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(22.dp)) {
                            Text(
                                "THE CONSTITUTION OF INDIA",
                                style = MaterialTheme.typography.labelMedium,
                                color = LocalNyayaColors.current.goldAccent
                            )
                            Spacer(Modifier.height(4.dp))
                            Text("Preamble", style = MaterialTheme.typography.headlineLarge)
                            Spacer(Modifier.height(14.dp))
                            Text(
                                text = ConstitutionData.preambleText,
                                style = MaterialTheme.typography.bodyLarge.copy(fontStyle = FontStyle.Italic),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(Modifier.height(14.dp))
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = MaterialTheme.colorScheme.surfaceContainerLowest
                            ) {
                                Text(
                                    ConstitutionData.preambleNotes,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                        }
                    }
                }
            }
            2 -> {
                items(ConstitutionData.parts, key = { it.partNumber }) { part ->
                    Card(
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                CitationPill(part.partNumber)
                                Text(part.articlesRange, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            Spacer(Modifier.height(6.dp))
                            Text(part.title, style = MaterialTheme.typography.titleMedium)
                            Text(part.summary, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
            3 -> {
                items(ConstitutionData.amendments, key = { it.number }) { am ->
                    Card(
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                CitationPill("${am.number} (${am.year})")
                                LawStatusPill(LawStatus.AMENDED)
                            }
                            Spacer(Modifier.height(6.dp))
                            Text(am.title, style = MaterialTheme.typography.titleMedium)
                            Spacer(Modifier.height(4.dp))
                            Text(am.significance, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Spacer(Modifier.height(6.dp))
                            Text("Affected: ${am.articlesAffected}", style = MaterialTheme.typography.labelMedium, color = LocalNyayaColors.current.goldAccent)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CodesLibraryTab(onOpenDetail: (ActiveDetailItem) -> Unit) {
    var selectedCategory by remember { mutableStateOf<StatuteCategory?>(null) }
    var query by remember { mutableStateOf("") }

    val filteredStatutes = remember(selectedCategory, query) {
        val q = query.trim().lowercase()
        BharatiyaCodesData.statutes.filter { st ->
            (selectedCategory == null || st.category == selectedCategory) &&
                (q.isEmpty() ||
                    st.shortName.lowercase().contains(q) ||
                    st.fullName.lowercase().contains(q) ||
                    st.sections.any {
                        it.title.lowercase().contains(q) ||
                            it.sectionNumber.lowercase().contains(q) ||
                            (it.correspondingOldLaw?.lowercase()?.contains(q) == true)
                    })
        }
    }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                placeholder = { Text("Search BNS, BNSS, BSA, IPC, Contract, Sec. 103…") },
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
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = selectedCategory == null,
                        onClick = { selectedCategory = null },
                        label = { Text("All (15)") }
                    )
                }
                items(StatuteCategory.entries) { cat ->
                    FilterChip(
                        selected = selectedCategory == cat,
                        onClick = { selectedCategory = cat },
                        label = { Text(cat.label) }
                    )
                }
            }
        }
        items(filteredStatutes, key = { it.id }) { statute ->
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                            CitationPill(statute.shortName)
                            LawStatusPill(statute.status)
                        }
                        Text(statute.category.label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(statute.fullName, style = MaterialTheme.typography.titleLarge)
                    Spacer(Modifier.height(4.dp))
                    Text(statute.statusNote, style = MaterialTheme.typography.bodySmall, color = LocalNyayaColors.current.goldAccent)
                    Spacer(Modifier.height(6.dp))
                    Text(statute.summary, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(Modifier.height(10.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        statute.sections.forEach { sec ->
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = MaterialTheme.colorScheme.surfaceContainerLowest,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onOpenDetail(ActiveDetailItem.Statute(statute, sec)) }
                            ) {
                                Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)) {
                                    Text("${sec.sectionNumber}: ${sec.title}", style = MaterialTheme.typography.titleSmall)
                                    sec.correspondingOldLaw?.let {
                                        Text(it, style = MaterialTheme.typography.labelSmall, color = LocalNyayaColors.current.goldAccent)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun JudgmentsExplorerTab(onOpenDetail: (ActiveDetailItem) -> Unit) {
    var selectedFilter by remember { mutableStateOf("All") }
    val filters = listOf("All", "Basic Structure", "Golden Triangle", "Right to Privacy", "Free Speech Online", "Overruled Precedent")

    val cases = remember(selectedFilter) {
        if (selectedFilter == "All") LandmarkCasesData.judgments
        else LandmarkCasesData.judgments.filter { it.tag == selectedFilter }
    }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .clip(RoundedCornerShape(18.dp))
            ) {
                NyayaArtworkBanner(
                    drawableRes = R.drawable.img_supreme_court_hall,
                    contentDescription = "Grand courtroom interior inspired by Supreme Court of India",
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Brush.verticalGradient(listOf(Color(0x44070F1E), Color(0xCC070F1E))))
                )
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(16.dp)
                ) {
                    Text("Constitutional Bench Repository", style = MaterialTheme.typography.labelMedium, color = Color(0xFFE3C789))
                    Text("Landmark Supreme Court Rulings", style = MaterialTheme.typography.headlineMedium, color = Color(0xFFF8F4EA))
                }
            }
        }
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(filters) { filter ->
                    FilterChip(
                        selected = selectedFilter == filter,
                        onClick = { selectedFilter = filter },
                        label = { Text(filter) }
                    )
                }
            }
        }
        items(cases, key = { it.id }) { j ->
            Card(
                onClick = { onOpenDetail(ActiveDetailItem.Judgment(j)) },
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                border = BorderStroke(1.dp, LocalNyayaColors.current.goldAccent.copy(alpha = 0.25f))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                        CitationPill(j.citation)
                        LawStatusPill(j.status)
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(j.caseName, style = MaterialTheme.typography.titleLarge)
                    Text("${j.year} · ${j.bench}", style = MaterialTheme.typography.bodySmall, color = LocalNyayaColors.current.goldAccent)
                    Spacer(Modifier.height(6.dp))
                    Text(
                        j.finalJudgment,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 3,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
        item {
            SectionHeading(title = "Verified Source: Supreme Court of India")
        }
    }
}
