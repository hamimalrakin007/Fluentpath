package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.DictionaryCacheEntity
import com.example.data.local.VocabCardEntity
import com.example.data.local.WeaknessRecordEntity
import com.example.data.model.SrsRating
import com.example.ui.DailyWordUiState
import com.example.ui.GrammarLabUiState
import com.example.ui.SmartDictionaryUiState
import com.example.ui.components.editorialBackdrop
import com.example.util.TtsSpeaker

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MemoryLabScreen(
    initialTab: Int = 0, // 0 = Vocabulary Memory Lab, 1 = Adaptive Grammar Engine, 2 = Smart Dictionary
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
    showBackButton: Boolean = false,
    onBack: () -> Unit = {}
) {
    val context = LocalContext.current
    var selectedTab by remember(initialTab) { mutableIntStateOf(initialTab) }
    var showAddDialog by remember { mutableStateOf(false) }

    val ttsSpeaker = remember { TtsSpeaker(context) }
    DisposableEffect(Unit) {
        onDispose { ttsSpeaker.shutdown() }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .editorialBackdrop(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp)
        ) {
            if (showBackButton) {
                TopAppBar(
                    title = { Text(stringResource(R.string.lab_grammar_title)) },
                    navigationIcon = {
                        IconButton(onClick = onBack, modifier = Modifier.testTag("grammar_back_button")) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = stringResource(R.string.cd_back)
                            )
                        }
                    }
                )
            }
            val now = System.currentTimeMillis()
            val needsReviewCount = remember(vocabCards, now) {
                vocabCards.count { it.nextReviewEpochMs <= now }
            }
            TabRow(
                selectedTabIndex = selectedTab,
                containerColor = MaterialTheme.colorScheme.surface
            ) {
                Tab(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    text = { Text("Vocab ($needsReviewCount)") },
                    modifier = Modifier.testTag("memory_tab_vocab")
                )
                Tab(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    text = { Text("Grammar (${weaknesses.size})") },
                    modifier = Modifier.testTag("memory_tab_grammar")
                )
                Tab(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    text = { Text("Dictionary") },
                    modifier = Modifier.testTag("memory_tab_dictionary")
                )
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
