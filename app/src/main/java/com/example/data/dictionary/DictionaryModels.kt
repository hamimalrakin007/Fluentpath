package com.example.data.dictionary

import org.json.JSONArray
import org.json.JSONObject

data class DictionaryPronunciation(
    val ipa: String,
    val accent: String, // "British", "American", or "General"
    val audioUrl: String? = null
)

data class DictionarySense(
    val meaning: String,
    val examples: List<String> = emptyList(),
    val synonyms: List<String> = emptyList(),
    val antonyms: List<String> = emptyList()
)

data class DictionaryPartOfSpeechSection(
    val partOfSpeech: String,
    val senses: List<DictionarySense>
)

data class DictionaryEntry(
    val word: String,
    val normalizedWord: String,
    val sections: List<DictionaryPartOfSpeechSection>,
    val pronunciations: List<DictionaryPronunciation>,
    val synonyms: List<String>,
    val antonyms: List<String>,
    val bengaliTranslations: List<String>,
    val etymology: String? = null,
    val sourceUrl: String,
    val sourceName: String = "English Wiktionary",
    val licenseName: String = "CC BY-SA 4.0",
    val isFromOfflineCache: Boolean = false
) {
    val primaryPartOfSpeech: String
        get() = sections.firstOrNull()?.partOfSpeech ?: "word"

    val primaryIpa: String
        get() = pronunciations.firstOrNull { it.ipa.isNotBlank() }?.ipa ?: "/${word.lowercase()}/"

    val primaryDefinition: String
        get() = sections.firstOrNull()?.senses?.firstOrNull()?.meaning.orEmpty()

    val primaryExample: String
        get() = sections.asSequence()
            .flatMap { it.senses.asSequence() }
            .flatMap { it.examples.asSequence() }
            .firstOrNull { it.isNotBlank() }
            .orEmpty()

    fun toJsonString(): String {
        val root = JSONObject()
        root.put("word", word)
        root.put("normalizedWord", normalizedWord)
        root.put("sourceUrl", sourceUrl)
        root.put("sourceName", sourceName)
        root.put("licenseName", licenseName)
        if (!etymology.isNullOrBlank()) root.put("etymology", etymology)

        val sectionsArr = JSONArray()
        sections.forEach { sec ->
            val secObj = JSONObject()
            secObj.put("partOfSpeech", sec.partOfSpeech)
            val sensesArr = JSONArray()
            sec.senses.forEach { sense ->
                val sObj = JSONObject()
                sObj.put("meaning", sense.meaning)
                sObj.put("examples", JSONArray(sense.examples))
                sObj.put("synonyms", JSONArray(sense.synonyms))
                sObj.put("antonyms", JSONArray(sense.antonyms))
                sensesArr.put(sObj)
            }
            secObj.put("senses", sensesArr)
            sectionsArr.put(secObj)
        }
        root.put("sections", sectionsArr)

        val pronArr = JSONArray()
        pronunciations.forEach { p ->
            val pObj = JSONObject()
            pObj.put("ipa", p.ipa)
            pObj.put("accent", p.accent)
            if (!p.audioUrl.isNullOrBlank()) pObj.put("audioUrl", p.audioUrl)
            pronArr.put(pObj)
        }
        root.put("pronunciations", pronArr)

        root.put("synonyms", JSONArray(synonyms))
        root.put("antonyms", JSONArray(antonyms))
        root.put("bengaliTranslations", JSONArray(bengaliTranslations))
        return root.toString()
    }

    companion object {
        fun fromJsonString(raw: String, fromCache: Boolean = true): DictionaryEntry? {
            return runCatching {
                val root = JSONObject(raw)
                val word = root.optString("word").takeIf { it.isNotBlank() } ?: return null
                val normalized = root.optString("normalizedWord", word.lowercase())
                val sections = mutableListOf<DictionaryPartOfSpeechSection>()
                val secArr = root.optJSONArray("sections") ?: JSONArray()
                for (i in 0 until secArr.length()) {
                    val secObj = secArr.optJSONObject(i) ?: continue
                    val pos = secObj.optString("partOfSpeech", "word")
                    val senses = mutableListOf<DictionarySense>()
                    val sArr = secObj.optJSONArray("senses") ?: JSONArray()
                    for (j in 0 until sArr.length()) {
                        val sObj = sArr.optJSONObject(j) ?: continue
                        val meaning = sObj.optString("meaning").trim()
                        if (meaning.isBlank()) continue
                        senses.add(
                            DictionarySense(
                                meaning = meaning,
                                examples = sObj.optJSONArray("examples").toStringList(),
                                synonyms = sObj.optJSONArray("synonyms").toStringList(),
                                antonyms = sObj.optJSONArray("antonyms").toStringList()
                            )
                        )
                    }
                    if (senses.isNotEmpty()) {
                        sections.add(DictionaryPartOfSpeechSection(pos, senses))
                    }
                }

                val pronunciations = mutableListOf<DictionaryPronunciation>()
                val pArr = root.optJSONArray("pronunciations") ?: JSONArray()
                for (i in 0 until pArr.length()) {
                    val pObj = pArr.optJSONObject(i) ?: continue
                    val ipa = pObj.optString("ipa").trim()
                    val audio = pObj.optString("audioUrl").takeIf { it.isNotBlank() }
                    if (ipa.isNotBlank() || audio != null) {
                        pronunciations.add(
                            DictionaryPronunciation(
                                ipa = ipa,
                                accent = pObj.optString("accent", "General"),
                                audioUrl = audio
                            )
                        )
                    }
                }

                DictionaryEntry(
                    word = word,
                    normalizedWord = normalized,
                    sections = sections,
                    pronunciations = pronunciations,
                    synonyms = root.optJSONArray("synonyms").toStringList(),
                    antonyms = root.optJSONArray("antonyms").toStringList(),
                    bengaliTranslations = root.optJSONArray("bengaliTranslations").toStringList(),
                    etymology = root.optString("etymology").takeIf { it.isNotBlank() },
                    sourceUrl = root.optString("sourceUrl", "https://en.wiktionary.org/wiki/$normalized"),
                    sourceName = root.optString("sourceName", "English Wiktionary"),
                    licenseName = root.optString("licenseName", "CC BY-SA 4.0"),
                    isFromOfflineCache = fromCache
                )
            }.getOrNull()
        }

        private fun JSONArray?.toStringList(): List<String> {
            if (this == null) return emptyList()
            return buildList {
                for (i in 0 until length()) {
                    val item = optString(i).trim()
                    if (item.isNotBlank()) add(item)
                }
            }
        }
    }
}

/**
 * AI-generated educational enrichment layer built strictly ON TOP of Wiktionary/Kaikki lexical data
 * (never presented as authoritative Wiktionary metadata).
 */
data class DictionaryAiEnrichment(
    val word: String,
    val senseSummary: String,
    val simpleEnglishMeaning: String,
    val bengaliMeaning: String,
    val bengaliUsageNote: String,
    val ieltsTopicHint: String,
    val collocations: List<String>,
    val commonMistake: String,
    val practicePrompt: String,
    val fillInTheBlankPrompt: String
)

data class DictionaryPracticeFeedback(
    val isAccurate: Boolean,
    val naturalRewrite: String,
    val feedbackNote: String,
    val bengaliTip: String
)

object CuratedIeltsHeadwords {
    val quickPicks = listOf(
        "mitigate",
        "ubiquitous",
        "exacerbate",
        "pragmatic",
        "resilient",
        "ephemeral",
        "catalyst",
        "disparity",
        "substantiate",
        "alleviate",
        "meticulous",
        "serendipity",
        "proliferate",
        "viable",
        "unprecedented",
        "ambiguous",
        "cohesive",
        "detrimental"
    )

    val randomDiscoveryPool = (quickPicks + listOf(
        "eloquent",
        "luminous",
        "labyrinth",
        "compassion",
        "equilibrium",
        "fortitude",
        "momentum",
        "sanctuary",
        "synergy",
        "tenacious",
        "versatile",
        "ambition",
        "harmony",
        "horizon",
        "insight",
        "legacy",
        "navigate",
        "nurture",
        "paradox",
        "pioneer",
        "radiant",
        "spectrum",
        "threshold",
        "velocity",
        "zenith",
        "brevity",
        "candor",
        "clarity",
        "diligent",
        "empathy",
        "flourish",
        "gratitude",
        "integrity",
        "lucid",
        "melody",
        "nuance",
        "optimism",
        "persevere",
        "quench",
        "refuge",
        "solitude",
        "tactile",
        "uplift",
        "vigorous",
        "whimsical",
        "beacon",
        "blueprint",
        "cascade",
        "compass",
        "confluence",
        "crescent",
        "eclipse",
        "embark",
        "enigma",
        "fulcrum",
        "harbor",
        "ignite",
        "keystone",
        "lantern",
        "oasis",
        "prism",
        "summit",
        "tapestry",
        "vanguard"
    )).distinct()
}
