package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.BookmarkAdd
import androidx.compose.material.icons.rounded.BookmarkAdded
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.OfflinePin
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.example.data.dictionary.CuratedIeltsHeadwords
import com.example.data.dictionary.DictionaryEntry
import com.example.data.local.DictionaryCacheEntity
import com.example.data.local.VocabCardEntity
import com.example.ui.SmartDictionaryUiState
import com.example.ui.components.AiErrorBanner
import com.example.ui.components.EditorialSectionHeader
import com.example.ui.theme.ForestGreen
import com.example.ui.theme.ForestGreenBright
import com.example.ui.theme.ForestGreenDeep
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.MasteryEmerald
import com.example.ui.theme.OxfordTeal
import com.example.ui.theme.OxfordTealBright
import com.example.ui.theme.OxfordTealDeep
import com.example.ui.theme.SlateIndigo
import com.example.ui.theme.TerracottaAccent
import com.example.ui.theme.WarmGold
import com.example.util.DictionaryAudioPlayer
import com.example.util.ExaminerAccent
import com.example.util.TtsSpeaker

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SmartDictionaryContent(
    state: SmartDictionaryUiState,
    cachedEntries: List<DictionaryCacheEntity>,
    vocabCards: List<VocabCardEntity>,
    ttsSpeaker: TtsSpeaker,
    onQueryChange: (String) -> Unit,
    onLookupWord: (String, Boolean) -> Unit,
    onLookupRandom: () -> Unit,
    onSelectSense: (Int, Int) -> Unit,
    onRequestAiEnrichment: () -> Unit,
    onPracticeInputChange: (String) -> Unit,
    onSubmitPractice: () -> Unit,
    onSaveToVocabulary: () -> Unit,
    onPracticeInSpeakingLab: () -> Unit,
    onOpenReviewQueue: (() -> Unit)? = null
) {
    val context = LocalContext.current
    val keyboard = LocalSoftwareKeyboardController.current
    val audioPlayer = remember { DictionaryAudioPlayer() }
    DisposableEffect(Unit) {
        onDispose { audioPlayer.stop() }
    }

    val now = System.currentTimeMillis()
    val learnedWordsByKey = remember(vocabCards, now) {
        vocabCards
            .filter { it.nextReviewEpochMs > now }
            .associateBy { it.word.lowercase() }
    }
    val needsReviewKeys = remember(vocabCards, now) {
        vocabCards
            .filter { it.nextReviewEpochMs <= now }
            .map { it.word.lowercase() }
            .toSet()
    }

    val activeEntry = state.entry
    val matchedLearnedCard = remember(activeEntry?.normalizedWord, learnedWordsByKey) {
        activeEntry?.let { learnedWordsByKey[it.normalizedWord] }
    }
    val isInNeedsReview = remember(activeEntry?.normalizedWord, needsReviewKeys) {
        activeEntry != null && activeEntry.normalizedWord in needsReviewKeys
    }
    val unlearnedQuickPicks = remember(learnedWordsByKey) {
        CuratedIeltsHeadwords.quickPicks.filterNot { it in learnedWordsByKey }.take(10)
    }
    val visibleOfflineEntries = remember(cachedEntries, learnedWordsByKey) {
        cachedEntries.filterNot { it.normalizedWord in learnedWordsByKey }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            EditorialSectionHeader(
                title = "Smart Dictionary",
                subtitle = "English Wiktionary lexical engine · IPA, বাংলা & offline cache",
                actionLabel = "Random Word",
                onActionClick = onLookupRandom
            )
        }

        // 1. Search Input + Live Wiktionary OpenSearch Autocomplete
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = state.query,
                    onValueChange = onQueryChange,
                    placeholder = { Text("Search any English word (e.g. mitigate)...") },
                    singleLine = true,
                    leadingIcon = {
                        Icon(Icons.Rounded.Search, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    },
                    trailingIcon = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            if (state.query.isNotEmpty()) {
                                IconButton(
                                    onClick = { onQueryChange("") },
                                    modifier = Modifier.testTag("dict_clear_query")
                                ) {
                                    Icon(Icons.Rounded.Clear, contentDescription = "Clear search")
                                }
                            }
                            IconButton(
                                onClick = {
                                    keyboard?.hide()
                                    onLookupWord(state.query, false)
                                },
                                enabled = state.query.isNotBlank() && !state.isSearching,
                                modifier = Modifier.testTag("dict_search_submit")
                            ) {
                                if (state.isSearching) {
                                    CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                                } else {
                                    Icon(
                                        Icons.Rounded.MenuBook,
                                        contentDescription = "Look up word",
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }
                    },
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardActions = KeyboardActions(
                        onSearch = {
                            keyboard?.hide()
                            onLookupWord(state.query, false)
                        }
                    ),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("dict_search_input")
                )

                // Live autocomplete suggestion list (learned words highlighted in forest green when searched)
                AnimatedVisibility(visible = state.suggestions.isNotEmpty()) {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        shadowElevation = 4.dp,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column {
                            state.suggestions.forEachIndexed { idx, suggestion ->
                                val isLearnedSuggestion = suggestion.lowercase() in learnedWordsByKey
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(
                                            if (isLearnedSuggestion) ForestGreen.copy(alpha = 0.14f) else Color.Transparent
                                        )
                                        .clickable {
                                            keyboard?.hide()
                                            onLookupWord(suggestion, false)
                                        }
                                        .padding(horizontal = 14.dp, vertical = 12.dp)
                                        .testTag("dict_suggestion_$idx"),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Icon(
                                        imageVector = if (isLearnedSuggestion) Icons.Rounded.CheckCircle else Icons.Rounded.Search,
                                        contentDescription = null,
                                        tint = if (isLearnedSuggestion) ForestGreen else MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = suggestion,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = if (isLearnedSuggestion) ForestGreen else MaterialTheme.colorScheme.onSurface,
                                        fontWeight = if (isLearnedSuggestion) FontWeight.Bold else FontWeight.Medium,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (isLearnedSuggestion) {
                                        Surface(
                                            shape = CircleShape,
                                            color = ForestGreen
                                        ) {
                                            Text(
                                                text = "Learned",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = Color.White,
                                                fontWeight = FontWeight.Bold,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                            )
                                        }
                                    }
                                }
                                if (idx < state.suggestions.lastIndex) {
                                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                                }
                            }
                        }
                    }
                }

                // Quick IELTS academic word pills (learned words excluded; only shown if searched)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        Surface(
                            shape = CircleShape,
                            color = WarmGold.copy(alpha = 0.16f),
                            border = BorderStroke(1.dp, WarmGold.copy(alpha = 0.45f)),
                            modifier = Modifier
                                .clip(CircleShape)
                                .clickable { onLookupRandom() }
                                .testTag("dict_random_chip")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Icon(Icons.Rounded.Shuffle, contentDescription = null, tint = WarmGold, modifier = Modifier.size(14.dp))
                                Text("Surprise Me", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                    items(unlearnedQuickPicks) { quickWord ->
                        val isSelected = activeEntry?.normalizedWord == quickWord
                        FilterChip(
                            selected = isSelected,
                            onClick = {
                                keyboard?.hide()
                                onLookupWord(quickWord, false)
                            },
                            label = { Text(quickWord.replaceFirstChar { it.uppercase() }) },
                            modifier = Modifier.testTag("dict_quick_$quickWord")
                        )
                    }
                }
            }
        }

        if (state.searchError != null) {
            item { AiErrorBanner(message = state.searchError) }
        }

        if (state.isSearching && activeEntry == null) {
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow
                ) {
                    Row(
                        modifier = Modifier.padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        CircularProgressIndicator(modifier = Modifier.size(26.dp), strokeWidth = 2.6.dp)
                        Column {
                            Text("Searching English Wiktionary...", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text(
                                "Loading definitions, UK/US IPA, synonyms & Bengali translations",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        // 2. Full Structured Dictionary Entry Card
        if (activeEntry != null) {
            item {
                DictionaryEntryHeroCard(
                    entry = activeEntry,
                    selectedSectionIndex = state.selectedSectionIndex,
                    selectedSenseIndex = state.selectedSenseIndex,
                    aiBengaliFallback = state.aiEnrichment?.bengaliMeaning,
                    learnedCard = matchedLearnedCard,
                    isInNeedsReview = isInNeedsReview,
                    savedBannerMessage = state.savedBannerMessage,
                    onSelectSense = onSelectSense,
                    onPlayPronunciation = { audioUrl, accentLabel ->
                        val accent = when (accentLabel) {
                            "American" -> ExaminerAccent.AMERICAN
                            "Australian" -> ExaminerAccent.AUSTRALIAN
                            else -> ExaminerAccent.BRITISH
                        }
                        audioPlayer.playUrlOrFallback(audioUrl, activeEntry.word, accent, ttsSpeaker)
                    },
                    onLookupRelatedWord = { related -> onLookupWord(related, false) },
                    onSaveToVocabulary = onSaveToVocabulary,
                    onPracticeSpeaking = onPracticeInSpeakingLab,
                    onOpenReviewQueue = onOpenReviewQueue,
                    onOpenSourceUrl = { url ->
                        runCatching {
                            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                        }
                    }
                )
            }

            // 3. Connected AI Learning Layer (Simple English, Bengali, Collocations & Interactive Sentence Practice)
            item {
                SmartDictionaryAiLearningCard(
                    entry = activeEntry,
                    state = state,
                    onRequestEnrichment = onRequestAiEnrichment,
                    onPracticeInputChange = onPracticeInputChange,
                    onSubmitPractice = onSubmitPractice
                )
            }
        } else if (!state.isSearching) {
            item {
                SmartDictionaryWelcomeCard(onTryMitigate = { onLookupWord("mitigate", false) })
            }
        }

        // 4. Level 1 Offline SQLite Cache (Recently Looked Up — excludes Learned words so learned words only show when searched)
        if (visibleOfflineEntries.isNotEmpty()) {
            item {
                SmartDictionaryOfflineHistoryCard(
                    cachedEntries = visibleOfflineEntries,
                    onSelectCachedWord = { word -> onLookupWord(word, true) }
                )
            }
        }

        // 5. Required CC BY-SA 4.0 & Wiktionary / Kaikki Attribution Notice
        item {
            DictionaryAttributionCard(
                sourceUrl = activeEntry?.sourceUrl ?: "https://en.wiktionary.org/",
                onOpenUrl = { url ->
                    runCatching {
                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                    }
                }
            )
        }

        item { Spacer(modifier = Modifier.height(76.dp)) }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun DictionaryEntryHeroCard(
    entry: DictionaryEntry,
    selectedSectionIndex: Int,
    selectedSenseIndex: Int,
    aiBengaliFallback: String?,
    learnedCard: VocabCardEntity?,
    isInNeedsReview: Boolean,
    savedBannerMessage: String?,
    onSelectSense: (Int, Int) -> Unit,
    onPlayPronunciation: (audioUrl: String?, accent: String) -> Unit,
    onLookupRelatedWord: (String) -> Unit,
    onSaveToVocabulary: () -> Unit,
    onPracticeSpeaking: () -> Unit,
    onOpenReviewQueue: (() -> Unit)?,
    onOpenSourceUrl: (String) -> Unit
) {
    val safeSecIdx = selectedSectionIndex.coerceIn(0, (entry.sections.size - 1).coerceAtLeast(0))
    val activeSection = entry.sections.getOrNull(safeSecIdx)
    val bengaliText = entry.bengaliTranslations.joinToString(", ").ifBlank { aiBengaliFallback.orEmpty() }
    val isLearned = learnedCard != null

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag(if (isLearned) "dict_entry_card_learned" else "dict_entry_card"),
        shape = RoundedCornerShape(26.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(
            width = if (isLearned) 2.2.dp else 1.2.dp,
            color = if (isLearned) ForestGreen else MaterialTheme.colorScheme.primary.copy(alpha = 0.28f)
        ),
        shadowElevation = 6.dp
    ) {
        Column(
            modifier = if (isLearned) {
                Modifier.background(ForestGreen.copy(alpha = 0.06f))
            } else {
                Modifier
            }
        ) {
            // Editorial Headword Header (Forest Green highlight for searched Learned words!)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.linearGradient(
                            if (isLearned) {
                                listOf(ForestGreenDeep, ForestGreen, ForestGreenBright)
                            } else {
                                listOf(OxfordTealDeep, OxfordTeal, OxfordTealBright)
                            }
                        )
                    )
                    .padding(20.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    if (learnedCard != null) {
                        Surface(
                            shape = CircleShape,
                            color = Color.White.copy(alpha = 0.18f),
                            border = BorderStroke(1.dp, Color(0xFFB7F4C2)),
                            modifier = Modifier.testTag("dict_learned_highlight_badge")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 11.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = null,
                                    tint = Color(0xFFA5F3B4),
                                    modifier = Modifier.size(15.dp)
                                )
                                Text(
                                    text = "LEARNED WORD · NEXT REVIEW IN ${learnedCard.intervalDays}D",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFFE6FFEA),
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = Color.White.copy(alpha = 0.16f),
                            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.28f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Icon(
                                    imageVector = if (entry.isFromOfflineCache) Icons.Rounded.OfflinePin else Icons.Rounded.CloudDone,
                                    contentDescription = null,
                                    tint = Color(0xFFFFE5B4),
                                    modifier = Modifier.size(14.dp)
                                )
                                Text(
                                    text = if (entry.isFromOfflineCache) "OFFLINE CACHE · WIKTIONARY" else "LIVE WIKTIONARY · CACHED OFFLINE",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFFFFE5B4),
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                        Surface(
                            shape = CircleShape,
                            color = Color.White.copy(alpha = 0.14f),
                            modifier = Modifier
                                .clip(CircleShape)
                                .clickable { onOpenSourceUrl(entry.sourceUrl) }
                                .testTag("dict_view_source_btn")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text("Source", style = MaterialTheme.typography.labelSmall, color = Color.White)
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                                    contentDescription = "Open Wiktionary entry",
                                    tint = Color.White,
                                    modifier = Modifier.size(13.dp)
                                )
                            }
                        }
                    }

                    Text(
                        text = entry.word.replaceFirstChar { it.uppercase() },
                        style = MaterialTheme.typography.displaySmall,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )

                    // UK / US / General Pronunciation Buttons (Real Audio URL + TTS fallback)
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        val pronList = entry.pronunciations.ifEmpty {
                            listOf(
                                com.example.data.dictionary.DictionaryPronunciation(
                                    ipa = entry.primaryIpa,
                                    accent = "British",
                                    audioUrl = null
                                ),
                                com.example.data.dictionary.DictionaryPronunciation(
                                    ipa = entry.primaryIpa,
                                    accent = "American",
                                    audioUrl = null
                                )
                            )
                        }
                        pronList.forEachIndexed { idx, pron ->
                            Surface(
                                shape = CircleShape,
                                color = WarmGold.copy(alpha = 0.20f),
                                border = BorderStroke(1.dp, WarmGold.copy(alpha = 0.50f)),
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .clickable { onPlayPronunciation(pron.audioUrl, pron.accent) }
                                    .testTag("dict_audio_chip_$idx")
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 11.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                                        contentDescription = "Play ${pron.accent} pronunciation",
                                        tint = Color(0xFFFFE7B8),
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = buildString {
                                            append(if (pron.accent == "General") "Listen" else pron.accent)
                                            if (pron.ipa.isNotBlank()) append(" · ${pron.ipa}")
                                        },
                                        style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                                        color = Color.White
                                    )
                                }
                            }
                        }
                    }

                    // Bengali Translation Pill (if available from Wiktionary or AI enrichment)
                    if (bengaliText.isNotBlank()) {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = Color.White.copy(alpha = 0.14f),
                            border = BorderStroke(1.dp, Color(0x5538E8FF))
                        ) {
                            Text(
                                text = "বাংলা: $bengaliText",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFFE4FCFF),
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                            )
                        }
                    }
                }
            }

            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Part of Speech Tabs (All Wiktionary POS sections accessible)
                if (entry.sections.size > 1) {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        entry.sections.forEachIndexed { idx, sec ->
                            FilterChip(
                                selected = idx == safeSecIdx,
                                onClick = { onSelectSense(idx, 0) },
                                label = { Text("${sec.partOfSpeech} (${sec.senses.size})") },
                                modifier = Modifier.testTag("dict_pos_tab_$idx")
                            )
                        }
                    }
                } else if (activeSection != null) {
                    Text(
                        text = "${activeSection.partOfSpeech.uppercase()} · ${activeSection.senses.size} ${if (activeSection.senses.size == 1) "SENSE" else "SENSES"}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                // All Senses for the selected Part of Speech (Tap any sense to select for AI & SRS)
                activeSection?.senses?.forEachIndexed { sIdx, sense ->
                    val isSelectedSense = sIdx == selectedSenseIndex
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = if (isSelectedSense) {
                            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.36f)
                        } else {
                            MaterialTheme.colorScheme.surfaceContainerLow
                        },
                        border = BorderStroke(
                            width = if (isSelectedSense) 1.4.dp else 1.dp,
                            color = if (isSelectedSense) {
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.65f)
                            } else {
                                MaterialTheme.colorScheme.outlineVariant
                            }
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { onSelectSense(safeSecIdx, sIdx) }
                            .testTag("dict_sense_$sIdx")
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.Top,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = if (isSelectedSense) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceContainerHigh
                                ) {
                                    Text(
                                        text = "${sIdx + 1}",
                                        style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                                        color = if (isSelectedSense) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                    )
                                }
                                Text(
                                    text = sense.meaning,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = if (isSelectedSense) FontWeight.SemiBold else FontWeight.Normal,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            sense.examples.forEach { example ->
                                Text(
                                    text = "“$example”",
                                    style = MaterialTheme.typography.bodySmall,
                                    fontStyle = FontStyle.Italic,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(start = 28.dp)
                                )
                            }
                        }
                    }
                }

                // Clickable Synonyms
                if (entry.synonyms.isNotEmpty()) {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("Synonyms (tap to explore)", style = MaterialTheme.typography.labelMedium, color = MasteryEmerald)
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            entry.synonyms.forEach { syn ->
                                Surface(
                                    shape = CircleShape,
                                    color = MasteryEmerald.copy(alpha = 0.12f),
                                    border = BorderStroke(1.dp, MasteryEmerald.copy(alpha = 0.35f)),
                                    modifier = Modifier
                                        .clip(CircleShape)
                                        .clickable { onLookupRelatedWord(syn) }
                                ) {
                                    Text(
                                        text = syn,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MasteryEmerald,
                                        fontWeight = FontWeight.SemiBold,
                                        modifier = Modifier.padding(horizontal = 11.dp, vertical = 5.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                // Clickable Antonyms
                if (entry.antonyms.isNotEmpty()) {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("Antonyms", style = MaterialTheme.typography.labelMedium, color = TerracottaAccent)
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            entry.antonyms.forEach { ant ->
                                Surface(
                                    shape = CircleShape,
                                    color = TerracottaAccent.copy(alpha = 0.12f),
                                    border = BorderStroke(1.dp, TerracottaAccent.copy(alpha = 0.35f)),
                                    modifier = Modifier
                                        .clip(CircleShape)
                                        .clickable { onLookupRelatedWord(ant) }
                                ) {
                                    Text(
                                        text = ant,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = TerracottaAccent,
                                        fontWeight = FontWeight.SemiBold,
                                        modifier = Modifier.padding(horizontal = 11.dp, vertical = 5.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                if (!entry.etymology.isNullOrBlank()) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = SlateIndigo.copy(alpha = 0.08f)
                    ) {
                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text("Word Origin", style = MaterialTheme.typography.labelSmall, color = SlateIndigo, fontWeight = FontWeight.Bold)
                            Text(entry.etymology, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }

                if (!savedBannerMessage.isNullOrBlank()) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MasteryEmerald.copy(alpha = 0.14f),
                        border = BorderStroke(1.dp, MasteryEmerald.copy(alpha = 0.4f))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = savedBannerMessage,
                                style = MaterialTheme.typography.bodySmall,
                                color = MasteryEmerald,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.weight(1f)
                            )
                            if (onOpenReviewQueue != null) {
                                TextButton(onClick = onOpenReviewQueue) {
                                    Text("Review Now", fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }

                // Action Buttons: Add to Needs Review Queue + Practice in Speaking Lab
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = onSaveToVocabulary,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = when {
                                isLearned -> ForestGreen
                                isInNeedsReview -> MasteryEmerald
                                else -> MaterialTheme.colorScheme.primary
                            }
                        ),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .weight(1f)
                            .minimumInteractiveComponentSize()
                            .testTag("dict_save_vocab_button")
                    ) {
                        Icon(
                            imageVector = if (isInNeedsReview) Icons.Rounded.BookmarkAdded else Icons.Rounded.BookmarkAdd,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            when {
                                isLearned -> "Move to Needs Review"
                                isInNeedsReview -> "In Needs Review Queue"
                                else -> "+ Add to Needs Review"
                            }
                        )
                    }
                    OutlinedButton(
                        onClick = onPracticeSpeaking,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("dict_speaking_practice_btn")
                    ) {
                        Icon(Icons.Rounded.Mic, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(5.dp))
                        Text("Speak")
                    }
                }
            }
        }
    }
}
