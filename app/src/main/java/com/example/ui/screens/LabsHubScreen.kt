package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.Gavel
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.LearnerProfileEntity
import com.example.data.model.IeltsTrack
import com.example.data.model.TeachingMode
import com.example.ui.components.editorialBackdrop
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.MasteryEmerald
import com.example.ui.theme.OxfordTeal
import com.example.ui.theme.OxfordTealBright
import com.example.ui.theme.OxfordTealDeep
import com.example.ui.theme.SlateIndigo
import com.example.ui.theme.TerracottaAccent
import com.example.ui.theme.WarmGold

@Composable
fun LabsHubScreen(
    profile: LearnerProfileEntity,
    onNavigateRoute: (String) -> Unit
) {
    val track = IeltsTrack.fromName(profile.ieltsTrack)
    val mode = TeachingMode.fromName(profile.teachingMode)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .editorialBackdrop(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Editorial Magazine Cover Hero Banner
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(168.dp),
                    shape = RoundedCornerShape(26.dp),
                    shadowElevation = 6.dp
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        Image(
                            painter = painterResource(id = R.drawable.img_labs_banner),
                            contentDescription = "IELTS academic study labs illustration",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        listOf(
                                            Color.Transparent,
                                            OxfordTealDeep.copy(alpha = 0.88f)
                                        )
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(18.dp)
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = WarmGold.copy(alpha = 0.24f),
                                border = BorderStroke(1.dp, WarmGold.copy(alpha = 0.55f))
                            ) {
                                Text(
                                    text = "${track.displayName.uppercase()} · ${mode.shortLabel.uppercase()} MODE",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFFFFE7B8),
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "IELTS Skill Labs",
                                style = MaterialTheme.typography.headlineMedium,
                                color = Color.White
                            )
                            Text(
                                text = "Focused deliberate practice across all four official exam modules",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.85f)
                            )
                        }
                    }
                }
            }

            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .clickable { onNavigateRoute("examiner_simulator") }
                        .testTag("hub_examiner_simulator"),
                    shape = RoundedCornerShape(24.dp),
                    shadowElevation = 5.dp
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.linearGradient(
                                    listOf(OxfordTealDeep, OxfordTeal, OxfordTealBright)
                                )
                            )
                            .padding(18.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = WarmGold.copy(alpha = 0.24f),
                                border = BorderStroke(1.dp, WarmGold.copy(alpha = 0.55f))
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Gavel,
                                    contentDescription = null,
                                    tint = Color(0xFFFFE5B0),
                                    modifier = Modifier.padding(11.dp).size(24.dp)
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "TIMED MOCK TEST · LIVE GEMINI AUDIO",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFFFFE5B0)
                                )
                                Text(
                                    text = "Examiner Simulator",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = Color.White
                                )
                                Text(
                                    text = "Full timed Parts 1–3 interview with 1-min Cue Card prep, direct audio evaluation & band report.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White.copy(alpha = 0.86f)
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = Color.White
                            )
                        }
                    }
                }
            }

            item {
                LabModuleCard(
                    icon = Icons.Rounded.Mic,
                    accentColor = TerracottaAccent,
                    tag = "FLAGSHIP · 11–14 MIN · PARTS 1–3",
                    title = "AI Speaking Lab",
                    description = "Self-sufficient voice simulator with British/US/AU examiner speech, on-device acoustic hesitation analysis, 4-criterion band estimate, and follow-up drills.",
                    estBand = profile.estSpeakingBand,
                    testTag = "hub_speaking_lab",
                    onClick = { onNavigateRoute("speaking_lab") }
                )
            }

            item {
                LabModuleCard(
                    icon = Icons.Rounded.EditNote,
                    accentColor = SlateIndigo,
                    tag = "60 MIN · TASK 1 (150W) & TASK 2 (250W)",
                    title = "AI Writing Studio",
                    description = "Plan, write, review inline grammar & idea highlights, complete an independent rewrite, compare versions, and unlock model essays.",
                    estBand = profile.estWritingBand,
                    testTag = "hub_writing_studio",
                    onClick = { onNavigateRoute("writing_studio") }
                )
            }

            item {
                LabModuleCard(
                    icon = Icons.Rounded.MenuBook,
                    accentColor = MasteryEmerald,
                    tag = "60 MIN · 40 QUESTIONS · STRATEGIES",
                    title = "AI Reading Lab",
                    description = "Train Skimming, Scanning, Paraphrasing, Inference, and True/False/Not Given with exact passage evidence and mistake attribution.",
                    estBand = profile.estReadingBand,
                    testTag = "hub_reading_lab",
                    onClick = { onNavigateRoute("reading_lab") }
                )
            }

            item {
                LabModuleCard(
                    icon = Icons.Rounded.Headphones,
                    accentColor = WarmGold,
                    tag = "30 MIN · 4 PARTS · ACCENTS & SPEED",
                    title = "AI Listening Lab",
                    description = "Real spoken audio drills covering Distractors, Number & Spelling, Dictation, and Lectures. Supports Teaching Mode & IELTS 1-Play Exam Mode.",
                    estBand = profile.estListeningBand,
                    testTag = "hub_listening_lab",
                    onClick = { onNavigateRoute("listening_lab") }
                )
            }

            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(22.dp))
                        .clickable { onNavigateRoute("smart_dictionary") }
                        .testTag("hub_smart_dictionary"),
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, WarmGold.copy(alpha = 0.45f)),
                    shadowElevation = 2.dp
                ) {
                    Row(
                        modifier = Modifier.padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = WarmGold.copy(alpha = 0.16f)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.MenuBook,
                                contentDescription = null,
                                tint = WarmGold,
                                modifier = Modifier.padding(10.dp).size(22.dp)
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "WIKTIONARY · IPA AUDIO · বাংলা · OFFLINE CACHE",
                                style = MaterialTheme.typography.labelSmall,
                                color = WarmGold
                            )
                            Text("FluentPath Smart Dictionary", style = MaterialTheme.typography.titleLarge)
                            Text(
                                text = "Search multi-sense English definitions, UK/US pronunciation, synonyms, Bengali notes, sentence drills & save to SRS.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Personal AI Tutor Gradient Spotlight
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .clickable { onNavigateRoute("personal_tutor") }
                        .testTag("hub_personal_tutor"),
                    shape = RoundedCornerShape(24.dp),
                    shadowElevation = 4.dp
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.linearGradient(
                                    listOf(OxfordTealDeep, OxfordTeal, OxfordTealBright)
                                )
                            )
                            .padding(18.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = WarmGold.copy(alpha = 0.24f),
                                border = BorderStroke(1.dp, WarmGold.copy(alpha = 0.55f))
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.AutoAwesome,
                                    contentDescription = null,
                                    tint = Color(0xFFFFE5B0),
                                    modifier = Modifier.padding(10.dp).size(24.dp)
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "LIVE GEMINI STREAMING",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFFFFE5B0)
                                )
                                Text(
                                    text = "Personal AI Tutor",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = Color.White
                                )
                                Text(
                                    text = "Ask about IELTS rubrics, custom study plans, or overcoming test anxiety.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White.copy(alpha = 0.85f)
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = Color.White
                            )
                        }
                    }
                }
            }

            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Timer,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary
                        )
                        Column {
                            Text("Exam Structure Reference", style = MaterialTheme.typography.titleSmall)
                            Text(
                                "Listening & Speaking are shared across tracks. Reading & Writing adapt to ${track.displayName}. Task 2 carries twice the weight of Task 1.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(18.dp)) }
        }
    }
}

@Composable
private fun LabModuleCard(
    icon: ImageVector,
    accentColor: Color,
    tag: String,
    title: String,
    description: String,
    estBand: Double,
    testTag: String,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .clickable(onClick = onClick)
            .testTag(testTag),
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.25f)),
        shadowElevation = 2.dp
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = accentColor.copy(alpha = 0.14f)
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = accentColor,
                            modifier = Modifier.padding(10.dp).size(22.dp)
                        )
                    }
                    Column {
                        Text(
                            text = tag,
                            style = MaterialTheme.typography.labelSmall,
                            color = accentColor
                        )
                        Text(title, style = MaterialTheme.typography.titleLarge)
                    }
                }
                Surface(
                    shape = CircleShape,
                    color = accentColor.copy(alpha = 0.12f)
                ) {
                    Text(
                        text = String.format("Est %.1f", estBand),
                        style = MaterialTheme.typography.labelMedium.copy(fontFamily = JetBrainsMonoFamily),
                        color = accentColor,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
