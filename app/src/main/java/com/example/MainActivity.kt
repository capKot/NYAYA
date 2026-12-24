package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.ai.AiLegalTutorViewModel
import com.example.data.BharatiyaCodesData
import com.example.data.ConstitutionData
import com.example.data.HypotheticalsAndNewsData
import com.example.data.LandmarkCasesData
import com.example.data.StudentZoneData
import com.example.firebase.LegalItemType
import com.example.firebase.NyayaUserRepository
import com.example.firebase.ThemePreferences
import com.example.firebase.authStateFlow
import com.example.firebase.configureAppCheck
import com.example.firebase.signOutUser
import com.example.ui.DataState
import com.example.ui.NyayaUserViewModel
import com.example.ui.components.ActiveDetailItem
import com.example.ui.components.LegalDetailBottomSheet
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.ExploreScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LibraryScreen
import com.example.ui.screens.StudentZoneScreen
import com.example.ui.screens.TutorScreen
import com.example.ui.theme.LocalNyayaColors
import com.example.ui.theme.NyayaTheme
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.launch

private enum class NyayaDest(
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    HOME("Home", Icons.Rounded.AccountBalance, Icons.Outlined.AccountBalance),
    EXPLORE("Explore", Icons.Rounded.MenuBook, Icons.Outlined.MenuBook),
    TUTOR("Tutor", Icons.Rounded.AutoAwesome, Icons.Outlined.AutoAwesome),
    STUDENT("Student", Icons.Rounded.School, Icons.Outlined.School),
    LIBRARY("Library", Icons.Rounded.Bookmark, Icons.Outlined.BookmarkBorder)
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // STEP 1: Configure App Check with launch intent before UI, ViewModels, or Firebase calls.
        configureAppCheck(this, intent)

        enableEdgeToEdge()

        val themePrefs = ThemePreferences(applicationContext)

        setContent {
            val isDarkMode by themePrefs.isDarkMode.collectAsStateWithLifecycle(initialValue = true)
            val scope = rememberCoroutineScope()

            NyayaTheme(darkTheme = isDarkMode) {
                NyayaRoot(
                    isDarkMode = isDarkMode,
                    onToggleTheme = {
                        scope.launch { themePrefs.setDarkMode(!isDarkMode) }
                    }
                )
            }
        }
    }
}

@Composable
private fun NyayaRoot(
    isDarkMode: Boolean,
    onToggleTheme: () -> Unit
) {
    val auth = remember { Firebase.auth }
    val currentUser by auth.authStateFlow().collectAsStateWithLifecycle(initialValue = auth.currentUser)
    val user = currentUser

    if (user == null) {
        AuthScreen(onAuthSuccess = {})
    } else {
        key(user.uid) {
            NyayaAuthenticatedShell(
                currentUserId = user.uid,
                userEmail = user.email,
                isDarkMode = isDarkMode,
                onToggleTheme = onToggleTheme
            )
        }
    }
}

@Composable
private fun NyayaAuthenticatedShell(
    currentUserId: String,
    userEmail: String?,
    isDarkMode: Boolean,
    onToggleTheme: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }

    val userViewModel: NyayaUserViewModel = viewModel(
        key = "user_$currentUserId",
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY])
                val db = FirebaseFirestore.getInstance(app.getString(R.string.firestore_database_id))
                NyayaUserViewModel(NyayaUserRepository(db), currentUserId)
            }
        }
    )

    val tutorViewModel: AiLegalTutorViewModel = viewModel(key = "tutor_$currentUserId")

    var destination by remember { mutableStateOf(NyayaDest.HOME) }
    var exploreTab by remember { mutableIntStateOf(0) }
    var tutorTab by remember { mutableIntStateOf(0) }
    var libraryTab by remember { mutableIntStateOf(0) }
    var activeDetail by remember { mutableStateOf<ActiveDetailItem?>(null) }

    val snackbarHostState = remember { SnackbarHostState() }
    val toastMsg by userViewModel.toastMessage.collectAsStateWithLifecycle()
    val bookmarksState by userViewModel.bookmarks.collectAsStateWithLifecycle()

    LaunchedEffect(toastMsg) {
        val m = toastMsg ?: return@LaunchedEffect
        snackbarHostState.showSnackbar(m)
        userViewModel.consumeToast()
    }

    if (activeDetail != null) {
        BackHandler { activeDetail = null }
    } else if (destination != NyayaDest.HOME) {
        BackHandler { destination = NyayaDest.HOME }
    }

    fun openDetail(item: ActiveDetailItem) {
        activeDetail = item
        val meta = detailMetadata(item)
        userViewModel.recordView(meta.id, meta.type, meta.title, meta.subtitle, meta.citation)
    }

    fun openById(itemId: String, itemType: LegalItemType) {
        val found: ActiveDetailItem? = when (itemType) {
            LegalItemType.ARTICLE -> ConstitutionData.articles.firstOrNull { it.id == itemId }?.let { ActiveDetailItem.Article(it) }
            LegalItemType.JUDGMENT -> LandmarkCasesData.judgments.firstOrNull { it.id == itemId }?.let { ActiveDetailItem.Judgment(it) }
            LegalItemType.HYPOTHETICAL -> HypotheticalsAndNewsData.hypotheticals.firstOrNull { it.id == itemId }?.let { ActiveDetailItem.Hypothetical(it) }
            LegalItemType.NOTE -> StudentZoneData.subjects.firstOrNull { it.id == itemId }?.let { ActiveDetailItem.StudyNote(it) }
            LegalItemType.STATUTE_SECTION -> {
                BharatiyaCodesData.statutes.firstNotNullOfOrNull { st ->
                    st.sections.firstOrNull { it.id == itemId }?.let { ActiveDetailItem.Statute(st, it) }
                }
            }
        }
        if (found != null) {
            openDetail(found)
        } else {
            scope.launch { snackbarHostState.showSnackbar("Entry no longer in offline catalog.") }
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 600.dp

        Scaffold(
            snackbarHost = { SnackbarHost(snackbarHostState) },
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets.safeDrawing,
            bottomBar = {
                if (!useRail) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                        modifier = Modifier.navigationBarsPadding()
                    ) {
                        NyayaDest.entries.forEach { dest ->
                            val selected = destination == dest
                            NavigationBarItem(
                                selected = selected,
                                onClick = { destination = dest },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = dest.label
                                    )
                                },
                                label = { Text(dest.label, maxLines = 1) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = LocalNyayaColors.current.goldAccent,
                                    selectedTextColor = LocalNyayaColors.current.goldAccent,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer
                                ),
                                modifier = Modifier.testTag("nav_${dest.name.lowercase()}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                        modifier = Modifier.windowInsetsPadding(WindowInsets.safeDrawing)
                    ) {
                        NyayaDest.entries.forEach { dest ->
                            val selected = destination == dest
                            NavigationRailItem(
                                selected = selected,
                                onClick = { destination = dest },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = dest.label
                                    )
                                },
                                label = { Text(dest.label) },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = LocalNyayaColors.current.goldAccent,
                                    selectedTextColor = LocalNyayaColors.current.goldAccent,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer
                                )
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f)) {
                    when (destination) {
                        NyayaDest.HOME -> HomeScreen(
                            isDarkMode = isDarkMode,
                            onToggleTheme = onToggleTheme,
                            onNavigateExplore = { tab ->
                                exploreTab = tab
                                destination = NyayaDest.EXPLORE
                            },
                            onNavigateTutor = { tab ->
                                tutorTab = tab
                                destination = NyayaDest.TUTOR
                            },
                            onNavigateStudent = { destination = NyayaDest.STUDENT },
                            onNavigateNews = {
                                libraryTab = 4
                                destination = NyayaDest.LIBRARY
                            },
                            onOpenDetail = ::openDetail
                        )
                        NyayaDest.EXPLORE -> ExploreScreen(
                            selectedTab = exploreTab,
                            onSelectTab = { exploreTab = it },
                            onOpenDetail = ::openDetail
                        )
                        NyayaDest.TUTOR -> TutorScreen(
                            selectedTab = tutorTab,
                            onSelectTab = { tutorTab = it },
                            tutorViewModel = tutorViewModel,
                            onSaveNote = { q, a -> userViewModel.saveTutorNote(q, a) },
                            onOpenDetail = ::openDetail,
                            onToast = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                        )
                        NyayaDest.STUDENT -> StudentZoneScreen(
                            onSaveQuizAttempt = { id, title, score, total ->
                                userViewModel.saveQuizAttempt(id, title, score, total)
                            },
                            onOpenDetail = ::openDetail
                        )
                        NyayaDest.LIBRARY -> LibraryScreen(
                            selectedTab = libraryTab,
                            onSelectTab = { libraryTab = it },
                            userEmail = userEmail,
                            isDarkMode = isDarkMode,
                            onToggleTheme = onToggleTheme,
                            onSignOut = {
                                signOutUser(credentialManager, scope)
                            },
                            userViewModel = userViewModel,
                            onOpenById = ::openById,
                            onToast = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                        )
                    }
                }
            }
        }
    }

    val currentDetail = activeDetail
    if (currentDetail != null) {
        val meta = detailMetadata(currentDetail)
        val savedList = (bookmarksState as? DataState.Success)?.data.orEmpty()
        val isSaved = savedList.any { it.itemId == meta.id || it.id == meta.id }
        LegalDetailBottomSheet(
            active = currentDetail,
            isBookmarked = isSaved,
            onToggleBookmark = {
                userViewModel.toggleBookmark(meta.id, meta.type, meta.title, meta.subtitle, meta.citation)
            },
            onDismiss = { activeDetail = null },
            onToast = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
        )
    }
}

private data class DetailMeta(
    val id: String,
    val type: LegalItemType,
    val title: String,
    val subtitle: String,
    val citation: String
)

private fun detailMetadata(item: ActiveDetailItem): DetailMeta = when (item) {
    is ActiveDetailItem.Article -> DetailMeta(
        id = item.item.id,
        type = LegalItemType.ARTICLE,
        title = "Article ${item.item.number}: ${item.item.title}",
        subtitle = item.item.simpleExplanation,
        citation = item.item.citation
    )
    is ActiveDetailItem.Statute -> DetailMeta(
        id = item.section.id,
        type = LegalItemType.STATUTE_SECTION,
        title = "${item.statute.shortName} ${item.section.sectionNumber}: ${item.section.title}",
        subtitle = item.section.explanation,
        citation = item.section.citation
    )
    is ActiveDetailItem.Judgment -> DetailMeta(
        id = item.item.id,
        type = LegalItemType.JUDGMENT,
        title = item.item.caseName,
        subtitle = item.item.tag,
        citation = item.item.citation
    )
    is ActiveDetailItem.Hypothetical -> DetailMeta(
        id = item.item.id,
        type = LegalItemType.HYPOTHETICAL,
        title = item.item.question,
        subtitle = item.item.category,
        citation = item.item.provisions.firstOrNull() ?: "Hypothetical"
    )
    is ActiveDetailItem.StudyNote -> DetailMeta(
        id = item.item.id,
        type = LegalItemType.NOTE,
        title = item.item.subject,
        subtitle = "${item.item.semester} · ${item.item.code}",
        citation = item.item.code
    )
}
