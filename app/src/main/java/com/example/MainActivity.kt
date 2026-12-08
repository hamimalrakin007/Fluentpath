package com.example

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.TrackChanges
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.TrackChanges
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.data.ai.ExaminerStage
import com.example.data.ai.OnDeviceTutorEngine
import com.example.data.ai.SelfSufficientAiRepository
import com.example.data.epa.EpaStage
import com.example.data.local.FluentPathDatabase
import com.example.data.model.ProficiencyLevel
import com.example.data.repository.LearningRepository
import com.example.ui.FluentPathViewModel
import com.example.ui.components.AppLaunchIntroOverlay
import com.example.ui.components.FrostedGlassBackdrop
import com.example.ui.components.FrostedGlassSurface
import com.example.ui.components.MascotGuideOverlay
import com.example.ui.screens.AnalyticsScreen
import com.example.ui.screens.EpaTestScreen
import com.example.ui.screens.ExaminerSimulatorScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LabsHubScreen
import com.example.ui.screens.ListeningLabScreen
import com.example.ui.screens.LocalTutorSetupScreen
import com.example.ui.screens.MemoryLabScreen
import com.example.ui.screens.OnboardingScreen
import com.example.ui.screens.PersonalTutorScreen
import com.example.ui.screens.ReadingLabScreen
import com.example.ui.screens.RewardsScreen
import com.example.ui.screens.RoleplayScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.SmartDictionaryScreen
import com.example.ui.screens.SpeakingLabScreen
import com.example.ui.screens.WritingStudioScreen
import com.example.ui.theme.FluentPathTheme
import com.example.ui.theme.OxfordTeal
import com.example.ui.theme.SoftMintContainer
import com.example.ui.theme.SoftMintTeal
import com.example.ui.theme.WarmGoldSoft

private data class TopLevelDestination(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val TopLevelDestinations = listOf(
    TopLevelDestination("home", "Home", Icons.Rounded.Home, Icons.Outlined.Home),
    TopLevelDestination("labs", "Labs", Icons.Rounded.GridView, Icons.Outlined.GridView),
    TopLevelDestination("progress", "Progress", Icons.Rounded.BarChart, Icons.Outlined.BarChart),
    TopLevelDestination("smart_dictionary", "Dictionary", Icons.Rounded.MenuBook, Icons.Outlined.MenuBook),
    TopLevelDestination("settings", "Settings", Icons.Rounded.TrackChanges, Icons.Outlined.TrackChanges)
)

private fun activeTopTab(route: String): String = when (route) {
    "home" -> "home"
    "labs", "speaking_lab", "listening_lab", "reading_lab", "writing_studio",
    "grammar_engine", "memory", "personal_tutor", "roleplay", "examiner_simulator", "epa_placement" -> "labs"
    "progress", "rewards" -> "progress"
    "smart_dictionary" -> "smart_dictionary"
    "settings", "local_tutor_setup" -> "settings"
    else -> "home"
}

private const val THEME_PREFS_NAME = "fluentpath_ui_prefs"
private const val KEY_DARK_MODE = "dark_mode_enabled"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val systemDark = isSystemInDarkTheme()
            val prefs = remember { getSharedPreferences(THEME_PREFS_NAME, Context.MODE_PRIVATE) }
            var isDarkMode by remember {
                mutableStateOf(
                    if (prefs.contains(KEY_DARK_MODE)) {
                        prefs.getBoolean(KEY_DARK_MODE, systemDark)
                    } else {
                        systemDark
                    }
                )
            }

            val view = LocalView.current
            if (!view.isInEditMode) {
                SideEffect {
                    val controller = WindowCompat.getInsetsController(window, view)
                    controller.isAppearanceLightStatusBars = !isDarkMode
                    controller.isAppearanceLightNavigationBars = !isDarkMode
                }
            }

            FluentPathTheme(darkTheme = isDarkMode) {
                FluentPathApp(
                    isDarkMode = isDarkMode,
                    onToggleDarkMode = {
                        val next = !isDarkMode
                        isDarkMode = next
                        prefs.edit().putBoolean(KEY_DARK_MODE, next).apply()
                    }
                )
            }
        }
    }
}

@Composable
fun FluentPathApp(
    isDarkMode: Boolean = isSystemInDarkTheme(),
    onToggleDarkMode: () -> Unit = {}
) {
    val context = LocalContext.current
    val repository = remember(context) {
        LearningRepository(FluentPathDatabase.getInstance(context))
    }
    val localTutorEngine = remember(context) {
        OnDeviceTutorEngine(context)
    }
    val aiRepository = remember(localTutorEngine) {
        SelfSufficientAiRepository(localTutorEngine = localTutorEngine)
    }

    val viewModel: FluentPathViewModel = viewModel(
        factory = FluentPathViewModel.provideFactory(repository, aiRepository, localTutorEngine)
    )

    val profile by viewModel.profile.collectAsStateWithLifecycle()
    val localTutorStatus by viewModel.localTutorStatus.collectAsStateWithLifecycle()
    val vocabCards by viewModel.vocabCards.collectAsStateWithLifecycle()
    val weaknesses by viewModel.weaknesses.collectAsStateWithLifecycle()
    val recentSessions by viewModel.recentSessions.collectAsStateWithLifecycle()
    val allSessions by viewModel.allSessions.collectAsStateWithLifecycle()
    val allWritingDrafts by viewModel.allWritingDrafts.collectAsStateWithLifecycle()
    val speakingState by viewModel.speakingState.collectAsStateWithLifecycle()
    val writingState by viewModel.writingState.collectAsStateWithLifecycle()
    val roleplayState by viewModel.roleplayState.collectAsStateWithLifecycle()
    val tutorState by viewModel.tutorState.collectAsStateWithLifecycle()
    val grammarState by viewModel.grammarState.collectAsStateWithLifecycle()
    val examinerState by viewModel.examinerState.collectAsStateWithLifecycle()
    val dailyWordState by viewModel.dailyWordState.collectAsStateWithLifecycle()
    val dictionaryState by viewModel.dictionaryState.collectAsStateWithLifecycle()
    val cachedDictionaryEntries by viewModel.cachedDictionaryEntries.collectAsStateWithLifecycle()
    val epaState by viewModel.epaState.collectAsStateWithLifecycle()

    var showLaunchIntro by rememberSaveable { mutableStateOf(true) }
    var showOnboardingEpa by rememberSaveable { mutableStateOf(false) }
    var onboardingDetectedProficiency by remember { mutableStateOf<ProficiencyLevel?>(null) }

    Box(modifier = Modifier.fillMaxSize()) {
        if (!profile.isOnboardingComplete) {
            if (showOnboardingEpa) {
                FrostedGlassBackdrop(modifier = Modifier.fillMaxSize()) {
                    EpaTestScreen(
                        state = epaState,
                        onStartNewTest = viewModel::startNewEpaTest,
                        onAdvanceStage = viewModel::advanceEpaStage,
                        onCompleteAssessment = viewModel::submitEpaAssessment,
                        onApplyResultToProfile = {
                            epaState.resultReport?.let { rep ->
                                onboardingDetectedProficiency = rep.indicativeCefr.toAppProficiencyLevel()
                            }
                            viewModel.applyEpaResultToProfile()
                            showOnboardingEpa = false
                        },
                        onResetToLobby = viewModel::resetEpaToLobby,
                        onBack = {
                            viewModel.resetEpaToLobby()
                            showOnboardingEpa = false
                        }
                    )
                }
            } else {
                OnboardingScreen(
                    suggestedProficiency = onboardingDetectedProficiency,
                    onOpenPlacementTest = {
                        viewModel.resetEpaToLobby()
                        showOnboardingEpa = true
                    },
                    onComplete = { name, proficiency, track, target, examDate, mins, lang, mode ->
                        viewModel.completeOnboarding(name, proficiency, track, target, examDate, mins, lang, mode)
                    }
                )
            }
            if (showLaunchIntro) {
                AppLaunchIntroOverlay(onFinished = { showLaunchIntro = false })
            }
            return@Box
        }

        val navController = rememberNavController()
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route ?: "home"
        val topLevelRoutes = TopLevelDestinations.map { it.route }.toSet()
        val highlightedTab = activeTopTab(currentRoute)

        var showMascotSheet by remember { mutableStateOf(false) }
        val isInActiveExamTurn = (currentRoute == "examiner_simulator" &&
            examinerState.stage != ExaminerStage.LOBBY &&
            examinerState.stage != ExaminerStage.FINAL_REPORT) ||
            (currentRoute == "epa_placement" &&
                epaState.stage != EpaStage.LOBBY &&
                epaState.stage != EpaStage.RESULT)
        val isInActiveChat = (currentRoute == "roleplay" && roleplayState.activeScenario != null) ||
            currentRoute == "personal_tutor"
        val showBottomNav = !isInActiveExamTurn && roleplayState.activeScenario == null
        val showFloatingMascot = !isInActiveExamTurn && !isInActiveChat

        fun navigateTopLevel(route: String) {
            navController.navigate(route) {
                popUpTo(navController.graph.findStartDestination().id) {
                    saveState = true
                }
                launchSingleTop = true
                restoreState = true
            }
        }

        fun navigateSmart(route: String) {
            if (route in topLevelRoutes) {
                navigateTopLevel(route)
            } else {
                navController.navigate(route) {
                    launchSingleTop = true
                }
            }
        }

        FrostedGlassBackdrop(modifier = Modifier.fillMaxSize()) {
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val useNavRail = maxWidth >= 600.dp

                Box(modifier = Modifier.fillMaxSize()) {
                    Scaffold(
                        modifier = Modifier.fillMaxSize(),
                        containerColor = Color.Transparent,
                        bottomBar = {
                            if (showBottomNav && !useNavRail) {
                                val selectedTint = if (isDarkMode) SoftMintTeal else OxfordTeal
                                val unselectedTint = MaterialTheme.colorScheme.onSurfaceVariant
                                val indicatorBg = if (isDarkMode) SoftMintContainer.copy(alpha = 0.88f) else WarmGoldSoft.copy(alpha = 0.92f)
                                val indicatorBorder = if (isDarkMode) SoftMintTeal.copy(alpha = 0.42f) else Color.White.copy(alpha = 0.85f)

                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .navigationBarsPadding()
                                        .padding(horizontal = 14.dp, vertical = 10.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    FrostedGlassSurface(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .widthIn(max = 520.dp),
                                        shape = CircleShape,
                                        blurRadius = 22.dp,
                                        accentTint = selectedTint,
                                        surfaceAlpha = if (isDarkMode) 0.60f else 0.72f,
                                        borderWidth = 1.1.dp,
                                        elevation = if (isDarkMode) 16.dp else 12.dp
                                    ) {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(horizontal = 8.dp, vertical = 6.dp),
                                            horizontalArrangement = Arrangement.SpaceEvenly,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            TopLevelDestinations.forEach { dest ->
                                                val selected = highlightedTab == dest.route
                                                val iconScale by animateFloatAsState(
                                                    targetValue = if (selected) 1.12f else 1.0f,
                                                    animationSpec = spring(
                                                        dampingRatio = 0.62f,
                                                        stiffness = Spring.StiffnessMedium
                                                    ),
                                                    label = "navIconPop_${dest.route}"
                                                )
                                                Column(
                                                    modifier = Modifier
                                                        .weight(1f)
                                                        .minimumInteractiveComponentSize()
                                                        .clip(CircleShape)
                                                        .clickable { navigateTopLevel(dest.route) }
                                                        .padding(vertical = 3.dp)
                                                        .testTag("nav_${dest.route}"),
                                                    horizontalAlignment = Alignment.CenterHorizontally,
                                                    verticalArrangement = Arrangement.Center
                                                ) {
                                                    Surface(
                                                        shape = CircleShape,
                                                        color = if (selected) indicatorBg else Color.Transparent,
                                                        border = if (selected) BorderStroke(1.dp, indicatorBorder) else null,
                                                        shadowElevation = if (selected) 5.dp else 0.dp
                                                    ) {
                                                        Icon(
                                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                                            contentDescription = dest.label,
                                                            tint = if (selected) selectedTint else unselectedTint,
                                                            modifier = Modifier
                                                                .padding(horizontal = 14.dp, vertical = 5.dp)
                                                                .size(if (selected) 23.dp else 21.dp)
                                                                .graphicsLayer {
                                                                    scaleX = iconScale
                                                                    scaleY = iconScale
                                                                }
                                                        )
                                                    }
                                                    Spacer(modifier = Modifier.height(2.dp))
                                                    Text(
                                                        text = dest.label,
                                                        style = MaterialTheme.typography.labelSmall.copy(
                                                            fontSize = 10.5.sp,
                                                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                                                        ),
                                                        color = if (selected) selectedTint else unselectedTint,
                                                        maxLines = 1,
                                                        overflow = TextOverflow.Ellipsis
                                                    )
                                                }
                                            }
                                        }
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
                            if (showBottomNav && useNavRail) {
                                val selectedTint = if (isDarkMode) SoftMintTeal else OxfordTeal
                                val unselectedTint = MaterialTheme.colorScheme.onSurfaceVariant
                                val indicatorBg = if (isDarkMode) SoftMintContainer.copy(alpha = 0.90f) else WarmGoldSoft.copy(alpha = 0.92f)
                                FrostedGlassSurface(
                                    modifier = Modifier.padding(start = 8.dp, top = 8.dp, bottom = 8.dp),
                                    shape = androidx.compose.foundation.shape.RoundedCornerShape(24.dp),
                                    blurRadius = 20.dp,
                                    accentTint = selectedTint,
                                    surfaceAlpha = if (isDarkMode) 0.58f else 0.68f,
                                    elevation = 8.dp
                                ) {
                                    NavigationRail(
                                        containerColor = Color.Transparent
                                    ) {
                                TopLevelDestinations.forEach { dest ->
                                    val selected = highlightedTab == dest.route
                                    NavigationRailItem(
                                        selected = selected,
                                        onClick = { navigateTopLevel(dest.route) },
                                        icon = {
                                            Icon(
                                                imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                                contentDescription = dest.label
                                            )
                                        },
                                        label = { Text(dest.label) },
                                        colors = NavigationRailItemDefaults.colors(
                                            selectedIconColor = selectedTint,
                                            selectedTextColor = selectedTint,
                                            unselectedIconColor = unselectedTint,
                                            unselectedTextColor = unselectedTint,
                                            indicatorColor = indicatorBg
                                        ),
                                                modifier = Modifier.testTag("rail_${dest.route}")
                                            )
                                        }
                                    }
                                }
                            }

                        NavHost(
                            navController = navController,
                            startDestination = "home",
                            modifier = Modifier.weight(1f)
                        ) {
                            composable("home") {
                                HomeScreen(
                                    profile = profile,
                                    vocabCards = vocabCards,
                                    weaknesses = weaknesses,
                                    recentSessions = recentSessions,
                                    dailyWord = dailyWordState.entry,
                                    isDarkMode = isDarkMode,
                                    onToggleTheme = onToggleDarkMode,
                                    onResetBandGoal = viewModel::updateTargetBand,
                                    onSelectTeachingMode = viewModel::setTeachingMode,
                                    onOpenCompanionGuide = { showMascotSheet = true },
                                    onNavigateRoute = ::navigateSmart
                                )
                            }
                            composable("labs") {
                                LabsHubScreen(
                                    profile = profile,
                                    onNavigateRoute = ::navigateSmart,
                                    onBack = { navigateTopLevel("home") }
                                )
                            }
                            composable("memory") {
                                MemoryLabScreen(
                                    initialTab = 0,
                                    vocabCards = vocabCards,
                                    weaknesses = weaknesses,
                                    grammarState = grammarState,
                                    dailyWordState = dailyWordState,
                                    dictionaryState = dictionaryState,
                                    cachedDictionaryEntries = cachedDictionaryEntries,
                                    onRateVocab = viewModel::rateVocabCard,
                                    onMarkVocabLearned = viewModel::markVocabLearned,
                                    onMarkVocabNeedsReview = viewModel::markVocabNeedsReview,
                                    onGenerateFreshDailyWord = viewModel::generateFreshDailyWord,
                                    onSaveDailyWord = viewModel::saveDailyWordToDeck,
                                    onAddPersonalVocab = viewModel::addPersonalVocab,
                                    onSelectWeakness = viewModel::selectWeaknessForDrill,
                                    onGrammarAttemptChange = viewModel::updateGrammarAttempt,
                                    onSubmitGrammarAttempt = viewModel::submitGrammarAttempt,
                                    onDictionaryQueryChange = viewModel::updateDictionaryQuery,
                                    onDictionaryLookupWord = viewModel::lookupDictionaryWord,
                                    onDictionaryLookupRandom = viewModel::lookupRandomDictionaryWord,
                                    onDictionarySelectSense = viewModel::selectDictionarySense,
                                    onDictionaryRequestAi = viewModel::requestDictionaryAiEnrichment,
                                    onDictionaryPracticeInput = viewModel::updateDictionaryPracticeInput,
                                    onDictionarySubmitPractice = viewModel::submitDictionaryPracticeAttempt,
                                    onDictionarySaveToVocab = viewModel::saveCurrentDictionaryWordToSrs,
                                    onNavigateRoute = ::navigateSmart,
                                    showBackButton = true,
                                    onBack = { navController.popBackStack() }
                                )
                            }
                            composable("grammar_engine") {
                                MemoryLabScreen(
                                    initialTab = 1,
                                    vocabCards = vocabCards,
                                    weaknesses = weaknesses,
                                    grammarState = grammarState,
                                    dailyWordState = dailyWordState,
                                    dictionaryState = dictionaryState,
                                    cachedDictionaryEntries = cachedDictionaryEntries,
                                    onRateVocab = viewModel::rateVocabCard,
                                    onMarkVocabLearned = viewModel::markVocabLearned,
                                    onMarkVocabNeedsReview = viewModel::markVocabNeedsReview,
                                    onGenerateFreshDailyWord = viewModel::generateFreshDailyWord,
                                    onSaveDailyWord = viewModel::saveDailyWordToDeck,
                                    onAddPersonalVocab = viewModel::addPersonalVocab,
                                    onSelectWeakness = viewModel::selectWeaknessForDrill,
                                    onGrammarAttemptChange = viewModel::updateGrammarAttempt,
                                    onSubmitGrammarAttempt = viewModel::submitGrammarAttempt,
                                    onDictionaryQueryChange = viewModel::updateDictionaryQuery,
                                    onDictionaryLookupWord = viewModel::lookupDictionaryWord,
                                    onDictionaryLookupRandom = viewModel::lookupRandomDictionaryWord,
                                    onDictionarySelectSense = viewModel::selectDictionarySense,
                                    onDictionaryRequestAi = viewModel::requestDictionaryAiEnrichment,
                                    onDictionaryPracticeInput = viewModel::updateDictionaryPracticeInput,
                                    onDictionarySubmitPractice = viewModel::submitDictionaryPracticeAttempt,
                                    onDictionarySaveToVocab = viewModel::saveCurrentDictionaryWordToSrs,
                                    onNavigateRoute = ::navigateSmart,
                                    showBackButton = true,
                                    onBack = { navController.popBackStack() }
                                )
                            }
                            composable("roleplay") {
                                RoleplayScreen(
                                    state = roleplayState,
                                    onStartScenario = viewModel::startRoleplay,
                                    onSendMessage = viewModel::sendRoleplayMessage,
                                    onTranscribeVoiceTurn = viewModel::transcribeRoleplayAudio,
                                    onExitScenario = viewModel::exitRoleplay,
                                    onOpenPersonalTutor = { navigateSmart("personal_tutor") },
                                    onBack = { navController.popBackStack() }
                                )
                            }
                            composable("progress") {
                                AnalyticsScreen(
                                    profile = profile,
                                    sessions = allSessions,
                                    writingDrafts = allWritingDrafts,
                                    vocabCards = vocabCards,
                                    weaknesses = weaknesses,
                                    onUpdateConfidence = viewModel::updateConfidenceReflection,
                                    onNavigateRoute = ::navigateSmart
                                )
                            }
                            composable("rewards") {
                                RewardsScreen(
                                    profile = profile,
                                    sessions = allSessions,
                                    vocabCards = vocabCards,
                                    weaknesses = weaknesses,
                                    onNavigateRoute = ::navigateSmart,
                                    onBack = { navController.popBackStack() }
                                )
                            }
                            composable("settings") {
                                SettingsScreen(
                                    profile = profile,
                                    localTutorStatus = localTutorStatus,
                                    isDarkMode = isDarkMode,
                                    onToggleTheme = onToggleDarkMode,
                                    onSelectTeachingMode = viewModel::setTeachingMode,
                                    onSaveStudySettings = viewModel::updateStudySettings,
                                    onOpenLocalTutorSetup = { navigateSmart("local_tutor_setup") },
                                    onOpenPlacementTest = { navigateSmart("epa_placement") },
                                    onResetForNewUser = {
                                        showOnboardingEpa = false
                                        onboardingDetectedProficiency = null
                                        viewModel.resetForNewUser()
                                    }
                                )
                            }
                            composable("epa_placement") {
                                EpaTestScreen(
                                    state = epaState,
                                    onStartNewTest = viewModel::startNewEpaTest,
                                    onAdvanceStage = viewModel::advanceEpaStage,
                                    onCompleteAssessment = viewModel::submitEpaAssessment,
                                    onApplyResultToProfile = viewModel::applyEpaResultToProfile,
                                    onResetToLobby = viewModel::resetEpaToLobby,
                                    onBack = { navController.popBackStack() }
                                )
                            }
                            composable("local_tutor_setup") {
                                LocalTutorSetupScreen(
                                    profile = profile,
                                    engineStatus = localTutorStatus,
                                    webViewFactory = { ctx -> localTutorEngine.obtainWebView(ctx) },
                                    onSelectModel = viewModel::selectLocalTutorModel,
                                    onDownloadModel = viewModel::downloadLocalTutorModel,
                                    onClearModel = viewModel::clearLocalTutorModel,
                                    onSelectTeachingMode = viewModel::setTeachingMode,
                                    onBack = { navController.popBackStack() }
                                )
                            }
                            composable("speaking_lab") {
                                SpeakingLabScreen(
                                    profile = profile,
                                    state = speakingState,
                                    onSelectPrompt = viewModel::selectSpeakingPrompt,
                                    onTranscriptChange = viewModel::updateSpeakingTranscript,
                                    onTranscribeAudioClip = viewModel::transcribeAndAppendSpeakingAudio,
                                    onSubmitEvaluation = viewModel::submitSpeakingForEvaluation,
                                    onNavigateNextActivity = ::navigateSmart,
                                    onBack = { navController.popBackStack() }
                                )
                            }
                            composable("writing_studio") {
                                WritingStudioScreen(
                                    state = writingState,
                                    onSelectPrompt = viewModel::selectWritingPrompt,
                                    onPlanChange = viewModel::updateWritingPlan,
                                    onDraftChange = viewModel::updateWritingDraft,
                                    onEvaluate = viewModel::evaluateWritingDraft,
                                    onStartRevision = viewModel::startRevisionMode,
                                    onBack = { navController.popBackStack() }
                                )
                            }
                            composable("reading_lab") {
                                ReadingLabScreen(
                                    onRecordCompletion = viewModel::recordReadingResult,
                                    onBack = { navController.popBackStack() }
                                )
                            }
                            composable("listening_lab") {
                                ListeningLabScreen(
                                    onRecordResult = viewModel::recordListeningResult,
                                    onBack = { navController.popBackStack() }
                                )
                            }
                            composable("personal_tutor") {
                                PersonalTutorScreen(
                                    state = tutorState,
                                    engineStatus = localTutorStatus,
                                    webViewFactory = { ctx -> localTutorEngine.obtainWebView(ctx) },
                                    onSelectModel = viewModel::selectLocalTutorModel,
                                    onDownloadModel = viewModel::downloadLocalTutorModel,
                                    onRetryDetection = viewModel::retryLocalTutorDetection,
                                    onStopGenerating = viewModel::stopTutorGeneration,
                                    onAskTutor = viewModel::askTutor,
                                    onTranscribeVoiceQuestion = viewModel::transcribeTutorAudio,
                                    onNavigateToSetup = { navigateSmart("local_tutor_setup") },
                                    onBack = { navController.popBackStack() }
                                )
                            }
                            composable("examiner_simulator") {
                                ExaminerSimulatorScreen(
                                    profile = profile,
                                    state = examinerState,
                                    onSelectTopic = viewModel::selectExaminerTopic,
                                    onSelectPacing = viewModel::selectExaminerPacing,
                                    onStartMock = viewModel::startExaminerMock,
                                    onUpdatePart2Notes = viewModel::updateExaminerPart2Notes,
                                    onBeginPart2Speaking = viewModel::beginExaminerPart2Speaking,
                                    onSubmitTurn = viewModel::submitExaminerTurn,
                                    onFinishEarly = viewModel::finishExaminerExamEarly,
                                    onResetExam = viewModel::resetExaminerSimulator,
                                    onNavigateNextActivity = ::navigateSmart,
                                    onBack = { navController.popBackStack() }
                                )
                            }
                            composable("smart_dictionary") {
                                SmartDictionaryScreen(
                                    state = dictionaryState,
                                    cachedEntries = cachedDictionaryEntries,
                                    vocabCards = vocabCards,
                                    onQueryChange = viewModel::updateDictionaryQuery,
                                    onLookupWord = viewModel::lookupDictionaryWord,
                                    onLookupRandom = viewModel::lookupRandomDictionaryWord,
                                    onSelectSense = viewModel::selectDictionarySense,
                                    onRequestAiEnrichment = viewModel::requestDictionaryAiEnrichment,
                                    onPracticeInputChange = viewModel::updateDictionaryPracticeInput,
                                    onSubmitPractice = viewModel::submitDictionaryPracticeAttempt,
                                    onSaveToVocabulary = viewModel::saveCurrentDictionaryWordToSrs,
                                    onPracticeInSpeakingLab = { navigateSmart("speaking_lab") },
                                    showBackButton = false,
                                    onBack = { navController.popBackStack() }
                                )
                            }
                        }
                    }
                }

                MascotGuideOverlay(
                    currentRoute = currentRoute,
                    showFloatingDock = showFloatingMascot,
                    hasBottomNavBar = showBottomNav && !useNavRail,
                    profile = profile,
                    vocabCards = vocabCards,
                    weaknesses = weaknesses,
                    recentSessions = recentSessions,
                    isSheetOpen = showMascotSheet,
                    onSetSheetOpen = { showMascotSheet = it },
                    onNavigateRoute = ::navigateSmart
                )
                    }
                }
            }

        if (showLaunchIntro) {
            AppLaunchIntroOverlay(onFinished = { showLaunchIntro = false })
        }
    }
}
