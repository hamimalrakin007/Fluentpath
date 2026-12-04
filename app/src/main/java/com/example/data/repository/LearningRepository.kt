package com.example.data.repository

import com.example.data.ai.DailyWordEntry
import com.example.data.dictionary.DictionaryEntry
import com.example.data.dictionary.WiktionaryDictionaryClient
import com.example.data.local.DictionaryCacheEntity
import com.example.data.local.FluentPathDatabase
import com.example.data.local.LearnerProfileEntity
import com.example.data.local.PracticeSessionEntity
import com.example.data.local.VocabCardEntity
import com.example.data.local.WeaknessRecordEntity
import com.example.data.local.WritingDraftEntity
import com.example.data.model.GrammarTrackCatalog
import com.example.data.model.IeltsTrack
import com.example.data.model.ProficiencyLevel
import com.example.data.model.SrsRating
import com.example.data.model.TeachingMode
import com.example.data.model.VocabStage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlin.math.roundToInt

class LearningRepository(private val db: FluentPathDatabase) {

    private val profileDao = db.learnerProfileDao()
    private val vocabDao = db.vocabCardDao()
    private val weaknessDao = db.weaknessDao()
    private val sessionDao = db.practiceSessionDao()
    private val draftDao = db.writingDraftDao()
    private val dictionaryDao = db.dictionaryCacheDao()

    val learnerProfile: Flow<LearnerProfileEntity> = profileDao.observeProfile()
        .map { it ?: LearnerProfileEntity() }

    val vocabCards: Flow<List<VocabCardEntity>> = vocabDao.observeAllCards()
    val weaknesses: Flow<List<WeaknessRecordEntity>> = weaknessDao.observeAllWeaknesses()
    val recentSessions: Flow<List<PracticeSessionEntity>> = sessionDao.observeRecentSessions()
    val writingDrafts: Flow<List<WritingDraftEntity>> = draftDao.observeDrafts()
    val cachedDictionaryEntries: Flow<List<DictionaryCacheEntity>> = dictionaryDao.observeRecentEntries()

    suspend fun ensureSeeded() {
        if (profileDao.getProfileOnce() == null) {
            profileDao.upsertProfile(LearnerProfileEntity())
        }
        val now = System.currentTimeMillis()
        if (vocabDao.count() == 0) {
            vocabDao.insertAll(defaultVocabSeed(now))
        }
        val existingCategories = weaknessDao.getAllCategoriesOnce()
            .map { it.trim().lowercase() }
            .toSet()
        val missingPracticalTracks = GrammarTrackCatalog.practicalSeeds(now)
            .filterNot { it.category.trim().lowercase() in existingCategories }
        if (missingPracticalTracks.isNotEmpty()) {
            weaknessDao.insertAll(missingPracticalTracks)
        }
        if (sessionDao.count() == 0) {
            sessionDao.insertAll(defaultSessionSeed(now))
        }
    }

    suspend fun completeOnboarding(
        name: String,
        proficiency: ProficiencyLevel,
        track: IeltsTrack,
        targetOverall: Double,
        examDateLabel: String,
        dailyMinutes: Int,
        explanationLanguage: String,
        teachingMode: TeachingMode
    ) {
        val current = profileDao.getProfileOnce() ?: LearnerProfileEntity()
        val base = proficiency.baselineBand
        profileDao.upsertProfile(
            current.copy(
                name = name.trim().ifBlank { "Learner" },
                isOnboardingComplete = true,
                proficiencyLevel = proficiency.name,
                ieltsTrack = track.name,
                targetOverallBand = targetOverall,
                targetSpeakingBand = targetOverall,
                targetWritingBand = (targetOverall - 0.5).coerceAtLeast(5.0),
                targetReadingBand = targetOverall,
                targetListeningBand = targetOverall,
                examDateLabel = examDateLabel,
                dailyStudyMinutes = dailyMinutes,
                explanationLanguage = explanationLanguage,
                teachingMode = teachingMode.name,
                skillTreeLevel = proficiency.initialSkillLevel,
                estSpeakingBand = base,
                estWritingBand = (base - 0.5).coerceAtLeast(4.0),
                estReadingBand = base,
                estListeningBand = base
            )
        )
    }

    suspend fun updateTeachingMode(mode: TeachingMode) {
        val current = profileDao.getProfileOnce() ?: LearnerProfileEntity()
        profileDao.upsertProfile(current.copy(teachingMode = mode.name))
    }

    suspend fun updateStudySettings(
        track: IeltsTrack,
        targetOverall: Double,
        dailyMinutes: Int,
        examDateLabel: String,
        explanationLanguage: String
    ) {
        val current = profileDao.getProfileOnce() ?: LearnerProfileEntity()
        profileDao.upsertProfile(
            current.copy(
                ieltsTrack = track.name,
                targetOverallBand = targetOverall,
                dailyStudyMinutes = dailyMinutes,
                examDateLabel = examDateLabel,
                explanationLanguage = explanationLanguage
            )
        )
    }

    suspend fun updateConfidenceReflection(rating: Int) {
        val current = profileDao.getProfileOnce() ?: LearnerProfileEntity()
        profileDao.upsertProfile(current.copy(confidenceRating = rating.coerceIn(1, 5)))
    }

    /**
     * Spaced Repetition algorithm (Section 2.2: Day 1, 3, 7, 14, 30 intervals + stage progression).
     */
    suspend fun rateVocabCard(card: VocabCardEntity, rating: SrsRating) {
        val dayMs = 86_400_000L
        val now = System.currentTimeMillis()
        val scheduleSteps = listOf(1, 3, 7, 14, 30)
        val currentStage = VocabStage.fromName(card.stage)

        val updated = when (rating) {
            SrsRating.FORGOT -> card.copy(
                intervalDays = 1,
                easeFactor = (card.easeFactor - 0.25f).coerceAtLeast(1.3f),
                nextReviewEpochMs = now + (10 * 60_000L), // Review soon (10 min)
                reviewCount = card.reviewCount + 1,
                lapses = card.lapses + 1
            )
            SrsRating.DIFFICULT -> card.copy(
                intervalDays = 1,
                easeFactor = (card.easeFactor - 0.1f).coerceAtLeast(1.5f),
                nextReviewEpochMs = now + dayMs,
                reviewCount = card.reviewCount + 1
            )
            SrsRating.EASY -> {
                val nextInterval = scheduleSteps.firstOrNull { it > card.intervalDays }
                    ?: (card.intervalDays * card.easeFactor).roundToInt().coerceAtMost(60)
                card.copy(
                    stage = currentStage.next().name,
                    intervalDays = nextInterval,
                    easeFactor = (card.easeFactor + 0.1f).coerceAtMost(3.0f),
                    nextReviewEpochMs = now + nextInterval * dayMs,
                    reviewCount = card.reviewCount + 1
                )
            }
        }
        vocabDao.update(updated)

        val acc = when (rating) {
            SrsRating.FORGOT -> 35
            SrsRating.DIFFICULT -> 70
            SrsRating.EASY -> 95
        }
        recordPracticeSession(
            module = "Vocabulary",
            title = "SRS Review: ${card.word}",
            estimatedBand = null,
            accuracyPercent = acc,
            durationMinutes = 2,
            summaryNote = "${rating.label} · Next review in ${updated.intervalDays}d (${VocabStage.fromName(updated.stage).label})"
        )
    }

    suspend fun addPersonalVocabCard(
        word: String,
        partOfSpeech: String,
        definition: String,
        example: String,
        collocations: String
    ) {
        vocabDao.insert(
            VocabCardEntity(
                word = word.trim(),
                ipa = "/${word.trim().lowercase()}/",
                partOfSpeech = partOfSpeech.trim().ifBlank { "verb" },
                definition = definition.trim(),
                contextExample = example.trim(),
                collocationsCsv = collocations.trim().ifBlank { "${word.trim()} effectively" },
                commonMistake = "Extracted from your personal practice — aim to use in an IELTS sentence.",
                category = "Personal Mistake",
                stage = VocabStage.RECOGNITION.name,
                intervalDays = 1,
                nextReviewEpochMs = System.currentTimeMillis()
            )
        )
    }

    suspend fun markVocabCardStatus(card: VocabCardEntity, learned: Boolean) {
        val dayMs = 86_400_000L
        val now = System.currentTimeMillis()
        val scheduleSteps = listOf(3, 7, 14, 30)
        val currentStage = VocabStage.fromName(card.stage)

        val updated = if (learned) {
            val nextInterval = scheduleSteps.firstOrNull { it > card.intervalDays }
                ?: (card.intervalDays * 2).coerceAtMost(60)
            card.copy(
                stage = if (currentStage == VocabStage.RECOGNITION) VocabStage.RECALL.name else currentStage.next().name,
                intervalDays = nextInterval,
                easeFactor = (card.easeFactor + 0.1f).coerceAtMost(3.0f),
                nextReviewEpochMs = now + nextInterval * dayMs,
                reviewCount = card.reviewCount + 1
            )
        } else {
            card.copy(
                intervalDays = 1,
                easeFactor = (card.easeFactor - 0.2f).coerceAtLeast(1.3f),
                nextReviewEpochMs = now - 60_000L, // Immediately queued in Needs Review
                reviewCount = card.reviewCount + 1,
                lapses = card.lapses + 1
            )
        }
        vocabDao.update(updated)
        recordPracticeSession(
            module = "Vocabulary",
            title = "${if (learned) "Learned" else "Needs Review"}: ${card.word}",
            estimatedBand = null,
            accuracyPercent = if (learned) 95 else 45,
            durationMinutes = 2,
            summaryNote = if (learned) {
                "Marked Learned · Next SRS check in ${updated.intervalDays}d"
            } else {
                "Flagged for spaced review · Queued now"
            }
        )
    }

    suspend fun saveDailyWordToSrs(
        entry: DailyWordEntry,
        existingCards: List<VocabCardEntity>,
        markLearned: Boolean
    ) {
        val dayMs = 86_400_000L
        val now = System.currentTimeMillis()
        val existing = existingCards.firstOrNull { it.word.equals(entry.word, ignoreCase = true) }
        if (existing != null) {
            markVocabCardStatus(existing, learned = markLearned)
            return
        }
        vocabDao.insert(
            VocabCardEntity(
                word = entry.word,
                ipa = entry.ipa,
                partOfSpeech = entry.partOfSpeech,
                definition = entry.definition,
                contextExample = entry.contextExample,
                collocationsCsv = entry.collocationsCsv,
                commonMistake = entry.commonMistake,
                category = "Daily Word",
                stage = if (markLearned) VocabStage.RECALL.name else VocabStage.RECOGNITION.name,
                intervalDays = if (markLearned) 7 else 1,
                easeFactor = if (markLearned) 2.6f else 2.5f,
                nextReviewEpochMs = if (markLearned) now + 7 * dayMs else now - 60_000L,
                reviewCount = 1
            )
        )
        recordPracticeSession(
            module = "Vocabulary",
            title = "Daily Word: ${entry.word}",
            estimatedBand = null,
            accuracyPercent = if (markLearned) 95 else 65,
            durationMinutes = 3,
            summaryNote = if (markLearned) "Saved as Learned (7d interval)" else "Added to Needs Review SRS queue"
        )
    }

    // --- FluentPath Smart Dictionary (Wiktionary live + SQLite offline cache) ---
    suspend fun fetchDictionarySuggestions(query: String): List<String> {
        val clean = query.trim().lowercase()
        if (clean.length < 2) return emptyList()
        val vocabMatches = vocabDao.searchWordsByPrefix(clean, limit = 5)
        val offlineMatches = dictionaryDao.searchCachedWords(clean, limit = 5)
        val onlineMatches = WiktionaryDictionaryClient.fetchSuggestions(query, limit = 8)
        return (vocabMatches + offlineMatches + onlineMatches)
            .distinctBy { it.lowercase() }
            .take(8)
    }

    suspend fun lookupDictionaryWord(rawWord: String, preferCacheFirst: Boolean = false): DictionaryEntry? {
        val clean = rawWord.trim()
        if (clean.isBlank()) return null
        val normalized = clean.lowercase()

        val cached = dictionaryDao.findExact(normalized)
        if (preferCacheFirst && cached != null) {
            DictionaryEntry.fromJsonString(cached.entryJson, fromCache = true)?.let {
                dictionaryDao.upsert(cached.copy(cachedAtMs = System.currentTimeMillis()))
                return it
            }
        }

        val liveEntry = WiktionaryDictionaryClient.lookupWord(clean)
        if (liveEntry != null) {
            dictionaryDao.upsert(
                DictionaryCacheEntity(
                    normalizedWord = liveEntry.normalizedWord,
                    word = liveEntry.word,
                    partOfSpeech = liveEntry.primaryPartOfSpeech,
                    ipa = liveEntry.primaryIpa,
                    primaryMeaning = liveEntry.primaryDefinition,
                    bengaliSummary = liveEntry.bengaliTranslations.joinToString(", "),
                    entryJson = liveEntry.toJsonString(),
                    sourceUrl = liveEntry.sourceUrl,
                    cachedAtMs = System.currentTimeMillis()
                )
            )
            return liveEntry
        }

        // Graceful Level-1 offline fallback when device is offline or Wiktionary is momentarily unreachable
        return cached?.let { DictionaryEntry.fromJsonString(it.entryJson, fromCache = true) }
    }

    suspend fun cacheBengaliSummaryForWord(normalizedWord: String, bengaliMeaning: String) {
        if (bengaliMeaning.isBlank()) return
        val existing = dictionaryDao.findExact(normalizedWord) ?: return
        if (existing.bengaliSummary.isBlank()) {
            dictionaryDao.upsert(existing.copy(bengaliSummary = bengaliMeaning))
        }
    }

    suspend fun saveDictionaryWordToSrs(
        entry: DictionaryEntry,
        selectedPartOfSpeech: String,
        selectedMeaning: String,
        selectedExample: String,
        collocationsCsv: String,
        commonMistake: String,
        existingCards: List<VocabCardEntity>
    ) {
        val now = System.currentTimeMillis()
        val existing = existingCards.firstOrNull { it.word.equals(entry.word, ignoreCase = true) }
        if (existing != null) {
            markVocabCardStatus(existing, learned = false)
            return
        }
        val cleanCollocations = collocationsCsv.ifBlank {
            entry.synonyms.take(3).joinToString(", ").ifBlank { "${entry.word} effectively" }
        }
        vocabDao.insert(
            VocabCardEntity(
                word = entry.word.replaceFirstChar { it.uppercase() },
                ipa = entry.primaryIpa,
                partOfSpeech = selectedPartOfSpeech.lowercase().ifBlank { entry.primaryPartOfSpeech },
                definition = selectedMeaning.ifBlank { entry.primaryDefinition },
                contextExample = selectedExample.ifBlank {
                    entry.primaryExample.ifBlank { "Use '${entry.word}' accurately in an academic IELTS sentence." }
                },
                collocationsCsv = cleanCollocations,
                commonMistake = commonMistake.ifBlank { "Saved from FluentPath Smart Dictionary (Wiktionary) — review context & collocations." },
                category = "Dictionary",
                stage = VocabStage.RECOGNITION.name,
                intervalDays = 1,
                nextReviewEpochMs = now - 60_000L
            )
        )
        recordPracticeSession(
            module = "Vocabulary",
            title = "Dictionary Save: ${entry.word}",
            estimatedBand = null,
            accuracyPercent = 80,
            durationMinutes = 2,
            summaryNote = "Added from Smart Dictionary to Spaced Repetition queue"
        )
    }

    suspend fun recordObservedWeakness(
        skillDomain: String,
        category: String,
        exampleMistake: String,
        correction: String,
        ruleExplanation: String
    ) {
        val now = System.currentTimeMillis()
        val existing = weaknessDao.findByCategory(category)
        if (existing != null) {
            weaknessDao.upsert(
                existing.copy(
                    exampleMistake = exampleMistake,
                    correction = correction,
                    occurrences = existing.occurrences + 1,
                    masteryPercent = (existing.masteryPercent - 5).coerceAtLeast(15),
                    nextReviewEpochMs = now + 86_400_000L,
                    lastPracticedEpochMs = now
                )
            )
        } else {
            weaknessDao.upsert(
                WeaknessRecordEntity(
                    skillDomain = skillDomain,
                    category = category,
                    exampleMistake = exampleMistake,
                    correction = correction,
                    ruleExplanation = ruleExplanation,
                    occurrences = 1,
                    masteryPercent = 30,
                    nextReviewEpochMs = now + 86_400_000L,
                    lastPracticedEpochMs = now
                )
            )
        }
    }

    suspend fun boostWeaknessMastery(weakness: WeaknessRecordEntity, delta: Int) {
        val now = System.currentTimeMillis()
        val newMastery = (weakness.masteryPercent + delta).coerceIn(10, 100)
        val intervalDays = when {
            newMastery >= 85 -> 14L
            newMastery >= 65 -> 7L
            newMastery >= 45 -> 3L
            else -> 1L
        }
        weaknessDao.upsert(
            weakness.copy(
                masteryPercent = newMastery,
                lastPracticedEpochMs = now,
                nextReviewEpochMs = now + intervalDays * 86_400_000L
            )
        )
    }

    suspend fun saveWritingDraft(draft: WritingDraftEntity) {
        draftDao.insert(draft)
    }

    suspend fun recordPracticeSession(
        module: String,
        title: String,
        estimatedBand: Double?,
        accuracyPercent: Int,
        durationMinutes: Int,
        mistakeCause: String? = null,
        summaryNote: String
    ) {
        sessionDao.insert(
            PracticeSessionEntity(
                module = module,
                title = title,
                estimatedBand = estimatedBand,
                accuracyPercent = accuracyPercent.coerceIn(0, 100),
                durationMinutes = durationMinutes.coerceAtLeast(1),
                mistakeCause = mistakeCause,
                summaryNote = summaryNote,
                timestampMs = System.currentTimeMillis()
            )
        )

        // Exponentially blend recentSuccessRate & update module band estimate smoothly
        val profile = profileDao.getProfileOnce() ?: LearnerProfileEntity()
        val blendedSuccess = (profile.recentSuccessRate * 0.7f) + ((accuracyPercent / 100f) * 0.3f)
        val updatedSpeaking = if (module == "Speaking" && estimatedBand != null) estimatedBand else profile.estSpeakingBand
        val updatedWriting = if (module == "Writing" && estimatedBand != null) estimatedBand else profile.estWritingBand
        val updatedReading = if (module == "Reading" && estimatedBand != null) estimatedBand else profile.estReadingBand
        val updatedListening = if (module == "Listening" && estimatedBand != null) estimatedBand else profile.estListeningBand

        val newTreeLevel = when {
            blendedSuccess >= 0.90f && profile.totalMinutesStudied > 150 -> (profile.skillTreeLevel + 1).coerceAtMost(5)
            else -> profile.skillTreeLevel
        }

        profileDao.upsertProfile(
            profile.copy(
                recentSuccessRate = blendedSuccess.coerceIn(0.25f, 1f),
                totalMinutesStudied = profile.totalMinutesStudied + durationMinutes.coerceAtLeast(1),
                skillTreeLevel = newTreeLevel,
                estSpeakingBand = updatedSpeaking,
                estWritingBand = updatedWriting,
                estReadingBand = updatedReading,
                estListeningBand = updatedListening
            )
        )
    }

    private fun defaultVocabSeed(now: Long): List<VocabCardEntity> = listOf(
        VocabCardEntity(
            word = "Mitigate",
            ipa = "/ˈmɪt.ɪ.ɡeɪt/",
            partOfSpeech = "verb",
            definition = "To make something less severe, harmful, or painful.",
            contextExample = "Governments should take measures to mitigate the effects of climate change.",
            collocationsCsv = "mitigate risks, mitigate damage, mitigate impacts",
            commonMistake = "Avoid saying 'mitigate climate change completely' — mitigate means reduce severity, not eliminate.",
            category = "Academic",
            stage = VocabStage.RECOGNITION.name,
            intervalDays = 1,
            nextReviewEpochMs = now - 3_600_000L
        ),
        VocabCardEntity(
            word = "Ubiquitous",
            ipa = "/juːˈbɪk.wɪ.təs/",
            partOfSpeech = "adjective",
            definition = "Present, appearing, or found everywhere.",
            contextExample = "Smartphones have become ubiquitous in modern classrooms and workplaces.",
            collocationsCsv = "become ubiquitous, ubiquitous presence, ubiquitous technology",
            commonMistake = "Do not write 'very ubiquitous' — it is an absolute adjective.",
            category = "Academic",
            stage = VocabStage.RECALL.name,
            intervalDays = 3,
            nextReviewEpochMs = now - 1_800_000L
        ),
        VocabCardEntity(
            word = "Exacerbate",
            ipa = "/ɪɡˈzæs.ə.beɪt/",
            partOfSpeech = "verb",
            definition = "To make an existing problem, bad situation, or negative feeling worse.",
            contextExample = "Unregulated urban sprawl can exacerbate traffic congestion and air pollution.",
            collocationsCsv = "exacerbate inequalities, exacerbate tensions, exacerbate a crisis",
            commonMistake = "Only use for negative problems—never write 'exacerbate improvements'.",
            category = "Academic",
            stage = VocabStage.RECOGNITION.name,
            intervalDays = 1,
            nextReviewEpochMs = now - 900_000L
        ),
        VocabCardEntity(
            word = "Pragmatic",
            ipa = "/præɡˈmæt.ɪk/",
            partOfSpeech = "adjective",
            definition = "Dealing with problems sensibly and realistically based on practical considerations.",
            contextExample = "A pragmatic policy balances economic growth with environmental protection.",
            collocationsCsv = "pragmatic approach, pragmatic solution, pragmatic compromise",
            commonMistake = "Don't confuse with 'dramatic'—pragmatic means realistic and practical.",
            category = "Academic",
            stage = VocabStage.SENTENCE.name,
            intervalDays = 7,
            nextReviewEpochMs = now
        ),
        VocabCardEntity(
            word = "Substantiate",
            ipa = "/səbˈstæn.ʃi.eɪt/",
            partOfSpeech = "verb",
            definition = "To provide evidence to prove the truth of a claim.",
            contextExample = "Empirical studies substantiate the claim that spaced practice outperforms cramming.",
            collocationsCsv = "substantiate a claim, substantiate an argument, fail to substantiate",
            commonMistake = "Requires an evidence-based claim as its object (e.g., 'substantiate a view').",
            category = "Academic",
            stage = VocabStage.RECALL.name,
            intervalDays = 3,
            nextReviewEpochMs = now + 86_400_000L
        ),
        VocabCardEntity(
            word = "Disparity",
            ipa = "/dɪˈspær.ə.ti/",
            partOfSpeech = "noun",
            definition = "A noticeable and often unfair difference between two groups or conditions.",
            contextExample = "Digital literacy programs help narrow the disparity between rural and urban schools.",
            collocationsCsv = "growing disparity, income disparity, bridge the disparity",
            commonMistake = "Pair with prepositions 'between X and Y' or 'in income'.",
            category = "Topic-Specific",
            stage = VocabStage.RECOGNITION.name,
            intervalDays = 1,
            nextReviewEpochMs = now + 172_800_000L
        ),
        VocabCardEntity(
            word = "Phase out",
            ipa = "/feɪz aʊt/",
            partOfSpeech = "phrasal verb",
            definition = "To gradually stop using or providing something over a period of time.",
            contextExample = "Several European capitals plan to phase out diesel buses by 2030.",
            collocationsCsv = "gradually phase out, phase out subsidies, phase out single-use plastics",
            commonMistake = "Remember it implies gradual removal, not an abrupt overnight ban.",
            category = "Phrasal Verb",
            stage = VocabStage.RECOGNITION.name,
            intervalDays = 1,
            nextReviewEpochMs = now + 259_200_000L
        )
    )

    private fun defaultWeaknessSeed(now: Long): List<WeaknessRecordEntity> =
        GrammarTrackCatalog.practicalSeeds(now)

    private fun defaultSessionSeed(now: Long): List<PracticeSessionEntity> = listOf(
        PracticeSessionEntity(
            module = "Speaking",
            title = "Part 2: Memorable Journey",
            estimatedBand = 6.5,
            accuracyPercent = 76,
            durationMinutes = 12,
            mistakeCause = "Grammar",
            summaryNote = "Clear fluency; focus on past-tense storytelling & avoiding 'very' repetition.",
            timestampMs = now - 86_400_000L
        ),
        PracticeSessionEntity(
            module = "Reading",
            title = "Urban Microclimates (TFNG)",
            estimatedBand = 6.5,
            accuracyPercent = 75,
            durationMinutes = 10,
            mistakeCause = "Strategy",
            summaryNote = "3/4 accurate; reviewed False vs Not Given boundary.",
            timestampMs = now - 172_800_000L
        ),
        PracticeSessionEntity(
            module = "Writing",
            title = "Task 2: Digital Communication",
            estimatedBand = 6.0,
            accuracyPercent = 72,
            durationMinutes = 25,
            mistakeCause = "Grammar",
            summaryNote = "Strong thesis; revised subject-verb agreement and supporting example.",
            timestampMs = now - 259_200_000L
        )
    )
}
