package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.ai.DailyWordCatalog
import com.example.data.dictionary.CuratedIeltsHeadwords
import com.example.data.dictionary.DictionaryEntry
import com.example.data.local.DictionaryCacheEntity
import com.example.data.local.VocabCardEntity
import com.example.ui.SmartDictionaryUiState
import com.example.ui.components.AiErrorBanner
import com.example.ui.components.AtelierCard
import com.example.ui.components.AtelierTagPill
import com.example.ui.components.AudioPlayPauseIconButton
import com.example.ui.theme.DarkSlateContainer
import com.example.ui.theme.ForestGreen
import com.example.ui.theme.FrauncesFontFamily
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.LocalFluentPathDarkTheme
import com.example.ui.theme.MasteryEmerald
import com.example.ui.theme.WarmSandContainer
import com.example.util.AudioPlaybackSnapshot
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
    showHeaderBanner: Boolean = true,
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
    val isDark = LocalFluentPathDarkTheme.current
    val audioPlayer = remember { DictionaryAudioPlayer() }
    val mediaPlayback by audioPlayer.playbackState.collectAsStateWithLifecycle()
    val ttsPlayback by ttsSpeaker.playbackState.collectAsStateWithLifecycle()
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
        CuratedIeltsHeadwords.quickPicks.filterNot { it in learnedWordsByKey }.take(8)
    }
    val visibleOfflineEntries = remember(cachedEntries, learnedWordsByKey) {
        cachedEntries.filterNot { it.normalizedWord in learnedWordsByKey }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        if (showHeaderBanner) {
            item {
                Text(
                    text = "Look up, hear, learn and save words.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // 1. Cream Pill Search Input + Suggestions + Quick Picks (Mockup 11)
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                AtelierCard(cornerRadius = 18.dp) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Search,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp)
                        )
                        Box(modifier = Modifier.weight(1f)) {
                            if (state.query.isEmpty()) {
                                Text(
                                    text = "Search an English word",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            BasicTextField(
                                value = state.query,
                                onValueChange = onQueryChange,
                                singleLine = true,
                                textStyle = MaterialTheme.typography.bodyMedium.copy(
                                    color = MaterialTheme.colorScheme.onSurface
                                ),
                                cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
                                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                                keyboardActions = KeyboardActions(
                                    onSearch = {
                                        keyboard?.hide()
                                        onLookupWord(state.query, false)
                                    }
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("dict_search_input")
                            )
                        }
                        if (state.query.isNotEmpty()) {
                            IconButton(
                                onClick = { onQueryChange("") },
                                modifier = Modifier.size(32.dp).testTag("dict_clear_query")
                            ) {
                                Icon(Icons.Rounded.Clear, contentDescription = "Clear search", modifier = Modifier.size(18.dp))
                            }
                        }
                        if (state.isSearching) {
                            CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                        } else if (state.query.isNotBlank()) {
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .clickable {
                                        keyboard?.hide()
                                        onLookupWord(state.query, false)
                                    }
                                    .testTag("dict_search_submit")
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                    contentDescription = "Look up word",
                                    tint = MaterialTheme.colorScheme.onPrimary,
                                    modifier = Modifier.padding(6.dp).size(16.dp)
                                )
                            }
                        }
                    }
                }

                // Live autocomplete suggestions (learned words highlighted in Forest Green)
                AnimatedVisibility(visible = state.suggestions.isNotEmpty()) {
                    AtelierCard(cornerRadius = 16.dp) {
                        Column {
                            state.suggestions.forEachIndexed { idx, suggestion ->
                                val isLearnedSuggestion = suggestion.lowercase() in learnedWordsByKey
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            keyboard?.hide()
                                            onLookupWord(suggestion, false)
                                        }
                                        .padding(horizontal = 14.dp, vertical = 11.dp)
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
                                        Surface(shape = CircleShape, color = ForestGreen) {
                                            Text(
                                                text = "Learned",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = Color.White,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                            )
                                        }
                                    }
                                }
                                if (idx < state.suggestions.lastIndex) {
                                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                                }
                            }
                        }
                    }
                }

                // Quick word picks row
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        Surface(
                            shape = CircleShape,
                            color = if (isDark) Color(0xFF332D19) else Color(0xFFEFE2AF),
                            modifier = Modifier
                                .clip(CircleShape)
                                .clickable(onClick = onLookupRandom)
                                .testTag("dict_random_chip")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Icon(Icons.Rounded.Shuffle, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(14.dp))
                                Text("Surprise Me", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.primary)
                            }
                        }
                    }
                    items(unlearnedQuickPicks, key = { it }) { quickWord ->
                        val isSelected = activeEntry?.normalizedWord == quickWord
                        Surface(
                            shape = CircleShape,
                            color = if (isSelected) MaterialTheme.colorScheme.primary else if (isDark) DarkSlateContainer else WarmSandContainer,
                            modifier = Modifier
                                .clip(CircleShape)
                                .clickable {
                                    keyboard?.hide()
                                    onLookupWord(quickWord, false)
                                }
                                .testTag("dict_quick_$quickWord")
                        ) {
                            Text(
                                text = quickWord.replaceFirstChar { it.uppercase() },
                                style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                                color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                            )
                        }
                    }
                }
            }
        }

        if (state.searchError != null) {
            item { AiErrorBanner(message = state.searchError) }
        }

        // 2. Main Editorial Wiktionary Entry Card + Word Forms + Natural Collocations (Mockup 11)
        if (activeEntry != null) {
            item {
                DictionaryEditorialEntryCard(
                    entry = activeEntry,
                    selectedSectionIndex = state.selectedSectionIndex,
                    selectedSenseIndex = state.selectedSenseIndex,
                    aiBengaliFallback = state.aiEnrichment?.bengaliMeaning,
                    learnedCard = matchedLearnedCard,
                    isInNeedsReview = isInNeedsReview,
                    savedBannerMessage = state.savedBannerMessage,
                    mediaPlayback = mediaPlayback,
                    ttsPlayback = ttsPlayback,
                    onSelectSense = onSelectSense,
                    onPlayPronunciation = { chipKey, audioUrl, accentLabel ->
                        val accent = when (accentLabel) {
                            "American" -> ExaminerAccent.AMERICAN
                            "Australian" -> ExaminerAccent.AUSTRALIAN
                            else -> ExaminerAccent.BRITISH
                        }
                        audioPlayer.togglePlayPause(
                            key = chipKey,
                            audioUrl = audioUrl,
                            fallbackWord = activeEntry.word,
                            accent = accent,
                            ttsSpeaker = ttsSpeaker
                        )
                    },
                    onLookupRelatedWord = { related -> onLookupWord(related, false) },
                    onRequestEnrichment = onRequestAiEnrichment,
                    onSaveToVocabulary = onSaveToVocabulary,
                    onOpenReviewQueue = onOpenReviewQueue
                )
            }

            // WORD FORMS Card (Mockup 11)
            item {
                val wordForms = remember(activeEntry.word) {
                    DailyWordCatalog.findWordForms(activeEntry.word)
                }
                val collocations = remember(activeEntry, state.aiEnrichment) {
                    val aiCols = state.aiEnrichment?.collocations.orEmpty()
                    if (aiCols.isNotEmpty()) aiCols
                    else activeEntry.synonyms.take(2).ifEmpty {
                        listOf("${activeEntry.normalizedWord} in use", "natural ${activeEntry.normalizedWord}")
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    if (wordForms.isNotEmpty() || activeEntry.sections.size > 1) {
                        AtelierCard {
                            Column(
                                modifier = Modifier.padding(18.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Text(
                                    text = "WORD FORMS",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontFamily = JetBrainsMonoFamily,
                                        letterSpacing = 0.9.sp
                                    ),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                if (wordForms.isNotEmpty()) {
                                    wordForms.forEach { wf ->
                                        val wfKey = "dict_wf_${wf.form.lowercase()}"
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .clickable {
                                                    ttsSpeaker.togglePlayPause(
                                                        key = wfKey,
                                                        text = wf.form,
                                                        accent = ExaminerAccent.BRITISH
                                                    )
                                                },
                                            horizontalArrangement = Arrangement.spacedBy(16.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = wf.form,
                                                style = MaterialTheme.typography.bodyMedium,
                                                fontWeight = FontWeight.SemiBold,
                                                color = MaterialTheme.colorScheme.onSurface,
                                                modifier = Modifier.weight(0.55f)
                                            )
                                            Text(
                                                text = wf.partOfSpeech,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                modifier = Modifier.weight(0.45f)
                                            )
                                        }
                                    }
                                } else {
                                    activeEntry.sections.forEach { sec ->
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                                        ) {
                                            Text(
                                                text = activeEntry.word,
                                                style = MaterialTheme.typography.bodyMedium,
                                                fontWeight = FontWeight.SemiBold,
                                                modifier = Modifier.weight(0.55f)
                                            )
                                            Text(
                                                text = sec.partOfSpeech,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                modifier = Modifier.weight(0.45f)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // NATURAL COLLOCATIONS + Word Origin / VIEW ENTRY Card (Mockup 11)
                    AtelierCard {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(
                                text = "NATURAL COLLOCATIONS",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFamily = JetBrainsMonoFamily,
                                    letterSpacing = 0.9.sp
                                ),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                collocations.take(4).forEach { col ->
                                    Surface(
                                        shape = CircleShape,
                                        color = if (isDark) DarkSlateContainer else WarmSandContainer
                                    ) {
                                        Text(
                                            text = col,
                                            style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                        )
                                    }
                                }
                            }

                            if (!activeEntry.etymology.isNullOrBlank()) {
                                Text(
                                    text = activeEntry.etymology,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Word Origin",
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        fontFamily = FrauncesFontFamily,
                                        fontWeight = FontWeight.Medium
                                    ),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "VIEW ENTRY →",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontFamily = JetBrainsMonoFamily,
                                        fontWeight = FontWeight.SemiBold
                                    ),
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier
                                        .clip(CircleShape)
                                        .clickable {
                                            runCatching {
                                                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(activeEntry.sourceUrl)))
                                            }
                                        }
                                        .padding(horizontal = 8.dp, vertical = 4.dp)
                                        .testTag("dict_view_source_btn")
                                )
                            }
                        }
                    }
                }
            }

            // 3. Interactive Sentence Practice Card
            item {
                AtelierCard {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "USE IN YOUR OWN SENTENCE",
                            style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                            color = MaterialTheme.colorScheme.primary
                        )
                        OutlinedTextField(
                            value = state.practiceSentence,
                            onValueChange = onPracticeInputChange,
                            placeholder = { Text("Write a sentence using '${activeEntry.word}'...") },
                            minLines = 2,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("dict_practice_input")
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedButton(
                                onClick = onPracticeInSpeakingLab,
                                shape = CircleShape,
                                modifier = Modifier.testTag("dict_speaking_practice_btn")
                            ) {
                                Text("Speak Lab")
                            }
                            Button(
                                onClick = onSubmitPractice,
                                enabled = !state.isCheckingPractice && state.practiceSentence.isNotBlank(),
                                shape = CircleShape,
                                modifier = Modifier
                                    .weight(1f)
                                    .minimumInteractiveComponentSize()
                                    .testTag("dict_practice_submit_btn")
                            ) {
                                Text(if (state.isCheckingPractice) "Checking..." else "Check Usage")
                            }
                        }
                        state.practiceFeedback?.let { fb ->
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MasteryEmerald.copy(alpha = 0.08f)
                            ) {
                                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text(fb.feedbackNote, style = MaterialTheme.typography.bodySmall)
                                    Text("Upgraded: \"${fb.naturalRewrite}\"", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium)
                                }
                            }
                        }
                    }
                }
            }
        } else if (!state.isSearching) {
            item {
                AtelierCard {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        AtelierTagPill(text = "LIVE WIKTIONARY")
                        Text(
                            text = "Search any English word above",
                            style = MaterialTheme.typography.titleLarge.copy(fontFamily = FrauncesFontFamily)
                        )
                        Text(
                            text = "Explore UK/US pronunciation audio, clear senses, বাংলা translations, word forms, and save directly to SRS review.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Button(
                            onClick = { onLookupWord("ubiquitous", false) },
                            shape = CircleShape,
                            modifier = Modifier.minimumInteractiveComponentSize()
                        ) {
                            Text("Look up “ubiquitous”")
                        }
                    }
                }
            }
        }

        // Offline Cached Recent Lookups
        if (visibleOfflineEntries.isNotEmpty()) {
            item {
                AtelierCard {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "RECENT OFFLINE CACHE",
                            style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            visibleOfflineEntries.take(10).forEach { cached ->
                                Surface(
                                    shape = CircleShape,
                                    color = if (isDark) DarkSlateContainer else WarmSandContainer,
                                    modifier = Modifier
                                        .clip(CircleShape)
                                        .clickable { onLookupWord(cached.word, true) }
                                ) {
                                    Text(
                                        text = cached.word,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        item {
            Text(
                text = "Pronunciation · Meaning · Spaced repetition",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }

        item { Spacer(modifier = Modifier.height(14.dp)) }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun DictionaryEditorialEntryCard(
    entry: DictionaryEntry,
    selectedSectionIndex: Int,
    selectedSenseIndex: Int,
    aiBengaliFallback: String?,
    learnedCard: VocabCardEntity?,
    isInNeedsReview: Boolean,
    savedBannerMessage: String?,
    mediaPlayback: AudioPlaybackSnapshot,
    ttsPlayback: AudioPlaybackSnapshot,
    onSelectSense: (Int, Int) -> Unit,
    onPlayPronunciation: (chipKey: String, audioUrl: String?, accent: String) -> Unit,
    onLookupRelatedWord: (String) -> Unit,
    onRequestEnrichment: () -> Unit,
    onSaveToVocabulary: () -> Unit,
    onOpenReviewQueue: (() -> Unit)?
) {
    val safeSecIdx = selectedSectionIndex.coerceIn(0, (entry.sections.size - 1).coerceAtLeast(0))
    val activeSection = entry.sections.getOrNull(safeSecIdx)
    val safeSenseIdx = selectedSenseIndex.coerceIn(0, ((activeSection?.senses?.size ?: 1) - 1).coerceAtLeast(0))
    val primarySense = activeSection?.senses?.getOrNull(safeSenseIdx)
    val bengaliText = entry.bengaliTranslations.joinToString(", ").ifBlank { aiBengaliFallback.orEmpty() }
    val isLearned = learnedCard != null
    val primaryAudioKey = "dict_${entry.normalizedWord}_0"
    val primaryPron = entry.pronunciations.firstOrNull()

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag(if (isLearned) "dict_entry_card_learned" else "dict_entry_card"),
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(
            width = if (isLearned) 2.dp else 1.dp,
            color = if (isLearned) ForestGreen else MaterialTheme.colorScheme.outlineVariant
        ),
        shadowElevation = 2.dp
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                AtelierTagPill(
                    text = if (entry.isFromOfflineCache) "OFFLINE CACHE" else "LIVE WIKTIONARY"
                )
                AudioPlayPauseIconButton(
                    isPlaying = mediaPlayback.isPlayingKey(primaryAudioKey) || ttsPlayback.isPlayingKey(primaryAudioKey),
                    isPaused = mediaPlayback.isPausedKey(primaryAudioKey) || ttsPlayback.isPausedKey(primaryAudioKey),
                    onClick = {
                        onPlayPronunciation(
                            primaryAudioKey,
                            primaryPron?.audioUrl,
                            primaryPron?.accent ?: "British"
                        )
                    },
                    buttonSize = 38.dp,
                    iconSize = 18.dp,
                    testTagValue = "dict_audio_chip_0"
                )
            }

            if (learnedCard != null) {
                Surface(
                    shape = CircleShape,
                    color = ForestGreen.copy(alpha = 0.14f),
                    modifier = Modifier.testTag("dict_learned_highlight_badge")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = ForestGreen, modifier = Modifier.size(14.dp))
                        Text(
                            text = "LEARNED WORD · NEXT IN ${learnedCard.intervalDays}D",
                            style = MaterialTheme.typography.labelSmall,
                            color = ForestGreen,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // Headword + phonetic + POS
            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(
                    text = entry.word,
                    style = MaterialTheme.typography.displayMedium.copy(
                        fontFamily = FrauncesFontFamily,
                        fontWeight = FontWeight.Medium,
                        fontSize = 34.sp
                    ),
                    color = MaterialTheme.colorScheme.onBackground
                )
                val posLabel = activeSection?.partOfSpeech ?: "word"
                Text(
                    text = listOf(entry.primaryIpa, posLabel).filter { it.isNotBlank() }.joinToString(" · "),
                    style = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMonoFamily),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            if (entry.pronunciations.size > 1) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    entry.pronunciations.forEachIndexed { idx, pron ->
                        val chipKey = "dict_${entry.normalizedWord}_$idx"
                        val isPlaying = mediaPlayback.isPlayingKey(chipKey) || ttsPlayback.isPlayingKey(chipKey)
                        val isPaused = mediaPlayback.isPausedKey(chipKey) || ttsPlayback.isPausedKey(chipKey)
                        Surface(
                            shape = CircleShape,
                            color = if (isPlaying) MaterialTheme.colorScheme.primaryContainer else WarmSandContainer.copy(alpha = 0.6f),
                            modifier = Modifier
                                .clip(CircleShape)
                                .clickable { onPlayPronunciation(chipKey, pron.audioUrl, pron.accent) }
                                .testTag("dict_audio_chip_$idx")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = if (isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(14.dp)
                                )
                                Text(
                                    text = buildString {
                                        append(if (pron.accent == "General") "Listen" else pron.accent)
                                        if (pron.ipa.isNotBlank()) append(" · ${pron.ipa}")
                                    },
                                    style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }

            // POS Tabs if more than 1
            if (entry.sections.size > 1) {
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    entry.sections.forEachIndexed { idx, sec ->
                        Surface(
                            shape = CircleShape,
                            color = if (idx == safeSecIdx) MaterialTheme.colorScheme.primary else WarmSandContainer.copy(alpha = 0.65f),
                            modifier = Modifier
                                .clip(CircleShape)
                                .clickable { onSelectSense(idx, 0) }
                                .testTag("dict_pos_tab_$idx")
                        ) {
                            Text(
                                text = "${sec.partOfSpeech} (${sec.senses.size})",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (idx == safeSecIdx) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
                        }
                    }
                }
            }

            // English definition
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "English definition",
                    style = MaterialTheme.typography.labelMedium.copy(fontFamily = JetBrainsMonoFamily),
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = primarySense?.meaning ?: "Definition loaded.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                primarySense?.examples?.firstOrNull()?.let { ex ->
                    Text(
                        text = "“$ex”",
                        style = MaterialTheme.typography.bodySmall,
                        fontStyle = FontStyle.Italic,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Bengali meaning + Save to SRS button side by side (Mockup 11!)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Text(
                        text = "Bengali meaning",
                        style = MaterialTheme.typography.labelMedium.copy(fontFamily = JetBrainsMonoFamily),
                        color = MaterialTheme.colorScheme.primary
                    )
                    if (bengaliText.isNotBlank()) {
                        Text(
                            text = bengaliText,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    } else {
                        TextButton(
                            onClick = onRequestEnrichment,
                            contentPadding = PaddingValues(0.dp)
                        ) {
                            Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(15.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Load Bengali & Idioms", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Button(
                    onClick = onSaveToVocabulary,
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = when {
                            isLearned -> ForestGreen
                            isInNeedsReview -> MasteryEmerald
                            else -> MaterialTheme.colorScheme.primary
                        },
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    ),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("dict_save_vocab_button")
                ) {
                    Text(
                        text = when {
                            isLearned -> "Needs Review"
                            isInNeedsReview -> "In Queue"
                            else -> "Save to SRS"
                        },
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }

            if (entry.synonyms.isNotEmpty()) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    entry.synonyms.take(5).forEach { syn ->
                        Surface(
                            shape = CircleShape,
                            color = MasteryEmerald.copy(alpha = 0.12f),
                            modifier = Modifier
                                .clip(CircleShape)
                                .clickable { onLookupRelatedWord(syn) }
                        ) {
                            Text(
                                text = syn,
                                style = MaterialTheme.typography.labelSmall,
                                color = MasteryEmerald,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }

            if (!savedBannerMessage.isNullOrBlank()) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MasteryEmerald.copy(alpha = 0.12f)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(savedBannerMessage, style = MaterialTheme.typography.bodySmall, color = MasteryEmerald, modifier = Modifier.weight(1f))
                        if (onOpenReviewQueue != null) {
                            TextButton(onClick = onOpenReviewQueue) { Text("Review Now") }
                        }
                    }
                }
            }
        }
    }
}
