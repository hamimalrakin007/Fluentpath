package com.example.data.reading

import com.example.data.model.IeltsTrack

enum class ReadingCategory(val label: String) {
    ALL("All"),
    NATURE_ECOLOGY("Nature & Ecology"),
    SCIENCE_TECH("Science & Tech"),
    SOCIETY_ECONOMY("Society & Economy"),
    MIND_LANGUAGE("Mind & Language"),
    HISTORY_CULTURE("History & Culture")
}

enum class ReadingQuestionKind {
    CHOICE,
    TEXT_INPUT
}

data class ReadingDataTable(
    val caption: String,
    val headers: List<String>,
    val rows: List<List<String>>
)

data class ReadingQuestionItem(
    val id: String,
    val number: Int,
    val groupTitle: String,
    val groupInstruction: String,
    val referenceBox: List<String> = emptyList(),
    val contextLead: String? = null,
    val typeLabel: String,
    val strategyTag: String,
    val kind: ReadingQuestionKind,
    val prompt: String,
    val options: List<String> = emptyList(),
    val correctIndex: Int = -1,
    val wordLimitHint: String? = null,
    val acceptedAnswers: List<String> = emptyList(),
    val evidenceQuote: String,
    val explanation: String
) {
    fun isTextAnswerCorrect(input: String): Boolean {
        val normalized = normalizeReadingAnswer(input)
        if (normalized.isEmpty()) return false
        return acceptedAnswers.any { normalizeReadingAnswer(it) == normalized }
    }

    val canonicalTextAnswer: String
        get() = acceptedAnswers.firstOrNull().orEmpty()
}

fun normalizeReadingAnswer(raw: String): String {
    return raw.trim()
        .lowercase()
        .replace(Regex("[\"'’`.,;:!?()\\[\\]]"), "")
        .replace("-", " ")
        .replace(Regex("\\s+"), " ")
        .trim()
}

data class AcademicReadingTest(
    val number: Int,
    val id: String,
    val title: String,
    val subtitle: String,
    val category: ReadingCategory,
    val track: IeltsTrack = IeltsTrack.ACADEMIC,
    val strategyFocus: String,
    val recommendedMinutes: Int = 18,
    val questionTypesPreview: String,
    val paragraphs: List<String>,
    val dataTable: ReadingDataTable? = null,
    val questions: List<ReadingQuestionItem>
)

object AcademicReadingCatalog {
    val allTests: List<AcademicReadingTest> by lazy {
        ReadingTests01To05 +
            ReadingTests06To10 +
            ReadingTests11To15 +
            ReadingTests16To20 +
            ReadingTests21To25 +
            ReadingTests26To30
    }

    fun estimateBand(correct: Int, total: Int): Double {
        if (total <= 0) return 5.0
        val ratio = correct.toDouble() / total.toDouble()
        return when {
            ratio >= 0.95 -> 9.0
            ratio >= 0.88 -> 8.5
            ratio >= 0.80 -> 8.0
            ratio >= 0.72 -> 7.5
            ratio >= 0.64 -> 7.0
            ratio >= 0.54 -> 6.5
            ratio >= 0.44 -> 6.0
            ratio >= 0.34 -> 5.5
            ratio >= 0.24 -> 5.0
            else -> 4.5
        }
    }
}
