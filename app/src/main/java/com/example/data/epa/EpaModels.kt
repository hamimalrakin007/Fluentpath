package com.example.data.epa

import com.example.data.model.ProficiencyLevel
import com.example.data.voice.AcousticMetrics
import kotlin.math.abs
import kotlin.math.roundToInt

enum class EpaStage(val stepIndex: Int, val label: String, val durationSeconds: Int, val maxMarks: Int) {
    LOBBY(0, "Overview", 0, 100),
    PART_A_GRAMMAR(1, "Part A · Grammar & Vocab", 3 * 60, 20),
    PART_B_READING(2, "Part B · Reading", 3 * 60, 15),
    PART_C_LISTENING(3, "Part C · Listening", 3 * 60, 15),
    PART_D_WRITING(4, "Part D · Writing", 5 * 60, 25),
    PART_E_SPEAKING(5, "Part E · Speaking", 60, 25),
    RESULT(6, "Proficiency Report", 0, 100)
}

enum class EpaCefrLevel(
    val code: String,
    val title: String,
    val summary: String,
    val isCertifiableByPlacement: Boolean = true
) {
    A1("A1", "Beginner", "Understands and uses basic expressions."),
    A2("A2", "Elementary", "Handles simple everyday conversations."),
    B1("B1", "Intermediate", "Communicates about familiar topics and explains experiences."),
    B2("B2", "Upper Intermediate", "Communicates effectively about complex topics with reasonable fluency."),
    C1("C1", "Advanced", "Uses English flexibly, fluently and accurately in demanding situations."),
    C2("C2", "Proficient", "Understands virtually everything and communicates with exceptional precision.", false);

    fun toAppProficiencyLevel(): ProficiencyLevel = when (this) {
        A1, A2 -> ProficiencyLevel.BEGINNER
        B1 -> ProficiencyLevel.INTERMEDIATE
        B2 -> ProficiencyLevel.UPPER_INTERMEDIATE
        C1, C2 -> ProficiencyLevel.ADVANCED
    }

    fun toEstimatedIeltsBand(): Double = when (this) {
        A1 -> 4.0
        A2 -> 4.5
        B1 -> 5.5
        B2 -> 6.5
        C1 -> 7.5
        C2 -> 8.5
    }
}

data class EpaMcqQuestion(
    val number: Int,
    val prompt: String,
    val options: List<String>,
    val correctIndex: Int
)

data class EpaReadingSection(
    val title: String,
    val paragraphs: List<String>,
    val questions: List<EpaMcqQuestion> // 5 questions, 3 marks each = 15
)

data class EpaListeningSection(
    val title: String,
    val spokenScript: String, // Spoken via on-device TTS up to 2 times; NEVER shown during the test
    val questions: List<EpaMcqQuestion> // 5 questions, 3 marks each = 15
)

data class EpaWritingTask(
    val topicLead: String,
    val promptQuestion: String,
    val targetMinWords: Int = 80,
    val targetMaxWords: Int = 120,
    val topicKeywords: List<String> = emptyList()
)

data class EpaSpeakingTask(
    val topic: String,
    val bulletPrompts: List<String>,
    val targetMinSeconds: Int = 45,
    val targetMaxSeconds: Int = 60,
    val topicKeywords: List<String> = emptyList()
)

data class EpaTestSet(
    val id: String,
    val setNumber: Int,
    val themeTitle: String,
    val grammarQuestions: List<EpaMcqQuestion>, // 10 questions, 2 marks each = 20
    val reading: EpaReadingSection,             // 5 questions, 3 marks each = 15
    val listening: EpaListeningSection,         // 5 questions, 3 marks each = 15
    val writing: EpaWritingTask,                // 25 marks
    val speaking: EpaSpeakingTask               // 25 marks
)

data class EpaCriterionScore(
    val label: String,
    val score: Int,
    val maxScore: Int = 5,
    val note: String
)

data class EpaSkillBreakdown(
    val skillName: String,
    val score: Int,
    val maxScore: Int,
    val indicativeCefr: EpaCefrLevel
)

data class EpaResultReport(
    val setId: String,
    val setNumber: Int,
    val setTheme: String,
    val totalScore: Int,
    val maxTotalScore: Int = 100,
    val indicativeCefr: EpaCefrLevel,
    val grammarScore: Int,
    val readingScore: Int,
    val listeningScore: Int,
    val writingScore: Int,
    val speakingScore: Int,
    val skillBreakdowns: List<EpaSkillBreakdown>,
    val writingRubric: List<EpaCriterionScore>,
    val speakingRubric: List<EpaCriterionScore>,
    val strongestSkill: String,
    val improvementArea: String,
    val suggestedFocus: String,
    val speakingAcousticNote: String,
    val calibrationNotice: String,
    val appliedToProfile: Boolean = false
)

/**
 * Deterministic, consistent CEFR-aligned EPA Scoring Engine (100 points total):
 * - Grammar & Vocabulary: 10 MCQs × 2 marks = 20 marks (automatic)
 * - Reading: 5 MCQs × 3 marks = 15 marks (automatic)
 * - Listening: 5 MCQs × 3 marks = 15 marks (automatic)
 * - Writing: 5 fixed CEFR criteria × 5 marks = 25 marks
 * - Speaking: 5 fixed CEFR criteria × 5 marks = 25 marks (incorporates real audio telemetry
 *   for fluency & intelligibility; strictly accent-neutral).
 *
 * Placement scores report 100-point and per-skill scores plus illustrative A1–C1 levels
 * (never claims to certify C2 from a 15-minute placement test).
 */
object EpaScoringEngine {

    private val COHESIVE_LINKERS = listOf(
        "however", "therefore", "moreover", "furthermore", "because", "although",
        "for example", "for instance", "firstly", "secondly", "in addition", "on the other hand",
        "as a result", "consequently", "in conclusion", "while", "whereas", "overall", "personally"
    )
    private val COMPLEX_GRAMMAR_CUES = listOf(
        "although", "even though", "whereas", "despite", "unless", "which", "whose",
        "if ", "would", "could have", "had been", "not only", "rather than", "in order to"
    )
    private val FILLER_REGEX = Regex(
        "\\b(?:um+|uh+|er+|erm+|ah+|hmm+|you know|sort of|kind of|i mean|basically)\\b",
        RegexOption.IGNORE_CASE
    )
    private val COMMON_WRITING_ERRORS = listOf(
        Regex("\\b(?:he|she|it)\\s+(?:don't|have|go|make|do|say|want)\\b", RegexOption.IGNORE_CASE),
        Regex("\\b(?:people|children|students)\\s+(?:is|was|has)\\b", RegexOption.IGNORE_CASE),
        Regex("\\b(?:informations|advices|equipments|furnitures)\\b", RegexOption.IGNORE_CASE),
        Regex("\\bmore\\s+(?:better|worse|easier|harder)\\b", RegexOption.IGNORE_CASE),
        Regex("\\bi\\s+am\\s+agree\\b", RegexOption.IGNORE_CASE)
    )
    private val COMMON_SPELLING_SLIPS = listOf(
        "teh", "recieve", "definately", "seperate", "occured", "untill",
        "goverment", "enviroment", "becuase", "wich", "thier", "writting", "studing", "tommorow"
    )

    fun evaluateAssessment(
        testSet: EpaTestSet,
        grammarAnswers: Map<Int, Int>,
        readingAnswers: Map<Int, Int>,
        listeningAnswers: Map<Int, Int>,
        writingResponse: String,
        speakingTranscript: String,
        speakingDurationSeconds: Int,
        speakingAcoustic: AcousticMetrics?,
        hasAudioRecording: Boolean
    ): EpaResultReport {
        val grammarCorrect = testSet.grammarQuestions.count { q ->
            grammarAnswers[q.number] == q.correctIndex
        }
        val grammarScore = (grammarCorrect * 2).coerceIn(0, 20)

        val readingCorrect = testSet.reading.questions.count { q ->
            readingAnswers[q.number] == q.correctIndex
        }
        val readingScore = (readingCorrect * 3).coerceIn(0, 15)

        val listeningCorrect = testSet.listening.questions.count { q ->
            listeningAnswers[q.number] == q.correctIndex
        }
        val listeningScore = (listeningCorrect * 3).coerceIn(0, 15)

        val writingRubric = evaluateWritingRubric(testSet.writing, writingResponse)
        val writingScore = writingRubric.sumOf { it.score }.coerceIn(0, 25)

        val (speakingRubric, acousticSummary) = evaluateSpeakingRubric(
            task = testSet.speaking,
            transcript = speakingTranscript,
            durationSeconds = speakingDurationSeconds,
            acoustic = speakingAcoustic,
            hasAudioRecording = hasAudioRecording
        )
        val speakingScore = speakingRubric.sumOf { it.score }.coerceIn(0, 25)

        val totalScore = (grammarScore + readingScore + listeningScore + writingScore + speakingScore)
            .coerceIn(0, 100)

        val grammarLevel = indicativeLevelFromRatio(grammarScore / 20.0)
        val readingLevel = indicativeLevelFromRatio(readingScore / 15.0)
        val listeningLevel = indicativeLevelFromRatio(listeningScore / 15.0)
        val writingLevel = indicativeLevelFromRatio(writingScore / 25.0)
        val speakingLevel = indicativeLevelFromRatio(speakingScore / 25.0)

        // Overall indicative placement capped at C1 (a 15-minute test never claims to certify C2)
        // Also guards against grammar-only inflation by weighting productive skills
        val productiveRatio = (writingScore + speakingScore) / 50.0
        val overallRatio = (totalScore / 100.0) * 0.75 + productiveRatio * 0.25
        val indicativeOverall = indicativeLevelFromRatio(overallRatio)

        val breakdowns = listOf(
            EpaSkillBreakdown("Grammar & Vocabulary", grammarScore, 20, grammarLevel),
            EpaSkillBreakdown("Reading", readingScore, 15, readingLevel),
            EpaSkillBreakdown("Listening", listeningScore, 15, listeningLevel),
            EpaSkillBreakdown("Writing", writingScore, 25, writingLevel),
            EpaSkillBreakdown("Speaking", speakingScore, 25, speakingLevel)
        )

        val ranked = breakdowns.sortedByDescending { it.score.toDouble() / it.maxScore.toDouble() }
        val strongest = ranked.first().skillName
        val weakest = ranked.last().skillName

        val suggestedFocus = when (weakest) {
            "Speaking" -> "Fluency, vocabulary retrieval and spontaneous conversation."
            "Writing" -> "Paragraph structure, clear examples, and complex sentence accuracy."
            "Listening" -> "Spotting schedule details, speaker self-corrections, and main ideas on first listen."
            "Reading" -> "Skimming for main ideas, vocabulary in context, and evidence-based inference."
            else -> "Tense consistency, clause connectors, and precise academic collocations."
        }

        return EpaResultReport(
            setId = testSet.id,
            setNumber = testSet.setNumber,
            setTheme = testSet.themeTitle,
            totalScore = totalScore,
            indicativeCefr = indicativeOverall,
            grammarScore = grammarScore,
            readingScore = readingScore,
            listeningScore = listeningScore,
            writingScore = writingScore,
            speakingScore = speakingScore,
            skillBreakdowns = breakdowns,
            writingRubric = writingRubric,
            speakingRubric = speakingRubric,
            strongestSkill = strongest,
            improvementArea = weakest,
            suggestedFocus = suggestedFocus,
            speakingAcousticNote = acousticSummary,
            calibrationNotice = "Illustrative placement estimate (A1–C1). Individual skill levels are tracked separately; a 15-minute test does not certify C2."
        )
    }

    private fun evaluateWritingRubric(task: EpaWritingTask, text: String): List<EpaCriterionScore> {
        val trimmed = text.trim()
        if (trimmed.isEmpty()) {
            return listOf(
                EpaCriterionScore("Task completion and relevance", 0, 5, "No writing response submitted."),
                EpaCriterionScore("Organization and coherence", 0, 5, "Add clear reasons and a supporting example."),
                EpaCriterionScore("Grammar range and accuracy", 0, 5, "Write complete sentences to evaluate grammar."),
                EpaCriterionScore("Vocabulary range and precision", 0, 5, "No vocabulary sample captured."),
                EpaCriterionScore("Spelling and punctuation", 0, 5, "No text sample captured.")
            )
        }

        val lower = trimmed.lowercase()
        val words = Regex("[a-zA-Z']+").findAll(trimmed).map { it.value }.toList()
        val wordCount = words.size
        val uniqueWords = words.map { it.lowercase() }.toSet()
        val ttr = if (wordCount > 0) uniqueWords.size.toDouble() / wordCount.toDouble() else 0.0
        val sentences = trimmed.split(Regex("[.!?]+")).map { it.trim() }.filter { it.isNotEmpty() }
        val linkerHits = COHESIVE_LINKERS.count { lower.contains(it) }
        val complexHits = COMPLEX_GRAMMAR_CUES.count { lower.contains(it) }
        val hasExampleCue = listOf("for example", "for instance", "such as", "e.g.", "last year", "when i").any { lower.contains(it) }
        val hasReasonCues = listOf("first", "second", "another", "because", "reason", "also", "moreover", "finally").count { lower.contains(it) }
        val keywordHits = task.topicKeywords.count { lower.contains(it.lowercase()) }
        val grammarErrors = COMMON_WRITING_ERRORS.count { it.containsMatchIn(trimmed) }
        val spellingSlips = words.count { it.lowercase() in COMMON_SPELLING_SLIPS }
        val longWords = uniqueWords.count { it.length >= 7 }

        // 1. Task completion and relevance (0..5)
        var taskScore = 1
        if (wordCount >= 40) taskScore += 1
        if (wordCount in 75..145) taskScore += 1 else if (wordCount >= 60) taskScore += 1
        if (hasExampleCue || hasReasonCues >= 2) taskScore += 1
        if (keywordHits >= 2 && wordCount >= 75 && hasExampleCue) taskScore += 1
        taskScore = taskScore.coerceIn(1, 5)

        // 2. Organization and coherence (0..5)
        var orgScore = 1
        if (sentences.size >= 3) orgScore += 1
        if (linkerHits >= 1) orgScore += 1
        if (linkerHits >= 3 && sentences.size >= 4) orgScore += 1
        if (trimmed.contains("\n") || (linkerHits >= 4 && sentences.size >= 5)) orgScore += 1
        orgScore = orgScore.coerceIn(1, 5)

        // 3. Grammar range and accuracy (0..5)
        var gramScore = 2
        if (complexHits >= 1) gramScore += 1
        if (complexHits >= 2 && sentences.size >= 4) gramScore += 1
        if (complexHits >= 3 && grammarErrors == 0 && wordCount >= 75) gramScore += 1
        gramScore = (gramScore - grammarErrors).coerceIn(1, 5)

        // 4. Vocabulary range and precision (0..5)
        var vocabScore = 1
        if (wordCount >= 35) vocabScore += 1
        if (ttr >= 0.56) vocabScore += 1
        if (longWords >= 6) vocabScore += 1
        if (longWords >= 11 && ttr >= 0.62) vocabScore += 1
        vocabScore = vocabScore.coerceIn(1, 5)

        // 5. Spelling and punctuation (0..5)
        val properlyCapitalized = sentences.count { it.firstOrNull()?.isUpperCase() == true }
        val capRatio = if (sentences.isNotEmpty()) properlyCapitalized.toDouble() / sentences.size else 0.0
        val endsWithPunctuation = trimmed.lastOrNull() in setOf('.', '!', '?')
        var mechScore = 2
        if (capRatio >= 0.7) mechScore += 1
        if (endsWithPunctuation && trimmed.contains(",")) mechScore += 1
        if (spellingSlips == 0 && capRatio >= 0.85 && wordCount >= 55) mechScore += 1
        mechScore = (mechScore - spellingSlips).coerceIn(1, 5)

        return listOf(
            EpaCriterionScore(
                "Task completion and relevance",
                taskScore,
                5,
                "$wordCount words written (target ${task.targetMinWords}–${task.targetMaxWords})."
            ),
            EpaCriterionScore(
                "Organization and coherence",
                orgScore,
                5,
                "${sentences.size} sentences with $linkerHits cohesive linker${if (linkerHits == 1) "" else "s"}."
            ),
            EpaCriterionScore(
                "Grammar range and accuracy",
                gramScore,
                5,
                if (grammarErrors == 0) "$complexHits complex clause structure${if (complexHits == 1) "" else "s"} detected."
                else "$grammarErrors common agreement/tense slip${if (grammarErrors == 1) "" else "s"} flagged."
            ),
            EpaCriterionScore(
                "Vocabulary range and precision",
                vocabScore,
                5,
                "$longWords precise/academic words (${(ttr * 100).roundToInt()}% lexical variety)."
            ),
            EpaCriterionScore(
                "Spelling and punctuation",
                mechScore,
                5,
                if (spellingSlips == 0) "Clean capitalization and punctuation across response."
                else "$spellingSlips spelling slip${if (spellingSlips == 1) "" else "s"} noticed."
            )
        )
    }

    private fun evaluateSpeakingRubric(
        task: EpaSpeakingTask,
        transcript: String,
        durationSeconds: Int,
        acoustic: AcousticMetrics?,
        hasAudioRecording: Boolean
    ): Pair<List<EpaCriterionScore>, String> {
        val trimmed = transcript.trim()
        val words = Regex("[a-zA-Z']+").findAll(trimmed).map { it.value }.toList()
        val wordCount = words.size
        val effectiveDuration = (acoustic?.durationSeconds ?: durationSeconds.toDouble()).coerceAtLeast(0.0)

        if (wordCount == 0 && !hasAudioRecording && effectiveDuration < 2.0) {
            return listOf(
                EpaCriterionScore("Relevance and development", 0, 5, "No spoken response recorded."),
                EpaCriterionScore("Fluency and coherence", 0, 5, "Record a 45–60 second voice response."),
                EpaCriterionScore("Grammatical accuracy", 0, 5, "No speech sample captured."),
                EpaCriterionScore("Vocabulary range", 0, 5, "No speech sample captured."),
                EpaCriterionScore("Pronunciation and intelligibility", 0, 5, "No voice audio captured.")
            ) to "No voice audio captured during Part E."
        }

        val lower = trimmed.lowercase()
        val uniqueWords = words.map { it.lowercase() }.toSet()
        val ttr = if (wordCount > 0) uniqueWords.size.toDouble() / wordCount.toDouble() else 0.0
        val fillers = FILLER_REGEX.findAll(trimmed).count()
        val linkers = COHESIVE_LINKERS.count { lower.contains(it) }
        val complexHits = COMPLEX_GRAMMAR_CUES.count { lower.contains(it) }
        val longWords = uniqueWords.count { it.length >= 7 }
        val grammarErrors = COMMON_WRITING_ERRORS.count { it.containsMatchIn(trimmed) }
        val keywordHits = task.topicKeywords.count { lower.contains(it.lowercase()) }
        val safeSec = effectiveDuration.coerceAtLeast(5.0)
        val wpm = if (wordCount > 0) ((wordCount * 60.0) / safeSec).roundToInt().coerceIn(25, 220) else 0

        // 1. Relevance and development (0..5)
        var devScore = 1
        if (effectiveDuration >= 20.0 || wordCount >= 35) devScore += 1
        if (effectiveDuration >= 38.0 || wordCount >= 65) devScore += 1
        if (wordCount >= 85 || (effectiveDuration >= 42.0 && keywordHits >= 1)) devScore += 1
        if (wordCount >= 105 && (keywordHits >= 2 || linkers >= 2)) devScore += 1
        devScore = devScore.coerceIn(1, 5)

        // 2. Fluency and coherence (0..5) — combines real audio pause ratio + pace + linkers
        var fluencyScore = 2
        if (wpm in 95..165 || (wordCount == 0 && effectiveDuration >= 35.0)) fluencyScore += 1
        if (linkers >= 2) fluencyScore += 1
        if (acoustic != null) {
            if (acoustic.pauseRatio in 0.08..0.34 && acoustic.longPauseCount <= 1) fluencyScore += 1
            if (acoustic.pauseRatio > 0.48 || acoustic.longPauseCount >= 3) fluencyScore -= 1
        } else if (fillers <= 2 && wordCount >= 70) {
            fluencyScore += 1
        }
        if (fillers >= 4) fluencyScore -= 1
        fluencyScore = fluencyScore.coerceIn(1, 5)

        // 3. Grammatical accuracy (0..5)
        var gramScore = 2
        if (wordCount >= 40) gramScore += 1
        if (complexHits >= 1) gramScore += 1
        if (complexHits >= 2 && grammarErrors == 0 && wordCount >= 70) gramScore += 1
        gramScore = (gramScore - grammarErrors).coerceIn(1, 5)

        // 4. Vocabulary range (0..5)
        var vocabScore = 2
        if (ttr >= 0.52 && wordCount >= 35) vocabScore += 1
        if (longWords >= 5) vocabScore += 1
        if (longWords >= 9 && ttr >= 0.58) vocabScore += 1
        if (wordCount in 1..25) vocabScore = vocabScore.coerceAtMost(2)
        vocabScore = vocabScore.coerceIn(1, 5)

        // 5. Pronunciation and intelligibility (0..5) — accent-neutral! Measures signal clarity,
        // expressive dynamic range, steady pausing, and speech recognition intelligibility.
        var pronScore = 2
        if (acoustic != null) {
            if (acoustic.hasClearSignal) pronScore += 1
            if (acoustic.dynamicRangeDb in 6.5..25.0 && acoustic.rmsDbfs in -35.0..-6.0) pronScore += 1
            if (acoustic.pauseRatio in 0.08..0.38 && wordCount >= 45) pronScore += 1
        } else {
            if (wordCount >= 40) pronScore += 1
            if (wordCount >= 75 && fillers <= 3) pronScore += 1
        }
        pronScore = pronScore.coerceIn(1, 5)

        val acousticSummary = if (acoustic != null) {
            val paceText = if (wpm > 0) "~$wpm WPM · " else ""
            "Audio analyzed (${String.format("%.0fs", acoustic.durationSeconds)} · ${paceText}pause ratio ${(acoustic.pauseRatio * 100).roundToInt()}% · ${acoustic.sourceLabel}). Evaluated strictly on intelligibility, never accent imitation."
        } else {
            "Spoken response analyzed (${durationSeconds}s · $wordCount words). Evaluated strictly on intelligibility, never accent imitation."
        }

        return listOf(
            EpaCriterionScore(
                "Relevance and development",
                devScore,
                5,
                "${effectiveDuration.roundToInt()}s response ($wordCount words) addressing the prompt points."
            ),
            EpaCriterionScore(
                "Fluency and coherence",
                fluencyScore,
                5,
                if (wpm > 0) "Pace ~$wpm WPM · $fillers filler${if (fillers == 1) "" else "s"} · $linkers discourse linker${if (linkers == 1) "" else "s"}."
                else "Steady spoken delivery across ${effectiveDuration.roundToInt()} seconds."
            ),
            EpaCriterionScore(
                "Grammatical accuracy",
                gramScore,
                5,
                if (grammarErrors == 0) "$complexHits complex clause cue${if (complexHits == 1) "" else "s"} observed."
                else "$grammarErrors grammar slip${if (grammarErrors == 1) "" else "s"} noticed under timed speech."
            ),
            EpaCriterionScore(
                "Vocabulary range",
                vocabScore,
                5,
                "$longWords advanced/descriptive words (${(ttr * 100).roundToInt()}% unique word ratio)."
            ),
            EpaCriterionScore(
                "Pronunciation and intelligibility",
                pronScore,
                5,
                "Assessed on clarity, projection & pacing — all regional accents respected equally."
            )
        ) to acousticSummary
    }

    /**
     * Maps a normalized skill/overall ratio (0..1) to an indicative CEFR A1–C1 level.
     * Deliberately caps at C1 because a 15-minute placement test should never claim to certify C2.
     */
    fun indicativeLevelFromRatio(ratio: Double): EpaCefrLevel = when {
        ratio < 0.34 -> EpaCefrLevel.A1
        ratio < 0.52 -> EpaCefrLevel.A2
        ratio < 0.70 -> EpaCefrLevel.B1
        ratio < 0.86 -> EpaCefrLevel.B2
        else -> EpaCefrLevel.C1
    }

    fun isScoreCloseToThreshold(score: Int, target: Int): Boolean = abs(score - target) <= 2
}
