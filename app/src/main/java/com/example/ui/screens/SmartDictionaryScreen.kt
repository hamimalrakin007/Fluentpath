package com.example.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.local.DictionaryCacheEntity
import com.example.data.local.VocabCardEntity
import com.example.ui.SmartDictionaryUiState
import com.example.ui.components.AtelierBrandHeader
import com.example.ui.components.AtelierSubpageHeader
import com.example.util.TtsSpeaker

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
    showBackButton: Boolean = false,
    onBack: () -> Unit = {}
) {
    val context = LocalContext.current
    val ttsSpeaker = remember { TtsSpeaker(context) }
    DisposableEffect(Unit) {
        onDispose { ttsSpeaker.shutdown() }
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
                    title = "Smart Dictionary",
                    subtitle = "Words that stay with you",
                    onBack = onBack,
                    backTestTag = "dict_back_button",
                    trailingContent = {
                        IconButton(onClick = onLookupRandom) {
                            Icon(
                                imageVector = Icons.Rounded.Shuffle,
                                contentDescription = "Look up random academic word",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    },
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp)
                )
            } else {
                AtelierBrandHeader(
                    title = "Smart Dictionary",
                    subtitle = "Words that stay with you",
                    trailingContent = {
                        IconButton(onClick = onLookupRandom, modifier = Modifier.testTag("dict_header_random_btn")) {
                            Icon(
                                imageVector = Icons.Rounded.Shuffle,
                                contentDescription = "Look up random academic word",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    },
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp)
                )
            }

            SmartDictionaryContent(
                state = state,
                cachedEntries = cachedEntries,
                vocabCards = vocabCards,
                ttsSpeaker = ttsSpeaker,
                showHeaderBanner = true,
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
