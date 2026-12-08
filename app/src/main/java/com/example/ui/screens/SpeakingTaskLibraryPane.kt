package com.example.ui.screens

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.IeltsTrack
import com.example.data.model.SpeakingPrompt
import com.example.ui.components.AtelierSubpageHeader
import com.example.ui.components.AtelierTagPill
import com.example.ui.components.FrostedGlassSurface
import com.example.ui.components.TactileGlassCardButton
import com.example.ui.components.adaptiveCardSubtitleColor
import com.example.ui.components.adaptiveCardTitleColor
import com.example.ui.theme.FrauncesFontFamily
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.OxfordTeal
import com.example.ui.theme.OxfordTealDeep
import com.example.ui.theme.SlateIndigo
import com.example.ui.theme.TerracottaAccent
import java.util.Locale

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SpeakingTaskLibraryPane(
    selectedTrack: IeltsTrack,
    tasks: List<SpeakingPrompt>,
    selectedPartFilter: Int,
    searchQuery: String,
    onSelectTrack: (IeltsTrack) -> Unit,
    onSelectPartFilter: (Int) -> Unit,
    onSearchChange: (String) -> Unit,
    onSelectTask: (SpeakingPrompt) -> Unit,
    onNavigateNextActivity: (String) -> Unit,
    onBack: () -> Unit
) {
    val indexedTasks = remember(tasks) { tasks.mapIndexed { index, prompt -> (index + 1) to prompt } }
    val partFilters = listOf(0 to "All", 1 to "Part 1", 2 to "Part 2", 3 to "Part 3")

    val filteredTasks = remember(indexedTasks, selectedPartFilter, searchQuery) {
        val q = searchQuery.trim().lowercase(Locale.US)
        indexedTasks.filter { (number, prompt) ->
            val partMatches = selectedPartFilter == 0 || prompt.part == selectedPartFilter
            val queryMatches = q.isEmpty() ||
                prompt.topic.lowercase(Locale.US).contains(q) ||
                prompt.promptText.lowercase(Locale.US).contains(q) ||
                prompt.bulletPoints.any { it.lowercase(Locale.US).contains(q) } ||
                "part ${prompt.part}".contains(q) ||
                String.format(Locale.US, "%02d", number).contains(q)
            partMatches && queryMatches
        }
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
                        title = "Speaking Lab",
                        subtitle = "30 Academic · 30 General Tasks",
                        onBack = onBack,
                        backTestTag = "speaking_back_button",
                        trailingContent = {
                            TextButton(
                                onClick = { onNavigateNextActivity("examiner_simulator") },
                                modifier = Modifier.testTag("speaking_launch_examiner_sim")
                            ) {
                                Text("Mock", style = MaterialTheme.typography.labelLarge)
                            }
                        }
                    )
                    AtelierTagPill(text = "IELTS SPEAKING · 60 EXAM TASKS")
                    Text(
                        text = "Practise Part 1 interviews, Part 2 two-minute cue cards, and Part 3 analytical discussions with live voice scoring.",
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
                                    .testTag("speaking_track_${track.name.lowercase(Locale.US)}")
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

            // Hero Studio Banner
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(166.dp),
                    shape = RoundedCornerShape(24.dp),
                    color = OxfordTealDeep,
                    shadowElevation = 5.dp
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        Image(
                            painter = painterResource(id = R.drawable.img_speaking_studio),
                            contentDescription = stringResource(R.string.cd_speaking_banner),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.horizontalGradient(
                                        colors = listOf(
                                            OxfordTealDeep.copy(alpha = 0.90f),
                                            OxfordTealDeep.copy(alpha = 0.52f),
                                            OxfordTealDeep.copy(alpha = 0.18f)
                                        )
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(18.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                AtelierTagPill(
                                    text = if (selectedTrack == IeltsTrack.ACADEMIC) "ACADEMIC TRACK" else "GENERAL TRACK",
                                    isGold = true,
                                    onDarkSurface = true
                                )
                                AtelierTagPill(
                                    text = "10 P1 · 10 P2 · 10 P3",
                                    onDarkSurface = true
                                )
                            }
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = if (selectedTrack == IeltsTrack.ACADEMIC) {
                                        "Academic Seminars & Cue Cards"
                                    } else {
                                        "Everyday Fluency & Real-Life Cards"
                                    },
                                    style = MaterialTheme.typography.headlineSmall.copy(
                                        fontFamily = FrauncesFontFamily,
                                        fontWeight = FontWeight.Medium
                                    ),
                                    color = Color(0xFFFAF7ED)
                                )
                                Text(
                                    text = if (selectedTrack == IeltsTrack.ACADEMIC) {
                                        "Research, university life, science, policy, and structured 2-minute academic turns."
                                    } else {
                                        "Hometown, work routines, community life, travel stories, and practical discussions."
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFFE3ECE9)
                                )
                            }
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                listOf("BRITISH / US / AU", "LIVE MIC", "BAND RUBRIC").forEach { tag ->
                                    AtelierTagPill(text = tag, onDarkSurface = true)
                                }
                            }
                        }
                    }
                }
            }

            // Frosted Search Bar
            item {
                FrostedGlassSurface(
                    shape = RoundedCornerShape(20.dp),
                    blurRadius = 14.dp,
                    elevation = 2.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = onSearchChange,
                        singleLine = true,
                        placeholder = {
                            Text(
                                text = "Search 30 speaking prompts by topic, part, or number...",
                                style = MaterialTheme.typography.bodySmall
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Rounded.Search,
                                contentDescription = "Search speaking prompts",
                                modifier = Modifier.size(18.dp)
                            )
                        },
                        trailingIcon = if (searchQuery.isNotEmpty()) {
                            {
                                IconButton(
                                    onClick = { onSearchChange("") },
                                    modifier = Modifier.testTag("speaking_clear_search")
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Close,
                                        contentDescription = "Clear search",
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        } else null,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color.Transparent,
                            unfocusedBorderColor = Color.Transparent,
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("speaking_search_input")
                    )
                }
            }

            // Part 1 / Part 2 / Part 3 Filter Chips
            item {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(partFilters) { (partId, label) ->
                        val count = if (partId == 0) tasks.size else tasks.count { it.part == partId }
                        FilterChip(
                            selected = selectedPartFilter == partId,
                            onClick = { onSelectPartFilter(partId) },
                            label = {
                                Text(
                                    text = "$label ($count)",
                                    style = MaterialTheme.typography.labelMedium.copy(fontFamily = JetBrainsMonoFamily)
                                )
                            },
                            modifier = Modifier.testTag("speaking_filter_part_$partId")
                        )
                    }
                }
            }

            if (filteredTasks.isEmpty()) {
                item {
                    FrostedGlassSurface(
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(22.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "No speaking tasks match your search.",
                                style = MaterialTheme.typography.titleSmall,
                                color = adaptiveCardTitleColor()
                            )
                            Text(
                                text = "Clear the search or switch back to All parts.",
                                style = MaterialTheme.typography.bodySmall,
                                color = adaptiveCardSubtitleColor()
                            )
                        }
                    }
                }
            } else {
                itemsIndexed(
                    items = filteredTasks,
                    key = { _, pair -> pair.second.id }
                ) { _, (number, prompt) ->
                    SpeakingTaskCard(
                        number = number,
                        track = selectedTrack,
                        prompt = prompt,
                        onClick = { onSelectTask(prompt) }
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(18.dp)) }
        }
    }
}

@Composable
private fun SpeakingTaskCard(
    number: Int,
    track: IeltsTrack,
    prompt: SpeakingPrompt,
    onClick: () -> Unit
) {
    val prefix = if (track == IeltsTrack.ACADEMIC) "AC" else "GT"
    val (partLabel, partColor, timingLabel) = when (prompt.part) {
        1 -> Triple("PART 1 · INTERVIEW", OxfordTeal, "${prompt.speakSeconds}s response")
        2 -> Triple("PART 2 · CUE CARD", TerracottaAccent, "${prompt.prepSeconds}s prep + ${prompt.speakSeconds / 60}m")
        else -> Triple("PART 3 · DISCUSSION", SlateIndigo, "${prompt.speakSeconds}s analysis")
    }

    TactileGlassCardButton(
        accentColor = partColor,
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("speaking_task_card_${prompt.id}")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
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
                    Surface(
                        shape = CircleShape,
                        color = partColor.copy(alpha = 0.16f)
                    ) {
                        Text(
                            text = String.format(Locale.US, "%s %02d", prefix, number),
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp
                            ),
                            color = partColor,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    AtelierTagPill(text = partLabel)
                }
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = "Open ${prompt.topic}",
                    tint = adaptiveCardSubtitleColor(),
                    modifier = Modifier.size(18.dp)
                )
            }

            Text(
                text = prompt.topic,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontFamily = FrauncesFontFamily,
                    fontWeight = FontWeight.SemiBold
                ),
                color = adaptiveCardTitleColor(),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = prompt.promptText,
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
                    text = "${prompt.bulletPoints.size} IELTS prompt cues",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = JetBrainsMonoFamily,
                        fontSize = 10.sp
                    ),
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = timingLabel,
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
