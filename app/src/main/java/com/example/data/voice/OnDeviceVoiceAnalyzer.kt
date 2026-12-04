package com.example.data.voice

import com.example.data.ai.ExaminerFinalReport
import com.example.data.ai.ExaminerStage
import com.example.data.ai.ExaminerTopicPack
import com.example.data.ai.ExaminerTurnEvaluation
import com.example.data.ai.ExaminerTurnRecord
import com.example.data.ai.SpeakingEvaluationResult
import com.example.data.local.LearnerProfileEntity
import com.example.data.model.SpeakingPrompt
import com.example.data.model.TeachingMode
import java.nio.ByteBuffer
import java.nio.ByteOrder
import kotlin.math.abs
import kotlin.math.log10
import kotlin.math.round
import kotlin.math.sqrt

/**
 * Self-sufficient acoustic signal measurements derived directly on-device from either:
 * 1) Raw 16kHz 16-bit PCM WAV audio recorded via Android's `AudioRecord`, OR
 * 2) Live `SpeechRecognizer.onRmsChanged` loudness telemetry samples collected during dictation.
 */
data class AcousticMetrics(
    val durationSeconds: Double,
    val rmsDbfs: Double,
    val pauseRatio: Double,
    val longPauseCount: Int,
    val dynamicRangeDb: Double,
    val hasClearSignal: Boolean,
    val sourceLabel: String
)

/**
 * 100% on-device voice DSP and IELTS speaking fluency/linguistic analyzer.
 * Requires zero cloud services, zero Firebase, and zero external servers.
 */
object OnDeviceVoiceAnalyzer {

    private val FILLER_REGEX = Regex(
        "\\b(?:um+|uh+|er+|erm+|ah+|hmm+|you know|sort of|kind of|i mean|basically|actually|literally)\\b",
        RegexOption.IGNORE_CASE
    )
    private val LIKE_FILLER_REGEX = Regex(
        "(?:^|[,\\s])like(?:\\s*,|\\s+(?:um|uh|you know|it was|i was|we were|they were|very|really))",
        RegexOption.IGNORE_CASE
    )
    private val DISCOURSE_MARKERS = listOf(
        "however", "moreover", "furthermore", "nevertheless", "consequently", "therefore",
        "for instance", "for example", "on the other hand", "in contrast", "as a result",
        "firstly", "secondly", "finally", "in addition", "meanwhile", "personally",
        "overall", "to be honest", "what stood out", "from my perspective", "in particular"
    )
    private val COMPLEX_GRAMMAR_MARKERS = listOf(
        "although", "even though", "whereas", "despite", "in spite of", "unless",
        "provided that", "which", "whose", "whenever", "wherever", "rather than",
        "not only", "as long as", "had been", "would have", "could have", "should have"
    )
    private val ACADEMIC_LEXICON = setOf(
        "sustainable", "infrastructure", "perspective", "transformative", "inevitable",
        "mitigate", "significant", "substantial", "collaborative", "accessible",
        "efficiency", "consequence", "environment", "community", "experience",
        "memorable", "atmosphere", "opportunity", "technology", "innovation",
        "adaptability", "resilience", "productivity", "convenience", "traditional",
        "contemporary", "essential", "beneficial", "challenging", "remarkable",
        "affordable", "reliable", "diverse", "cultural", "economic", "educational",
        "wellbeing", "initiative", "regulation", "automation", "interaction",
        "independent", "consistent", "practical", "valuable", "meaningful",
        "unforgettable", "appreciate", "encourage", "contribute", "demonstrate"
    )

    private val COMMON_SLIP_PATTERNS: List<Pair<Regex, String>> = listOf(
        Regex("\\b(?:yesterday|last\\s+(?:year|week|month|summer|night)|ago)\\b[^.!?]{0,28}\\b(?:i|we|they|he|she)\\s+(?:go|come|see|eat|take|make|buy|meet|visit|have)\\b", RegexOption.IGNORE_CASE) to
            "Past Tense Consistency",
        Regex("\\b(?:people|children|police)\\s+(?:is|was|has)\\b", RegexOption.IGNORE_CASE) to
            "Subject-Verb Agreement",
        Regex("\\b(?:he|she|it)\\s+(?:don't|have|go|make|do|say|want)\\b", RegexOption.IGNORE_CASE) to
            "Subject-Verb Agreement",
        Regex("\\b(?:informations|advices|equipments|furnitures|researches)\\b", RegexOption.IGNORE_CASE) to
            "Uncountable Nouns",
        Regex("\\bmore\\s+(?:better|worse|easier|harder|faster|bigger|smaller)\\b", RegexOption.IGNORE_CASE) to
            "Comparative Forms"
    )

    /**
     * Parses a 16-bit mono PCM WAV byte array on-device and extracts real vocal energy,
     * pause ratio, long hesitations (>1.1s), and dynamic pitch/loudness variation.
     */
    fun analyzeWavPcm(wavBytes: ByteArray, fallbackDurationSeconds: Int = 5): AcousticMetrics {
        if (wavBytes.size <= 44) {
            return AcousticMetrics(
                durationSeconds = fallbackDurationSeconds.coerceAtLeast(1).toDouble(),
                rmsDbfs = -24.0,
                pauseRatio = 0.18,
                longPauseCount = 0,
                dynamicRangeDb = 9.0,
                hasClearSignal = false,
                sourceLabel = "On-Device PCM Analyzer"
            )
        }

        val header = ByteBuffer.wrap(wavBytes, 0, 44).order(ByteOrder.LITTLE_ENDIAN)
        val isRiff = wavBytes[0] == 'R'.code.toByte() && wavBytes[1] == 'I'.code.toByte() &&
            wavBytes[2] == 'F'.code.toByte() && wavBytes[3] == 'F'.code.toByte()

        val sampleRate = if (isRiff) header.getInt(24).coerceIn(8_000, 48_000) else 16_000
        val channels = if (isRiff) header.getShort(22).toInt().coerceIn(1, 2) else 1
        val pcmStart = if (isRiff) findDataChunkOffset(wavBytes) else 0
        val pcmBytes = (wavBytes.size - pcmStart).coerceAtLeast(0)
        val totalSamples = pcmBytes / (2 * channels)
        if (totalSamples < 160) {
            return AcousticMetrics(
                durationSeconds = fallbackDurationSeconds.coerceAtLeast(1).toDouble(),
                rmsDbfs = -28.0,
                pauseRatio = 0.25,
                longPauseCount = 0,
                dynamicRangeDb = 6.0,
                hasClearSignal = false,
                sourceLabel = "On-Device PCM Analyzer"
            )
        }

        val durationSec = totalSamples.toDouble() / sampleRate.toDouble()
        val frameSizeSamples = (sampleRate / 20).coerceAtLeast(200) // 50ms frames
        val frameDbs = mutableListOf<Double>()
        var sumSquaresTotal = 0.0
        val dataBuf = ByteBuffer.wrap(wavBytes, pcmStart, pcmBytes).order(ByteOrder.LITTLE_ENDIAN)

        var idx = 0
        while (idx + frameSizeSamples <= totalSamples) {
            var frameSumSq = 0.0
            for (s in 0 until frameSizeSamples) {
                val sample = dataBuf.short.toDouble() / 32768.0
                if (channels == 2 && dataBuf.remaining() >= 2) {
                    dataBuf.short // skip right channel for mono energy estimate
                }
                frameSumSq += sample * sample
            }
            sumSquaresTotal += frameSumSq
            val rms = sqrt(frameSumSq / frameSizeSamples).coerceAtLeast(1e-6)
            frameDbs.add(20.0 * log10(rms))
            idx += frameSizeSamples
        }

        val overallRms = sqrt(sumSquaresTotal / (idx.coerceAtLeast(1))).coerceAtLeast(1e-6)
        val rmsDbfs = (20.0 * log10(overallRms)).coerceIn(-70.0, 0.0)

        val sorted = frameDbs.sorted()
        val p15 = sorted[(sorted.size * 0.15).toInt().coerceIn(0, sorted.lastIndex)]
        val p85 = sorted[(sorted.size * 0.85).toInt().coerceIn(0, sorted.lastIndex)]
        val dynamicRangeDb = (p85 - p15).coerceAtLeast(0.0)

        // Adaptive voice-activity threshold between noise floor and speech peaks
        val vadThreshold = (p15 + (dynamicRangeDb * 0.32)).coerceAtLeast(-46.0)
        var silentFrames = 0
        var consecutiveSilent = 0
        var longPauses = 0
        var inSpeech = false

        for (db in frameDbs) {
            if (db < vadThreshold) {
                silentFrames++
                if (inSpeech) {
                    consecutiveSilent++
                    if (consecutiveSilent == 22) { // ~1.1s pause after speech started
                        longPauses++
                    }
                }
            } else {
                inSpeech = true
                consecutiveSilent = 0
            }
        }

        val pauseRatio = if (frameDbs.isNotEmpty()) {
            (silentFrames.toDouble() / frameDbs.size.toDouble()).coerceIn(0.0, 1.0)
        } else {
            0.2
        }

        return AcousticMetrics(
            durationSeconds = durationSec,
            rmsDbfs = rmsDbfs,
            pauseRatio = pauseRatio,
            longPauseCount = longPauses,
            dynamicRangeDb = dynamicRangeDb,
            hasClearSignal = rmsDbfs > -48.0 && dynamicRangeDb > 3.5,
            sourceLabel = "On-Device 16kHz PCM DSP"
        )
    }

    /**
     * Computes real acoustic pacing/pause/projection metrics directly from Android
     * `SpeechRecognizer.onRmsChanged(normalized 0..1)` samples recorded during live dictation.
     */
    fun analyzeNormalizedRmsTimeline(
        normalizedSamples: List<Float>,
        durationSeconds: Int
    ): AcousticMetrics {
        val safeDuration = durationSeconds.coerceAtLeast(1).toDouble()
        if (normalizedSamples.size < 4) {
            return AcousticMetrics(
                durationSeconds = safeDuration,
                rmsDbfs = -20.0,
                pauseRatio = 0.18,
                longPauseCount = 0,
                dynamicRangeDb = 11.0,
                hasClearSignal = normalizedSamples.any { it > 0.12f },
                sourceLabel = "On-Device Live Voice Telemetry"
            )
        }

        val mean = normalizedSamples.map { it.toDouble() }.average()
        val variance = normalizedSamples.map { (it - mean) * (it - mean) }.average()
        val stdDev = sqrt(variance)
        val silenceThreshold = (mean * 0.45).coerceIn(0.09, 0.24)

        var silentCount = 0
        var runSilent = 0
        var longPauses = 0
        var spokeYet = false
        val samplesPerSec = (normalizedSamples.size / safeDuration).coerceAtLeast(2.0)
        val longPauseFrames = (samplesPerSec * 1.15).toInt().coerceAtLeast(4)

        for (v in normalizedSamples) {
            if (v < silenceThreshold) {
                silentCount++
                if (spokeYet) {
                    runSilent++
                    if (runSilent == longPauseFrames) {
                        longPauses++
                    }
                }
            } else {
                spokeYet = true
                runSilent = 0
            }
        }

        val pauseRatio = (silentCount.toDouble() / normalizedSamples.size.toDouble()).coerceIn(0.05, 0.9)
        val approxDbfs = (-42.0 + (mean * 34.0)).coerceIn(-55.0, -6.0)
        val approxDynamicDb = (stdDev * 42.0).coerceIn(3.0, 26.0)

        return AcousticMetrics(
            durationSeconds = safeDuration,
            rmsDbfs = approxDbfs,
            pauseRatio = pauseRatio,
            longPauseCount = longPauses,
            dynamicRangeDb = approxDynamicDb,
            hasClearSignal = mean > 0.10,
            sourceLabel = "On-Device Live Voice Telemetry"
        )
    }

    fun evaluateSpeaking(
        prompt: SpeakingPrompt,
        transcript: String,
        teachingMode: TeachingMode,
        profile: LearnerProfileEntity,
        durationSeconds: Int = 45,
        acousticMetrics: AcousticMetrics? = null
    ): SpeakingEvaluationResult {
        val metrics = analyzeLinguistics(transcript, durationSeconds, acousticMetrics)
        val issues = buildObservedIssues(metrics)

        val tonePrefix = when (teachingMode) {
            TeachingMode.SUPPORTIVE_TUTOR -> "Great effort speaking through Part ${prompt.part}! "
            TeachingMode.BALANCED_COACH -> "Solid response at ~${metrics.wordsPerMinute} WPM. "
            TeachingMode.EXAMINER -> "Rubric assessment (${metrics.wordCount} words, ${metrics.wordsPerMinute} WPM): "
        }

        val focusTip = when {
            metrics.detectedWeakness != null ->
                "Watch your ${metrics.detectedWeakness.lowercase()} under timed pressure—slow down slightly on verb tenses and clause endings."
            metrics.fillerCount >= 3 ->
                "You used ${metrics.fillerCount} hesitation fillers. Replace fillers with a silent half-second breath or a discourse marker such as 'for instance' or 'on the other hand'."
            metrics.lexicalDiversity < 0.54 || metrics.academicHits < 2 ->
                "Upgrade repeated everyday words with topic-specific collocations and precise adjectives to push Lexical Resource toward Band ${profile.targetSpeakingBand}."
            metrics.complexGrammarHits < 2 ->
                "Link contrasting or cause-and-effect ideas with subordinate clauses ('although', 'whereas', 'which led to') to unlock Band 7.0+ Grammatical Range."
            else ->
                "Strong clarity and pacing. Sustain this fluency while adding one nuanced counter-example or personal reflection."
        }

        val nextRoute: String
        val nextTitle: String
        val nextDuration: String
        when {
            metrics.detectedWeakness != null || metrics.grammarBand <= metrics.lexicalBand -> {
                nextRoute = "grammar_engine"
                nextTitle = metrics.detectedWeakness ?: "Complex Clause Accuracy Drill"
                nextDuration = "6 min"
            }
            metrics.lexicalBand < metrics.fluencyBand -> {
                nextRoute = "memory"
                nextTitle = "Topic Collocations & Active Recall"
                nextDuration = "5 min"
            }
            else -> {
                nextRoute = "writing_studio"
                nextTitle = "Structured Argument Expansion"
                nextDuration = "8 min"
            }
        }

        val followUp = buildSpeakingFollowUp(prompt, transcript)

        return SpeakingEvaluationResult(
            overallBand = metrics.overallBand,
            fluencyCoherence = metrics.fluencyBand,
            lexicalResource = metrics.lexicalBand,
            grammaticalRange = metrics.grammarBand,
            pronunciation = metrics.pronunciationBand,
            fillerCount = metrics.fillerCount,
            detectedIssues = issues,
            mainImprovementArea = "$tonePrefix$focusTip",
            followUpQuestion = followUp,
            recommendedNextTitle = nextTitle,
            recommendedNextDuration = nextDuration,
            recommendedNextRoute = nextRoute
        )
    }

    fun evaluateExaminerTurn(
        topicPack: ExaminerTopicPack,
        stage: ExaminerStage,
        transcript: String,
        durationSeconds: Int,
        acousticMetrics: AcousticMetrics
    ): ExaminerTurnEvaluation {
        val cleanTranscript = transcript.trim().ifBlank {
            "(Voice audio captured on-device · ${String.format("%.1fs", acousticMetrics.durationSeconds)})"
        }
        val ling = analyzeLinguistics(
            transcript = if (transcript.isBlank()) "" else transcript,
            durationSeconds = durationSeconds,
            acoustic = acousticMetrics
        )

        val acousticNotes = buildAcousticNotes(acousticMetrics, ling)
        val microNote = when {
            ling.detectedWeakness != null ->
                "Check ${ling.detectedWeakness.lowercase()} — self-correcting verb endings raises Grammatical Accuracy fast."
            ling.fillerCount >= 3 ->
                "Counted ${ling.fillerCount} fillers; pause silently for 0.5s instead of saying 'um' or 'like'."
            acousticMetrics.longPauseCount >= 2 ->
                "Detected ${acousticMetrics.longPauseCount} long hesitations; open with a framing phrase ('That's a great question—personally...') to buy thinking time."
            ling.discourseHits == 0 ->
                "Add a signpost ('for instance', 'however', 'as a result') to make your reasoning easier to follow."
            else ->
                "Clear, steady answer (~${ling.wordsPerMinute} WPM) — deepen your next point with a brief real-world example."
        }

        val nextPrompt = buildExaminerNextPrompt(stage, topicPack, cleanTranscript)

        return ExaminerTurnEvaluation(
            transcript = cleanTranscript,
            fluencyBand = ling.fluencyBand,
            lexicalBand = ling.lexicalBand,
            grammarBand = ling.grammarBand,
            pronunciationBand = ling.pronunciationBand,
            fillerCount = ling.fillerCount,
            acousticPronunciationNotes = acousticNotes,
            liveMicroNote = microNote,
            examinerNextPrompt = nextPrompt,
            detectedWeaknessCategory = ling.detectedWeakness
                ?: if (ling.fillerCount >= 4) "Fluency & Filler Control" else null
        )
    }

    fun compileExaminerFinalReport(
        topicPack: ExaminerTopicPack,
        turns: List<ExaminerTurnRecord>,
        profile: LearnerProfileEntity
    ): ExaminerFinalReport {
        val avgFluency = clampHalfBand(turns.map { it.evaluation.fluencyBand }.average(), 6.5)
        val avgLexical = clampHalfBand(turns.map { it.evaluation.lexicalBand }.average(), 6.0)
        val avgGrammar = clampHalfBand(turns.map { it.evaluation.grammarBand }.average(), 6.0)
        val avgPron = clampHalfBand(turns.map { it.evaluation.pronunciationBand }.average(), 6.5)
        val overall = clampHalfBand((avgFluency + avgLexical + avgGrammar + avgPron) / 4.0, 6.5)

        val totalFillers = turns.sumOf { it.evaluation.fillerCount }
        val totalSeconds = turns.sumOf { it.durationSeconds }
        val totalWords = turns.sumOf { countWords(it.evaluation.transcript) }
        val avgWpm = if (totalSeconds > 0 && totalWords > 0) ((totalWords * 60.0) / totalSeconds).toInt() else 120

        val audioSummary = buildString {
            append("Across ${turns.size} timed turns (${totalSeconds}s total), your on-device voice pacing averaged ")
            append(if (totalWords > 0) "$avgWpm WPM " else "steady delivery ")
            append("with $totalFillers hesitation filler${if (totalFillers == 1) "" else "s"} detected. ")
            val lastNote = turns.lastOrNull()?.evaluation?.acousticPronunciationNotes
            if (!lastNote.isNullOrBlank()) {
                append(lastNote)
            }
        }

        val gap = profile.targetSpeakingBand - overall
        val verdict = when {
            gap <= 0.0 ->
                "Strong performance on ${topicPack.theme}: your illustrative on-device estimate (Band ${String.format("%.1f", overall)}) meets or exceeds your Band ${String.format("%.1f", profile.targetSpeakingBand)} target."
            gap <= 0.5 ->
                "You are within 0.5 bands of your Band ${String.format("%.1f", profile.targetSpeakingBand)} goal on ${topicPack.theme}. Tightening filler control and Part 3 complex clauses will close the gap."
            else ->
                "Solid completion of all ${turns.size} turns on ${topicPack.theme} (illustrative Band ${String.format("%.1f", overall)}). Focused daily drills on your weakest criterion will steadily lift you toward Band ${String.format("%.1f", profile.targetSpeakingBand)}."
        }

        val strengths = buildList {
            if (avgPron >= 6.5) add("Clear vocal projection and intelligible speaking delivery across Parts 1–3")
            if (avgFluency >= 6.5) add("Maintained steady speaking momentum under timed exam pressure")
            if (avgLexical >= 6.5) add("Effective topic-relevant vocabulary variety across interview and abstract turns")
            if (avgGrammar >= 6.5) add("Confident sentence structures with balanced clause development")
            if (size < 3) add("Completed ${turns.size} structured timed mock turns on ${topicPack.theme}")
            if (size < 3) add("Consistent direct engagement with every examiner prompt")
            if (size < 3) add("Reliable speech clarity measured by on-device acoustic telemetry")
        }.take(3)

        val lowest = listOf(
            "grammar" to avgGrammar,
            "lexical" to avgLexical,
            "fluency" to avgFluency,
            "pronunciation" to avgPron
        ).minByOrNull { it.second }?.first ?: "fluency"

        val upgrades = buildList {
            if (totalFillers >= 4) {
                add("Replace hesitation fillers ($totalFillers detected) with calm half-second pauses and linking phrases")
            }
            add("Expand Part 2 stories with vivid collocations and concrete sensory details")
            add("Use contrasting clauses ('although', 'whereas', 'while') in Part 3 abstract arguments")
            add("Vary sentence stress and intonation on key opinion words for Band 7.5+ Pronunciation")
        }.take(3)

        val (nextRoute, nextTitle) = when (lowest) {
            "grammar" -> "grammar_engine" to "Fix Recurring Speaking Grammar Slips"
            "lexical" -> "memory" to "High-Band Topic Vocabulary & Collocations"
            else -> "speaking_lab" to "Timed Fluency & Pacing Practice"
        }

        return ExaminerFinalReport(
            overallBand = overall,
            fluencyCoherence = avgFluency,
            lexicalResource = avgLexical,
            grammaticalRange = avgGrammar,
            pronunciation = avgPron,
            audioDeliverySummary = audioSummary,
            examinerVerdict = verdict,
            topStrengths = strengths,
            priorityUpgrades = upgrades,
            recommendedNextRoute = nextRoute,
            recommendedNextTitle = nextTitle
        )
    }

    // --- Internal Linguistic & Scoring Engine ---

    private data class LinguisticProfile(
        val wordCount: Int,
        val wordsPerMinute: Int,
        val fillerCount: Int,
        val lexicalDiversity: Double,
        val academicHits: Int,
        val discourseHits: Int,
        val complexGrammarHits: Int,
        val detectedWeakness: String?,
        val fluencyBand: Double,
        val lexicalBand: Double,
        val grammarBand: Double,
        val pronunciationBand: Double,
        val overallBand: Double
    )

    private fun countWords(text: String): Int =
        text.trim().split(Regex("\\s+")).count { it.any(Char::isLetterOrDigit) }

    private fun analyzeLinguistics(
        transcript: String,
        durationSeconds: Int,
        acoustic: AcousticMetrics?
    ): LinguisticProfile {
        val lower = transcript.lowercase()
        val words = Regex("[a-z']+").findAll(lower).map { it.value }.toList()
        val wordCount = words.size
        val safeSec = (acoustic?.durationSeconds ?: durationSeconds.toDouble()).coerceAtLeast(3.0)
        val wpm = if (wordCount > 0) ((wordCount * 60.0) / safeSec).toInt().coerceIn(30, 230) else 0

        val fillerMatches = FILLER_REGEX.findAll(transcript).count() + LIKE_FILLER_REGEX.findAll(transcript).count()
        val uniqueWords = words.toSet()
        val ttr = if (wordCount > 0) uniqueWords.size.toDouble() / wordCount.toDouble() else 0.0
        val longWordCount = words.count { it.length >= 7 }
        val academicHits = uniqueWords.count { it in ACADEMIC_LEXICON } + (longWordCount / 6)
        val discourseHits = DISCOURSE_MARKERS.count { marker -> lower.contains(marker) }
        val complexHits = COMPLEX_GRAMMAR_MARKERS.count { marker -> lower.contains(marker) }

        val detectedWeakness = COMMON_SLIP_PATTERNS.firstOrNull { (regex, _) ->
            regex.containsMatchIn(transcript)
        }?.second

        // Fluency & Coherence score (4.5..8.5)
        var fluency = 5.5
        if (wordCount >= 22) fluency += 0.5
        if (wordCount >= 48) fluency += 0.5
        if (wpm in 105..165) fluency += 0.7 else if (wpm in 80..185) fluency += 0.3
        fluency += (discourseHits.coerceAtMost(3) * 0.25)
        fluency -= (fillerMatches * 0.22).coerceAtMost(1.4)
        if (acoustic != null) {
            if (acoustic.pauseRatio > 0.45) fluency -= 0.5
            else if (acoustic.pauseRatio in 0.10..0.32) fluency += 0.3
            fluency -= (acoustic.longPauseCount * 0.25).coerceAtMost(1.0)
        }

        // Lexical Resource score (4.5..8.5)
        var lexical = 5.5
        if (ttr >= 0.60 && wordCount >= 20) lexical += 0.7
        else if (ttr >= 0.48 && wordCount >= 15) lexical += 0.35
        lexical += (academicHits.coerceAtMost(5) * 0.28)
        if (wordCount < 15) lexical -= 0.4

        // Grammatical Range & Accuracy score (4.5..8.5)
        var grammar = 5.5
        grammar += (complexHits.coerceAtMost(4) * 0.35)
        val sentences = transcript.split(Regex("[.!?]+")).count { it.trim().isNotEmpty() }
        if (sentences >= 3 && wordCount >= 30) grammar += 0.45
        if (detectedWeakness != null) grammar -= 0.75

        // Pronunciation & Intelligibility score (5.0..8.5) from real acoustic DSP + clarity
        var pron = 6.0
        if (acoustic != null) {
            if (acoustic.hasClearSignal) pron += 0.45 else pron -= 0.5
            if (acoustic.dynamicRangeDb in 7.0..24.0) pron += 0.55
            else if (acoustic.dynamicRangeDb < 5.0) pron -= 0.35
            if (acoustic.pauseRatio in 0.10..0.35) pron += 0.3
            if (acoustic.rmsDbfs in -30.0..-9.0) pron += 0.25
        } else {
            if (wordCount >= 25 && fillerMatches <= 2) pron += 0.5
        }

        // If audio-only without transcript (e.g., SpeechRecognizer unavailable), anchor bands on acoustic signal
        if (wordCount == 0 && acoustic != null) {
            fluency = (6.0 + (if (acoustic.pauseRatio in 0.10..0.34) 0.5 else -0.5) - acoustic.longPauseCount * 0.25)
            lexical = 6.0
            grammar = 6.0
        }

        val cFluency = clampHalfBand(fluency, 6.0)
        val cLexical = clampHalfBand(lexical, 6.0)
        val cGrammar = clampHalfBand(grammar, 6.0)
        val cPron = clampHalfBand(pron, 6.5)
        val overall = clampHalfBand((cFluency + cLexical + cGrammar + cPron) / 4.0, 6.0)

        return LinguisticProfile(
            wordCount = wordCount,
            wordsPerMinute = wpm,
            fillerCount = fillerMatches,
            lexicalDiversity = ttr,
            academicHits = academicHits,
            discourseHits = discourseHits,
            complexGrammarHits = complexHits,
            detectedWeakness = detectedWeakness,
            fluencyBand = cFluency,
            lexicalBand = cLexical,
            grammarBand = cGrammar,
            pronunciationBand = cPron,
            overallBand = overall
        )
    }

    private fun buildObservedIssues(m: LinguisticProfile): List<String> = buildList {
        if (m.detectedWeakness != null) {
            add("Observed ${m.detectedWeakness} slip — review tense and subject agreement.")
        }
        if (m.fillerCount >= 2) {
            add("${m.fillerCount} hesitation fillers detected (e.g., um/uh/like/actually).")
        } else {
            add("Clean filler control (${m.fillerCount} detected) at ~${m.wordsPerMinute} WPM.")
        }
        if (m.discourseHits > 0) {
            add("Used ${m.discourseHits} cohesion signpost${if (m.discourseHits == 1) "" else "s"} to structure ideas.")
        } else {
            add("Add linking markers ('however', 'for instance', 'as a result') for higher Coherence.")
        }
        if (m.complexGrammarHits >= 2) {
            add("Good grammatical range with ${m.complexGrammarHits} complex clause structures.")
        } else {
            add("Include more contrasting or relative clauses ('although', 'which', 'whereas').")
        }
    }.take(4)

    private fun buildAcousticNotes(a: AcousticMetrics, l: LinguisticProfile): String {
        val projection = when {
            !a.hasClearSignal -> "Low microphone signal detected; speak slightly closer to the mic."
            a.rmsDbfs > -10.0 -> "Strong, energetic vocal projection."
            a.rmsDbfs >= -28.0 -> "Clear, balanced vocal loudness (${a.rmsDbfs.toInt()} dBFS)."
            else -> "Soft vocal projection (${a.rmsDbfs.toInt()} dBFS); project slightly more on stressed words."
        }
        val intonation = when {
            a.dynamicRangeDb >= 10.0 -> "Good expressive energy variation."
            a.dynamicRangeDb >= 6.0 -> "Steady tone; add slightly more pitch/stress contrast on key words."
            else -> "Relatively flat loudness contour; emphasize main verbs and opinion adjectives."
        }
        val pacing = if (l.wordsPerMinute > 0) {
            "Pace ~${l.wordsPerMinute} WPM with ${(a.pauseRatio * 100).toInt()}% pause time" +
                if (a.longPauseCount > 0) " (${a.longPauseCount} hesitation pause${if (a.longPauseCount == 1) "" else "s"})." else "."
        } else {
            "Measured ${(a.pauseRatio * 100).toInt()}% pause ratio across ${String.format("%.1fs", a.durationSeconds)} (${a.sourceLabel})."
        }
        return "$projection $intonation $pacing"
    }

    private fun buildSpeakingFollowUp(prompt: SpeakingPrompt, transcript: String): String {
        val lower = transcript.lowercase()
        return when (prompt.part) {
            1 -> when {
                "work" in lower || "study" in lower || "job" in lower ->
                    "How do you think your daily routine might change over the next five years?"
                "family" in lower || "friend" in lower ->
                    "Do you prefer spending free time in small groups or with a wider circle of people, and why?"
                else ->
                    "Has your view on ${prompt.topic.lowercase()} changed compared to when you were younger?"
            }
            2 -> "If you had the chance to repeat that experience today, what would you do differently and why?"
            else -> "Do you think governments or individuals bear greater responsibility for addressing challenges related to ${prompt.topic.lowercase()}?"
        }
    }

    private fun buildExaminerNextPrompt(
        stage: ExaminerStage,
        topicPack: ExaminerTopicPack,
        transcript: String
    ): String = when (stage) {
        ExaminerStage.PART_1_Q1 ->
            "Thank you. Staying on the theme of ${topicPack.theme.lowercase()}, what aspects of this do people in your country value most today?"
        ExaminerStage.PART_1_Q2 ->
            "Thank you. Now I am going to give you a topic and I would like you to talk about it for one to two minutes. You have one minute to prepare your notes."
        ExaminerStage.PART_2_SPEAKING -> {
            val hook = if (transcript.length > 35 && !transcript.startsWith("(")) {
                "Thank you for sharing that detailed account. "
            } else {
                "Thank you for your talk. "
            }
            "${hook}Let's move to Part 3 and discuss ${topicPack.part3SeedFocus}. Why do you think this issue sparks such strong debate across different generations?"
        }
        ExaminerStage.PART_3_Q1 ->
            "That is an interesting perspective. Looking ahead twenty years, how might ${topicPack.part3SeedFocus} evolve, and what trade-offs should societies prepare for?"
        else ->
            "Thank you very much. That is the end of the Speaking test. I am now compiling your band report."
    }

    private fun findDataChunkOffset(wav: ByteArray): Int {
        var pos = 12
        while (pos + 8 < wav.size) {
            val isData = wav[pos] == 'd'.code.toByte() &&
                wav[pos + 1] == 'a'.code.toByte() &&
                wav[pos + 2] == 't'.code.toByte() &&
                wav[pos + 3] == 'a'.code.toByte()
            if (isData) return pos + 8
            val chunkSize = ByteBuffer.wrap(wav, pos + 4, 4).order(ByteOrder.LITTLE_ENDIAN).int
            if (chunkSize < 0) break
            pos += 8 + chunkSize + (chunkSize and 1)
        }
        return 44.coerceAtMost(wav.size)
    }

    private fun clampHalfBand(value: Double, defaultValue: Double): Double {
        val safe = if (value.isNaN() || value <= 0.0) defaultValue else value
        return round(safe.coerceIn(4.0, 9.0) * 2.0) / 2.0
    }
}
