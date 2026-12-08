package com.example.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.ai.AiRepository
import com.example.data.ai.DailyWordCatalog
import com.example.data.ai.DailyWordEntry
import com.example.data.ai.ExamPacing
import com.example.data.ai.ExaminerFinalReport
import com.example.data.ai.ExaminerStage
import com.example.data.ai.ExaminerTopicBank
import com.example.data.ai.ExaminerTopicPack
import com.example.data.ai.ExaminerTurnEvaluation
import com.example.data.ai.ExaminerTurnRecord
import com.example.data.ai.GrammarDrillFeedback
import com.example.data.ai.LocalModelLoadPhase
import com.example.data.ai.LocalTutorEngineStatus
import com.example.data.ai.LocalTutorModelTier
import com.example.data.ai.OnDeviceTutorEngine
import com.example.data.ai.RoleplayMessage
import com.example.data.ai.SpeakingEvaluationResult
import com.example.data.ai.TutorChatMessage
import com.example.data.ai.WritingEvaluationResult
import com.example.data.ai.todayDateKey
import com.example.data.dictionary.CuratedIeltsHeadwords
import com.example.data.dictionary.DictionaryAiEnrichment
import com.example.data.dictionary.DictionaryEntry
import com.example.data.dictionary.DictionaryPracticeFeedback
import com.example.data.epa.EpaResultReport
import com.example.data.epa.EpaScoringEngine
import com.example.data.epa.EpaStage
import com.example.data.epa.EpaTestDeck
import com.example.data.epa.EpaTestSet
import com.example.data.local.DictionaryCacheEntity
import com.example.data.local.LearnerProfileEntity
import com.example.data.local.PracticeSessionEntity
import com.example.data.local.VocabCardEntity
import com.example.data.local.WeaknessRecordEntity
import com.example.data.local.WritingDraftEntity
import com.example.data.model.IeltsTrack
import com.example.data.model.ProficiencyLevel
import com.example.data.model.RoleplayScenario
import com.example.data.model.SpeakingPrompt
import com.example.data.model.SpeakingPromptBank
import com.example.data.model.SrsRating
import com.example.data.model.TeachingMode
import com.example.data.model.WritingPrompt
import com.example.data.model.WritingPromptBank
import com.example.data.repository.LearningRepository
import com.example.data.voice.AcousticMetrics
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

private const val TAG = "FluentPathViewModel"

data class SpeakingLabUiState(
    val selectedPrompt: SpeakingPrompt = SpeakingPromptBank.first(),
    val transcript: String = "",
    val isTranscribingAudio: Boolean = false,
    val isEvaluating: Boolean = false,
    val evaluation: SpeakingEvaluationResult? = null,
    val errorMessage: String? = null
)

data class WritingStudioUiState(
    val selectedPrompt: WritingPrompt = WritingPromptBank.first(),
    val planNotes: String = "",
    val originalDraft: String = WritingPromptBank.first().starterDraftExample,
    val revisedDraft: String = "",
    val isRevisionStep: Boolean = false,
    val isEvaluating: Boolean = false,
    val evaluation: WritingEvaluationResult? = null,
    val revisionEvaluation: WritingEvaluationResult? = null,
    val modelUnlocked: Boolean = false,
    val errorMessage: String? = null
)

data class RoleplayUiState(
    val activeScenario: RoleplayScenario? = null,
    val messages: List<RoleplayMessage> = emptyList(),
    val isTranscribingAudio: Boolean = false,
    val isSending: Boolean = false,
    val userTurnCount: Int = 0,
    val errorMessage: String? = null
)

data class TutorUiState(
    val messages: List<TutorChatMessage> = listOf(
        TutorChatMessage(
            isUser = false,
            text = "Welcome to your 100% On-Device Personal AI Tutor! Model inference runs locally on your hardware with unlimited responses and zero cloud calls."
        )
    ),
    val streamingReply: String = "",
    val isTranscribingAudio: Boolean = false,
    val isResponding: Boolean = false,
    val errorMessage: String? = null
)

data class GrammarLabUiState(
    val selectedWeaknessId: Int? = null,
    val userSentence: String = "",
    val isChecking: Boolean = false,
    val feedback: GrammarDrillFeedback? = null,
    val errorMessage: String? = null
)

data class ExaminerSimulatorUiState(
    val stage: ExaminerStage = ExaminerStage.LOBBY,
    val selectedTopic: ExaminerTopicPack = ExaminerTopicBank.first(),
    val pacing: ExamPacing = ExamPacing.STANDARD,
    val currentExaminerPrompt: String = "",
    val part2Notes: String = "",
    val turns: List<ExaminerTurnRecord> = emptyList(),
    val latestTurnEvaluation: ExaminerTurnEvaluation? = null,
    val isEvaluatingTurn: Boolean = false,
    val isCompilingReport: Boolean = false,
    val finalReport: ExaminerFinalReport? = null,
    val errorMessage: String? = null
)

data class DailyWordUiState(
    val entry: DailyWordEntry = DailyWordCatalog.defaultWordForDate()
)

data class SmartDictionaryUiState(
    val query: String = "",
    val suggestions: List<String> = emptyList(),
    val isSearching: Boolean = false,
    val entry: DictionaryEntry? = null,
    val selectedSectionIndex: Int = 0,
    val selectedSenseIndex: Int = 0,
    val searchError: String? = null,
    val isEnrichingAi: Boolean = false,
    val aiEnrichment: DictionaryAiEnrichment? = null,
    val aiError: String? = null,
    val practiceSentence: String = "",
    val isCheckingPractice: Boolean = false,
    val practiceFeedback: DictionaryPracticeFeedback? = null,
    val savedBannerMessage: String? = null
)

data class EpaPlacementUiState(
    val stage: EpaStage = EpaStage.LOBBY,
    val activeTestSet: EpaTestSet = EpaTestDeck.allSets.first(),
    val resultReport: EpaResultReport? = null,
    val completedSetCount: Int = 0
)

class FluentPathViewModel(
    private val repository: LearningRepository,
    private val aiRepository: AiRepository,
    private val localTutorEngine: OnDeviceTutorEngine? = null
) : ViewModel() {

    val localTutorStatus: StateFlow<LocalTutorEngineStatus> =
        localTutorEngine?.status ?: MutableStateFlow(LocalTutorEngineStatus()).asStateFlow()

    val profile: StateFlow<LearnerProfileEntity> = repository.learnerProfile
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), LearnerProfileEntity())

    val vocabCards: StateFlow<List<VocabCardEntity>> = repository.vocabCards
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val weaknesses: StateFlow<List<WeaknessRecordEntity>> = repository.weaknesses
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val recentSessions: StateFlow<List<PracticeSessionEntity>> = repository.recentSessions
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allSessions: StateFlow<List<PracticeSessionEntity>> = repository.allSessions
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val writingDrafts: StateFlow<List<WritingDraftEntity>> = repository.writingDrafts
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allWritingDrafts: StateFlow<List<WritingDraftEntity>> = repository.allWritingDrafts
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val cachedDictionaryEntries: StateFlow<List<DictionaryCacheEntity>> = repository.cachedDictionaryEntries
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _speakingState = MutableStateFlow(SpeakingLabUiState())
    val speakingState: StateFlow<SpeakingLabUiState> = _speakingState.asStateFlow()

    private val _writingState = MutableStateFlow(WritingStudioUiState())
    val writingState: StateFlow<WritingStudioUiState> = _writingState.asStateFlow()

    private val _roleplayState = MutableStateFlow(RoleplayUiState())
    val roleplayState: StateFlow<RoleplayUiState> = _roleplayState.asStateFlow()

    private val _tutorState = MutableStateFlow(TutorUiState())
    val tutorState: StateFlow<TutorUiState> = _tutorState.asStateFlow()

    private val _grammarState = MutableStateFlow(GrammarLabUiState())
    val grammarState: StateFlow<GrammarLabUiState> = _grammarState.asStateFlow()

    private val _examinerState = MutableStateFlow(ExaminerSimulatorUiState())
    val examinerState: StateFlow<ExaminerSimulatorUiState> = _examinerState.asStateFlow()

    private val _dailyWordState = MutableStateFlow(DailyWordUiState())
    val dailyWordState: StateFlow<DailyWordUiState> = _dailyWordState.asStateFlow()

    private val _dictionaryState = MutableStateFlow(SmartDictionaryUiState())
    val dictionaryState: StateFlow<SmartDictionaryUiState> = _dictionaryState.asStateFlow()

    private val _epaState = MutableStateFlow(EpaPlacementUiState())
    val epaState: StateFlow<EpaPlacementUiState> = _epaState.asStateFlow()

    private val seenEpaSetIds = mutableSetOf<String>()
    private var lastEpaSetId: String? = null

    private val seenDailyWords = mutableSetOf(_dailyWordState.value.entry.word.lowercase())
    private var dictionarySuggestJob: Job? = null
    private var tutorGenerationJob: Job? = null

    init {
        viewModelScope.launch {
            repository.ensureSeeded()
        }
    }

    // --- Profile & Onboarding ---
    fun completeOnboarding(
        name: String,
        proficiency: ProficiencyLevel,
        track: IeltsTrack,
        targetOverall: Double,
        examDateLabel: String,
        dailyMinutes: Int,
        explanationLanguage: String,
        teachingMode: TeachingMode
    ) {
        viewModelScope.launch {
            repository.completeOnboarding(
                name, proficiency, track, targetOverall, examDateLabel,
                dailyMinutes, explanationLanguage, teachingMode
            )
        }
    }

    fun resetForNewUser() {
        viewModelScope.launch {
            repository.resetForNewUser()
            _speakingState.value = SpeakingLabUiState()
            _writingState.value = WritingStudioUiState()
            _roleplayState.value = RoleplayUiState()
            _grammarState.value = GrammarLabUiState()
            _examinerState.value = ExaminerSimulatorUiState()
            _epaState.value = EpaPlacementUiState()
            seenEpaSetIds.clear()
            lastEpaSetId = null
        }
    }

    fun setTeachingMode(mode: TeachingMode) {
        viewModelScope.launch { repository.updateTeachingMode(mode) }
    }

    fun updateStudySettings(
        track: IeltsTrack,
        targetOverall: Double,
        dailyMinutes: Int,
        examDateLabel: String,
        explanationLanguage: String,
        proficiency: ProficiencyLevel? = null
    ) {
        viewModelScope.launch {
            repository.updateStudySettings(
                track, targetOverall, dailyMinutes, examDateLabel, explanationLanguage, proficiency
            )
        }
    }

    fun updateTargetBand(targetOverall: Double) {
        viewModelScope.launch {
            repository.updateTargetBand(targetOverall)
        }
    }

    fun updateConfidenceReflection(rating: Int) {
        viewModelScope.launch { repository.updateConfidenceReflection(rating) }
    }

    // --- Speaking Lab (Live Gemini) ---
    fun selectSpeakingPrompt(prompt: SpeakingPrompt) {
        _speakingState.value = SpeakingLabUiState(selectedPrompt = prompt)
    }

    fun updateSpeakingTranscript(text: String) {
        _speakingState.update { it.copy(transcript = text, errorMessage = null) }
    }

    fun transcribeAndAppendSpeakingAudio(audioBytes: ByteArray, languageTag: String) {
        viewModelScope.launch {
            _speakingState.update { it.copy(isTranscribingAudio = true, errorMessage = null) }
            try {
                val spokenText = aiRepository.transcribeAudio(
                    audioBytes = audioBytes,
                    languageHint = languageTag
                )
                _speakingState.update { current ->
                    val combined = if (current.transcript.isBlank()) {
                        spokenText
                    } else {
                        "${current.transcript.trimEnd()} $spokenText"
                    }
                    current.copy(
                        transcript = combined,
                        isTranscribingAudio = false,
                        errorMessage = null
                    )
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Speaking audio transcription timed out", e)
                _speakingState.update {
                    it.copy(
                        isTranscribingAudio = false,
                        errorMessage = "Audio transcription timed out. Please check your connection and try again."
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Speaking audio transcription failed", e)
                _speakingState.update {
                    it.copy(
                        isTranscribingAudio = false,
                        errorMessage = e.localizedMessage ?: "Could not transcribe voice recording."
                    )
                }
            }
        }
    }

    fun submitSpeakingForEvaluation(
        durationSeconds: Int,
        acousticMetrics: AcousticMetrics? = null
    ) {
        val state = _speakingState.value
        if (state.transcript.trim().length < 15) {
            _speakingState.update { it.copy(errorMessage = "Please speak or type at least a couple of sentences for rubric feedback.") }
            return
        }
        viewModelScope.launch {
            _speakingState.update { it.copy(isEvaluating = true, errorMessage = null) }
            try {
                val currentProfile = profile.value
                val mode = TeachingMode.fromName(currentProfile.teachingMode)
                val result = aiRepository.evaluateSpeaking(
                    prompt = state.selectedPrompt,
                    transcript = state.transcript,
                    teachingMode = mode,
                    profile = currentProfile,
                    durationSeconds = durationSeconds,
                    acousticMetrics = acousticMetrics
                )
                _speakingState.update { it.copy(isEvaluating = false, evaluation = result) }

                val acc = ((result.overallBand / 9.0) * 100).toInt()
                repository.recordPracticeSession(
                    module = "Speaking",
                    title = "Part ${state.selectedPrompt.part}: ${state.selectedPrompt.topic}",
                    estimatedBand = result.overallBand,
                    accuracyPercent = acc,
                    durationMinutes = (durationSeconds / 60).coerceAtLeast(2),
                    summaryNote = "Est. Band ${result.overallBand} · ${result.fillerCount} fillers"
                )
                if (result.detectedIssues.any { it.contains("past", ignoreCase = true) || it.contains("tense", ignoreCase = true) }) {
                    repository.recordObservedWeakness(
                        skillDomain = "Speaking",
                        category = "Past-Tense Consistency",
                        exampleMistake = state.transcript.take(90),
                        correction = "Use simple past verbs consistently when recounting completed journeys or events.",
                        ruleExplanation = "Time markers like 'yesterday' or 'last year' require consistent simple past verbs."
                    )
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Speaking evaluation timed out", e)
                _speakingState.update {
                    it.copy(isEvaluating = false, errorMessage = "AI evaluation timed out. Please check your connection and try again.")
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Speaking evaluation failed", e)
                _speakingState.update {
                    it.copy(isEvaluating = false, errorMessage = e.localizedMessage ?: "Failed to analyze speaking response.")
                }
            }
        }
    }

    // --- Writing Studio (Live Gemini) ---
    fun selectWritingPrompt(prompt: WritingPrompt) {
        _writingState.value = WritingStudioUiState(
            selectedPrompt = prompt,
            originalDraft = prompt.starterDraftExample
        )
    }

    fun updateWritingPlan(notes: String) {
        _writingState.update { it.copy(planNotes = notes) }
    }

    fun updateWritingDraft(text: String) {
        _writingState.update {
            if (it.isRevisionStep) it.copy(revisedDraft = text, errorMessage = null)
            else it.copy(originalDraft = text, errorMessage = null)
        }
    }

    fun startRevisionMode() {
        _writingState.update {
            it.copy(
                isRevisionStep = true,
                revisedDraft = it.revisedDraft.ifBlank { it.originalDraft },
                errorMessage = null
            )
        }
    }

    fun evaluateWritingDraft() {
        val state = _writingState.value
        val activeText = if (state.isRevisionStep) state.revisedDraft else state.originalDraft
        if (activeText.trim().length < 25) return

        viewModelScope.launch {
            _writingState.update { it.copy(isEvaluating = true, errorMessage = null) }
            try {
                val currentProfile = profile.value
                val mode = TeachingMode.fromName(currentProfile.teachingMode)
                val result = aiRepository.evaluateWriting(
                    prompt = state.selectedPrompt,
                    draft = activeText,
                    isRevision = state.isRevisionStep,
                    teachingMode = mode,
                    profile = currentProfile
                )

                _writingState.update {
                    if (it.isRevisionStep) {
                        it.copy(isEvaluating = false, revisionEvaluation = result, modelUnlocked = true)
                    } else {
                        it.copy(isEvaluating = false, evaluation = result, modelUnlocked = true)
                    }
                }

                repository.saveWritingDraft(
                    WritingDraftEntity(
                        promptId = state.selectedPrompt.id,
                        taskType = state.selectedPrompt.taskLabel,
                        promptTitle = state.selectedPrompt.title,
                        planNotes = state.planNotes,
                        originalDraft = state.originalDraft,
                        revisedDraft = if (state.isRevisionStep) state.revisedDraft else "",
                        wordCount = result.wordCount,
                        estimatedBand = result.estimatedBand,
                        feedbackSummary = result.coachingSummary
                    )
                )
                repository.recordPracticeSession(
                    module = "Writing",
                    title = state.selectedPrompt.title,
                    estimatedBand = result.estimatedBand,
                    accuracyPercent = ((result.estimatedBand / 9.0) * 100).toInt(),
                    durationMinutes = 10,
                    summaryNote = "${if (state.isRevisionStep) "Revision" else "First draft"} · ${result.wordCount} words · Band ${result.estimatedBand}"
                )
                result.inlineIssues.firstOrNull { it.category.contains("Agreement", ignoreCase = true) }?.let { issue ->
                    repository.recordObservedWeakness(
                        skillDomain = "Writing",
                        category = "Subject–Verb Agreement",
                        exampleMistake = issue.originalSnippet,
                        correction = issue.correctedSnippet,
                        ruleExplanation = issue.explanation
                    )
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Writing evaluation timed out", e)
                _writingState.update {
                    it.copy(isEvaluating = false, errorMessage = "Writing feedback timed out. Please try again.")
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Writing evaluation failed", e)
                _writingState.update {
                    it.copy(isEvaluating = false, errorMessage = e.localizedMessage ?: "Failed to analyze essay.")
                }
            }
        }
    }

    // --- Reading & Listening Completion Recording ---
    fun recordReadingResult(
        passageTitle: String,
        correctCount: Int,
        totalCount: Int,
        mistakeCause: String?
    ) {
        viewModelScope.launch {
            val pct = if (totalCount > 0) (correctCount * 100) / totalCount else 0
            val estBand = when {
                pct >= 90 -> 8.0
                pct >= 75 -> 7.0
                pct >= 50 -> 6.0
                else -> 5.0
            }
            repository.recordPracticeSession(
                module = "Reading",
                title = passageTitle,
                estimatedBand = estBand,
                accuracyPercent = pct,
                durationMinutes = 8,
                mistakeCause = mistakeCause,
                summaryNote = "$correctCount/$totalCount correct · Cause: ${mistakeCause ?: "Clean run"}"
            )
        }
    }

    fun recordListeningResult(
        exerciseTitle: String,
        isCorrect: Boolean,
        isExamMode: Boolean
    ) {
        viewModelScope.launch {
            val pct = if (isCorrect) 92 else 48
            val estBand = if (isCorrect) 7.5 else 5.5
            repository.recordPracticeSession(
                module = "Listening",
                title = exerciseTitle,
                estimatedBand = estBand,
                accuracyPercent = pct,
                durationMinutes = 5,
                mistakeCause = if (isCorrect) null else "Distractor / Audio Speed",
                summaryNote = "${if (isExamMode) "Exam 1-Play" else "Teaching Mode"} · ${if (isCorrect) "Accurate" else "Needs distractor review"}"
            )
        }
    }

    // --- Memory Lab (Vocab SRS, Daily Word + AI Visual, & Live Gemini Grammar Engine) ---
    fun rateVocabCard(card: VocabCardEntity, rating: SrsRating) {
        viewModelScope.launch { repository.rateVocabCard(card, rating) }
    }

    fun markVocabLearned(card: VocabCardEntity) {
        viewModelScope.launch { repository.markVocabCardStatus(card, learned = true) }
    }

    fun markVocabNeedsReview(card: VocabCardEntity) {
        viewModelScope.launch { repository.markVocabCardStatus(card, learned = false) }
    }

    fun generateFreshDailyWord() {
        val now = System.currentTimeMillis()
        val learnedWords = vocabCards.value
            .filter { it.nextReviewEpochMs > now }
            .map { it.word.lowercase() }
        val currentEntry = _dailyWordState.value.entry
        seenDailyWords.add(currentEntry.word.lowercase())
        val excludeWords = (seenDailyWords + learnedWords).toSet()

        val next = DailyWordCatalog.pickNextWord(
            dateKey = todayDateKey(),
            excludeWords = excludeWords,
            currentWord = currentEntry.word,
            lastCategory = currentEntry.category,
            targetBand = profile.value.targetOverallBand
        )
        if (seenDailyWords.size >= DailyWordCatalog.allWords.size) {
            seenDailyWords.clear()
        }
        seenDailyWords.add(next.word.lowercase())
        _dailyWordState.update { it.copy(entry = next) }
    }

    fun saveDailyWordToDeck(markLearned: Boolean) {
        val entry = _dailyWordState.value.entry
        viewModelScope.launch {
            repository.saveDailyWordToSrs(
                entry = entry,
                existingCards = vocabCards.value,
                markLearned = markLearned
            )
        }
    }

    fun addPersonalVocab(
        word: String,
        partOfSpeech: String,
        definition: String,
        example: String,
        collocations: String
    ) {
        if (word.isBlank() || definition.isBlank()) return
        viewModelScope.launch {
            repository.addPersonalVocabCard(word, partOfSpeech, definition, example, collocations)
        }
    }

    fun selectWeaknessForDrill(weakness: WeaknessRecordEntity) {
        _grammarState.value = GrammarLabUiState(selectedWeaknessId = weakness.id)
    }

    fun updateGrammarAttempt(text: String) {
        _grammarState.update { it.copy(userSentence = text, errorMessage = null) }
    }

    fun submitGrammarAttempt(weakness: WeaknessRecordEntity) {
        val attempt = _grammarState.value.userSentence.trim()
        if (attempt.isBlank()) return
        viewModelScope.launch {
            _grammarState.update { it.copy(isChecking = true, errorMessage = null) }
            try {
                val currentProfile = profile.value
                val mode = TeachingMode.fromName(currentProfile.teachingMode)
                val fb = aiRepository.evaluateGrammarAttempt(
                    weakness = weakness,
                    userSentence = attempt,
                    teachingMode = mode,
                    explanationLanguage = currentProfile.explanationLanguage
                )
                _grammarState.update { it.copy(isChecking = false, feedback = fb) }
                repository.boostWeaknessMastery(weakness, if (fb.isCorrect) 14 else 4)
                repository.recordPracticeSession(
                    module = "Grammar",
                    title = "Drill: ${weakness.category}",
                    estimatedBand = null,
                    accuracyPercent = if (fb.isCorrect) 90 else 55,
                    durationMinutes = 4,
                    summaryNote = if (fb.isCorrect) "Mastered sentence rewrite" else "Reviewed rule & correction"
                )
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Grammar check timed out", e)
                _grammarState.update {
                    it.copy(isChecking = false, errorMessage = "Grammar check timed out. Please try again.")
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Grammar check failed", e)
                _grammarState.update {
                    it.copy(isChecking = false, errorMessage = e.localizedMessage ?: "Failed to check grammar attempt.")
                }
            }
        }
    }

    // --- Real-World Roleplay (Live Gemini) ---
    fun startRoleplay(scenario: RoleplayScenario) {
        _roleplayState.value = RoleplayUiState(
            activeScenario = scenario,
            messages = listOf(
                RoleplayMessage(
                    isUser = false,
                    senderName = scenario.aiRoleName,
                    text = scenario.openingLine
                )
            ),
            userTurnCount = 0
        )
    }

    fun exitRoleplay() {
        _roleplayState.value = RoleplayUiState()
    }

    fun sendRoleplayMessage(text: String) {
        val clean = text.trim()
        val scenario = _roleplayState.value.activeScenario ?: return
        if (clean.isBlank()) return

        val priorHistory = _roleplayState.value.messages
        val nextTurn = _roleplayState.value.userTurnCount + 1
        _roleplayState.update {
            it.copy(
                messages = it.messages + RoleplayMessage(
                    isUser = true,
                    senderName = profile.value.name,
                    text = clean
                ),
                isSending = true,
                userTurnCount = nextTurn,
                errorMessage = null
            )
        }

        viewModelScope.launch {
            try {
                val mode = TeachingMode.fromName(profile.value.teachingMode)
                val reply = aiRepository.generateRoleplayReply(
                    scenario = scenario,
                    history = priorHistory,
                    userMessage = clean,
                    turnNumber = nextTurn,
                    teachingMode = mode
                )
                _roleplayState.update {
                    it.copy(messages = it.messages + reply, isSending = false)
                }
                if (nextTurn == 2) {
                    repository.recordPracticeSession(
                        module = "Roleplay",
                        title = "${scenario.environment}: ${scenario.title}",
                        estimatedBand = null,
                        accuracyPercent = 84,
                        durationMinutes = 6,
                        summaryNote = "Completed interactive communication turns"
                    )
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Roleplay reply timed out", e)
                _roleplayState.update {
                    it.copy(isSending = false, errorMessage = "Reply timed out. Please try sending again.")
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Roleplay reply failed", e)
                _roleplayState.update {
                    it.copy(isSending = false, errorMessage = e.localizedMessage ?: "Failed to generate roleplay reply.")
                }
            }
        }
    }

    fun transcribeRoleplayAudio(audioBytes: ByteArray, languageTag: String = "en-GB") {
        viewModelScope.launch {
            _roleplayState.update { it.copy(isTranscribingAudio = true, errorMessage = null) }
            try {
                val spokenText = aiRepository.transcribeAudio(
                    audioBytes = audioBytes,
                    languageHint = languageTag
                )
                _roleplayState.update { it.copy(isTranscribingAudio = false) }
                sendRoleplayMessage(spokenText)
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Roleplay audio transcription timed out", e)
                _roleplayState.update {
                    it.copy(
                        isTranscribingAudio = false,
                        errorMessage = "Voice transcription timed out. Please try speaking again."
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Roleplay audio transcription failed", e)
                _roleplayState.update {
                    it.copy(
                        isTranscribingAudio = false,
                        errorMessage = e.localizedMessage ?: "Could not transcribe voice message."
                    )
                }
            }
        }
    }

    // --- Personal AI Tutor (100% On-Device WebLLM / Transformers.js Streaming) ---
    fun selectLocalTutorModel(tier: LocalTutorModelTier, autoLoad: Boolean = false) {
        localTutorEngine?.selectModelTier(tier, autoLoad = autoLoad)
    }

    fun downloadLocalTutorModel(tier: LocalTutorModelTier? = null) {
        val engine = localTutorEngine ?: return
        engine.downloadAndPrepareModel(tier ?: engine.status.value.selectedTier)
    }

    fun retryLocalTutorDetection() {
        localTutorEngine?.retryDetection()
    }

    fun clearLocalTutorModel() {
        tutorGenerationJob?.cancel()
        localTutorEngine?.clearLocalModelCache()
        _tutorState.update {
            it.copy(
                streamingReply = "",
                isResponding = false,
                errorMessage = null
            )
        }
    }

    fun stopTutorGeneration() {
        localTutorEngine?.stopGeneration()
    }

    fun askTutor(question: String) {
        val clean = question.trim()
        if (clean.isBlank()) return
        val status = localTutorStatus.value
        if (status.phase != LocalModelLoadPhase.READY) {
            _tutorState.update {
                it.copy(
                    errorMessage = when (status.phase) {
                        LocalModelLoadPhase.DOWNLOADING ->
                            "Local model is downloading (${status.progressPercent}%). Please wait for it to finish."
                        LocalModelLoadPhase.UNSUPPORTED ->
                            status.deviceNotice ?: "This device cannot run the local LLM worker."
                        else ->
                            "Tap Download Local Model above once to cache the weights for unlimited offline tutoring."
                    }
                )
            }
            return
        }

        val priorHistory = _tutorState.value.messages
        _tutorState.update {
            it.copy(
                messages = it.messages + TutorChatMessage(isUser = true, text = clean),
                streamingReply = "",
                isResponding = true,
                errorMessage = null
            )
        }
        tutorGenerationJob?.cancel()
        tutorGenerationJob = viewModelScope.launch {
            try {
                val reply = aiRepository.askPersonalTutorStream(
                    history = priorHistory,
                    question = clean,
                    profile = profile.value,
                    weaknesses = weaknesses.value,
                    onStreamingText = { partial ->
                        _tutorState.update { it.copy(streamingReply = partial) }
                    }
                )
                _tutorState.update {
                    it.copy(
                        messages = it.messages + reply,
                        streamingReply = "",
                        isResponding = false
                    )
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Tutor stream timed out", e)
                _tutorState.update {
                    it.copy(
                        streamingReply = "",
                        isResponding = false,
                        errorMessage = "Local tutor generation timed out. Please try again."
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Tutor stream failed", e)
                _tutorState.update {
                    it.copy(
                        streamingReply = "",
                        isResponding = false,
                        errorMessage = e.localizedMessage ?: "Local tutor failed to respond."
                    )
                }
            }
        }
    }

    fun transcribeTutorAudio(audioBytes: ByteArray, languageTag: String = "en-GB") {
        viewModelScope.launch {
            _tutorState.update { it.copy(isTranscribingAudio = true, errorMessage = null) }
            try {
                val spokenText = aiRepository.transcribeAudio(
                    audioBytes = audioBytes,
                    languageHint = languageTag
                )
                _tutorState.update { it.copy(isTranscribingAudio = false) }
                askTutor(spokenText)
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Tutor audio transcription timed out", e)
                _tutorState.update {
                    it.copy(
                        isTranscribingAudio = false,
                        errorMessage = "Voice transcription timed out. Please try speaking again."
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Tutor audio transcription failed", e)
                _tutorState.update {
                    it.copy(
                        isTranscribingAudio = false,
                        errorMessage = e.localizedMessage ?: "Could not transcribe spoken question."
                    )
                }
            }
        }
    }

    // --- Timed IELTS Examiner Simulator (Live Gemini Multimodal Audio Evaluation) ---
    fun selectExaminerTopic(topic: ExaminerTopicPack) {
        _examinerState.update { it.copy(selectedTopic = topic, errorMessage = null) }
    }

    fun selectExaminerPacing(pacing: ExamPacing) {
        _examinerState.update { it.copy(pacing = pacing, errorMessage = null) }
    }

    fun startExaminerMock() {
        val current = _examinerState.value
        _examinerState.value = ExaminerSimulatorUiState(
            stage = ExaminerStage.PART_1_Q1,
            selectedTopic = current.selectedTopic,
            pacing = current.pacing,
            currentExaminerPrompt = current.selectedTopic.part1OpeningQuestion
        )
    }

    fun updateExaminerPart2Notes(notes: String) {
        _examinerState.update { it.copy(part2Notes = notes) }
    }

    fun beginExaminerPart2Speaking() {
        val topic = _examinerState.value.selectedTopic
        _examinerState.update {
            it.copy(
                stage = ExaminerStage.PART_2_SPEAKING,
                currentExaminerPrompt = "${topic.part2CueTitle} You should say: ${topic.part2CueBullets.joinToString("; ")}.",
                errorMessage = null
            )
        }
    }

    fun submitExaminerTurn(
        audioBytes: ByteArray?,
        typedFallbackText: String?,
        durationSeconds: Int,
        accentLabel: String,
        acousticMetrics: AcousticMetrics? = null
    ) {
        val state = _examinerState.value
        if (state.isEvaluatingTurn || state.isCompilingReport) return
        if ((audioBytes == null || audioBytes.isEmpty()) && typedFallbackText.isNullOrBlank()) {
            _examinerState.update {
                it.copy(errorMessage = "Please record your spoken response or enter a text answer to continue.")
            }
            return
        }

        viewModelScope.launch {
            _examinerState.update { it.copy(isEvaluatingTurn = true, errorMessage = null) }
            try {
                val eval = aiRepository.evaluateExaminerTurn(
                    topicPack = state.selectedTopic,
                    stage = state.stage,
                    currentPrompt = state.currentExaminerPrompt,
                    priorTurns = state.turns,
                    audioBytes = audioBytes,
                    typedFallbackText = typedFallbackText,
                    durationSeconds = durationSeconds.coerceAtLeast(5),
                    accentLabel = accentLabel,
                    profile = profile.value,
                    acousticMetrics = acousticMetrics
                )

                val record = ExaminerTurnRecord(
                    stage = state.stage,
                    examinerPrompt = state.currentExaminerPrompt,
                    durationSeconds = durationSeconds.coerceAtLeast(5),
                    usedDirectAudio = (audioBytes != null && audioBytes.isNotEmpty()) || acousticMetrics != null,
                    evaluation = eval
                )
                val updatedTurns = state.turns + record

                // Log any detected grammar/lexical weakness straight into the Adaptive Grammar Engine
                eval.detectedWeaknessCategory?.let { category ->
                    repository.recordObservedWeakness(
                        skillDomain = "Speaking",
                        category = category,
                        exampleMistake = eval.transcript.take(90),
                        correction = eval.liveMicroNote,
                        ruleExplanation = eval.acousticPronunciationNotes
                    )
                }

                val nextStage = when (state.stage) {
                    ExaminerStage.PART_1_Q1 -> ExaminerStage.PART_1_Q2
                    ExaminerStage.PART_1_Q2 -> ExaminerStage.PART_2_PREP
                    ExaminerStage.PART_2_SPEAKING -> ExaminerStage.PART_3_Q1
                    ExaminerStage.PART_3_Q1 -> ExaminerStage.PART_3_Q2
                    ExaminerStage.PART_3_Q2 -> ExaminerStage.FINAL_REPORT
                    else -> ExaminerStage.FINAL_REPORT
                }

                if (nextStage == ExaminerStage.FINAL_REPORT) {
                    _examinerState.update {
                        it.copy(
                            turns = updatedTurns,
                            latestTurnEvaluation = eval,
                            currentExaminerPrompt = eval.examinerNextPrompt,
                            isEvaluatingTurn = false,
                            isCompilingReport = true
                        )
                    }
                    compileExaminerFinalReportInternal(state.selectedTopic, updatedTurns)
                } else {
                    _examinerState.update {
                        it.copy(
                            stage = nextStage,
                            turns = updatedTurns,
                            latestTurnEvaluation = eval,
                            currentExaminerPrompt = eval.examinerNextPrompt,
                            isEvaluatingTurn = false,
                            errorMessage = null
                        )
                    }
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Examiner turn audio evaluation timed out", e)
                _examinerState.update {
                    it.copy(
                        isEvaluatingTurn = false,
                        errorMessage = "Examiner evaluation timed out. Please try recording or submitting this answer again."
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Examiner turn audio evaluation failed", e)
                _examinerState.update {
                    it.copy(
                        isEvaluatingTurn = false,
                        errorMessage = e.localizedMessage ?: "Failed to evaluate spoken exam turn."
                    )
                }
            }
        }
    }

    fun finishExaminerExamEarly() {
        val state = _examinerState.value
        if (state.turns.isEmpty() || state.isEvaluatingTurn || state.isCompilingReport) return
        viewModelScope.launch {
            _examinerState.update { it.copy(isCompilingReport = true, errorMessage = null) }
            compileExaminerFinalReportInternal(state.selectedTopic, state.turns)
        }
    }

    private suspend fun compileExaminerFinalReportInternal(
        topicPack: ExaminerTopicPack,
        turns: List<ExaminerTurnRecord>
    ) {
        try {
            val report = aiRepository.generateExaminerFinalReport(
                topicPack = topicPack,
                turns = turns,
                profile = profile.value
            )
            _examinerState.update {
                it.copy(
                    stage = ExaminerStage.FINAL_REPORT,
                    isCompilingReport = false,
                    finalReport = report,
                    errorMessage = null
                )
            }
            val totalSecs = turns.sumOf { it.durationSeconds }
            val totalFillers = turns.sumOf { it.evaluation.fillerCount }
            repository.recordPracticeSession(
                module = "Speaking",
                title = "Examiner Mock: ${topicPack.theme}",
                estimatedBand = report.overallBand,
                accuracyPercent = ((report.overallBand / 9.0) * 100).toInt(),
                durationMinutes = (totalSecs / 60).coerceAtLeast(3),
                summaryNote = "Mock Band ${report.overallBand} · ${turns.size} turns · $totalFillers fillers"
            )
        } catch (e: TimeoutCancellationException) {
            Log.e(TAG, "Final examiner report timed out", e)
            _examinerState.update {
                it.copy(
                    isCompilingReport = false,
                    errorMessage = "Final mock report timed out. Tap 'Finish & Score' to retry."
                )
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "Final examiner report failed", e)
            _examinerState.update {
                it.copy(
                    isCompilingReport = false,
                    errorMessage = e.localizedMessage ?: "Could not compile final mock report."
                )
            }
        }
    }

    fun resetExaminerSimulator() {
        val current = _examinerState.value
        _examinerState.value = ExaminerSimulatorUiState(
            selectedTopic = current.selectedTopic,
            pacing = current.pacing
        )
    }

    // --- FluentPath Smart Dictionary (Wiktionary / Kaikki + Room Offline Cache + AI Learning Layer) ---
    fun updateDictionaryQuery(query: String) {
        _dictionaryState.update { it.copy(query = query, searchError = null) }
        dictionarySuggestJob?.cancel()
        val trimmed = query.trim()
        if (trimmed.length < 2) {
            _dictionaryState.update { it.copy(suggestions = emptyList()) }
            return
        }
        dictionarySuggestJob = viewModelScope.launch {
            delay(260)
            try {
                val results = repository.fetchDictionarySuggestions(trimmed)
                _dictionaryState.update { it.copy(suggestions = results) }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.w(TAG, "Dictionary suggestions unavailable: ${e.message}")
            }
        }
    }

    fun lookupDictionaryWord(rawWord: String, preferCacheFirst: Boolean = false) {
        val clean = rawWord.trim()
        if (clean.isBlank()) return
        dictionarySuggestJob?.cancel()
        viewModelScope.launch {
            _dictionaryState.update {
                it.copy(
                    query = clean,
                    suggestions = emptyList(),
                    isSearching = true,
                    searchError = null,
                    aiEnrichment = null,
                    aiError = null,
                    practiceSentence = "",
                    practiceFeedback = null,
                    savedBannerMessage = null,
                    selectedSectionIndex = 0,
                    selectedSenseIndex = 0
                )
            }
            try {
                val found = repository.lookupDictionaryWord(clean, preferCacheFirst = preferCacheFirst)
                if (found != null) {
                    _dictionaryState.update {
                        it.copy(
                            isSearching = false,
                            entry = found,
                            searchError = null
                        )
                    }
                } else {
                    _dictionaryState.update {
                        it.copy(
                            isSearching = false,
                            searchError = "No English Wiktionary entry was found for \"$clean\". Check spelling or try a base form (e.g. mitigate)."
                        )
                    }
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Dictionary lookup failed", e)
                _dictionaryState.update {
                    it.copy(
                        isSearching = false,
                        searchError = e.localizedMessage ?: "Could not reach Wiktionary right now. Offline cached words remain available below."
                    )
                }
            }
        }
    }

    fun lookupRandomDictionaryWord() {
        val now = System.currentTimeMillis()
        val learnedSet = vocabCards.value
            .filter { it.nextReviewEpochMs > now }
            .map { it.word.lowercase() }
            .toSet()
        val currentWord = _dictionaryState.value.entry?.normalizedWord
        val pool = CuratedIeltsHeadwords.randomDiscoveryPool
            .filterNot { it in learnedSet || it.equals(currentWord, ignoreCase = true) }
            .ifEmpty { CuratedIeltsHeadwords.randomDiscoveryPool }
        val nextWord = pool.random()
        lookupDictionaryWord(nextWord)
    }

    fun selectDictionarySense(sectionIndex: Int, senseIndex: Int) {
        _dictionaryState.update {
            it.copy(
                selectedSectionIndex = sectionIndex,
                selectedSenseIndex = senseIndex,
                aiEnrichment = null,
                aiError = null,
                practiceFeedback = null,
                savedBannerMessage = null
            )
        }
    }

    fun requestDictionaryAiEnrichment() {
        val state = _dictionaryState.value
        val entry = state.entry ?: return
        if (state.isEnrichingAi) return
        val section = entry.sections.getOrNull(state.selectedSectionIndex) ?: entry.sections.firstOrNull() ?: return
        val sense = section.senses.getOrNull(state.selectedSenseIndex) ?: section.senses.firstOrNull() ?: return

        viewModelScope.launch {
            _dictionaryState.update { it.copy(isEnrichingAi = true, aiError = null) }
            try {
                val enrichment = aiRepository.enrichDictionarySense(
                    word = entry.word,
                    partOfSpeech = section.partOfSpeech,
                    senseDefinition = sense.meaning,
                    profile = profile.value
                )
                repository.cacheBengaliSummaryForWord(entry.normalizedWord, enrichment.bengaliMeaning)
                _dictionaryState.update {
                    it.copy(
                        isEnrichingAi = false,
                        aiEnrichment = enrichment,
                        aiError = null
                    )
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Dictionary AI enrichment timed out", e)
                _dictionaryState.update {
                    it.copy(
                        isEnrichingAi = false,
                        aiError = "AI explanation timed out. Please tap Retry."
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Dictionary AI enrichment failed", e)
                _dictionaryState.update {
                    it.copy(
                        isEnrichingAi = false,
                        aiError = e.localizedMessage ?: "Could not generate bilingual explanation right now."
                    )
                }
            }
        }
    }

    fun updateDictionaryPracticeInput(text: String) {
        _dictionaryState.update { it.copy(practiceSentence = text, aiError = null) }
    }

    fun submitDictionaryPracticeAttempt() {
        val state = _dictionaryState.value
        val entry = state.entry ?: return
        val attempt = state.practiceSentence.trim()
        if (attempt.length < 6 || state.isCheckingPractice) return
        val section = entry.sections.getOrNull(state.selectedSectionIndex) ?: entry.sections.firstOrNull() ?: return
        val sense = section.senses.getOrNull(state.selectedSenseIndex) ?: section.senses.firstOrNull() ?: return

        viewModelScope.launch {
            _dictionaryState.update { it.copy(isCheckingPractice = true, aiError = null) }
            try {
                val feedback = aiRepository.evaluateDictionaryPractice(
                    word = entry.word,
                    partOfSpeech = section.partOfSpeech,
                    senseDefinition = sense.meaning,
                    userSentence = attempt,
                    profile = profile.value
                )
                _dictionaryState.update {
                    it.copy(
                        isCheckingPractice = false,
                        practiceFeedback = feedback
                    )
                }
                repository.recordPracticeSession(
                    module = "Vocabulary",
                    title = "Dictionary Apply: ${entry.word}",
                    estimatedBand = null,
                    accuracyPercent = if (feedback.isAccurate) 92 else 62,
                    durationMinutes = 3,
                    summaryNote = if (feedback.isAccurate) "Accurate contextual IELTS sentence" else "Reviewed natural rewrite & collocations"
                )
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Dictionary practice check timed out", e)
                _dictionaryState.update {
                    it.copy(
                        isCheckingPractice = false,
                        aiError = "Sentence check timed out. Please try again."
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Dictionary practice check failed", e)
                _dictionaryState.update {
                    it.copy(
                        isCheckingPractice = false,
                        aiError = e.localizedMessage ?: "Could not evaluate your practice sentence."
                    )
                }
            }
        }
    }

    fun saveCurrentDictionaryWordToSrs() {
        val state = _dictionaryState.value
        val entry = state.entry ?: return
        val section = entry.sections.getOrNull(state.selectedSectionIndex) ?: entry.sections.firstOrNull()
        val sense = section?.senses?.getOrNull(state.selectedSenseIndex) ?: section?.senses?.firstOrNull()
        val enrichment = state.aiEnrichment

        viewModelScope.launch {
            repository.saveDictionaryWordToSrs(
                entry = entry,
                selectedPartOfSpeech = section?.partOfSpeech ?: entry.primaryPartOfSpeech,
                selectedMeaning = sense?.meaning ?: entry.primaryDefinition,
                selectedExample = sense?.examples?.firstOrNull() ?: entry.primaryExample,
                collocationsCsv = enrichment?.collocations?.joinToString(", ").orEmpty(),
                commonMistake = enrichment?.commonMistake.orEmpty(),
                existingCards = vocabCards.value
            )
            _dictionaryState.update {
                it.copy(savedBannerMessage = "\"${entry.word}\" added to your Spaced Repetition queue!")
            }
        }
    }

    // --- 15-Minute English Proficiency Assessment (EPA) ---
    fun startNewEpaTest() {
        val nextSet = EpaTestDeck.pickRandomSet(
            excludeIds = seenEpaSetIds,
            lastSetId = lastEpaSetId
        )
        lastEpaSetId = nextSet.id
        _epaState.update {
            it.copy(
                stage = EpaStage.PART_A_GRAMMAR,
                activeTestSet = nextSet,
                resultReport = null
            )
        }
    }

    fun advanceEpaStage(nextStage: EpaStage) {
        _epaState.update { it.copy(stage = nextStage) }
    }

    fun submitEpaAssessment(
        grammarAnswers: Map<Int, Int>,
        readingAnswers: Map<Int, Int>,
        listeningAnswers: Map<Int, Int>,
        writingResponse: String,
        speakingTranscript: String,
        speakingDurationSeconds: Int,
        speakingAcoustic: AcousticMetrics?,
        hasAudioRecording: Boolean
    ) {
        val activeSet = _epaState.value.activeTestSet
        val report = EpaScoringEngine.evaluateAssessment(
            testSet = activeSet,
            grammarAnswers = grammarAnswers,
            readingAnswers = readingAnswers,
            listeningAnswers = listeningAnswers,
            writingResponse = writingResponse,
            speakingTranscript = speakingTranscript,
            speakingDurationSeconds = speakingDurationSeconds,
            speakingAcoustic = speakingAcoustic,
            hasAudioRecording = hasAudioRecording
        )
        seenEpaSetIds.add(activeSet.id)
        if (seenEpaSetIds.size >= EpaTestDeck.allSets.size) {
            seenEpaSetIds.clear()
        }
        _epaState.update {
            it.copy(
                stage = EpaStage.RESULT,
                resultReport = report,
                completedSetCount = (it.completedSetCount + 1).coerceAtMost(EpaTestDeck.allSets.size)
            )
        }
    }

    fun applyEpaResultToProfile() {
        val report = _epaState.value.resultReport ?: return
        if (report.appliedToProfile) return
        viewModelScope.launch {
            repository.applyEpaPlacementResult(report)
            _epaState.update { state ->
                state.copy(resultReport = state.resultReport?.copy(appliedToProfile = true))
            }
        }
    }

    fun resetEpaToLobby() {
        _epaState.update { it.copy(stage = EpaStage.LOBBY) }
    }

    companion object {
        fun provideFactory(
            repository: LearningRepository,
            aiRepository: AiRepository,
            localTutorEngine: OnDeviceTutorEngine? = null
        ): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return FluentPathViewModel(repository, aiRepository, localTutorEngine) as T
            }
        }
    }
}
