package com.example.data.ai

import android.util.Log
import com.example.data.dictionary.DictionaryAiEnrichment
import com.example.data.dictionary.DictionaryPracticeFeedback
import com.example.data.local.LearnerProfileEntity
import com.example.data.local.WeaknessRecordEntity
import com.example.data.model.RoleplayScenario
import com.example.data.model.SpeakingPrompt
import com.example.data.model.TeachingMode
import com.example.data.model.WritingPrompt
import com.example.data.voice.AcousticMetrics
import com.example.data.voice.OnDeviceVoiceAnalyzer
import org.json.JSONArray
import org.json.JSONObject
import kotlin.math.round

private const val TAG = "SelfSufficientAiRepo"

data class SpeakingEvaluationResult(
    val overallBand: Double,
    val fluencyCoherence: Double,
    val lexicalResource: Double,
    val grammaticalRange: Double,
    val pronunciation: Double,
    val fillerCount: Int,
    val detectedIssues: List<String>,
    val mainImprovementArea: String,
    val followUpQuestion: String,
    val recommendedNextTitle: String,
    val recommendedNextDuration: String,
    val recommendedNextRoute: String
)

data class WritingInlineIssue(
    val originalSnippet: String,
    val correctedSnippet: String,
    val category: String,
    val explanation: String
)

data class WritingEvaluationResult(
    val estimatedBand: Double,
    val taskResponseBand: Double,
    val coherenceBand: Double,
    val lexicalBand: Double,
    val grammarBand: Double,
    val wordCount: Int,
    val minWordsTarget: Int,
    val inlineIssues: List<WritingInlineIssue>,
    val coachingSummary: String,
    val rewritePrompt: String
)

data class RoleplayMessage(
    val id: Long = System.nanoTime(),
    val isUser: Boolean,
    val senderName: String,
    val text: String,
    val naturalUpgradeHint: String? = null
)

data class GrammarDrillFeedback(
    val isCorrect: Boolean,
    val correctedSentence: String,
    val explanation: String
)

data class TutorChatMessage(
    val id: Long = System.nanoTime(),
    val isUser: Boolean,
    val text: String
)

interface AiRepository {
    suspend fun evaluateSpeaking(
        prompt: SpeakingPrompt,
        transcript: String,
        teachingMode: TeachingMode,
        profile: LearnerProfileEntity,
        durationSeconds: Int = 45,
        acousticMetrics: AcousticMetrics? = null
    ): SpeakingEvaluationResult

    suspend fun evaluateWriting(
        prompt: WritingPrompt,
        draft: String,
        isRevision: Boolean,
        teachingMode: TeachingMode,
        profile: LearnerProfileEntity
    ): WritingEvaluationResult

    suspend fun generateRoleplayReply(
        scenario: RoleplayScenario,
        history: List<RoleplayMessage>,
        userMessage: String,
        turnNumber: Int,
        teachingMode: TeachingMode
    ): RoleplayMessage

    suspend fun evaluateGrammarAttempt(
        weakness: WeaknessRecordEntity,
        userSentence: String,
        teachingMode: TeachingMode,
        explanationLanguage: String
    ): GrammarDrillFeedback

    suspend fun askPersonalTutorStream(
        history: List<TutorChatMessage>,
        question: String,
        profile: LearnerProfileEntity,
        weaknesses: List<WeaknessRecordEntity>,
        onStreamingText: (String) -> Unit
    ): TutorChatMessage

    suspend fun transcribeAudio(
        audioBytes: ByteArray,
        mimeType: String = "audio/wav",
        languageHint: String = "en-GB"
    ): String

    suspend fun evaluateExaminerTurn(
        topicPack: ExaminerTopicPack,
        stage: ExaminerStage,
        currentPrompt: String,
        priorTurns: List<ExaminerTurnRecord>,
        audioBytes: ByteArray?,
        typedFallbackText: String?,
        durationSeconds: Int,
        accentLabel: String,
        profile: LearnerProfileEntity,
        acousticMetrics: AcousticMetrics? = null
    ): ExaminerTurnEvaluation

    suspend fun generateExaminerFinalReport(
        topicPack: ExaminerTopicPack,
        turns: List<ExaminerTurnRecord>,
        profile: LearnerProfileEntity
    ): ExaminerFinalReport

    suspend fun enrichDictionarySense(
        word: String,
        partOfSpeech: String,
        senseDefinition: String,
        profile: LearnerProfileEntity
    ): DictionaryAiEnrichment

    suspend fun evaluateDictionaryPractice(
        word: String,
        partOfSpeech: String,
        senseDefinition: String,
        userSentence: String,
        profile: LearnerProfileEntity
    ): DictionaryPracticeFeedback
}

/**
 * Firebase-free repository with 100% self-sufficient on-device voice operations
 * (SpeechRecognizer live/continuous STT, native TextToSpeech, and OnDeviceVoiceAnalyzer
 * PCM/RMS acoustic + linguistic IELTS evaluation).
 *
 * Non-voice text coaching (Writing Studio, Grammar Engine, Roleplay, Personal Tutor,
 * Dictionary enrichment) uses direct REST calls via [GeminiRestClient] when `GEMINI_API_KEY`
 * is configured in the AI Studio Secrets panel.
 */
class SelfSufficientAiRepository(
    private val geminiClient: GeminiRestClient = GeminiRestClient()
) : AiRepository {

    // --- Compact JSON Schema Helpers for Direct REST ---
    private fun schemaStr(description: String, nullable: Boolean = false): JSONObject =
        JSONObject().apply {
            put("type", "STRING")
            put("description", description)
            if (nullable) put("nullable", true)
        }

    private fun schemaNum(description: String): JSONObject =
        JSONObject().put("type", "NUMBER").put("description", description)

    private fun schemaInt(description: String): JSONObject =
        JSONObject().put("type", "INTEGER").put("description", description)

    private fun schemaBool(description: String): JSONObject =
        JSONObject().put("type", "BOOLEAN").put("description", description)

    private fun schemaEnum(values: List<String>, description: String): JSONObject =
        JSONObject().apply {
            put("type", "STRING")
            put("enum", JSONArray(values))
            put("description", description)
        }

    private fun schemaArr(items: JSONObject, description: String): JSONObject =
        JSONObject().apply {
            put("type", "ARRAY")
            put("items", items)
            put("description", description)
        }

    private fun schemaObj(
        properties: Map<String, JSONObject>,
        optionalKeys: Set<String> = emptySet()
    ): JSONObject = JSONObject().apply {
        put("type", "OBJECT")
        val propsObj = JSONObject()
        val reqArr = JSONArray()
        properties.forEach { (key, value) ->
            propsObj.put(key, value)
            if (key !in optionalKeys) reqArr.put(key)
        }
        put("properties", propsObj)
        put("required", reqArr)
    }

    private val speakingSchema: JSONObject by lazy {
        schemaObj(
            mapOf(
                "overallBand" to schemaNum("Illustrative IELTS speaking band score from 4.0 to 9.0 in 0.5 increments"),
                "fluencyCoherence" to schemaNum("Fluency and coherence score from 4.0 to 9.0 in 0.5 increments"),
                "lexicalResource" to schemaNum("Lexical resource score from 4.0 to 9.0 in 0.5 increments"),
                "grammaticalRange" to schemaNum("Grammatical range and accuracy score from 4.0 to 9.0 in 0.5 increments"),
                "pronunciation" to schemaNum("Pronunciation and intelligibility estimate from 4.0 to 9.0 in 0.5 increments"),
                "fillerCount" to schemaInt("Count of hesitation fillers like um, uh, like, actually"),
                "detectedIssues" to schemaArr(schemaStr("Observed issue or strength"), "2 to 4 concise observed issues or strengths"),
                "mainImprovementArea" to schemaStr("Actionable coaching paragraph matching the teaching mode"),
                "followUpQuestion" to schemaStr("One natural IELTS examiner follow-up question based on what the student said"),
                "recommendedNextTitle" to schemaStr("Short title for the next targeted exercise"),
                "recommendedNextDuration" to schemaStr("Short duration label such as '8 min'"),
                "recommendedNextRoute" to schemaEnum(
                    listOf("grammar_engine", "memory", "writing_studio"),
                    "App route for the recommended follow-up exercise"
                )
            )
        )
    }

    private val writingSchema: JSONObject by lazy {
        val issueSchema = schemaObj(
            mapOf(
                "originalSnippet" to schemaStr("Short phrase from the student's draft containing the issue"),
                "correctedSnippet" to schemaStr("Improved version or concrete replacement"),
                "category" to schemaStr("Issue category e.g. Subject-Verb Agreement, Idea Development, Lexical Precision, Cohesion"),
                "explanation" to schemaStr("Concise, supportive explanation of why this change improves the IELTS score")
            )
        )
        schemaObj(
            mapOf(
                "estimatedBand" to schemaNum("Overall illustrative writing band score from 4.0 to 9.0 in 0.5 increments"),
                "taskResponseBand" to schemaNum("Task Response / Achievement score from 4.0 to 9.0"),
                "coherenceBand" to schemaNum("Coherence and Cohesion score from 4.0 to 9.0"),
                "lexicalBand" to schemaNum("Lexical Resource score from 4.0 to 9.0"),
                "grammarBand" to schemaNum("Grammatical Range and Accuracy score from 4.0 to 9.0"),
                "inlineIssues" to schemaArr(issueSchema, "2 to 4 specific inline correction items from the student's text"),
                "coachingSummary" to schemaStr("Concise feedback matching the selected teaching mode"),
                "rewritePrompt" to schemaStr("Specific instruction for the student's independent rewrite")
            )
        )
    }

    private val roleplaySchema: JSONObject by lazy {
        schemaObj(
            properties = mapOf(
                "replyText" to schemaStr("Natural in-character conversational response (2-3 sentences max)"),
                "naturalUpgradeHint" to schemaStr(
                    "One brief, encouraging phrasing upgrade for the learner, or null in Examiner mode",
                    nullable = true
                )
            ),
            optionalKeys = setOf("naturalUpgradeHint")
        )
    }

    private val grammarSchema: JSONObject by lazy {
        schemaObj(
            mapOf(
                "isCorrect" to schemaBool("True if the learner's sentence correctly applies the target grammar rule"),
                "correctedSentence" to schemaStr("Clean, natural corrected sentence"),
                "explanation" to schemaStr("Clear, encouraging rule explanation")
            )
        )
    }

    private val examinerTurnSchema: JSONObject by lazy {
        schemaObj(
            properties = mapOf(
                "fluencyBand" to schemaNum("Real-time Fluency and Coherence band estimate from 4.0 to 9.0 in 0.5 increments"),
                "lexicalBand" to schemaNum("Real-time Lexical Resource band estimate from 4.0 to 9.0 in 0.5 increments"),
                "grammarBand" to schemaNum("Real-time Grammatical Range and Accuracy band estimate from 4.0 to 9.0 in 0.5 increments"),
                "pronunciationBand" to schemaNum("Real-time Pronunciation, clarity, intonation and pacing estimate from 4.0 to 9.0 in 0.5 increments"),
                "liveMicroNote" to schemaStr("One crisp, actionable real-time coaching takeaway from this specific answer"),
                "examinerNextPrompt" to schemaStr("The IELTS examiner's natural spoken transition and next question for the upcoming exam stage, or warm closing remark if this was the final turn"),
                "detectedWeaknessCategory" to schemaStr(
                    "Short grammar or lexical weakness label if a notable recurring error appeared, else null",
                    nullable = true
                )
            ),
            optionalKeys = setOf("detectedWeaknessCategory")
        )
    }

    private val examinerFinalReportSchema: JSONObject by lazy {
        schemaObj(
            mapOf(
                "overallBand" to schemaNum("Overall illustrative IELTS Speaking mock band score from 4.0 to 9.0 in 0.5 increments"),
                "fluencyCoherence" to schemaNum("Full-test Fluency & Coherence band from 4.0 to 9.0 in 0.5 increments"),
                "lexicalResource" to schemaNum("Full-test Lexical Resource band from 4.0 to 9.0 in 0.5 increments"),
                "grammaticalRange" to schemaNum("Full-test Grammatical Range & Accuracy band from 4.0 to 9.0 in 0.5 increments"),
                "pronunciation" to schemaNum("Full-test Pronunciation & Intelligibility band from 4.0 to 9.0 in 0.5 increments"),
                "audioDeliverySummary" to schemaStr("2-3 sentences summarizing vocal delivery, pacing, hesitation patterns, and pronunciation across Parts 1-3"),
                "examinerVerdict" to schemaStr("2-3 sentences of official-style IELTS examiner commentary comparing current performance to target band"),
                "topStrengths" to schemaArr(schemaStr("Strength item"), "3 concrete strengths demonstrated in this mock test"),
                "priorityUpgrades" to schemaArr(schemaStr("Upgrade action"), "3 high-impact actions to reach the next 0.5-1.0 band"),
                "recommendedNextRoute" to schemaEnum(
                    listOf("grammar_engine", "memory", "speaking_lab"),
                    "Best FluentPath module to train next based on this mock test"
                ),
                "recommendedNextTitle" to schemaStr("Short title for the recommended next practice drill")
            )
        )
    }

    private val dictionaryEnrichmentSchema: JSONObject by lazy {
        schemaObj(
            mapOf(
                "simpleEnglishMeaning" to schemaStr("Clear, learner-friendly explanation of the selected dictionary sense in plain English (1-2 sentences)"),
                "bengaliMeaning" to schemaStr("Accurate, natural Bengali translation words or short phrase for this specific sense"),
                "bengaliUsageNote" to schemaStr("Brief Bengali explanation of when and how to use this word naturally in IELTS"),
                "ieltsTopicHint" to schemaStr("Relevant IELTS topic area where this word fits naturally"),
                "collocations" to schemaArr(schemaStr("Collocation"), "3 to 4 natural, high-value English collocations using this word"),
                "commonMistake" to schemaStr("One practical IELTS learner mistake or preposition warning for this word"),
                "practicePrompt" to schemaStr("An IELTS-style active prompt asking the learner to write one original sentence using this word"),
                "fillInTheBlankPrompt" to schemaStr("A single contextual fill-in-the-blank IELTS sentence containing '_____' where this word fits naturally")
            )
        )
    }

    private val dictionaryPracticeSchema: JSONObject by lazy {
        schemaObj(
            mapOf(
                "isAccurate" to schemaBool("True if the learner used the target word accurately in meaning, grammar, and collocation"),
                "naturalRewrite" to schemaStr("A clean, natural Band 7.5+ version of the learner's sentence"),
                "feedbackNote" to schemaStr("Concise, encouraging English coaching note explaining what worked or what to adjust"),
                "bengaliTip" to schemaStr("One short helpful Bengali memory or grammar tip for this word")
            )
        )
    }

    private fun clampHalfBand(value: Double, defaultValue: Double = 6.0): Double {
        val safe = if (value.isNaN() || value <= 0.0) defaultValue else value
        return round(safe.coerceIn(4.0, 9.0) * 2.0) / 2.0
    }

    private fun modeGuideline(mode: TeachingMode): String = when (mode) {
        TeachingMode.SUPPORTIVE_TUTOR -> "Tone: Supportive Tutor — warm, encouraging, confidence-building, gentle explanations."
        TeachingMode.BALANCED_COACH -> "Tone: Balanced Coach — constructive, direct, clear actionable upgrades."
        TeachingMode.EXAMINER -> "Tone: Formal IELTS Examiner — concise, neutral, strictly rubric-focused with no hand-holding."
    }

    // --- 100% Self-Sufficient On-Device Voice Operations ---

    override suspend fun transcribeAudio(
        audioBytes: ByteArray,
        mimeType: String,
        languageHint: String
    ): String {
        val metrics = OnDeviceVoiceAnalyzer.analyzeWavPcm(audioBytes)
        val summary = if (metrics.hasClearSignal) {
            "On-device audio recorded (${String.format("%.1fs", metrics.durationSeconds)}, ${metrics.rmsDbfs.toInt()} dBFS). " +
                "Live Speech-to-Text service is unavailable on this device—please type your spoken words below."
        } else {
            "No clear speech signal detected in the recording. Please speak closer to the microphone or type below."
        }
        throw IllegalStateException(summary)
    }

    override suspend fun evaluateSpeaking(
        prompt: SpeakingPrompt,
        transcript: String,
        teachingMode: TeachingMode,
        profile: LearnerProfileEntity,
        durationSeconds: Int,
        acousticMetrics: AcousticMetrics?
    ): SpeakingEvaluationResult {
        val localResult = OnDeviceVoiceAnalyzer.evaluateSpeaking(
            prompt = prompt,
            transcript = transcript,
            teachingMode = teachingMode,
            profile = profile,
            durationSeconds = durationSeconds,
            acousticMetrics = acousticMetrics
        )
        if (!geminiClient.isConfigured()) {
            return localResult
        }

        val requestPrompt = """
            Evaluate this IELTS Speaking Part ${prompt.part} response.
            ${modeGuideline(teachingMode)}
            Learner Target Band: ${profile.targetSpeakingBand} | Track: ${profile.ieltsTrack} | Preferred explanation language: ${profile.explanationLanguage}
            Prompt Topic: ${prompt.topic}
            Prompt: ${prompt.promptText}
            Cue points: ${prompt.bulletPoints.joinToString("; ")}
            On-Device Voice Telemetry: Duration ${durationSeconds}s, Fillers ${localResult.fillerCount}, Local Acoustic Pronunciation ${localResult.pronunciation}
            Student transcript:
            "$transcript"

            Provide realistic illustrative band estimates (not official scores), count fillers, identify recurring grammar or lexical weaknesses, give a natural examiner follow-up question, and pick the best next exercise route ("grammar_engine", "memory", or "writing_studio").
        """.trimIndent()

        return try {
            val json = geminiClient.generateStructuredJson(
                systemPrompt = "You are an expert IELTS Speaking examiner and empathetic English coach. Assess transcripts accurately against the 4 official IELTS Speaking criteria.",
                userPrompt = requestPrompt,
                responseSchema = speakingSchema
            )
            val issuesArray = json.optJSONArray("detectedIssues")
            val issues = if (issuesArray != null) {
                (0 until issuesArray.length()).mapNotNull { issuesArray.optString(it).takeIf { s -> s.isNotBlank() } }
            } else {
                emptyList()
            }
            val route = json.optString("recommendedNextRoute", localResult.recommendedNextRoute).let {
                if (it in listOf("grammar_engine", "memory", "writing_studio")) it else localResult.recommendedNextRoute
            }

            SpeakingEvaluationResult(
                overallBand = clampHalfBand(json.optDouble("overallBand", localResult.overallBand)),
                fluencyCoherence = clampHalfBand(json.optDouble("fluencyCoherence", localResult.fluencyCoherence)),
                lexicalResource = clampHalfBand(json.optDouble("lexicalResource", localResult.lexicalResource)),
                grammaticalRange = clampHalfBand(json.optDouble("grammaticalRange", localResult.grammaticalRange)),
                pronunciation = clampHalfBand(json.optDouble("pronunciation", localResult.pronunciation)),
                fillerCount = json.optInt("fillerCount", localResult.fillerCount).coerceAtLeast(0),
                detectedIssues = issues.ifEmpty { localResult.detectedIssues },
                mainImprovementArea = json.optString("mainImprovementArea", localResult.mainImprovementArea),
                followUpQuestion = json.optString("followUpQuestion", localResult.followUpQuestion),
                recommendedNextTitle = json.optString("recommendedNextTitle", localResult.recommendedNextTitle),
                recommendedNextDuration = json.optString("recommendedNextDuration", localResult.recommendedNextDuration),
                recommendedNextRoute = route
            )
        } catch (e: Exception) {
            Log.w(TAG, "Optional Gemini text enrichment failed; returning self-sufficient on-device speaking evaluation", e)
            localResult
        }
    }

    override suspend fun evaluateExaminerTurn(
        topicPack: ExaminerTopicPack,
        stage: ExaminerStage,
        currentPrompt: String,
        priorTurns: List<ExaminerTurnRecord>,
        audioBytes: ByteArray?,
        typedFallbackText: String?,
        durationSeconds: Int,
        accentLabel: String,
        profile: LearnerProfileEntity,
        acousticMetrics: AcousticMetrics?
    ): ExaminerTurnEvaluation {
        val resolvedAcoustic = acousticMetrics ?: if (audioBytes != null && audioBytes.isNotEmpty()) {
            OnDeviceVoiceAnalyzer.analyzeWavPcm(audioBytes, durationSeconds)
        } else {
            AcousticMetrics(
                durationSeconds = durationSeconds.coerceAtLeast(3).toDouble(),
                rmsDbfs = -20.0,
                pauseRatio = 0.16,
                longPauseCount = 0,
                dynamicRangeDb = 11.0,
                hasClearSignal = true,
                sourceLabel = "On-Device Text/Voice Session"
            )
        }

        val cleanTranscript = typedFallbackText.orEmpty().trim()
        val localEval = OnDeviceVoiceAnalyzer.evaluateExaminerTurn(
            topicPack = topicPack,
            stage = stage,
            transcript = cleanTranscript,
            durationSeconds = durationSeconds,
            acousticMetrics = resolvedAcoustic
        )

        if (!geminiClient.isConfigured() || cleanTranscript.length < 10) {
            return localEval
        }

        val nextStageInstruction = when (stage) {
            ExaminerStage.PART_1_Q1 ->
                "For examinerNextPrompt: briefly acknowledge what the candidate said and ask ONE natural Part 1 follow-up question on '${topicPack.theme}'."
            ExaminerStage.PART_1_Q2 ->
                "For examinerNextPrompt: politely transition to Part 2 by saying 'Thank you. Now I am going to give you a topic and I would like you to talk about it for one to two minutes. You have one minute to prepare your notes.'"
            ExaminerStage.PART_2_SPEAKING ->
                "For examinerNextPrompt: thank the candidate for their Part 2 talk and ask ONE thought-provoking Part 3 abstract discussion question directly connected to what they just described and '${topicPack.part3SeedFocus}'."
            ExaminerStage.PART_3_Q1 ->
                "For examinerNextPrompt: acknowledge their viewpoint and ask ONE deeper Part 3 probing question pushing them to justify, compare, or speculate about the future of '${topicPack.part3SeedFocus}'."
            else ->
                "For examinerNextPrompt: deliver a warm, formal IELTS exam closing: 'Thank you very much. That is the end of the Speaking test. I am now compiling your band report.'"
        }

        val priorSummary = if (priorTurns.isEmpty()) {
            "None yet (first turn of exam)."
        } else {
            priorTurns.joinToString("\n") {
                "- ${it.stage.label}: Q=\"${it.examinerPrompt}\" | Candidate=\"${it.evaluation.transcript.take(180)}\""
            }
        }

        val userPrompt = """
            Conduct real-time IELTS Speaking Mock Test evaluation for ${stage.label}.
            Examiner Accent Persona: $accentLabel
            Candidate Target Band: ${profile.targetSpeakingBand} | Track: ${profile.ieltsTrack}
            Topic Theme: ${topicPack.theme}
            Current Examiner Question: "$currentPrompt"
            On-Device Acoustic Telemetry: ${localEval.acousticPronunciationNotes}
            Candidate Transcript: "$cleanTranscript"
            Prior Exam Turns:
            $priorSummary

            $nextStageInstruction
        """.trimIndent()

        return try {
            val json = geminiClient.generateStructuredJson(
                systemPrompt = "You are a certified, calm, realistic IELTS Speaking Examiner conducting an official 3-part timed mock test. Stay in character for examinerNextPrompt.",
                userPrompt = userPrompt,
                responseSchema = examinerTurnSchema
            )
            val rawWeakness = json.optString("detectedWeaknessCategory", "").trim()
            val weaknessCategory = if (rawWeakness.isBlank() || rawWeakness.equals("null", ignoreCase = true)) {
                localEval.detectedWeaknessCategory
            } else {
                rawWeakness
            }

            ExaminerTurnEvaluation(
                transcript = localEval.transcript,
                fluencyBand = clampHalfBand(json.optDouble("fluencyBand", localEval.fluencyBand)),
                lexicalBand = clampHalfBand(json.optDouble("lexicalBand", localEval.lexicalBand)),
                grammarBand = clampHalfBand(json.optDouble("grammarBand", localEval.grammarBand)),
                pronunciationBand = clampHalfBand(json.optDouble("pronunciationBand", localEval.pronunciationBand)),
                fillerCount = localEval.fillerCount,
                acousticPronunciationNotes = localEval.acousticPronunciationNotes,
                liveMicroNote = json.optString("liveMicroNote", localEval.liveMicroNote),
                examinerNextPrompt = json.optString("examinerNextPrompt", localEval.examinerNextPrompt),
                detectedWeaknessCategory = weaknessCategory
            )
        } catch (e: Exception) {
            Log.w(TAG, "Optional Gemini turn enrichment skipped; using on-device examiner evaluation", e)
            localEval
        }
    }

    override suspend fun generateExaminerFinalReport(
        topicPack: ExaminerTopicPack,
        turns: List<ExaminerTurnRecord>,
        profile: LearnerProfileEntity
    ): ExaminerFinalReport {
        val localReport = OnDeviceVoiceAnalyzer.compileExaminerFinalReport(
            topicPack = topicPack,
            turns = turns,
            profile = profile
        )
        if (!geminiClient.isConfigured()) {
            return localReport
        }

        val turnsDigest = turns.joinToString("\n\n") { rec ->
            """
            [${rec.stage.label}] (${rec.durationSeconds}s, ${if (rec.usedDirectAudio) "On-Device Voice" else "Text"})
            Examiner: ${rec.examinerPrompt}
            Candidate Transcript: "${rec.evaluation.transcript}"
            Turn Scores: Fluency ${rec.evaluation.fluencyBand}, Lexical ${rec.evaluation.lexicalBand}, Grammar ${rec.evaluation.grammarBand}, Pronunciation ${rec.evaluation.pronunciationBand}, Fillers: ${rec.evaluation.fillerCount}
            Audio Notes: ${rec.evaluation.acousticPronunciationNotes}
            """.trimIndent()
        }

        val requestPrompt = """
            Compile the final illustrative IELTS Speaking Mock Test report for ${profile.name}.
            Target Speaking Band: ${profile.targetSpeakingBand} | Track: ${profile.ieltsTrack} | Theme: ${topicPack.theme}

            Complete Exam Transcript & Turn-by-Turn On-Device Voice Evaluations:
            $turnsDigest

            Synthesize fair, calibrated official-style illustrative bands across all 4 criteria, summarize vocal delivery and pronunciation patterns across the exam, highlight 3 specific strengths and 3 actionable upgrades, and pick the best next FluentPath route ("grammar_engine", "memory", or "speaking_lab").
        """.trimIndent()

        return try {
            val json = geminiClient.generateStructuredJson(
                systemPrompt = "You are a Senior IELTS Speaking Chief Examiner compiling an official-style illustrative band report across Parts 1, 2, and 3. Be accurate, fair, encouraging, and concrete.",
                userPrompt = requestPrompt,
                responseSchema = examinerFinalReportSchema
            )

            fun parseList(key: String, fallback: List<String>): List<String> {
                val arr = json.optJSONArray(key) ?: return fallback
                return (0 until arr.length())
                    .mapNotNull { arr.optString(it).takeIf { s -> s.isNotBlank() } }
                    .ifEmpty { fallback }
            }

            val route = json.optString("recommendedNextRoute", localReport.recommendedNextRoute).let {
                if (it in listOf("grammar_engine", "memory", "speaking_lab")) it else localReport.recommendedNextRoute
            }

            ExaminerFinalReport(
                overallBand = clampHalfBand(json.optDouble("overallBand", localReport.overallBand)),
                fluencyCoherence = clampHalfBand(json.optDouble("fluencyCoherence", localReport.fluencyCoherence)),
                lexicalResource = clampHalfBand(json.optDouble("lexicalResource", localReport.lexicalResource)),
                grammaticalRange = clampHalfBand(json.optDouble("grammaticalRange", localReport.grammaticalRange)),
                pronunciation = clampHalfBand(json.optDouble("pronunciation", localReport.pronunciation)),
                audioDeliverySummary = json.optString("audioDeliverySummary", localReport.audioDeliverySummary),
                examinerVerdict = json.optString("examinerVerdict", localReport.examinerVerdict),
                topStrengths = parseList("topStrengths", localReport.topStrengths),
                priorityUpgrades = parseList("priorityUpgrades", localReport.priorityUpgrades),
                recommendedNextRoute = route,
                recommendedNextTitle = json.optString("recommendedNextTitle", localReport.recommendedNextTitle)
            )
        } catch (e: Exception) {
            Log.w(TAG, "Optional Gemini final report synthesis skipped; returning on-device examiner report", e)
            localReport
        }
    }

    // --- Non-Voice Text Coaching (Direct Gemini REST, Zero Firebase) ---

    override suspend fun evaluateWriting(
        prompt: WritingPrompt,
        draft: String,
        isRevision: Boolean,
        teachingMode: TeachingMode,
        profile: LearnerProfileEntity
    ): WritingEvaluationResult {
        val wordCount = draft.trim().split(Regex("\\s+")).count { it.isNotBlank() }
        val requestPrompt = """
            Assess this IELTS ${prompt.taskLabel} ${if (isRevision) "REVISED draft" else "FIRST draft"}.
            ${modeGuideline(teachingMode)}
            Learner Target Band: ${profile.targetWritingBand} | Preferred explanation language: ${profile.explanationLanguage}
            Minimum Word Target: ${prompt.minWords} | Student Word Count: $wordCount
            Task Prompt: ${prompt.promptBody}
            Student Draft:
            "$draft"

            Return 2-4 specific inline revision highlights quoting exact short snippets from the student's text (e.g. subject-verb agreement, idea development, cohesion, or word-count achievement). Do NOT write a full model essay; guide the learner to revise independently.
        """.trimIndent()

        val json = geminiClient.generateStructuredJson(
            systemPrompt = "You are an expert IELTS Writing examiner and writing coach. Provide targeted inline revision feedback that helps the learner self-correct rather than writing the essay for them.",
            userPrompt = requestPrompt,
            responseSchema = writingSchema
        )
        val issuesArray = json.optJSONArray("inlineIssues")
        val issues = mutableListOf<WritingInlineIssue>()
        if (issuesArray != null) {
            for (i in 0 until issuesArray.length()) {
                val obj = issuesArray.optJSONObject(i) ?: continue
                issues.add(
                    WritingInlineIssue(
                        originalSnippet = obj.optString("originalSnippet", "Selected clause"),
                        correctedSnippet = obj.optString("correctedSnippet", "Suggested refinement"),
                        category = obj.optString("category", "Revision Focus"),
                        explanation = obj.optString("explanation", "Refine grammar and supporting detail.")
                    )
                )
            }
        }

        return WritingEvaluationResult(
            estimatedBand = clampHalfBand(json.optDouble("estimatedBand", 6.0)),
            taskResponseBand = clampHalfBand(json.optDouble("taskResponseBand", 6.0)),
            coherenceBand = clampHalfBand(json.optDouble("coherenceBand", 6.0)),
            lexicalBand = clampHalfBand(json.optDouble("lexicalBand", 6.0)),
            grammarBand = clampHalfBand(json.optDouble("grammarBand", 6.0)),
            wordCount = wordCount,
            minWordsTarget = prompt.minWords,
            inlineIssues = issues,
            coachingSummary = json.optString("coachingSummary", "Solid attempt. Revise the highlighted clauses before comparing versions."),
            rewritePrompt = json.optString("rewritePrompt", "Revise the highlighted points and deepen your supporting example.")
        )
    }

    override suspend fun generateRoleplayReply(
        scenario: RoleplayScenario,
        history: List<RoleplayMessage>,
        userMessage: String,
        turnNumber: Int,
        teachingMode: TeachingMode
    ): RoleplayMessage {
        val transcriptHistory = history.takeLast(6).joinToString("\n") {
            "${if (it.isUser) "Learner" else it.senderName}: ${it.text}"
        }
        val requestPrompt = """
            Roleplay Environment: ${scenario.environment} — ${scenario.title}
            Your Character: ${scenario.aiRoleName}
            Learner Goal: ${scenario.userGoal}
            Turn Number: $turnNumber
            ${modeGuideline(teachingMode)}
            Recent conversation:
            $transcriptHistory
            Learner just said: "$userMessage"

            Respond naturally in character as ${scenario.aiRoleName} (2-3 sentences).
            ${if (teachingMode == TeachingMode.EXAMINER) "Set naturalUpgradeHint to null." else "Provide one short naturalUpgradeHint suggesting a more natural or polite phrasing."}
        """.trimIndent()

        val json = geminiClient.generateStructuredJson(
            systemPrompt = "You roleplay realistic everyday, academic, and workplace English scenarios naturally while offering gentle pragmatic communication coaching.",
            userPrompt = requestPrompt,
            responseSchema = roleplaySchema
        )
        val rawHint = json.optString("naturalUpgradeHint", "").trim()
        val hint = if (teachingMode == TeachingMode.EXAMINER || rawHint.isBlank() || rawHint == "null") null else rawHint

        return RoleplayMessage(
            isUser = false,
            senderName = scenario.aiRoleName,
            text = json.optString("replyText", "Could you tell me a bit more about that?"),
            naturalUpgradeHint = hint
        )
    }

    override suspend fun evaluateGrammarAttempt(
        weakness: WeaknessRecordEntity,
        userSentence: String,
        teachingMode: TeachingMode,
        explanationLanguage: String
    ): GrammarDrillFeedback {
        val requestPrompt = """
            Grammar Target Category: ${weakness.category}
            Rule: ${weakness.ruleExplanation}
            Example mistake: "${weakness.exampleMistake}"
            Example target: "${weakness.correction}"
            ${modeGuideline(teachingMode)}
            Preferred explanation language: $explanationLanguage

            Learner's practice sentence:
            "$userSentence"

            Evaluate whether the learner applied the '${weakness.category}' rule accurately and naturally.
        """.trimIndent()

        val json = geminiClient.generateStructuredJson(
            systemPrompt = "You are an adaptive English grammar coach focused on helping IELTS learners master recurring observed errors through active recall.",
            userPrompt = requestPrompt,
            responseSchema = grammarSchema
        )
        return GrammarDrillFeedback(
            isCorrect = json.optBoolean("isCorrect", false),
            correctedSentence = json.optString("correctedSentence", weakness.correction),
            explanation = json.optString("explanation", weakness.ruleExplanation)
        )
    }

    override suspend fun askPersonalTutorStream(
        history: List<TutorChatMessage>,
        question: String,
        profile: LearnerProfileEntity,
        weaknesses: List<WeaknessRecordEntity>,
        onStreamingText: (String) -> Unit
    ): TutorChatMessage {
        val weaknessSummary = weaknesses.take(3).joinToString("; ") {
            "${it.category} (${it.masteryPercent}% mastered)"
        }.ifBlank { "No weaknesses logged yet" }

        val turns = buildList {
            add(
                RestChatTurn(
                    role = "user",
                    text = "Learner Context — Name: ${profile.name}, Track: ${profile.ieltsTrack}, " +
                        "Estimated Overall: Band ${profile.estimatedOverallBand}, Target: Band ${profile.targetOverallBand}, " +
                        "Daily budget: ${profile.dailyStudyMinutes} min, Explanation language: ${profile.explanationLanguage}, " +
                        "Teaching mode: ${profile.teachingMode}, Top tracked weaknesses: $weaknessSummary."
                )
            )
            add(
                RestChatTurn(
                    role = "model",
                    text = "Understood. I will personalize all English and IELTS guidance to ${profile.name}'s profile and weaknesses."
                )
            )
            history.takeLast(8).forEach { msg ->
                add(RestChatTurn(role = if (msg.isUser) "user" else "model", text = msg.text))
            }
            add(RestChatTurn(role = "user", text = question))
        }

        val fullReply = geminiClient.generateChatText(
            systemPrompt = "You are FluentPath AI, a warm, evidence-based personal English & IELTS tutor grounded in learning science " +
                "(spaced repetition, active recall, scaffolding, anxiety reduction). Never shame mistakes. " +
                "Give crisp, structured, actionable guidance in plain readable text without excessive markdown.",
            turns = turns
        )
        if (fullReply.isBlank()) {
            throw IllegalStateException("AI coach returned an empty response. Please try again.")
        }
        onStreamingText(fullReply)
        return TutorChatMessage(isUser = false, text = fullReply)
    }

    override suspend fun enrichDictionarySense(
        word: String,
        partOfSpeech: String,
        senseDefinition: String,
        profile: LearnerProfileEntity
    ): DictionaryAiEnrichment {
        val prompt = """
            Enrich this English Wiktionary entry for an IELTS learner (Target Band: ${profile.targetOverallBand}, Track: ${profile.ieltsTrack}).
            Word: "$word" ($partOfSpeech)
            Selected Wiktionary Sense: "$senseDefinition"

            Provide:
            1. A simple, crystal-clear English explanation of this exact sense.
            2. Accurate Bengali (বাংলা) translation words AND a short Bengali usage note.
            3. Relevant IELTS topic area (do NOT claim an official CEFR band).
            4. 3–4 natural collocations and 1 common learner mistake.
            5. One original IELTS sentence-writing prompt and one contextual fill-in-the-blank sentence using '_____'.
        """.trimIndent()

        val json = geminiClient.generateStructuredJson(
            systemPrompt = "You are FluentPath AI's bilingual English-Bengali IELTS vocabulary coach. Build clear educational explanations on top of English Wiktionary definitions without inventing authoritative CEFR labels.",
            userPrompt = prompt,
            responseSchema = dictionaryEnrichmentSchema
        )
        val collArr = json.optJSONArray("collocations")
        val collocations = if (collArr != null) {
            (0 until collArr.length()).mapNotNull { collArr.optString(it).trim().takeIf { s -> s.isNotBlank() } }
        } else {
            emptyList()
        }

        return DictionaryAiEnrichment(
            word = word,
            senseSummary = senseDefinition,
            simpleEnglishMeaning = json.optString("simpleEnglishMeaning", senseDefinition).trim(),
            bengaliMeaning = json.optString("bengaliMeaning", "").trim(),
            bengaliUsageNote = json.optString("bengaliUsageNote", "").trim(),
            ieltsTopicHint = json.optString("ieltsTopicHint", "Academic & Everyday IELTS").trim(),
            collocations = collocations.ifEmpty { listOf("$word effectively", "use $word") },
            commonMistake = json.optString("commonMistake", "Check the part of speech ($partOfSpeech) and natural preposition pairing.").trim(),
            practicePrompt = json.optString("practicePrompt", "Write one IELTS-style sentence using \"$word\" ($partOfSpeech) about modern society or your daily experience.").trim(),
            fillInTheBlankPrompt = json.optString("fillInTheBlankPrompt", "Governments must act quickly to _____ the long-term impact of the issue.").trim()
        )
    }

    override suspend fun evaluateDictionaryPractice(
        word: String,
        partOfSpeech: String,
        senseDefinition: String,
        userSentence: String,
        profile: LearnerProfileEntity
    ): DictionaryPracticeFeedback {
        val prompt = """
            Evaluate whether the learner used the target word accurately for this specific dictionary sense.
            Target Word: "$word" ($partOfSpeech)
            Target Sense: "$senseDefinition"
            Learner Target Band: ${profile.targetOverallBand}
            Learner's Sentence: "$userSentence"

            Assess meaning accuracy, grammar, and collocation naturalness. Provide a natural Band 7.5+ rewrite, concise English coaching feedback, and a short Bengali (বাংলা) tip.
        """.trimIndent()

        val json = geminiClient.generateStructuredJson(
            systemPrompt = "You are a warm, precise IELTS vocabulary coach checking whether a learner used a looked-up dictionary word naturally and accurately in context.",
            userPrompt = prompt,
            responseSchema = dictionaryPracticeSchema
        )
        return DictionaryPracticeFeedback(
            isAccurate = json.optBoolean("isAccurate", false),
            naturalRewrite = json.optString("naturalRewrite", userSentence).trim(),
            feedbackNote = json.optString("feedbackNote", "Good effort! Pay close attention to collocations and verb tense.").trim(),
            bengaliTip = json.optString("bengaliTip", "").trim()
        )
    }
}
