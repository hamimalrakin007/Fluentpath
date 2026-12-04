package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "learner_profile")
data class LearnerProfileEntity(
    @PrimaryKey val id: Int = 1,
    val name: String = "Learner",
    val isOnboardingComplete: Boolean = false,
    val proficiencyLevel: String = "INTERMEDIATE",
    val ieltsTrack: String = "ACADEMIC",
    val targetOverallBand: Double = 7.5,
    val targetSpeakingBand: Double = 7.5,
    val targetWritingBand: Double = 7.0,
    val targetReadingBand: Double = 7.5,
    val targetListeningBand: Double = 7.5,
    val examDateLabel: String = "In 12 weeks",
    val dailyStudyMinutes: Int = 30,
    val explanationLanguage: String = "English",
    val teachingMode: String = "BALANCED_COACH",
    val skillTreeLevel: Int = 2,
    val recentSuccessRate: Float = 0.78f,
    val currentStreakDays: Int = 3,
    val totalMinutesStudied: Int = 95,
    val confidenceRating: Int = 3, // 1..5 metacognition reflection
    val estSpeakingBand: Double = 6.5,
    val estWritingBand: Double = 6.0,
    val estReadingBand: Double = 6.5,
    val estListeningBand: Double = 6.5
) {
    val estimatedOverallBand: Double
        get() {
            val avg = (estSpeakingBand + estWritingBand + estReadingBand + estListeningBand) / 4.0
            return (Math.round(avg * 2.0) / 2.0)
        }
}

@Entity(tableName = "vocab_cards")
data class VocabCardEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val word: String,
    val ipa: String,
    val partOfSpeech: String,
    val definition: String,
    val contextExample: String,
    val collocationsCsv: String,
    val commonMistake: String,
    val category: String, // "Academic", "Topic-Specific", "Phrasal Verb", "Personal Mistake"
    val stage: String = "RECOGNITION",
    val intervalDays: Int = 1,
    val easeFactor: Float = 2.5f,
    val nextReviewEpochMs: Long = System.currentTimeMillis(),
    val reviewCount: Int = 0,
    val lapses: Int = 0
)

@Entity(tableName = "weakness_records")
data class WeaknessRecordEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val skillDomain: String, // "Speaking", "Writing", "Reading", "Listening", "Grammar"
    val category: String,
    val exampleMistake: String,
    val correction: String,
    val ruleExplanation: String,
    val occurrences: Int = 1,
    val masteryPercent: Int = 35,
    val nextReviewEpochMs: Long = System.currentTimeMillis(),
    val lastPracticedEpochMs: Long = System.currentTimeMillis()
)

@Entity(tableName = "practice_sessions")
data class PracticeSessionEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val module: String, // "Speaking", "Writing", "Reading", "Listening", "Vocabulary", "Grammar", "Roleplay"
    val title: String,
    val estimatedBand: Double?,
    val accuracyPercent: Int,
    val durationMinutes: Int,
    val mistakeCause: String? = null, // "Comprehension", "Vocabulary", "Inference", "Strategy", "Time Pressure"
    val summaryNote: String,
    val timestampMs: Long = System.currentTimeMillis()
)

@Entity(tableName = "writing_drafts")
data class WritingDraftEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val promptId: String,
    val taskType: String,
    val promptTitle: String,
    val planNotes: String,
    val originalDraft: String,
    val revisedDraft: String,
    val wordCount: Int,
    val estimatedBand: Double,
    val feedbackSummary: String,
    val updatedAtMs: Long = System.currentTimeMillis()
)

@Entity(tableName = "dictionary_cache")
data class DictionaryCacheEntity(
    @PrimaryKey val normalizedWord: String,
    val word: String,
    val partOfSpeech: String,
    val ipa: String,
    val primaryMeaning: String,
    val bengaliSummary: String,
    val entryJson: String,
    val sourceUrl: String,
    val cachedAtMs: Long = System.currentTimeMillis()
)

