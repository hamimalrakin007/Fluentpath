package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoGraph
import androidx.compose.material.icons.outlined.Forum
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Psychology
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.rounded.AutoGraph
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.data.ai.ExaminerStage
import com.example.data.ai.SelfSufficientAiRepository
import com.example.data.local.FluentPathDatabase
import com.example.data.repository.LearningRepository
import com.example.ui.FluentPathViewModel
import com.example.ui.components.MascotGuideOverlay
import com.example.ui.screens.AnalyticsScreen
import com.example.ui.screens.ExaminerSimulatorScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LabsHubScreen
import com.example.ui.screens.ListeningLabScreen
import com.example.ui.screens.MemoryLabScreen
import com.example.ui.screens.OnboardingScreen
import com.example.ui.screens.PersonalTutorScreen
import com.example.ui.screens.ReadingLabScreen
import com.example.ui.screens.RoleplayScreen
import com.example.ui.screens.SmartDictionaryScreen
import com.example.ui.screens.SpeakingLabScreen
import com.example.ui.screens.WritingStudioScreen
import com.example.ui.theme.FluentPathTheme

private data class TopLevelDestination(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val TopLevelDestinations = listOf(
    TopLevelDestination("home", "Home", Icons.Rounded.Home, Icons.Outlined.Home),
    TopLevelDestination("labs", "Labs", Icons.Rounded.School, Icons.Outlined.School),
    TopLevelDestination("memory", "Memory", Icons.Rounded.Psychology, Icons.Outlined.Psychology),
    TopLevelDestination("roleplay", "Real-Life", Icons.Rounded.Forum, Icons.Outlined.Forum),
    TopLevelDestination("progress", "Progress", Icons.Rounded.AutoGraph, Icons.Outlined.AutoGraph)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FluentPathTheme {
                FluentPathApp()
            }
        }
    }
}

@Composable
fun FluentPathApp() {
    val context = LocalContext.current
    val repository = remember(context) {
        LearningRepository(FluentPathDatabase.getInstance(context))
    }
    val aiRepository = remember { SelfSufficientAiRepository() }

    val viewModel: FluentPathViewModel = viewModel(
        factory = FluentPathViewModel.provideFactory(repository, aiRepository)
    )

    val profile by viewModel.profile.collectAsStateWithLifecycle()
    val vocabCards by viewModel.vocabCards.collectAsStateWithLifecycle()
    val weaknesses by viewModel.weaknesses.collectAsStateWithLifecycle()
    val recentSessions by viewModel.recentSessions.collectAsStateWithLifecycle()
    val speakingState by viewModel.speakingState.collectAsStateWithLifecycle()
    val writingState by viewModel.writingState.collectAsStateWithLifecycle()
    val roleplayState by viewModel.roleplayState.collectAsStateWithLifecycle()
    val tutorState by viewModel.tutorState.collectAsStateWithLifecycle()
    val grammarState by viewModel.grammarState.collectAsStateWithLifecycle()
    val examinerState by viewModel.examinerState.collectAsStateWithLifecycle()
    val dailyWordState by viewModel.dailyWordState.collectAsStateWithLifecycle()
    val dictionaryState by viewModel.dictionaryState.collectAsStateWithLifecycle()
    val cachedDictionaryEntries by viewModel.cachedDictionaryEntries.collectAsStateWithLifecycle()

    if (!profile.isOnboardingComplete) {
        OnboardingScreen(
            onComplete = { name, proficiency, track, target, examDate, mins, lang, mode ->
                viewModel.completeOnboarding(name, proficiency, track, target, examDate, mins, lang, mode)
            }
        )
        return
    }

    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: "home"
    val topLevelRoutes = TopLevelDestinations.map { it.route }.toSet()
    val showTopNav = currentRoute in topLevelRoutes && roleplayState.activeScenario == null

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

    var showMascotSheet by remember { mutableStateOf(false) }
    val isInActiveExamTurn = currentRoute == "examiner_simulator" &&
        examinerState.stage != ExaminerStage.LOBBY &&
        examinerState.stage != ExaminerStage.FINAL_REPORT
    val isInActiveChat = (currentRoute == "roleplay" && roleplayState.activeScenario != null) ||
        currentRoute == "personal_tutor"
    val showFloatingMascot = !isInActiveExamTurn && !isInActiveChat

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 600.dp

        Box(modifier = Modifier.fillMaxSize()) {
            Scaffold(
                modifier = Modifier.fillMaxSize(),
            bottomBar = {
                if (showTopNav && !useNavRail) {
                    androidx.compose.material3.Surface(
                        shadowElevation = 8.dp,
                        color = androidx.compose.material3.MaterialTheme.colorScheme.surface,
                        border = androidx.compose.foundation.BorderStroke(
                            0.5.dp,
                            androidx.compose.material3.MaterialTheme.colorScheme.outlineVariant
                        )
                    ) {
                        NavigationBar(
                            containerColor = androidx.compose.material3.MaterialTheme.colorScheme.surface,
                            tonalElevation = 0.dp,
                            windowInsets = WindowInsets.navigationBars
                        ) {
                            TopLevelDestinations.forEach { dest ->
                                val selected = currentRoute == dest.route
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { navigateTopLevel(dest.route) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = dest.label
                                        )
                                    },
                                    label = { Text(dest.label) },
                                    colors = androidx.compose.material3.NavigationBarItemDefaults.colors(
                                        selectedIconColor = androidx.compose.material3.MaterialTheme.colorScheme.primary,
                                        selectedTextColor = androidx.compose.material3.MaterialTheme.colorScheme.primary,
                                        indicatorColor = androidx.compose.material3.MaterialTheme.colorScheme.primaryContainer
                                    ),
                                    modifier = Modifier.testTag("nav_${dest.route}")
                                )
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
                if (showTopNav && useNavRail) {
                    NavigationRail {
                        TopLevelDestinations.forEach { dest ->
                            val selected = currentRoute == dest.route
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
                                modifier = Modifier.testTag("rail_${dest.route}")
                            )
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
                            onSelectTeachingMode = viewModel::setTeachingMode,
                            onOpenCompanionGuide = { showMascotSheet = true },
                            onNavigateRoute = ::navigateSmart
                        )
                    }
                    composable("labs") {
                        LabsHubScreen(
                            profile = profile,
                            onNavigateRoute = ::navigateSmart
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
                            onNavigateRoute = ::navigateSmart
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
                            onOpenPersonalTutor = { navigateSmart("personal_tutor") }
                        )
                    }
                    composable("progress") {
                        AnalyticsScreen(
                            profile = profile,
                            sessions = recentSessions,
                            vocabCards = vocabCards,
                            weaknesses = weaknesses,
                            onUpdateConfidence = viewModel::updateConfidenceReflection,
                            onSaveStudySettings = viewModel::updateStudySettings,
                            onNavigateRoute = ::navigateSmart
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
                            onAskTutor = viewModel::askTutor,
                            onTranscribeVoiceQuestion = viewModel::transcribeTutorAudio,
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
                            onBack = { navController.popBackStack() }
                        )
                    }
                }
            }
            }

            MascotGuideOverlay(
                currentRoute = currentRoute,
                showFloatingDock = showFloatingMascot,
                hasBottomNavBar = showTopNav && !useNavRail,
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
