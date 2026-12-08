package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.listening.IeltsListeningCatalog
import com.example.data.listening.ListeningDrillTest
import com.example.data.listening.ListeningQuestionKind
import com.example.data.model.IeltsTrack
import com.example.ui.components.AtelierDarkHeroCard
import com.example.ui.components.AtelierSubpageHeader
import com.example.ui.components.AtelierTagPill
import com.example.ui.components.FrostedGlassSurface
import com.example.ui.components.TactileGlassCardButton
import com.example.ui.components.adaptiveCardSubtitleColor
import com.example.ui.components.adaptiveCardTitleColor
import com.example.ui.theme.FrauncesFontFamily
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.MasteryEmerald
import com.example.ui.theme.OxfordTeal
import com.example.ui.theme.SlateIndigo
import com.example.util.TtsSpeaker
import java.util.Locale

@Composable
fun ListeningLabScreen(
    onRecordResult: (title: String, isCorrect: Boolean, isExamMode: Boolean) -> Unit,
    onBack: () -> Unit
) {
    var selectedTrack by rememberSaveable { mutableStateOf(IeltsTrack.ACADEMIC) }
    var activeDrillId by rememberSaveable { mutableStateOf<String?>(null) }
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var selectedTopic by rememberSaveable { mutableStateOf("All") }
    val completedScores = remember { mutableStateMapOf<String, Pair<Int, Int>>() }

    val trackDrills = remember(selectedTrack) { IeltsListeningCatalog.drillsForTrack(selectedTrack) }
    val activeDrill = activeDrillId?.let { id ->
        (IeltsListeningCatalog.academicDrills + IeltsListeningCatalog.generalDrills).firstOrNull { it.id == id }
    }

    if (activeDrill != null) {
        val currentTrackList = IeltsListeningCatalog.drillsForTrack(activeDrill.track)
        val nextDrill = currentTrackList.firstOrNull { it.number == activeDrill.number + 1 }
        ListeningActiveDrillWorkspace(
            drill = activeDrill,
            totalInTrack = currentTrackList.size,
            hasNextDrill = nextDrill != null,
            onBackToLibrary = { activeDrillId = null },
            onNextDrill = { activeDrillId = nextDrill?.id },
            onRecordDrill = { title, correct, total, isExam ->
                completedScores[activeDrill.id] = correct to total
                val passed = total > 0 && (correct.toDouble() / total.toDouble()) >= 0.65
                onRecordResult(title, passed, isExam)
            }
        )
    } else {
        ListeningLibraryScreen(
            selectedTrack = selectedTrack,
            drills = trackDrills,
            searchQuery = searchQuery,
            selectedTopic = selectedTopic,
            completedScores = completedScores,
            onSelectTrack = { track ->
                selectedTrack = track
                selectedTopic = "All"
            },
            onSearchChange = { searchQuery = it },
            onSelectTopic = { selectedTopic = it },
            onSelectDrill = { activeDrillId = it.id },
            onBack = onBack
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ListeningLibraryScreen(
    selectedTrack: IeltsTrack,
    drills: List<ListeningDrillTest>,
    searchQuery: String,
    selectedTopic: String,
    completedScores: Map<String, Pair<Int, Int>>,
    onSelectTrack: (IeltsTrack) -> Unit,
    onSearchChange: (String) -> Unit,
    onSelectTopic: (String) -> Unit,
    onSelectDrill: (ListeningDrillTest) -> Unit,
    onBack: () -> Unit
) {
    val topics = remember(drills) { listOf("All") + drills.map { it.topicTag }.distinct() }
    val filteredDrills = remember(drills, searchQuery, selectedTopic) {
        val q = searchQuery.trim().lowercase(Locale.US)
        drills.filter { drill ->
            val topicOk = selectedTopic == "All" || drill.topicTag == selectedTopic
            val queryOk = q.isEmpty() ||
                drill.title.lowercase(Locale.US).contains(q) ||
                drill.subtitle.lowercase(Locale.US).contains(q) ||
                drill.partLabel.lowercase(Locale.US).contains(q) ||
                drill.topicTag.lowercase(Locale.US).contains(q) ||
                String.format(Locale.US, "%02d", drill.number).contains(q)
            topicOk && queryOk
        }
    }

    val trackDoneCount = drills.count { completedScores.containsKey(it.id) }
    val strategies = if (selectedTrack == IeltsTrack.ACADEMIC) {
        listOf("SIGNPOSTING", "LECTURE NOTES", "SEMINAR TURNS", "PARAPHRASING")
    } else {
        listOf("SELF-CORRECTIONS", "NUMBERS & DATES", "FORM FILLING", "VENUE CHANGES")
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    AtelierSubpageHeader(
                        title = "Listening Lab",
                        subtitle = "30 Academic · 30 General Drills",
                        onBack = onBack,
                        backTestTag = "listening_back_button"
                    )
                    AtelierTagPill(text = "IELTS LISTENING · 60 AUDIO DRILLS")
                    Text(
                        text = "Train on realistic British, Australian, and American audio with distractor traps and scripts.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Frosted Academic / General Segmented Switcher
            item {
                FrostedGlassSurface(
                    shape = CircleShape,
                    blurRadius = 16.dp,
                    elevation = 4.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(5.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        listOf(
                            IeltsTrack.ACADEMIC to "Academic (30)",
                            IeltsTrack.GENERAL_TRAINING to "General (30)"
                        ).forEach { (track, label) ->
                            val isSelected = selectedTrack == track
                            Surface(
                                shape = CircleShape,
                                color = if (isSelected) MaterialTheme.colorScheme.primary else Color.Transparent,
                                modifier = Modifier
                                    .weight(1f)
                                    .minimumInteractiveComponentSize()
                                    .clip(CircleShape)
                                    .clickable { onSelectTrack(track) }
                                    .testTag("listening_track_${track.name.lowercase(Locale.US)}")
                            ) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier.padding(vertical = 11.dp)
                                ) {
                                    Text(
                                        text = label,
                                        style = MaterialTheme.typography.labelMedium.copy(
                                            fontFamily = JetBrainsMonoFamily,
                                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                                        ),
                                        color = if (isSelected) Color(0xFFFAF7ED) else adaptiveCardSubtitleColor()
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Dark Hero Overview
            item {
                AtelierDarkHeroCard {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = if (selectedTrack == IeltsTrack.ACADEMIC) {
                                    "ACADEMIC PARTS 3 & 4"
                                } else {
                                    "GENERAL PARTS 1 & 2"
                                },
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFamily = JetBrainsMonoFamily,
                                    letterSpacing = 1.sp,
                                    fontSize = 10.sp
                                ),
                                color = Color(0xFFB5C8C4)
                            )
                            AtelierTagPill(
                                text = "$trackDoneCount / ${drills.size} DONE",
                                isGold = true
                            )
                        }
                        Text(
                            text = if (selectedTrack == IeltsTrack.ACADEMIC) {
                                "30 university lectures and seminar tutorials testing academic note completion and inference."
                            } else {
                                "30 everyday bookings, community briefings, and workplace guides testing form completion and distractors."
                            },
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontFamily = FrauncesFontFamily,
                                lineHeight = 23.sp
                            ),
                            color = Color(0xFFFAF7ED)
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            strategies.forEach { tag ->
                                AtelierTagPill(text = tag, isGold = false, onDarkSurface = true)
                            }
                        }
                    }
                }
            }

            // Search bar
            item {
                FrostedGlassSurface(
                    shape = RoundedCornerShape(18.dp),
                    blurRadius = 14.dp,
                    elevation = 3.dp
                ) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = onSearchChange,
                        singleLine = true,
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Rounded.Search,
                                contentDescription = "Search listening drills",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        },
                        trailingIcon = if (searchQuery.isNotEmpty()) {
                            {
                                IconButton(onClick = { onSearchChange("") }) {
                                    Icon(Icons.Rounded.Close, contentDescription = "Clear search")
                                }
                            }
                        } else null,
                        placeholder = {
                            Text("Search topic, part, or drill number...", style = MaterialTheme.typography.bodySmall)
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color.Transparent,
                            unfocusedBorderColor = Color.Transparent
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("listening_search_input")
                    )
                }
            }

            // Topic filter row
            item {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(vertical = 2.dp)
                ) {
                    items(topics) { topic ->
                        FilterChip(
                            selected = selectedTopic == topic,
                            onClick = { onSelectTopic(topic) },
                            label = { Text(topic) }
                        )
                    }
                }
            }

            item {
                Text(
                    text = "SHOWING ${filteredDrills.size} OF ${drills.size} ${selectedTrack.displayName.uppercase(Locale.US)} DRILLS",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = JetBrainsMonoFamily,
                        letterSpacing = 0.8.sp,
                        fontSize = 10.sp
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            items(filteredDrills, key = { it.id }) { drill ->
                val result = completedScores[drill.id]
                val prefix = if (drill.track == IeltsTrack.ACADEMIC) "AC" else "GT"
                val codeLabel = String.format(Locale.US, "%s %02d", prefix, drill.number)
                TactileGlassCardButton(
                    accentColor = when {
                        result != null -> MasteryEmerald
                        drill.track == IeltsTrack.ACADEMIC -> SlateIndigo
                        else -> OxfordTeal
                    },
                    onClick = { onSelectDrill(drill) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("listening_drill_card_${drill.id}")
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                AtelierTagPill(text = codeLabel, isGold = true)
                                Text(
                                    text = drill.partLabel.uppercase(Locale.US),
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontFamily = JetBrainsMonoFamily,
                                        fontSize = 10.sp
                                    ),
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }

                            if (result != null) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.CheckCircle,
                                        contentDescription = "Completed",
                                        tint = MasteryEmerald,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = "${result.first}/${result.second}",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontFamily = JetBrainsMonoFamily,
                                            fontWeight = FontWeight.Bold
                                        ),
                                        color = MasteryEmerald
                                    )
                                }
                            } else {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                    contentDescription = "Open $codeLabel",
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }

                        Text(
                            text = drill.title,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontFamily = FrauncesFontFamily,
                                fontWeight = FontWeight.Medium,
                                lineHeight = 22.sp
                            ),
                            color = adaptiveCardTitleColor(),
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = drill.subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = adaptiveCardSubtitleColor(),
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${drill.topicTag} · ${drill.recommendedAccent.label}",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFamily = JetBrainsMonoFamily,
                                    fontSize = 10.sp
                                ),
                                color = MaterialTheme.colorScheme.secondary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "${drill.questions.size} Qs",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFamily = JetBrainsMonoFamily,
                                    fontSize = 10.sp
                                ),
                                color = adaptiveCardSubtitleColor()
                            )
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(20.dp)) }
        }
    }
}

@Composable
private fun ListeningActiveDrillWorkspace(
    drill: ListeningDrillTest,
    totalInTrack: Int,
    hasNextDrill: Boolean,
    onBackToLibrary: () -> Unit,
    onNextDrill: () -> Unit,
    onRecordDrill: (title: String, correct: Int, total: Int, isExam: Boolean) -> Unit
) {
    val context = LocalContext.current
    val ttsSpeaker = remember { TtsSpeaker(context) }
    val playbackSnap by ttsSpeaker.playbackState.collectAsStateWithLifecycle()

    var isExamOnePlayMode by remember { mutableStateOf(false) }
    var accent by remember(drill.id) { mutableStateOf(drill.recommendedAccent) }
    var speechRate by remember { mutableFloatStateOf(1.0f) }
    var playCount by remember(drill.id, isExamOnePlayMode) { mutableIntStateOf(0) }
    var showTranscript by remember(drill.id) { mutableStateOf(false) }
    val selectedChoices = remember(drill.id) { mutableStateMapOf<String, Int>() }
    val typedAnswers = remember(drill.id) { mutableStateMapOf<String, String>() }
    var checked by remember(drill.id) { mutableStateOf(false) }

    val audioKey = "listening_${drill.id}"
    val isThisPlaying = playbackSnap.isPlayingKey(audioKey)
    val isThisPaused = playbackSnap.isPausedKey(audioKey)

    DisposableEffect(Unit) {
        onDispose { ttsSpeaker.shutdown() }
    }

    BackHandler {
        ttsSpeaker.stop()
        onBackToLibrary()
    }

    val canPlay = !isExamOnePlayMode || playCount == 0
    val estimatedDurationSec = (drill.script.split(" ").size / 2.3).toInt().coerceIn(45, 110)
    val elapsedSec = (playbackSnap.progress * estimatedDurationSec).toInt()

    val answeredCount = drill.questions.count { q ->
        when (q.kind) {
            ListeningQuestionKind.CHOICE -> selectedChoices[q.id] != null
            ListeningQuestionKind.TEXT_INPUT -> !typedAnswers[q.id].isNullOrBlank()
        }
    }
    val correctCount = drill.questions.count { q ->
        when (q.kind) {
            ListeningQuestionKind.CHOICE -> selectedChoices[q.id] == q.correctIndex
            ListeningQuestionKind.TEXT_INPUT -> q.isTextCorrect(typedAnswers[q.id].orEmpty())
        }
    }

    val trackPrefix = if (drill.track == IeltsTrack.ACADEMIC) "Academic" else "General"

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                AtelierSubpageHeader(
                    title = String.format(Locale.US, "%s %02d / %02d", trackPrefix, drill.number, totalInTrack),
                    subtitle = "$answeredCount / ${drill.questions.size} answered",
                    onBack = {
                        ttsSpeaker.stop()
                        onBackToLibrary()
                    },
                    backTestTag = "listening_workspace_back"
                )
            }

            item {
                AtelierDarkHeroCard {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        AtelierTagPill(
                            text = "${drill.track.displayName.uppercase(Locale.US)} · ${drill.partLabel.uppercase(Locale.US)}",
                            isGold = true
                        )
                        Text(
                            text = drill.title,
                            style = MaterialTheme.typography.headlineSmall.copy(
                                fontFamily = FrauncesFontFamily,
                                fontWeight = FontWeight.Medium
                            ),
                            color = Color(0xFFFAF7ED)
                        )
                        Text(
                            text = drill.subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFD6E3E0)
                        )
                        Text(
                            text = "Distractor focus: ${drill.distractorFocus}",
                            style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                            color = Color(0xFFF3E2AF)
                        )
                    }
                }
            }

            item {
                ListeningAudioControlsCard(
                    drill = drill,
                    isPlaying = isThisPlaying,
                    isPaused = isThisPaused,
                    canPlay = canPlay,
                    elapsedSec = elapsedSec,
                    estimatedDurationSec = estimatedDurationSec,
                    showTranscript = showTranscript,
                    checked = checked,
                    isExamOnePlayMode = isExamOnePlayMode,
                    accent = accent,
                    speechRate = speechRate,
                    onPlayPauseToggle = {
                        val activeRate = if (isExamOnePlayMode) 1.0f else speechRate
                        when {
                            isThisPlaying -> ttsSpeaker.pause()
                            isThisPaused -> ttsSpeaker.resume()
                            canPlay -> {
                                playCount += 1
                                ttsSpeaker.speak(
                                    text = drill.script,
                                    accent = accent,
                                    speechRate = activeRate,
                                    key = audioKey
                                )
                            }
                        }
                    },
                    onStopAudio = { ttsSpeaker.stop() },
                    onToggleTranscript = { showTranscript = !showTranscript },
                    onSelectRate = { speechRate = it },
                    onSelectAccent = { accent = it },
                    onToggleExamMode = { enabled ->
                        isExamOnePlayMode = enabled
                        if (enabled) {
                            speechRate = 1.0f
                            showTranscript = false
                        }
                    }
                )
            }

            items(drill.questions, key = { it.id }) { q ->
                ListeningQuestionCard(
                    question = q,
                    selectedChoice = selectedChoices[q.id],
                    typedAnswer = typedAnswers[q.id].orEmpty(),
                    checked = checked,
                    onSelectChoice = { idx -> selectedChoices[q.id] = idx },
                    onTypedAnswerChange = { value -> typedAnswers[q.id] = value }
                )
            }

            item {
                if (!checked) {
                    Button(
                        onClick = {
                            ttsSpeaker.stop()
                            checked = true
                            onRecordDrill(drill.title, correctCount, drill.questions.size, isExamOnePlayMode)
                        },
                        enabled = answeredCount > 0,
                        shape = RoundedCornerShape(18.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                            .testTag("listening_check_button")
                    ) {
                        Text(
                            text = if (answeredCount == drill.questions.size) {
                                "Check All ${drill.questions.size} Answers"
                            } else {
                                "Check Answers ($answeredCount / ${drill.questions.size} Answered)"
                            },
                            style = MaterialTheme.typography.titleSmall
                        )
                    }
                } else {
                    ListeningResultsCard(
                        drill = drill,
                        correctCount = correctCount,
                        hasNextDrill = hasNextDrill,
                        onRetake = {
                            ttsSpeaker.stop()
                            selectedChoices.clear()
                            typedAnswers.clear()
                            checked = false
                            playCount = 0
                        },
                        onNextDrill = {
                            ttsSpeaker.stop()
                            onNextDrill()
                        },
                        onBackToLibrary = {
                            ttsSpeaker.stop()
                            onBackToLibrary()
                        }
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(20.dp)) }
        }
    }
}
