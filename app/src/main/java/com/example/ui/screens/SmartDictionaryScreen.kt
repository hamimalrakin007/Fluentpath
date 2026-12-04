package com.example.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.DictionaryCacheEntity
import com.example.data.local.VocabCardEntity
import com.example.ui.SmartDictionaryUiState
import com.example.ui.components.editorialBackdrop
import com.example.util.TtsSpeaker

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SmartDictionaryScreen(
    state: SmartDictionaryUiState,
    cachedEntries: List<DictionaryCacheEntity>,
    vocabCards: List<VocabCardEntity>,
    onQueryChange: (String) -> Unit,
    onLookupWord: (String, Boolean) -> Unit,
    onLookupRandom: () -> Unit,
    onSelectSense: (Int, Int) -> Unit,
    onRequestAiEnrichment: () -> Unit,
    onPracticeInputChange: (String) -> Unit,
    onSubmitPractice: () -> Unit,
    onSaveToVocabulary: () -> Unit,
    onPracticeInSpeakingLab: () -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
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
            TopAppBar(
                title = { Text("Smart Dictionary") },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("dict_back_button")) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = stringResource(R.string.cd_back)
                        )
                    }
                }
            )
            SmartDictionaryContent(
                state = state,
                cachedEntries = cachedEntries,
                vocabCards = vocabCards,
                ttsSpeaker = ttsSpeaker,
                onQueryChange = onQueryChange,
                onLookupWord = onLookupWord,
                onLookupRandom = onLookupRandom,
                onSelectSense = onSelectSense,
                onRequestAiEnrichment = onRequestAiEnrichment,
                onPracticeInputChange = onPracticeInputChange,
                onSubmitPractice = onSubmitPractice,
                onSaveToVocabulary = onSaveToVocabulary,
                onPracticeInSpeakingLab = onPracticeInSpeakingLab
            )
        }
    }
}
