package com.example.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.DictionaryCacheEntity
import com.example.data.local.VocabCardEntity
import com.example.data.local.WeaknessRecordEntity
import com.example.data.model.SrsRating
import com.example.ui.DailyWordUiState
import com.example.ui.GrammarLabUiState
import com.example.ui.SmartDictionaryUiState
import com.example.ui.components.AtelierSubpageHeader
import com.example.ui.theme.DarkSlateContainer
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.LocalFluentPathDarkTheme
import com.example.ui.theme.WarmSandContainer
import com.example.util.TtsSpeaker

@Composable
fun MemoryLabScreen(
    initialTab: Int = 0, // 0 = Vocabulary Memory Lab, 1 = Grammar Lab, 2 = Smart Dictionary
    vocabCards: List<VocabCardEntity>,
    weaknesses: List<WeaknessRecordEntity>,
    grammarState: GrammarLabUiState,
    dailyWordState: DailyWordUiState = DailyWordUiState(),
    dictionaryState: SmartDictionaryUiState = SmartDictionaryUiState(),
    cachedDictionaryEntries: List<DictionaryCacheEntity> = emptyList(),
    onRateVocab: (VocabCardEntity, SrsRating) -> Unit,
    onMarkVocabLearned: (VocabCardEntity) -> Unit = { onRateVocab(it, SrsRating.EASY) },
    onMarkVocabNeedsReview: (VocabCardEntity) -> Unit = { onRateVocab(it, SrsRating.FORGOT) },
    onGenerateFreshDailyWord: () -> Unit = {},
    onSaveDailyWord: (markLearned: Boolean) -> Unit = {},
    onAddPersonalVocab: (String, String, String, String, String) -> Unit,
    onSelectWeakness: (WeaknessRecordEntity) -> Unit,
    onGrammarAttemptChange: (String) -> Unit,
    onSubmitGrammarAttempt: (WeaknessRecordEntity) -> Unit,
    onDictionaryQueryChange: (String) -> Unit = {},
    onDictionaryLookupWord: (String, Boolean) -> Unit = { _, _ -> },
    onDictionaryLookupRandom: () -> Unit = {},
    onDictionarySelectSense: (Int, Int) -> Unit = { _, _ -> },
    onDictionaryRequestAi: () -> Unit = {},
    onDictionaryPracticeInput: (String) -> Unit = {},
    onDictionarySubmitPractice: () -> Unit = {},
    onDictionarySaveToVocab: () -> Unit = {},
    onNavigateRoute: (String) -> Unit = {},
    showBackButton: Boolean = true,
    onBack: () -> Unit = { onNavigateRoute("labs") }
) {
    val context = LocalContext.current
    var selectedTab by remember(initialTab) { mutableIntStateOf(initialTab) }
    var showAddDialog by remember { mutableStateOf(false) }

    val ttsSpeaker = remember { TtsSpeaker(context) }
    DisposableEffect(Unit) {
        onDispose { ttsSpeaker.shutdown() }
    }

    val headerTitle = when (selectedTab) {
        0 -> "Vocabulary Memory Lab"
        1 -> "Grammar Lab"
        else -> "Smart Dictionary"
    }
    val headerSubtitle = when (selectedTab) {
        0 -> "Build lasting recall"
        1 -> "Adaptive practice"
        else -> "Words that stay with you"
    }

    val now = System.currentTimeMillis()
    val needsReviewCount = remember(vocabCards, now) {
        vocabCards.count { it.nextReviewEpochMs <= now }
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp)
        ) {
            if (showBackButton) {
                AtelierSubpageHeader(
                    title = headerTitle,
                    subtitle = headerSubtitle,
                    onBack = onBack,
                    backTestTag = if (selectedTab == 1) "grammar_back_button" else "memory_back_button",
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp)
                )
            }

            // Compact Warm Ivory / Sand Segmented Switcher
            val isDark = LocalFluentPathDarkTheme.current
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 4.dp),
                shape = CircleShape,
                color = if (isDark) DarkSlateContainer else WarmSandContainer
            ) {
                Row(
                    modifier = Modifier.padding(4.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    MemoryTabPill(
                        label = "Vocab ($needsReviewCount)",
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("memory_tab_vocab")
                    )
                    MemoryTabPill(
                        label = "Grammar (${weaknesses.size})",
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("memory_tab_grammar")
                    )
                    MemoryTabPill(
                        label = "Dictionary",
                        selected = selectedTab == 2,
                        onClick = { selectedTab = 2 },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("memory_tab_dictionary")
                    )
                }
            }

            when (selectedTab) {
                0 -> VocabularyMemoryLabContent(
                    vocabCards = vocabCards,
                    dailyWordState = dailyWordState,
                    ttsSpeaker = ttsSpeaker,
                    onRateVocab = onRateVocab,
                    onMarkLearned = onMarkVocabLearned,
                    onMarkNeedsReview = onMarkVocabNeedsReview,
                    onGenerateFreshDailyWord = onGenerateFreshDailyWord,
                    onSaveDailyWord = onSaveDailyWord,
                    onOpenDictionary = { selectedTab = 2 },
                    onLookupWordInDictionary = { word ->
                        onDictionaryLookupWord(word, false)
                        selectedTab = 2
                    },
                    onOpenAddDialog = { showAddDialog = true }
                )
                1 -> GrammarEngineContent(
                    weaknesses = weaknesses,
                    grammarState = grammarState,
                    ttsSpeaker = ttsSpeaker,
                    onSelectWeakness = onSelectWeakness,
                    onGrammarAttemptChange = onGrammarAttemptChange,
                    onSubmitGrammarAttempt = onSubmitGrammarAttempt
                )
                else -> SmartDictionaryContent(
                    state = dictionaryState,
                    cachedEntries = cachedDictionaryEntries,
                    vocabCards = vocabCards,
                    ttsSpeaker = ttsSpeaker,
                    showHeaderBanner = false,
                    onQueryChange = onDictionaryQueryChange,
                    onLookupWord = onDictionaryLookupWord,
                    onLookupRandom = onDictionaryLookupRandom,
                    onSelectSense = onDictionarySelectSense,
                    onRequestAiEnrichment = onDictionaryRequestAi,
                    onPracticeInputChange = onDictionaryPracticeInput,
                    onSubmitPractice = onDictionarySubmitPractice,
                    onSaveToVocabulary = onDictionarySaveToVocab,
                    onPracticeInSpeakingLab = { onNavigateRoute("speaking_lab") },
                    onOpenReviewQueue = { selectedTab = 0 }
                )
            }
        }
    }

    if (showAddDialog) {
        var newWord by remember { mutableStateOf("") }
        var newPos by remember { mutableStateOf("verb") }
        var newDef by remember { mutableStateOf("") }
        var newExample by remember { mutableStateOf("") }
        var newColloc by remember { mutableStateOf("") }

        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            title = { Text("Add Personal Word") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = newWord, onValueChange = { newWord = it }, label = { Text("Word or phrase") }, singleLine = true)
                    OutlinedTextField(value = newPos, onValueChange = { newPos = it }, label = { Text("Part of speech (verb/noun/adj)") }, singleLine = true)
                    OutlinedTextField(value = newDef, onValueChange = { newDef = it }, label = { Text("Clear meaning") })
                    OutlinedTextField(value = newExample, onValueChange = { newExample = it }, label = { Text("Contextual sentence") })
                    OutlinedTextField(value = newColloc, onValueChange = { newColloc = it }, label = { Text("Collocations (comma separated)") }, singleLine = true)
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        onAddPersonalVocab(newWord, newPos, newDef, newExample, newColloc)
                        showAddDialog = false
                    },
                    enabled = newWord.isNotBlank() && newDef.isNotBlank()
                ) {
                    Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Save to SRS")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddDialog = false }) { Text("Cancel") }
            }
        )
    }
}

@Composable
private fun MemoryTabPill(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .minimumInteractiveComponentSize()
            .clip(CircleShape)
            .clickable(onClick = onClick),
        shape = CircleShape,
        color = if (selected) MaterialTheme.colorScheme.primary else Color.Transparent
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontFamily = JetBrainsMonoFamily,
                    fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium
                ),
                color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1
            )
        }
    }
}
