package com.example.ui.screens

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.ai.DailyWordCatalog
import com.example.data.ai.WordFormEntry
import com.example.data.ai.todayDisplayDate
import com.example.data.local.VocabCardEntity
import com.example.data.model.SrsRating
import com.example.data.model.VocabStage
import com.example.ui.DailyWordUiState
import com.example.ui.components.EditorialSectionHeader
import com.example.ui.components.ForgettingCurveChart
import com.example.ui.theme.CautionAmber
import com.example.ui.theme.GentleRose
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.MasteryEmerald
import com.example.ui.theme.OxfordTeal
import com.example.ui.theme.OxfordTealBright
import com.example.ui.theme.OxfordTealDeep
import com.example.ui.theme.TerracottaAccent
import com.example.ui.theme.WarmGold
import com.example.util.ExaminerAccent
import com.example.util.TtsSpeaker

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun VocabularyMemoryLabContent(
    vocabCards: List<VocabCardEntity>,
    dailyWordState: DailyWordUiState,
    ttsSpeaker: TtsSpeaker,
    onRateVocab: (VocabCardEntity, SrsRating) -> Unit,
    onMarkLearned: (VocabCardEntity) -> Unit,
    onMarkNeedsReview: (VocabCardEntity) -> Unit,
    onGenerateFreshDailyWord: () -> Unit,
    onSaveDailyWord: (markLearned: Boolean) -> Unit,
    onOpenDictionary: () -> Unit,
    onLookupWordInDictionary: (String) -> Unit,
    onOpenAddDialog: () -> Unit
) {
    val now = System.currentTimeMillis()
    val needsReviewCards = remember(vocabCards, now) {
        vocabCards.filter { it.nextReviewEpochMs <= now }
    }

    var activeCardIndex by remember { mutableIntStateOf(0) }
    val safeCard = needsReviewCards.getOrNull(
        if (needsReviewCards.isEmpty()) 0 else activeCardIndex % needsReviewCards.size
    )
    var isRevealed by remember(safeCard?.id) { mutableStateOf(false) }

    val dailyCardInDeck = remember(vocabCards, dailyWordState.entry.word) {
        vocabCards.firstOrNull { it.word.equals(dailyWordState.entry.word, ignoreCase = true) }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            EditorialSectionHeader(
                title = "Vocabulary Memory Lab",
                subtitle = "Spaced repetition recall · Daily vocabulary & word forms",
                actionLabel = "From Dictionary",
                onActionClick = onOpenDictionary
            )
        }

        // 1. Self-Sufficient Daily Word Study Card with Word Forms
        item {
            DailyWordStudyCard(
                state = dailyWordState,
                existingDeckCard = dailyCardInDeck,
                nowMs = now,
                ttsSpeaker = ttsSpeaker,
                onPickFreshWord = onGenerateFreshDailyWord,
                onSaveDailyWord = onSaveDailyWord
            )
        }

        // 2. Needs Review Queue Header + Choose Word from Dictionary Action
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Replay,
                            contentDescription = null,
                            tint = TerracottaAccent,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "NEEDS REVIEW QUEUE (${needsReviewCards.size})",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
                        modifier = Modifier
                            .clip(CircleShape)
                            .clickable(onClick = onOpenDictionary)
                            .testTag("vocab_choose_from_dictionary_btn")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.MenuBook,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(15.dp)
                            )
                            Text(
                                text = "Choose Word",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
                Text(
                    text = "Only words needing review appear here. Search learned words in Dictionary to view them highlighted in forest green.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // 3. Active SRS Recall Flashcard (Strictly Needs Review Queue)
        if (safeCard != null) {
            item {
                val stage = VocabStage.fromName(safeCard.stage)
                val collocations = safeCard.collocationsCsv.split(",").map { it.trim() }.filter { it.isNotBlank() }

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(26.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(
                        1.2.dp,
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.28f)
                    ),
                    shadowElevation = 6.dp
                ) {
                    Column {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    Brush.linearGradient(
                                        listOf(OxfordTealDeep, OxfordTeal, OxfordTealBright)
                                    )
                                )
                                .padding(20.dp)
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "${safeCard.category.uppercase()} · ${(activeCardIndex % needsReviewCards.size) + 1} / ${needsReviewCards.size}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color(0xFFFFE5B4)
                                    )
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Surface(
                                            shape = CircleShape,
                                            color = Color.White.copy(alpha = 0.16f),
                                            modifier = Modifier
                                                .clip(CircleShape)
                                                .clickable { onLookupWordInDictionary(safeCard.word) }
                                                .testTag("vocab_card_open_dictionary")
                                        ) {
                                            Row(
                                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Rounded.MenuBook,
                                                    contentDescription = "Open in Dictionary",
                                                    tint = Color.White,
                                                    modifier = Modifier.size(13.dp)
                                                )
                                                Text(
                                                    text = "Dictionary",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = Color.White
                                                )
                                            }
                                        }
                                        Surface(
                                            shape = CircleShape,
                                            color = TerracottaAccent.copy(alpha = 0.35f),
                                            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.35f))
                                        ) {
                                            Text(
                                                text = "Needs Review",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = Color.White,
                                                fontWeight = FontWeight.Bold,
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                            )
                                        }
                                    }
                                }
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = safeCard.word,
                                            style = MaterialTheme.typography.displayMedium,
                                            color = Color.White
                                        )
                                        Text(
                                            text = "${safeCard.ipa} · ${safeCard.partOfSpeech} · ${stage.label}",
                                            style = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMonoFamily),
                                            color = Color(0xFFB7ECE1)
                                        )
                                    }
                                    Surface(
                                        shape = CircleShape,
                                        color = WarmGold.copy(alpha = 0.22f),
                                        border = BorderStroke(1.dp, WarmGold.copy(alpha = 0.55f))
                                    ) {
                                        IconButton(
                                            onClick = {
                                                ttsSpeaker.speak(safeCard.word, ExaminerAccent.BRITISH)
                                            },
                                            modifier = Modifier
                                                .size(48.dp)
                                                .testTag("vocab_play_audio")
                                        ) {
                                            Icon(
                                                imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                                                contentDescription = stringResource(R.string.cd_play_audio),
                                                tint = Color(0xFFFFE7B8)
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        Column(
                            modifier = Modifier.padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(
                                text = "Active recall prompt: ${stage.promptHint} before revealing.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            if (!isRevealed) {
                                Button(
                                    onClick = { isRevealed = true },
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .minimumInteractiveComponentSize()
                                        .testTag("vocab_reveal_button")
                                ) {
                                    Icon(Icons.Rounded.Visibility, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("Reveal Meaning, Collocations & Example")
                                }
                            }

                            AnimatedVisibility(visible = isRevealed) {
                                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                    Text(
                                        text = safeCard.definition,
                                        style = MaterialTheme.typography.titleMedium
                                    )
                                    Surface(
                                        shape = RoundedCornerShape(16.dp),
                                        color = MaterialTheme.colorScheme.surfaceContainer,
                                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                                    ) {
                                        Text(
                                            text = "\"${safeCard.contextExample}\"",
                                            style = MaterialTheme.typography.bodyMedium,
                                            modifier = Modifier.padding(14.dp)
                                        )
                                    }
                                    val cardWordForms = remember(safeCard.word) {
                                        DailyWordCatalog.findWordForms(safeCard.word)
                                    }
                                    if (cardWordForms.isNotEmpty()) {
                                        WordFormsSection(
                                            forms = cardWordForms,
                                            ttsSpeaker = ttsSpeaker
                                        )
                                    }
                                    Text("Natural Collocations", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                                    FlowRow(
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                        verticalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        collocations.forEach { col ->
                                            Surface(
                                                shape = CircleShape,
                                                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f)
                                            ) {
                                                Text(
                                                    text = col,
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                                    modifier = Modifier.padding(horizontal = 11.dp, vertical = 5.dp)
                                                )
                                            }
                                        }
                                    }
                                    Text(
                                        text = "Common mistake: ${safeCard.commonMistake}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )

                                    Spacer(modifier = Modifier.height(2.dp))
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        OutlinedButton(
                                            onClick = {
                                                onMarkNeedsReview(safeCard)
                                                activeCardIndex += 1
                                            },
                                            shape = RoundedCornerShape(14.dp),
                                            border = BorderStroke(1.dp, GentleRose.copy(alpha = 0.55f)),
                                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp),
                                            modifier = Modifier
                                                .weight(1f)
                                                .minimumInteractiveComponentSize()
                                                .testTag("vocab_rate_forgot")
                                        ) {
                                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                                Text("Needs Review", color = GentleRose, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                                                Text("Queue Now", style = MaterialTheme.typography.bodySmall)
                                            }
                                        }
                                        OutlinedButton(
                                            onClick = {
                                                onRateVocab(safeCard, SrsRating.DIFFICULT)
                                                activeCardIndex += 1
                                            },
                                            shape = RoundedCornerShape(14.dp),
                                            border = BorderStroke(1.dp, CautionAmber.copy(alpha = 0.55f)),
                                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp),
                                            modifier = Modifier
                                                .weight(0.85f)
                                                .minimumInteractiveComponentSize()
                                                .testTag("vocab_rate_difficult")
                                        ) {
                                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                                Text("Hard", color = CautionAmber, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                                                Text("In 1d", style = MaterialTheme.typography.bodySmall)
                                            }
                                        }
                                        Button(
                                            onClick = {
                                                onMarkLearned(safeCard)
                                                activeCardIndex += 1
                                            },
                                            colors = ButtonDefaults.buttonColors(containerColor = MasteryEmerald),
                                            shape = RoundedCornerShape(14.dp),
                                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp),
                                            modifier = Modifier
                                                .weight(1f)
                                                .minimumInteractiveComponentSize()
                                                .testTag("vocab_rate_easy")
                                        ) {
                                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                                Text("Learned", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                                                val nextDays = listOf(3, 7, 14, 30).firstOrNull { it > safeCard.intervalDays } ?: (safeCard.intervalDays * 2)
                                                Text("In ${nextDays}d", style = MaterialTheme.typography.bodySmall)
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, MasteryEmerald.copy(alpha = 0.35f))
                ) {
                    Column(
                        modifier = Modifier.padding(22.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = MasteryEmerald, modifier = Modifier.size(36.dp))
                        Text("All caught up!", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text(
                            text = "No words need review right now. Pick new words from the Smart Dictionary or search any learned word there.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Button(
                                onClick = onOpenDictionary,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("vocab_empty_choose_dictionary")
                            ) {
                                Icon(Icons.Rounded.MenuBook, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Choose from Dictionary")
                            }
                            OutlinedButton(
                                onClick = onOpenAddDialog,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.minimumInteractiveComponentSize()
                            ) {
                                Text("Custom Word")
                            }
                        }
                    }
                }
            }
        }

        item { ForgettingCurveChart() }
        item { Spacer(modifier = Modifier.height(78.dp)) }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun DailyWordStudyCard(
    state: DailyWordUiState,
    existingDeckCard: VocabCardEntity?,
    nowMs: Long,
    ttsSpeaker: TtsSpeaker,
    onPickFreshWord: () -> Unit,
    onSaveDailyWord: (markLearned: Boolean) -> Unit
) {
    val entry = state.entry
    val collocations = remember(entry.collocationsCsv) {
        entry.collocationsCsv.split(",").map { it.trim() }.filter { it.isNotBlank() }
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("daily_word_card"),
        shape = RoundedCornerShape(26.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.3.dp, WarmGold.copy(alpha = 0.55f)),
        shadowElevation = 6.dp
    ) {
        Column {
            // 1. Daily Word Editorial Header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.linearGradient(
                            listOf(Color(0xFF0E1B36), Color(0xFF153A52), OxfordTeal)
                        )
                    )
                    .padding(18.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = WarmGold.copy(alpha = 0.24f),
                            border = BorderStroke(1.dp, WarmGold.copy(alpha = 0.6f))
                        ) {
                            Text(
                                text = "WORD OF THE DAY · ${todayDisplayDate().uppercase()}",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFFFFE5B4),
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        OutlinedButton(
                            onClick = onPickFreshWord,
                            shape = CircleShape,
                            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.35f)),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                            modifier = Modifier.testTag("daily_word_new_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Shuffle,
                                contentDescription = null,
                                tint = Color(0xFF38E8FF),
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(5.dp))
                            Text(
                                text = "New Word",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = entry.word,
                                    style = MaterialTheme.typography.headlineLarge,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                                Surface(
                                    shape = CircleShape,
                                    color = Color(0xFF38E8FF).copy(alpha = 0.20f)
                                ) {
                                    Text(
                                        text = entry.bandLevel,
                                        style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                                        color = Color(0xFFCCF8FF),
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                    )
                                }
                            }
                            Text(
                                text = "${entry.ipa} · ${entry.partOfSpeech} · ${entry.category}",
                                style = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMonoFamily),
                                color = Color(0xFFB7ECE1)
                            )
                        }
                        Surface(
                            shape = CircleShape,
                            color = Color.White.copy(alpha = 0.14f)
                        ) {
                            IconButton(
                                onClick = {
                                    ttsSpeaker.speak(entry.word, ExaminerAccent.BRITISH)
                                },
                                modifier = Modifier
                                    .size(48.dp)
                                    .testTag("daily_word_speak_button")
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                                    contentDescription = "Pronounce daily word",
                                    tint = Color.White
                                )
                            }
                        }
                    }
                }
            }

            // 2. Meaning, Context, Word Forms (when available), Collocations & Actions
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = entry.definition,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Text(
                        text = "\"${entry.contextExample}\"",
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(12.dp)
                    )
                }

                if (entry.wordForms.isNotEmpty()) {
                    WordFormsSection(
                        forms = entry.wordForms,
                        ttsSpeaker = ttsSpeaker
                    )
                }

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    collocations.forEach { col ->
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f)
                        ) {
                            Text(
                                text = col,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                }

                if (entry.memoryAnchor.isNotBlank()) {
                    Text(
                        text = "Memory cue: ${entry.memoryAnchor}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Text(
                    text = "Tip: ${entry.commonMistake}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                if (existingDeckCard != null) {
                    val alreadyLearned = existingDeckCard.nextReviewEpochMs > nowMs
                    Surface(
                        shape = CircleShape,
                        color = if (alreadyLearned) MasteryEmerald.copy(alpha = 0.14f) else TerracottaAccent.copy(alpha = 0.14f)
                    ) {
                        Text(
                            text = if (alreadyLearned) {
                                "Saved in Deck · Learned (Next review in ${existingDeckCard.intervalDays}d)"
                            } else {
                                "Saved in Deck · Queued in Needs Review"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = if (alreadyLearned) MasteryEmerald else TerracottaAccent,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = { onSaveDailyWord(false) },
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, TerracottaAccent.copy(alpha = 0.6f)),
                        modifier = Modifier
                            .weight(1f)
                            .minimumInteractiveComponentSize()
                            .testTag("daily_word_needs_review_btn")
                    ) {
                        Icon(Icons.Rounded.Replay, contentDescription = null, tint = TerracottaAccent, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Needs Review", color = TerracottaAccent)
                    }
                    Button(
                        onClick = { onSaveDailyWord(true) },
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = MasteryEmerald),
                        modifier = Modifier
                            .weight(1f)
                            .minimumInteractiveComponentSize()
                            .testTag("daily_word_mark_learned_btn")
                    ) {
                        Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Mark Learned")
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun WordFormsSection(
    forms: List<WordFormEntry>,
    ttsSpeaker: TtsSpeaker
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("word_forms_section")
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "WORD FORMS",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Tap any form to hear",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                forms.forEach { item ->
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier
                            .clip(CircleShape)
                            .clickable {
                                ttsSpeaker.speak(item.form, ExaminerAccent.BRITISH)
                            }
                            .testTag("word_form_chip_${item.form.lowercase()}")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 11.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Text(
                                text = item.form,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = item.partOfSpeech,
                                style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                                color = MaterialTheme.colorScheme.primary
                            )
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = "Pronounce ${item.form}",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(13.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
