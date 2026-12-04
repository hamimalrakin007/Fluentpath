package com.example.data.ai

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.abs
import kotlin.random.Random

data class WordFormEntry(
    val form: String,
    val partOfSpeech: String
)

data class DailyWordEntry(
    val dateKey: String,
    val word: String,
    val ipa: String,
    val partOfSpeech: String,
    val bandLevel: String,
    val definition: String,
    val contextExample: String,
    val collocationsCsv: String,
    val commonMistake: String,
    val memoryAnchor: String,
    val wordForms: List<WordFormEntry> = emptyList(),
    val category: String = "Daily Word"
)

fun todayDateKey(): String {
    return SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
}

fun todayDisplayDate(): String {
    return SimpleDateFormat("MMM d, yyyy", Locale.US).format(Date())
}

/**
 * Self-sufficient on-device Band 7.0–8.5 vocabulary selector.
 * Rotates deterministically by calendar date on launch and picks fresh, non-repeating
 * words instantaneously across diverse IELTS domains without network or AI dependencies.
 */
object DailyWordCatalog {

    val allWords: List<DailyWordEntry>
        get() = DailyWordBank.words

    private val wordFormsByLowercase: Map<String, List<WordFormEntry>> by lazy {
        DailyWordBank.words.associate { it.word.lowercase() to it.wordForms }
    }

    fun defaultWordForDate(dateKey: String = todayDateKey()): DailyWordEntry {
        val bank = DailyWordBank.words
        val hash = dateKey.fold(0) { acc, ch -> (acc * 31 + ch.code) and 0x7FFFFFFF }
        return bank[hash % bank.size].copy(dateKey = dateKey)
    }

    fun findWordForms(word: String): List<WordFormEntry> {
        return wordFormsByLowercase[word.trim().lowercase()].orEmpty()
    }

    /**
     * Picks the next word completely on-device:
     * 1. Excludes already-seen session words and learned SRS words.
     * 2. Prefers a different topic category than the current word for variety.
     * 3. Favors words close to the learner's target band while keeping natural randomness.
     * 4. Resets smoothly once the entire bank has been cycled so it never runs dry.
     */
    fun pickNextWord(
        dateKey: String = todayDateKey(),
        excludeWords: Set<String>,
        currentWord: String,
        lastCategory: String? = null,
        targetBand: Double = 7.5,
        random: Random = Random.Default
    ): DailyWordEntry {
        val bank = DailyWordBank.words
        val excludeLower = excludeWords.map { it.trim().lowercase() }.toSet()
        val currentLower = currentWord.trim().lowercase()

        val unseenPool = bank.filterNot {
            val lower = it.word.lowercase()
            lower in excludeLower || lower == currentLower
        }
        val activePool = unseenPool.ifEmpty {
            bank.filterNot { it.word.lowercase() == currentLower }.ifEmpty { bank }
        }

        val variedCategoryPool = if (!lastCategory.isNullOrBlank()) {
            activePool.filterNot { it.category.equals(lastCategory, ignoreCase = true) }
                .ifEmpty { activePool }
        } else {
            activePool
        }

        val bandMatchedPool = variedCategoryPool.filter { entry ->
            val numericBand = parseBandNumber(entry.bandLevel)
            numericBand != null && abs(numericBand - targetBand) <= 0.75
        }

        val finalPool = if (bandMatchedPool.isNotEmpty() && random.nextFloat() < 0.7f) {
            bandMatchedPool
        } else {
            variedCategoryPool
        }

        val chosen = finalPool[random.nextInt(finalPool.size)]
        return chosen.copy(dateKey = dateKey)
    }

    private fun parseBandNumber(label: String): Double? {
        return Regex("\\d+(?:\\.\\d+)?").find(label)?.value?.toDoubleOrNull()
    }
}
