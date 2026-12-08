package com.example.ui.screens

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.ai.todayDisplayDate
import com.example.data.local.VocabCardEntity
import com.example.data.model.SrsRating
import com.example.data.model.VocabStage
import com.example.ui.DailyWordUiState
import com.example.ui.components.AtelierCard
import com.example.ui.components.AtelierDarkHeroCard
import com.example.ui.components.AtelierTagPill
import com.example.ui.components.AudioPlayPauseIconButton
import com.example.ui.components.ForgettingCurveChart
import com.example.ui.theme.CautionAmber
import com.example.ui.theme.DarkSlateContainer
import com.example.ui.theme.FrauncesFontFamily
import com.example.ui.theme.GentleRose
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.LocalFluentPathDarkTheme
import com.example.ui.theme.MasteryEmerald
import com.example.ui.theme.WarmGoldSoft
import com.example.ui.theme.WarmSandContainer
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
    val isDark = LocalFluentPathDarkTheme.current
    val now = System.currentTimeMillis()
    val needsReviewCards = remember(vocabCards, now) {
        vocabCards.filter { it.nextReviewEpochMs <= now }
    }

    var activeCardIndex by remember { mutableIntStateOf(0) }
    val safeCard = needsReviewCards.getOrNull(
        if (needsReviewCards.isEmpty()) 0 else activeCardIndex % needsReviewCards.size
    )
    var isRevealed by remember(safeCard?.id) { mutableStateOf(false) }
    var showReviewDeck by remember { mutableStateOf(false) }
    var showSpacedInfoDialog by remember { mutableStateOf(false) }
    var activeRecallDraft by remember(dailyWordState.entry.word) { mutableStateOf("") }
    var activeRecallResult by remember(dailyWordState.entry.word) { mutableStateOf<String?>(null) }

    val playbackSnap by ttsSpeaker.playbackState.collectAsStateWithLifecycle()
    val entry = dailyWordState.entry
    val collocations = remember(entry.collocationsCsv) {
        entry.collocationsCsv.split(",").map { it.trim() }.filter { it.isNotBlank() }
    }
    val dailyKey = "daily_word_${entry.word}"
    val dailyExampleKey = "daily_example_${entry.word}"

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 1. SPACED REPETITION MEMORY LAB Gold Pill + Subtitle
        item {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                AtelierTagPill(text = "SPACED REPETITION MEMORY LAB")
                Text(
                    text = "Remember the words you actually use.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // 2. Restored Rich WORD OF THE DAY Segment
        item {
            AtelierDarkHeroCard(
                modifier = Modifier.testTag("daily_word_card")
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = "WORD OF THE DAY · ${todayDisplayDate().uppercase()}",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFamily = JetBrainsMonoFamily,
                                    letterSpacing = 0.9.sp,
                                    fontSize = 10.sp
                                ),
                                color = Color(0xFFD5C48D)
                            )
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = WarmGoldSoft
                                ) {
                                    Text(
                                        text = entry.bandLevel,
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontFamily = JetBrainsMonoFamily,
                                            fontWeight = FontWeight.SemiBold,
                                            fontSize = 10.sp
                                        ),
                                        color = Color(0xFF0B2E33),
                                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                                    )
                                }
                                Surface(
                                    shape = CircleShape,
                                    color = Color.White.copy(alpha = 0.14f)
                                ) {
                                    Text(
                                        text = entry.category,
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontFamily = JetBrainsMonoFamily,
                                            fontSize = 10.sp
                                        ),
                                        color = Color(0xFFD8EBE7),
                                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                                    )
                                }
                            }
                        }

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            IconButton(
                                onClick = { onLookupWordInDictionary(entry.word) },
                                modifier = Modifier
                                    .size(34.dp)
                                    .testTag("daily_word_dictionary_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.MenuBook,
                                    contentDescription = "Look up word in dictionary",
                                    tint = Color(0xFFD8EBE7),
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            IconButton(
                                onClick = onGenerateFreshDailyWord,
                                modifier = Modifier
                                    .size(34.dp)
                                    .testTag("daily_word_new_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Shuffle,
                                    contentDescription = "New daily word",
                                    tint = Color(0xFFD5C48D),
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            AudioPlayPauseIconButton(
                                isPlaying = playbackSnap.isPlayingKey(dailyKey),
                                isPaused = playbackSnap.isPausedKey(dailyKey),
                                onClick = {
                                    ttsSpeaker.togglePlayPause(
                                        key = dailyKey,
                                        text = entry.word,
                                        accent = ExaminerAccent.BRITISH
                                    )
                                },
                                containerColor = Color.White.copy(alpha = 0.14f),
                                activeContainerColor = Color.White.copy(alpha = 0.25f),
                                contentTint = Color.White,
                                activeContentTint = Color(0xFFF3DE9A),
                                buttonSize = 36.dp,
                                iconSize = 18.dp,
                                testTagValue = "daily_word_speak_button"
                            )
                        }
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = entry.word,
                            style = MaterialTheme.typography.displayMedium.copy(
                                fontFamily = FrauncesFontFamily,
                                fontWeight = FontWeight.Medium,
                                fontSize = 34.sp
                            ),
                            color = Color(0xFFFAF7ED)
                        )
                        Text(
                            text = "${entry.ipa} · ${entry.partOfSpeech}",
                            style = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMonoFamily),
                            color = Color(0xFFB5C8C6)
                        )
                    }

                    Text(
                        text = entry.definition,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFFECE8DC)
                    )

                    // Context Example with Play/Pause audio button
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = Color.White.copy(alpha = 0.08f),
                        border = BorderStroke(0.8.dp, Color.White.copy(alpha = 0.15f))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(3.dp)
                            ) {
                                Text(
                                    text = "IN CONTEXT",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontFamily = JetBrainsMonoFamily,
                                        fontSize = 9.sp,
                                        letterSpacing = 0.8.sp
                                    ),
                                    color = Color(0xFFD5C48D)
                                )
                                Text(
                                    text = "“${entry.contextExample}”",
                                    style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                                    color = Color(0xFFFAF7ED)
                                )
                            }
                            AudioPlayPauseIconButton(
                                isPlaying = playbackSnap.isPlayingKey(dailyExampleKey),
                                isPaused = playbackSnap.isPausedKey(dailyExampleKey),
                                onClick = {
                                    ttsSpeaker.togglePlayPause(
                                        key = dailyExampleKey,
                                        text = entry.contextExample,
                                        accent = ExaminerAccent.BRITISH
                                    )
                                },
                                containerColor = Color.White.copy(alpha = 0.12f),
                                activeContainerColor = Color.White.copy(alpha = 0.24f),
                                contentTint = Color.White,
                                activeContentTint = Color(0xFFF3DE9A),
                                buttonSize = 34.dp,
                                iconSize = 16.dp,
                                testTagValue = "daily_word_example_speak_button"
                            )
                        }
                    }

                    // Natural Collocations
                    if (collocations.isNotEmpty()) {
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "NATURAL COLLOCATIONS",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFamily = JetBrainsMonoFamily,
                                    fontSize = 9.sp,
                                    letterSpacing = 0.8.sp
                                ),
                                color = Color(0xFFB5C8C6)
                            )
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                collocations.forEach { collocation ->
                                    Surface(
                                        shape = CircleShape,
                                        color = Color(0xFF194B4E)
                                    ) {
                                        Text(
                                            text = collocation,
                                            style = MaterialTheme.typography.labelSmall.copy(
                                                fontFamily = JetBrainsMonoFamily,
                                                fontSize = 10.sp
                                            ),
                                            color = Color(0xFFD8EBE7),
                                            modifier = Modifier.padding(horizontal = 11.dp, vertical = 5.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Word Forms (Word Family)
                    if (entry.wordForms.isNotEmpty()) {
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            entry.wordForms.forEach { wf ->
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = Color.White.copy(alpha = 0.08f)
                                ) {
                                    Text(
                                        text = "${wf.form} (${wf.partOfSpeech})",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontFamily = JetBrainsMonoFamily,
                                            fontSize = 10.sp
                                        ),
                                        color = Color(0xFFD8EBE7),
                                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }
                    }

                    // Common Mistake & Memory Anchor Tips
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = Color(0xFF0A2226),
                        border = BorderStroke(0.8.dp, Color.White.copy(alpha = 0.12f))
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.Top,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.WarningAmber,
                                    contentDescription = null,
                                    tint = Color(0xFFF3C37A),
                                    modifier = Modifier.size(16.dp).padding(top = 1.dp)
                                )
                                Text(
                                    text = entry.commonMistake,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFFE7DFCB)
                                )
                            }
                            HorizontalDivider(color = Color.White.copy(alpha = 0.10f))
                            Row(
                                verticalAlignment = Alignment.Top,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Lightbulb,
                                    contentDescription = null,
                                    tint = Color(0xFF7BE0CA),
                                    modifier = Modifier.size(16.dp).padding(top = 1.dp)
                                )
                                Text(
                                    text = entry.memoryAnchor,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFFCDE5DF)
                                )
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = { onSaveDailyWord(false) },
                            shape = CircleShape,
                            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.25f)),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("daily_word_needs_review_btn")
                        ) {
                            Text("Needs Review", style = MaterialTheme.typography.labelSmall, color = Color(0xFFEBE4CF))
                        }
                        Button(
                            onClick = { onSaveDailyWord(true) },
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MasteryEmerald,
                                contentColor = Color.White
                            ),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("daily_word_mark_learned_btn")
                        ) {
                            Text("Mark Learned", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }
            }
        }

        // 3. ACTIVE RECALL DRILL Cream Card (Mockup 10)
        item {
            AtelierCard {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "ACTIVE RECALL DRILL",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFamily = JetBrainsMonoFamily,
                            letterSpacing = 0.9.sp,
                            fontSize = 10.sp
                        ),
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "Write a sentence using “${entry.word}”.",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontFamily = FrauncesFontFamily,
                            fontWeight = FontWeight.Medium
                        ),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = if (isDark) DarkSlateContainer else WarmSandContainer
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Box(modifier = Modifier.weight(1f)) {
                                if (activeRecallDraft.isEmpty()) {
                                    Text(
                                        text = "Your sentence...",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                BasicTextField(
                                    value = activeRecallDraft,
                                    onValueChange = {
                                        activeRecallDraft = it
                                        activeRecallResult = null
                                    },
                                    textStyle = MaterialTheme.typography.bodyMedium.copy(
                                        color = MaterialTheme.colorScheme.onSurface
                                    ),
                                    cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                            if (activeRecallDraft.isNotBlank()) {
                                Surface(
                                    shape = CircleShape,
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier
                                        .clip(CircleShape)
                                        .clickable {
                                            val containsWord = activeRecallDraft.contains(entry.word.take(4), ignoreCase = true)
                                            activeRecallResult = if (containsWord) {
                                                "Good use! Example: \"${entry.contextExample}\""
                                            } else {
                                                "Try including '${entry.word}' naturally in your sentence."
                                            }
                                        }
                                ) {
                                    Text(
                                        text = "CHECK",
                                        style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                                        color = MaterialTheme.colorScheme.onPrimary,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                    )
                                }
                            }
                        }
                    }
                    activeRecallResult?.let { msg ->
                        Text(
                            text = msg,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }

        // 4. SRS CURVE + Why spaced revision works (Mockup 10)
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "SRS CURVE",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFamily = JetBrainsMonoFamily,
                            letterSpacing = 1.0.sp
                        ),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "Why spaced revision works",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .clip(CircleShape)
                            .clickable { showSpacedInfoDialog = true }
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
                ForgettingCurveChart()
            }
        }

        // 5. Due Vocabulary Cards + REVIEW NOW CTA (Mockup 10)
        item {
            AtelierCard {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Text(
                            text = "Due Vocabulary Cards",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontFamily = FrauncesFontFamily,
                                fontWeight = FontWeight.Medium
                            ),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = if (needsReviewCards.isEmpty()) {
                                "All words caught up for today"
                            } else {
                                "${needsReviewCards.size} words ready for review"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Button(
                        onClick = { showReviewDeck = !showReviewDeck },
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                        modifier = Modifier.minimumInteractiveComponentSize()
                    ) {
                        Text(
                            text = if (showReviewDeck) "HIDE DECK" else "REVIEW NOW",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFamily,
                                fontWeight = FontWeight.SemiBold
                            )
                        )
                    }
                }
            }
        }

        // Expandable Active Flashcard Deck when reviewing (or when queue tapped)
        item {
            AnimatedVisibility(visible = showReviewDeck) {
                if (safeCard != null) {
                    val stage = VocabStage.fromName(safeCard.stage)
                    val flashKey = "vocab_flash_${safeCard.id}"
                    AtelierCard {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "${safeCard.category.uppercase()} · ${(activeCardIndex % needsReviewCards.size) + 1}/${needsReviewCards.size}",
                                    style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    TextButton(
                                        onClick = { onLookupWordInDictionary(safeCard.word) },
                                        modifier = Modifier.testTag("vocab_card_open_dictionary")
                                    ) {
                                        Icon(Icons.Rounded.MenuBook, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Dictionary", style = MaterialTheme.typography.labelSmall)
                                    }
                                    AudioPlayPauseIconButton(
                                        isPlaying = playbackSnap.isPlayingKey(flashKey),
                                        isPaused = playbackSnap.isPausedKey(flashKey),
                                        onClick = {
                                            ttsSpeaker.togglePlayPause(
                                                key = flashKey,
                                                text = safeCard.word,
                                                accent = ExaminerAccent.BRITISH
                                            )
                                        },
                                        buttonSize = 36.dp,
                                        iconSize = 18.dp,
                                        testTagValue = "vocab_play_audio"
                                    )
                                }
                            }
                            Text(
                                text = safeCard.word,
                                style = MaterialTheme.typography.headlineMedium.copy(fontFamily = FrauncesFontFamily)
                            )
                            Text(
                                text = "${safeCard.ipa} · ${safeCard.partOfSpeech} · ${stage.label}",
                                style = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMonoFamily),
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
                                    Text("Reveal Meaning & Collocations")
                                }
                            } else {
                                Text(safeCard.definition, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
                                Text("\"${safeCard.contextExample}\"", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    OutlinedButton(
                                        onClick = {
                                            onMarkNeedsReview(safeCard)
                                            activeCardIndex += 1
                                        },
                                        shape = RoundedCornerShape(12.dp),
                                        border = BorderStroke(1.dp, GentleRose.copy(alpha = 0.5f)),
                                        modifier = Modifier.weight(1f).testTag("vocab_rate_forgot")
                                    ) {
                                        Text("Forgot", color = GentleRose, style = MaterialTheme.typography.labelSmall)
                                    }
                                    OutlinedButton(
                                        onClick = {
                                            onRateVocab(safeCard, SrsRating.DIFFICULT)
                                            activeCardIndex += 1
                                        },
                                        shape = RoundedCornerShape(12.dp),
                                        border = BorderStroke(1.dp, CautionAmber.copy(alpha = 0.5f)),
                                        modifier = Modifier.weight(1f).testTag("vocab_rate_difficult")
                                    ) {
                                        Text("Hard", color = CautionAmber, style = MaterialTheme.typography.labelSmall)
                                    }
                                    Button(
                                        onClick = {
                                            onMarkLearned(safeCard)
                                            activeCardIndex += 1
                                        },
                                        shape = RoundedCornerShape(12.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = MasteryEmerald),
                                        modifier = Modifier.weight(1f).testTag("vocab_rate_easy")
                                    ) {
                                        Text("Easy", style = MaterialTheme.typography.labelSmall)
                                    }
                                }
                            }
                        }
                    }
                } else {
                    AtelierCard {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = MasteryEmerald, modifier = Modifier.size(30.dp))
                            Text("All review cards completed!", style = MaterialTheme.typography.titleSmall)
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedButton(
                                    onClick = onOpenDictionary,
                                    modifier = Modifier.testTag("vocab_empty_choose_dictionary")
                                ) {
                                    Text("Choose Word")
                                }
                                Button(onClick = onOpenAddDialog) {
                                    Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Custom Word")
                                }
                            }
                        }
                    }
                }
            }
        }

        // Bottom caption matching Mockup 10
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Needs Review · Active Recall · Word Forms",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
            }
        }

        item { Spacer(modifier = Modifier.height(14.dp)) }
    }

    if (showSpacedInfoDialog) {
        AlertDialog(
            onDismissRequest = { showSpacedInfoDialog = false },
            title = { Text("Why Spaced Revision Works") },
            text = {
                Text(
                    "Reviewing words right before you forget them—after 1, 3, 7, and 14 days—strengthens long-term recall with far less total study time."
                )
            },
            confirmButton = {
                TextButton(onClick = { showSpacedInfoDialog = false }) {
                    Text("Got it")
                }
            }
        )
    }
}
