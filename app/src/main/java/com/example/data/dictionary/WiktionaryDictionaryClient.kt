package com.example.data.dictionary

import android.util.Log
import android.util.LruCache
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

private const val TAG = "WiktionaryClient"
private const val USER_AGENT = "FluentPathAI/1.0 (Android IELTS Learning App; CC-BY-SA-4.0 Attribution)"

/**
 * Real-time client for English Wiktionary (upstream lexical source of Kaikki/Wiktextract)
 * combined with Wiktionary-derived phonetics & synonym endpoints:
 *
 * 1. Autocomplete suggestions: https://en.wiktionary.org/w/api.php?action=opensearch
 * 2. Full structured senses & examples: https://en.wiktionary.org/api/rest_v1/page/definition/{word}
 * 3. UK/US IPA, real MP3 pronunciation URLs, synonyms & antonyms: https://api.dictionaryapi.dev/api/v2/entries/en/{word}
 * 4. Bengali (বাংলা) translations directly from Wiktionary page translations section when present.
 */
object WiktionaryDictionaryClient {

    private val entryCache = LruCache<String, DictionaryEntry>(24)
    private val suggestionsCache = LruCache<String, List<String>>(32)

    suspend fun fetchSuggestions(query: String, limit: Int = 8): List<String> = withContext(Dispatchers.IO) {
        val trimmed = query.trim()
        if (trimmed.length < 2) return@withContext emptyList()
        val cacheKey = "${trimmed.lowercase()}|$limit"
        suggestionsCache.get(cacheKey)?.let { return@withContext it }

        val encoded = URLEncoder.encode(trimmed, "UTF-8")
        val url = "https://en.wiktionary.org/w/api.php?action=opensearch&search=$encoded&limit=$limit&namespace=0&format=json"
        val raw = httpGet(url, connectTimeoutMs = 5_000, readTimeoutMs = 6_000) ?: return@withContext emptyList()
        runCatching {
            val arr = JSONArray(raw)
            val suggestions = arr.optJSONArray(1) ?: return@runCatching emptyList()
            buildList {
                for (i in 0 until suggestions.length()) {
                    val word = suggestions.optString(i).trim()
                    // Prefer clean English headwords without wiki namespaces
                    if (word.isNotBlank() && !word.contains(':') && word.length <= 42) {
                        add(word)
                    }
                }
            }
        }.getOrDefault(emptyList()).also { result ->
            if (result.isNotEmpty()) {
                suggestionsCache.put(cacheKey, result)
            }
        }
    }

    private val CLEAN_ENGLISH_HEADWORD_REGEX = Regex("^[a-z]{4,15}$")

    /**
     * Picks a genuinely random modern English dictionary headword directly from English Wiktionary
     * (using Special:RandomInCategory/English_terms_with_audio_pronunciation so returned words
     * are real, pronounceable English lemmas rather than foreign-language or obscure entries).
     */
    suspend fun fetchRandomEnglishWordTitle(excludeLowercase: Set<String> = emptySet()): String? =
        withContext(Dispatchers.IO) {
            val randomUrl = "https://en.wiktionary.org/wiki/Special:RandomInCategory/English_terms_with_audio_pronunciation"
            repeat(4) {
                val conn = (URL(randomUrl).openConnection() as HttpURLConnection).apply {
                    requestMethod = "GET"
                    connectTimeout = 4_500
                    readTimeout = 4_500
                    instanceFollowRedirects = false
                    setRequestProperty("User-Agent", USER_AGENT)
                }
                try {
                    val code = conn.responseCode
                    val location = conn.getHeaderField("Location").orEmpty()
                    if (code in 300..399 && location.contains("/wiki/")) {
                        val rawTitle = location.substringAfter("/wiki/").substringBefore('#').substringBefore('?')
                        val decoded = runCatching { java.net.URLDecoder.decode(rawTitle, "UTF-8") }
                            .getOrDefault(rawTitle)
                            .replace('_', ' ')
                            .trim()
                        val lower = decoded.lowercase()
                        if (
                            CLEAN_ENGLISH_HEADWORD_REGEX.matches(lower) &&
                            lower !in excludeLowercase
                        ) {
                            return@withContext lower
                        }
                    }
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    Log.w(TAG, "Random Wiktionary category lookup attempt failed: ${e.message}")
                    return@withContext null
                } finally {
                    conn.disconnect()
                }
            }
            null
        }

    suspend fun lookupWord(rawWord: String): DictionaryEntry? = withContext(Dispatchers.IO) {
        val cleanWord = rawWord.trim().replace(Regex("\\s+"), " ")
        if (cleanWord.isBlank()) return@withContext null
        val normalized = cleanWord.lowercase()
        entryCache.get(normalized)?.let { return@withContext it }

        coroutineScope {
            val wiktionaryDeferred = async { fetchWiktionaryDefinitions(normalized) }
            val phoneticsDeferred = async { fetchDictionaryApiEnrichment(normalized) }
            val bengaliDeferred = async { fetchWiktionaryBengaliTranslations(normalized) }

            val wikiSections = wiktionaryDeferred.await()
            val dictApiData = phoneticsDeferred.await()
            val wikiBengali = bengaliDeferred.await()

            val mergedSections = mergeSections(wikiSections, dictApiData?.sections.orEmpty())
            if (mergedSections.isEmpty()) {
                return@coroutineScope null
            }

            val allSynonyms = buildSet {
                dictApiData?.synonyms?.forEach { add(it) }
                mergedSections.forEach { sec ->
                    sec.senses.forEach { s -> s.synonyms.forEach { add(it) } }
                }
            }.filter { !it.equals(cleanWord, ignoreCase = true) }.take(12)

            val allAntonyms = buildSet {
                dictApiData?.antonyms?.forEach { add(it) }
                mergedSections.forEach { sec ->
                    sec.senses.forEach { s -> s.antonyms.forEach { add(it) } }
                }
            }.filter { !it.equals(cleanWord, ignoreCase = true) }.take(8)

            val displayWord = dictApiData?.word?.takeIf { it.isNotBlank() } ?: cleanWord
            val encodedWikiTitle = URLEncoder.encode(displayWord.replace(' ', '_'), "UTF-8")

            val entry = DictionaryEntry(
                word = displayWord,
                normalizedWord = normalized,
                sections = mergedSections,
                pronunciations = dictApiData?.pronunciations.orEmpty(),
                synonyms = allSynonyms,
                antonyms = allAntonyms,
                bengaliTranslations = wikiBengali,
                etymology = dictApiData?.origin,
                sourceUrl = "https://en.wiktionary.org/wiki/$encodedWikiTitle",
                sourceName = "English Wiktionary (Kaikki / Wiktextract schema)",
                licenseName = "CC BY-SA 4.0",
                isFromOfflineCache = false
            )
            entryCache.put(normalized, entry)
            entry
        }
    }

    private fun fetchWiktionaryDefinitions(word: String): List<DictionaryPartOfSpeechSection> {
        val encoded = URLEncoder.encode(word.replace(' ', '_'), "UTF-8")
        val url = "https://en.wiktionary.org/api/rest_v1/page/definition/$encoded"
        val body = httpGet(url, connectTimeoutMs = 8_000, readTimeoutMs = 10_000) ?: return emptyList()
        return runCatching {
            val root = JSONObject(body)
            val enArr = root.optJSONArray("en") ?: return@runCatching emptyList()
            buildList {
                for (i in 0 until enArr.length()) {
                    val secObj = enArr.optJSONObject(i) ?: continue
                    val pos = secObj.optString("partOfSpeech", "word").trim()
                    val defsArr = secObj.optJSONArray("definitions") ?: continue
                    val senses = buildList {
                        for (j in 0 until defsArr.length()) {
                            val dObj = defsArr.optJSONObject(j) ?: continue
                            val meaning = cleanHtml(dObj.optString("definition", ""))
                            if (meaning.isBlank()) continue

                            val examples = mutableListOf<String>()
                            val parsedEx = dObj.optJSONArray("parsedExamples")
                            if (parsedEx != null) {
                                for (k in 0 until parsedEx.length()) {
                                    val exText = cleanHtml(parsedEx.optJSONObject(k)?.optString("example", "").orEmpty())
                                    if (exText.isNotBlank()) examples.add(exText)
                                }
                            }
                            if (examples.isEmpty()) {
                                val rawEx = dObj.optJSONArray("examples")
                                if (rawEx != null) {
                                    for (k in 0 until rawEx.length()) {
                                        val exText = cleanHtml(rawEx.optString(k, ""))
                                        if (exText.isNotBlank()) examples.add(exText)
                                    }
                                }
                            }
                            add(DictionarySense(meaning = meaning, examples = examples.take(3)))
                        }
                    }
                    if (senses.isNotEmpty()) {
                        add(DictionaryPartOfSpeechSection(partOfSpeech = pos, senses = senses.take(8)))
                    }
                }
            }
        }.getOrElse { e ->
            if (e is CancellationException) throw e
            Log.w(TAG, "Failed parsing Wiktionary definitions for $word: ${e.message}")
            emptyList()
        }
    }

    private data class DictApiPayload(
        val word: String,
        val origin: String?,
        val pronunciations: List<DictionaryPronunciation>,
        val sections: List<DictionaryPartOfSpeechSection>,
        val synonyms: List<String>,
        val antonyms: List<String>
    )

    private fun fetchDictionaryApiEnrichment(word: String): DictApiPayload? {
        val encoded = URLEncoder.encode(word, "UTF-8").replace("+", "%20")
        val url = "https://api.dictionaryapi.dev/api/v2/entries/en/$encoded"
        val body = httpGet(url, connectTimeoutMs = 7_000, readTimeoutMs = 9_000) ?: return null
        return runCatching {
            val arr = JSONArray(body)
            if (arr.length() == 0) return@runCatching null

            var headword = word
            var origin: String? = null
            val pronunciations = mutableListOf<DictionaryPronunciation>()
            val seenPronKeys = mutableSetOf<String>()
            val sections = mutableListOf<DictionaryPartOfSpeechSection>()
            val synonyms = linkedSetOf<String>()
            val antonyms = linkedSetOf<String>()

            for (eIdx in 0 until arr.length()) {
                val entryObj = arr.optJSONObject(eIdx) ?: continue
                if (eIdx == 0) {
                    headword = entryObj.optString("word", word).ifBlank { word }
                    origin = entryObj.optString("origin").takeIf { it.isNotBlank() }
                }

                val phonetics = entryObj.optJSONArray("phonetics")
                if (phonetics != null) {
                    for (pIdx in 0 until phonetics.length()) {
                        val pObj = phonetics.optJSONObject(pIdx) ?: continue
                        val ipa = pObj.optString("text", "").trim()
                        val audio = pObj.optString("audio", "").trim().takeIf { it.startsWith("http") }
                        if (ipa.isBlank() && audio == null) continue
                        val accent = detectAccent(audio)
                        val key = "$accent|$ipa|${audio.orEmpty()}"
                        if (seenPronKeys.add(key)) {
                            pronunciations.add(DictionaryPronunciation(ipa = ipa, accent = accent, audioUrl = audio))
                        }
                    }
                }
                val topPhonetic = entryObj.optString("phonetic", "").trim()
                if (topPhonetic.isNotBlank() && pronunciations.none { it.ipa == topPhonetic }) {
                    pronunciations.add(DictionaryPronunciation(ipa = topPhonetic, accent = "General", audioUrl = null))
                }

                val meanings = entryObj.optJSONArray("meanings") ?: continue
                for (mIdx in 0 until meanings.length()) {
                    val mObj = meanings.optJSONObject(mIdx) ?: continue
                    val pos = mObj.optString("partOfSpeech", "word").replaceFirstChar { it.uppercase() }
                    mObj.optJSONArray("synonyms")?.let { sArr ->
                        for (k in 0 until sArr.length()) sArr.optString(k).trim().takeIf { it.isNotBlank() }?.let { synonyms.add(it) }
                    }
                    mObj.optJSONArray("antonyms")?.let { aArr ->
                        for (k in 0 until aArr.length()) aArr.optString(k).trim().takeIf { it.isNotBlank() }?.let { antonyms.add(it) }
                    }

                    val defs = mObj.optJSONArray("definitions") ?: continue
                    val senses = buildList {
                        for (dIdx in 0 until defs.length()) {
                            val dObj = defs.optJSONObject(dIdx) ?: continue
                            val meaning = dObj.optString("definition", "").trim()
                            if (meaning.isBlank()) continue
                            val ex = dObj.optString("example", "").trim().takeIf { it.isNotBlank() }
                            val dSyn = mutableListOf<String>()
                            dObj.optJSONArray("synonyms")?.let { sArr ->
                                for (k in 0 until sArr.length()) {
                                    val v = sArr.optString(k).trim()
                                    if (v.isNotBlank()) {
                                        dSyn.add(v)
                                        synonyms.add(v)
                                    }
                                }
                            }
                            val dAnt = mutableListOf<String>()
                            dObj.optJSONArray("antonyms")?.let { aArr ->
                                for (k in 0 until aArr.length()) {
                                    val v = aArr.optString(k).trim()
                                    if (v.isNotBlank()) {
                                        dAnt.add(v)
                                        antonyms.add(v)
                                    }
                                }
                            }
                            add(
                                DictionarySense(
                                    meaning = meaning,
                                    examples = listOfNotNull(ex),
                                    synonyms = dSyn.take(6),
                                    antonyms = dAnt.take(4)
                                )
                            )
                        }
                    }
                    if (senses.isNotEmpty()) {
                        sections.add(DictionaryPartOfSpeechSection(partOfSpeech = pos, senses = senses.take(8)))
                    }
                }
            }

            // Sort pronunciations so British & American with audio appear first
            val sortedPron = pronunciations.sortedWith(
                compareByDescending<DictionaryPronunciation> { it.audioUrl != null }
                    .thenBy {
                        when (it.accent) {
                            "British" -> 0
                            "American" -> 1
                            else -> 2
                        }
                    }
            ).take(4)

            DictApiPayload(
                word = headword,
                origin = origin,
                pronunciations = sortedPron,
                sections = sections,
                synonyms = synonyms.toList(),
                antonyms = antonyms.toList()
            )
        }.getOrElse { e ->
            if (e is CancellationException) throw e
            Log.w(TAG, "DictionaryAPI enrichment unavailable for $word: ${e.message}")
            null
        }
    }

    /**
     * Extracts real Bengali (bn) translations directly from the English Wiktionary page wikitext
     * (looking for standard Wiktextract/Wiktionary {{t|bn|...}} and {{t+|bn|...}} templates).
     */
    private fun fetchWiktionaryBengaliTranslations(word: String): List<String> {
        val encoded = URLEncoder.encode(word.replace(' ', '_'), "UTF-8")
        val url = "https://en.wiktionary.org/w/api.php?action=query&titles=$encoded&prop=revisions&rvprop=content&rvslots=main&format=json&formatversion=2"
        val body = httpGet(url, connectTimeoutMs = 6_000, readTimeoutMs = 8_000) ?: return emptyList()
        return runCatching {
            val root = JSONObject(body)
            val pages = root.optJSONObject("query")?.optJSONArray("pages") ?: return@runCatching emptyList()
            val page = pages.optJSONObject(0) ?: return@runCatching emptyList()
            if (page.optBoolean("missing", false)) return@runCatching emptyList()
            val wikitext = page.optJSONArray("revisions")
                ?.optJSONObject(0)
                ?.optJSONObject("slots")
                ?.optJSONObject("main")
                ?.optString("content")
                .orEmpty()
            if (wikitext.isBlank()) return@runCatching emptyList()

            val regex = Regex("""\{\{t\+?\s*\|\s*bn\s*\|\s*([^|}\n]+)""")
            regex.findAll(wikitext)
                .map { it.groupValues[1].trim() }
                .filter { it.isNotBlank() && it.length <= 40 && !it.startsWith("alt=") }
                .distinct()
                .take(6)
                .toList()
        }.getOrDefault(emptyList())
    }

    private fun mergeSections(
        wiktionarySections: List<DictionaryPartOfSpeechSection>,
        fallbackSections: List<DictionaryPartOfSpeechSection>
    ): List<DictionaryPartOfSpeechSection> {
        if (wiktionarySections.isEmpty()) return fallbackSections
        if (fallbackSections.isEmpty()) return wiktionarySections

        // Prefer English Wiktionary sections as primary lexical authority and enrich missing examples/synonyms
        val fallbackByPos = fallbackSections.groupBy { it.partOfSpeech.lowercase() }
        return wiktionarySections.map { wikiSec ->
            val extra = fallbackByPos[wikiSec.partOfSpeech.lowercase()].orEmpty()
            val extraExamples = extra.flatMap { it.senses }.flatMap { it.examples }
            val enrichedSenses = wikiSec.senses.mapIndexed { idx, sense ->
                if (sense.examples.isEmpty() && idx < extraExamples.size) {
                    sense.copy(examples = listOf(extraExamples[idx]))
                } else {
                    sense
                }
            }
            wikiSec.copy(senses = enrichedSenses)
        }
    }

    private fun detectAccent(audioUrl: String?): String {
        val lower = audioUrl.orEmpty().lowercase()
        return when {
            "-uk." in lower || "_uk" in lower || "-gb." in lower || "en-uk" in lower -> "British"
            "-us." in lower || "_us" in lower || "en-us" in lower -> "American"
            "-au." in lower || "_au" in lower -> "Australian"
            else -> "General"
        }
    }

    private fun cleanHtml(raw: String): String {
        if (raw.isBlank()) return ""
        return raw
            .replace(Regex("<[^>]+>"), "")
            .replace("&nbsp;", " ")
            .replace("&amp;", "&")
            .replace("&quot;", "\"")
            .replace("&#39;", "'")
            .replace("&lt;", "<")
            .replace("&gt;", ">")
            .replace(Regex("\\s+"), " ")
            .trim()
    }

    private fun httpGet(urlString: String, connectTimeoutMs: Int, readTimeoutMs: Int): String? {
        val conn = (URL(urlString).openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            connectTimeout = connectTimeoutMs
            readTimeout = readTimeoutMs
            instanceFollowRedirects = true
            setRequestProperty("User-Agent", USER_AGENT)
            setRequestProperty("Accept", "application/json")
        }
        return try {
            val code = conn.responseCode
            if (code !in 200..299) {
                null
            } else {
                conn.inputStream.bufferedReader(Charsets.UTF_8).use { it.readText() }
            }
        } catch (e: Exception) {
            Log.w(TAG, "GET failed for $urlString: ${e.message}")
            null
        } finally {
            conn.disconnect()
        }
    }
}
