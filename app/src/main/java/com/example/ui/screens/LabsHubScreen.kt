package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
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
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Spellcheck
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.local.LearnerProfileEntity
import com.example.ui.components.AtelierCard
import com.example.ui.components.AtelierDarkHeroCard
import com.example.ui.components.AtelierSubpageHeader
import com.example.ui.components.AtelierTagPill
import com.example.ui.components.EditorialSectionHeader
import com.example.ui.components.PopIconBadge
import com.example.ui.components.liquidGlassHeroSheen
import com.example.ui.theme.FrauncesFontFamily
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.LocalFluentPathDarkTheme
import com.example.ui.theme.OxfordTeal
import com.example.ui.theme.OxfordTealDeep
import com.example.ui.theme.OxfordTealLight
import com.example.ui.theme.OxfordTealSoft
import com.example.ui.theme.RoyalPlumSoft
import com.example.ui.theme.SlateIndigo
import com.example.ui.theme.TerracottaAccent
import com.example.ui.theme.TerracottaLight
import com.example.ui.theme.WarmGoldSoft

@Composable
fun LabsHubScreen(
    profile: LearnerProfileEntity,
    onNavigateRoute: (String) -> Unit,
    onBack: () -> Unit = { onNavigateRoute("home") }
) {
    val isDark = LocalFluentPathDarkTheme.current

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                AtelierSubpageHeader(
                    title = "Practice labs",
                    subtitle = "Choose a skill to practise",
                    onBack = onBack
                )
            }

            // Hero Artwork Card ("IELTS ATELIER — Train every skill.")
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(172.dp)
                        .liquidGlassHeroSheen(cornerRadius = 24.dp, accentColor = com.example.ui.theme.WarmGold),
                    shape = RoundedCornerShape(24.dp),
                    color = OxfordTealDeep,
                    shadowElevation = 6.dp
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        Image(
                            painter = painterResource(id = R.drawable.img_labs_banner),
                            contentDescription = stringResource(R.string.cd_hero_banner),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.horizontalGradient(
                                        colors = listOf(
                                            OxfordTealDeep.copy(alpha = 0.88f),
                                            OxfordTealDeep.copy(alpha = 0.48f),
                                            Color.Transparent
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
                            AtelierTagPill(
                                text = "IELTS ATELIER",
                                isGold = true,
                                onDarkSurface = true
                            )
                            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                Text(
                                    text = "Train every skill.",
                                    style = MaterialTheme.typography.headlineMedium.copy(
                                        fontFamily = FrauncesFontFamily,
                                        fontWeight = FontWeight.Medium
                                    ),
                                    color = Color(0xFFFAF7ED)
                                )
                                Text(
                                    text = "A focused space for your next breakthrough.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFFE3ECE9)
                                )
                            }
                        }
                    }
                }
            }

            // Group 1: Upper 4 — Core IELTS Skills
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    EditorialSectionHeader(
                        title = "CORE IELTS SKILLS",
                        actionLabel = "Examiner Mock",
                        onActionClick = { onNavigateRoute("examiner_simulator") }
                    )

                    AtelierCard(
                        cornerRadius = 26.dp,
                        modifier = Modifier.testTag("hub_group_core_skills")
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 4.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "4 Exam Modules",
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontFamily = FrauncesFontFamily,
                                        fontWeight = FontWeight.Medium
                                    ),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Surface(
                                    shape = CircleShape,
                                    color = OxfordTeal.copy(alpha = if (isDark) 0.25f else 0.12f)
                                ) {
                                    Text(
                                        text = "SPEAK · LISTEN · READ · WRITE",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontFamily = JetBrainsMonoFamily,
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.SemiBold
                                        ),
                                        color = if (isDark) OxfordTealLight else OxfordTeal,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                            }

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(IntrinsicSize.Max),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                AtelierLabGridCard(
                                    icon = Icons.Rounded.Mic,
                                    title = "Speaking Lab",
                                    subtitle = "Pronunciation & fluency",
                                    cta = "OPEN LAB →",
                                    accentColor = com.example.ui.theme.WarmGold,
                                    secondaryColor = TerracottaAccent,
                                    testTag = "hub_speaking_lab",
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight()
                                ) { onNavigateRoute("speaking_lab") }

                                AtelierLabGridCard(
                                    icon = Icons.Rounded.MusicNote,
                                    title = "Listening Lab",
                                    subtitle = "Audio comprehension",
                                    cta = "OPEN LAB →",
                                    accentColor = OxfordTeal,
                                    secondaryColor = com.example.ui.theme.MasteryEmerald,
                                    testTag = "hub_listening_lab",
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight()
                                ) { onNavigateRoute("listening_lab") }
                            }

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(IntrinsicSize.Max),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                AtelierLabGridCard(
                                    icon = Icons.Rounded.MenuBook,
                                    title = "Reading Lab",
                                    subtitle = "Passage & evidence",
                                    cta = "OPEN LAB →",
                                    accentColor = TerracottaAccent,
                                    secondaryColor = com.example.ui.theme.WarmGold,
                                    testTag = "hub_reading_lab",
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight()
                                ) { onNavigateRoute("reading_lab") }

                                AtelierLabGridCard(
                                    icon = Icons.Rounded.EditNote,
                                    title = "Writing Studio",
                                    subtitle = "Drafts & feedback",
                                    cta = "OPEN LAB →",
                                    accentColor = SlateIndigo,
                                    secondaryColor = OxfordTeal,
                                    testTag = "hub_writing_studio",
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight()
                                ) { onNavigateRoute("writing_studio") }
                            }
                        }
                    }
                }
            }

            // Group 2: Lower 4 — Foundations & AI Tools
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    EditorialSectionHeader(
                        title = "FOUNDATIONS & AI TOOLS",
                        subtitle = "Grammar, memory, dictionary & local tutor"
                    )

                    AtelierCard(
                        cornerRadius = 26.dp,
                        modifier = Modifier.testTag("hub_group_foundations_tools")
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 4.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "4 Support Labs & Tools",
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontFamily = FrauncesFontFamily,
                                        fontWeight = FontWeight.Medium
                                    ),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Surface(
                                    shape = CircleShape,
                                    color = SlateIndigo.copy(alpha = if (isDark) 0.28f else 0.12f)
                                ) {
                                    Text(
                                        text = "DRILLS · VOCAB · AI",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontFamily = JetBrainsMonoFamily,
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.SemiBold
                                        ),
                                        color = if (isDark) Color(0xFFB8C4FF) else SlateIndigo,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                            }

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(IntrinsicSize.Max),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                AtelierLabGridCard(
                                    icon = Icons.Rounded.Spellcheck,
                                    title = "Grammar Lab",
                                    subtitle = "Adaptive practice",
                                    cta = "OPEN LAB →",
                                    accentColor = com.example.ui.theme.MasteryEmerald,
                                    secondaryColor = OxfordTeal,
                                    testTag = "hub_grammar_engine",
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight()
                                ) { onNavigateRoute("grammar_engine") }

                                AtelierLabGridCard(
                                    icon = Icons.Rounded.AutoAwesome,
                                    title = "Vocabulary",
                                    subtitle = "Spaced repetition",
                                    cta = "OPEN LAB →",
                                    accentColor = com.example.ui.theme.WarmGold,
                                    secondaryColor = OxfordTeal,
                                    testTag = "hub_memory",
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight()
                                ) { onNavigateRoute("memory") }
                            }

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(IntrinsicSize.Max),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                AtelierLabGridCard(
                                    icon = Icons.Rounded.Search,
                                    title = "Smart Dictionary",
                                    subtitle = "Words & meanings",
                                    cta = "OPEN TOOL →",
                                    accentColor = OxfordTeal,
                                    secondaryColor = SlateIndigo,
                                    testTag = "hub_smart_dictionary",
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight()
                                ) { onNavigateRoute("smart_dictionary") }

                                AtelierLabGridCard(
                                    icon = Icons.Rounded.AutoAwesome,
                                    title = "Personal AI Tutor",
                                    subtitle = "On-device guidance",
                                    cta = "OPEN TOOL →",
                                    accentColor = SlateIndigo,
                                    secondaryColor = TerracottaAccent,
                                    testTag = "hub_personal_tutor",
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight()
                                ) { onNavigateRoute("personal_tutor") }
                            }
                        }
                    }
                }
            }

            // Timed Examiner Mock quick card
            item {
                AtelierCard(
                    onClick = { onNavigateRoute("examiner_simulator") },
                    modifier = Modifier.testTag("hub_examiner_simulator")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        com.example.ui.components.PopIconBadge(
                            icon = Icons.Rounded.Gavel,
                            accentColor = com.example.ui.theme.WarmGold,
                            secondaryColor = TerracottaAccent,
                            size = 44.dp,
                            iconSize = 21.dp
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "IELTS Examiner Mock",
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontFamily = FrauncesFontFamily,
                                    fontWeight = FontWeight.Medium
                                ),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Timed Parts 1–3 interview · Est. Band ${String.format("%.1f", profile.estimatedOverallBand)}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Text(
                            text = "START →",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFamily,
                                fontWeight = FontWeight.SemiBold
                            ),
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }

            // Optional 15-Minute English Placement Test (EPA)
            item {
                AtelierCard(
                    onClick = { onNavigateRoute("epa_placement") },
                    modifier = Modifier.testTag("hub_epa_placement")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        com.example.ui.components.PopIconBadge(
                            icon = Icons.Rounded.Quiz,
                            accentColor = OxfordTeal,
                            secondaryColor = com.example.ui.theme.MasteryEmerald,
                            size = 44.dp,
                            iconSize = 21.dp
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "English Placement Test (EPA)",
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontFamily = FrauncesFontFamily,
                                    fontWeight = FontWeight.Medium
                                ),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Optional · 15 min · 4 skills + Grammar (CEFR A1–C1)",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Text(
                            text = "TAKE →",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFamily,
                                fontWeight = FontWeight.SemiBold
                            ),
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }

            // Bottom Dark Banner -> Real-World Simulator
            item {
                AtelierDarkHeroCard(
                    onClick = { onNavigateRoute("roleplay") },
                    modifier = Modifier.testTag("hub_roleplay")
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 18.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "REAL-WORLD ENGLISH SIMULATOR",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFamily,
                                letterSpacing = 1.sp,
                                fontSize = 10.sp
                            ),
                            color = Color(0xFFB5C8C4)
                        )
                        Text(
                            text = "Practise everyday conversations →",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontFamily = FrauncesFontFamily,
                                fontWeight = FontWeight.Medium
                            ),
                            color = Color(0xFFFAF7ED)
                        )
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun AtelierLabGridCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    cta: String,
    accentColor: Color,
    secondaryColor: Color,
    testTag: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val isDark = LocalFluentPathDarkTheme.current
    val innerBg = if (isDark) {
        Color(0xFF102429).copy(alpha = 0.72f)
    } else {
        Color.White.copy(alpha = 0.54f)
    }
    val innerBorder = if (isDark) {
        Color.White.copy(alpha = 0.13f)
    } else {
        Color.White.copy(alpha = 0.85f)
    }

    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .testTag(testTag),
        shape = RoundedCornerShape(18.dp),
        color = innerBg,
        border = BorderStroke(0.95.dp, innerBorder)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(13.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                PopIconBadge(
                    icon = icon,
                    accentColor = accentColor,
                    secondaryColor = secondaryColor,
                    size = 42.dp,
                    iconSize = 21.dp,
                    cornerRadius = 14.dp
                )
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.75f),
                    modifier = Modifier.size(16.dp)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontFamily = FrauncesFontFamily,
                        fontWeight = FontWeight.Medium,
                        fontSize = 14.5.sp
                    ),
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.5.sp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = cta,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontFamily = JetBrainsMonoFamily,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 9.5.sp,
                    letterSpacing = 0.55.sp
                ),
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}
