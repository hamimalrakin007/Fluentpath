package com.example.data.listening

import com.example.data.model.IeltsTrack
import com.example.data.reading.normalizeReadingAnswer
import com.example.util.ExaminerAccent

enum class ListeningQuestionKind {
    CHOICE,
    TEXT_INPUT
}

data class ListeningQuestionItem(
    val id: String,
    val number: Int,
    val typeLabel: String,
    val kind: ListeningQuestionKind,
    val prompt: String,
    val options: List<String> = emptyList(),
    val correctIndex: Int = -1,
    val wordLimitHint: String? = null,
    val acceptedAnswers: List<String> = emptyList(),
    val audioCue: String,
    val distractorNote: String
) {
    fun isTextCorrect(raw: String): Boolean {
        val cleaned = normalizeReadingAnswer(raw)
        if (cleaned.isEmpty()) return false
        return acceptedAnswers.any { normalizeReadingAnswer(it) == cleaned }
    }

    val canonicalAnswer: String
        get() = if (kind == ListeningQuestionKind.CHOICE) {
            options.getOrNull(correctIndex).orEmpty()
        } else {
            acceptedAnswers.firstOrNull().orEmpty()
        }
}

data class ListeningDrillTest(
    val number: Int,
    val id: String,
    val track: IeltsTrack,
    val partLabel: String,
    val title: String,
    val subtitle: String,
    val topicTag: String,
    val recommendedAccent: ExaminerAccent,
    val distractorFocus: String,
    val script: String,
    val questions: List<ListeningQuestionItem>
)

object IeltsListeningCatalog {
    val academicDrills: List<ListeningDrillTest> by lazy {
        AcademicListening01To10 + AcademicListening11To20 + AcademicListening21To30
    }

    val generalDrills: List<ListeningDrillTest> by lazy {
        GeneralListening01To10 + GeneralListening11To20 + GeneralListening21To30
    }

    fun drillsForTrack(track: IeltsTrack): List<ListeningDrillTest> = when (track) {
        IeltsTrack.ACADEMIC -> academicDrills
        IeltsTrack.GENERAL_TRAINING -> generalDrills
    }

    fun estimateBand(correct: Int, total: Int): Double {
        if (total <= 0) return 5.0
        val ratio = correct.toDouble() / total.toDouble()
        return when {
            ratio >= 0.96 -> 9.0
            ratio >= 0.85 -> 8.5
            ratio >= 0.78 -> 8.0
            ratio >= 0.68 -> 7.5
            ratio >= 0.58 -> 7.0
            ratio >= 0.48 -> 6.5
            ratio >= 0.38 -> 6.0
            ratio >= 0.25 -> 5.5
            else -> 4.5
        }
    }
}
