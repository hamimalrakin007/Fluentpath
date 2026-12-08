package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.MoreHoriz
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.IeltsTrack
import com.example.data.model.ProficiencyLevel
import com.example.data.model.TeachingMode
import com.example.ui.components.AtelierBrandHeader
import com.example.ui.components.AtelierCard
import com.example.ui.components.AtelierTagPill
import com.example.ui.components.FrostedGlassBackdrop
import com.example.ui.theme.FrauncesFontFamily
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.WarmSandContainer

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun OnboardingScreen(
    suggestedProficiency: ProficiencyLevel? = null,
    onOpenPlacementTest: (() -> Unit)? = null,
    onComplete: (
        name: String,
        proficiency: ProficiencyLevel,
        track: IeltsTrack,
        targetBand: Double,
        examDate: String,
        dailyMinutes: Int,
        explanationLanguage: String,
        teachingMode: TeachingMode
    ) -> Unit
) {
    var step by remember { mutableIntStateOf(0) }
    var learnerName by remember { mutableStateOf("") }
    var proficiency by remember(suggestedProficiency) {
        mutableStateOf(suggestedProficiency ?: ProficiencyLevel.INTERMEDIATE)
    }
    var track by remember { mutableStateOf(IeltsTrack.ACADEMIC) }
    var targetBand by remember { mutableDoubleStateOf(7.5) }
    var examDate by remember { mutableStateOf("12 weeks") }
    var dailyMinutes by remember { mutableIntStateOf(30) }
    var explanationLanguage by remember { mutableStateOf("English") }
    var teachingMode by remember { mutableStateOf(TeachingMode.BALANCED_COACH) }

    val cefrLabels = mapOf(
        ProficiencyLevel.BEGINNER to "A2",
        ProficiencyLevel.INTERMEDIATE to "B1",
        ProficiencyLevel.UPPER_INTERMEDIATE to "B2",
        ProficiencyLevel.ADVANCED to "C1"
    )
    val targetBands = listOf(7.0, 7.5, 8.0, 8.5)
    val examOptions = listOf("4 weeks", "8 weeks", "12 weeks")
    val minuteOptions = listOf(15, 30, 45, 60)
    val languageOptions = listOf("English")

    FrostedGlassBackdrop(
        modifier = Modifier.fillMaxSize()
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding(),
            contentAlignment = Alignment.TopCenter
        ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            AtelierBrandHeader(
                title = "Set up your path",
                subtitle = "A plan that fits your goals",
                trailingContent = {
                    Icon(
                        imageVector = Icons.Rounded.MoreHoriz,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.7f)
                    )
                }
            )

            AtelierTagPill(
                text = "STEP ${step + 1} OF 2",
                isGold = true
            )

            AnimatedContent(targetState = step, label = "onboardingStep") { currentStep ->
                when (currentStep) {
                    0 -> Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = "Your starting point",
                                style = MaterialTheme.typography.headlineMedium.copy(
                                    fontFamily = FrauncesFontFamily,
                                    fontWeight = FontWeight.Medium
                                ),
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Text(
                                text = "Build a learning path around your current level and the score you want to reach.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        // Proficiency & Target Band Card
                        AtelierCard {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                Text(
                                    text = "CURRENT ENGLISH PROFICIENCY",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontFamily = JetBrainsMonoFamily,
                                        letterSpacing = 0.9.sp
                                    ),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    ProficiencyLevel.entries.forEach { level ->
                                        val selected = proficiency == level
                                        AtelierChoiceChip(
                                            label = cefrLabels[level] ?: level.displayName,
                                            selected = selected,
                                            onClick = { proficiency = level },
                                            modifier = Modifier
                                                .weight(1f)
                                                .testTag("proficiency_${level.name.lowercase()}")
                                        )
                                    }
                                }

                                if (onOpenPlacementTest != null) {
                                    Surface(
                                        shape = RoundedCornerShape(14.dp),
                                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.50f),
                                        border = BorderStroke(
                                            1.dp,
                                            MaterialTheme.colorScheme.primary.copy(alpha = 0.30f)
                                        ),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .minimumInteractiveComponentSize()
                                            .clip(RoundedCornerShape(14.dp))
                                            .clickable(onClick = onOpenPlacementTest)
                                            .testTag("onboarding_epa_placement_btn")
                                    ) {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(horizontal = 12.dp, vertical = 10.dp),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(
                                                    text = if (suggestedProficiency != null) {
                                                        "Placement test completed · Retake optional"
                                                    } else {
                                                        "Not sure of your CEFR level?"
                                                    },
                                                    style = MaterialTheme.typography.labelLarge,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                                Text(
                                                    text = "Take optional 15-min 4-skill Placement Test",
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                            Text(
                                                text = "OPTIONAL →",
                                                style = MaterialTheme.typography.labelSmall.copy(
                                                    fontFamily = JetBrainsMonoFamily,
                                                    fontWeight = FontWeight.SemiBold
                                                ),
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                        }
                                    }
                                }

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Target IELTS Band",
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        targetBands.forEach { band ->
                                            AtelierChoiceChip(
                                                label = String.format("%.1f", band),
                                                selected = targetBand == band,
                                                onClick = { targetBand = band },
                                                compact = true,
                                                modifier = Modifier.testTag("target_band_${band}")
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        // Target Exam Timeline Card
                        AtelierCard {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Text(
                                    text = "TARGET EXAM TIMELINE",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontFamily = JetBrainsMonoFamily,
                                        letterSpacing = 0.9.sp
                                    ),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    examOptions.forEach { opt ->
                                        AtelierChoiceChip(
                                            label = opt,
                                            selected = examDate == opt,
                                            onClick = { examDate = opt },
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                }
                            }
                        }

                        // Daily Study Budget Card
                        AtelierCard {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Text(
                                    text = "DAILY STUDY BUDGET",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontFamily = JetBrainsMonoFamily,
                                        letterSpacing = 0.9.sp
                                    ),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    minuteOptions.forEach { mins ->
                                        AtelierChoiceChip(
                                            label = "$mins min",
                                            selected = dailyMinutes == mins,
                                            onClick = { dailyMinutes = mins },
                                            compact = true,
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                }
                            }
                        }

                        // Coaching Mode quick preview (matches Mockup 02 bottom)
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = "Coaching mode",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Text(
                                text = "Choose how direct you want your AI coach to sound.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                val modeLabels = mapOf(
                                    TeachingMode.SUPPORTIVE_TUTOR to "Supportive",
                                    TeachingMode.BALANCED_COACH to "Balanced",
                                    TeachingMode.EXAMINER to "Direct"
                                )
                                TeachingMode.entries.forEach { mode ->
                                    AtelierChoiceChip(
                                        label = modeLabels[mode] ?: mode.shortLabel,
                                        selected = teachingMode == mode,
                                        onClick = { teachingMode = mode },
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("onboarding_mode_${mode.name.lowercase()}")
                                    )
                                }
                            }
                        }
                    }

                    else -> Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = "Personalise your studio",
                                style = MaterialTheme.typography.headlineMedium.copy(
                                    fontFamily = FrauncesFontFamily,
                                    fontWeight = FontWeight.Medium
                                ),
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Text(
                                text = "Choose your IELTS track, coaching style, and optional first name.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        AtelierCard {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Text(
                                    text = "LEARNER NAME (OPTIONAL)",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontFamily = JetBrainsMonoFamily,
                                        letterSpacing = 0.9.sp
                                    ),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                OutlinedTextField(
                                    value = learnerName,
                                    onValueChange = { learnerName = it },
                                    placeholder = { Text("e.g., Maya") },
                                    singleLine = true,
                                    shape = RoundedCornerShape(14.dp),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                                        unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("onboarding_name_input")
                                )
                            }
                        }

                        AtelierCard {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Text(
                                    text = "IELTS TRACK",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontFamily = JetBrainsMonoFamily,
                                        letterSpacing = 0.9.sp
                                    ),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                    val isDark = com.example.ui.theme.LocalFluentPathDarkTheme.current
                                    IeltsTrack.entries.forEach { item ->
                                        val selected = track == item
                                        val unselectedBg = if (isDark) {
                                            com.example.ui.theme.DarkSlateContainer.copy(alpha = 0.90f)
                                        } else {
                                            WarmSandContainer.copy(alpha = 0.78f)
                                        }
                                        val titleColor = when {
                                            selected -> MaterialTheme.colorScheme.onPrimary
                                            isDark -> Color(0xFFF3F6F4)
                                            else -> MaterialTheme.colorScheme.onSurface
                                        }
                                        val subtitleColor = when {
                                            selected -> MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.90f)
                                            isDark -> Color(0xFFC7D6D3)
                                            else -> MaterialTheme.colorScheme.onSurfaceVariant
                                        }
                                        val borderColor = when {
                                            selected -> MaterialTheme.colorScheme.primary
                                            isDark -> Color.White.copy(alpha = 0.16f)
                                            else -> MaterialTheme.colorScheme.outlineVariant
                                        }
                                        Surface(
                                            modifier = Modifier
                                                .weight(1f)
                                                .clip(RoundedCornerShape(16.dp))
                                                .clickable { track = item }
                                                .testTag("track_${item.name.lowercase()}"),
                                            shape = RoundedCornerShape(16.dp),
                                            color = if (selected) MaterialTheme.colorScheme.primary else unselectedBg,
                                            border = BorderStroke(1.2.dp, borderColor)
                                        ) {
                                            Column(modifier = Modifier.padding(12.dp)) {
                                                Text(
                                                    text = item.displayName,
                                                    style = MaterialTheme.typography.titleSmall.copy(
                                                        fontWeight = FontWeight.SemiBold
                                                    ),
                                                    color = titleColor
                                                )
                                                Spacer(modifier = Modifier.height(3.dp))
                                                Text(
                                                    text = item.subtitle,
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = subtitleColor
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        AtelierCard {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Text(
                                    text = "PREFERRED EXPLANATION LANGUAGE",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontFamily = JetBrainsMonoFamily,
                                        letterSpacing = 0.9.sp
                                    ),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    languageOptions.forEach { lang ->
                                        AtelierChoiceChip(
                                            label = lang,
                                            selected = explanationLanguage == lang,
                                            onClick = { explanationLanguage = lang }
                                        )
                                    }
                                }
                                Text(
                                    text = "Smart Dictionary also includes Bengali (বাংলা) meanings automatically.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (step > 0) {
                    OutlinedButton(
                        onClick = { step = 0 },
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp)
                            .testTag("onboarding_back_button")
                    ) {
                        Text(stringResource(R.string.btn_back))
                    }
                }
                Button(
                    onClick = {
                        if (step == 0) {
                            step = 1
                        } else {
                            onComplete(
                                learnerName,
                                proficiency,
                                track,
                                targetBand,
                                "In $examDate",
                                dailyMinutes,
                                explanationLanguage,
                                teachingMode
                            )
                        }
                    },
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    ),
                    modifier = Modifier
                        .weight(if (step > 0) 1.7f else 1f)
                        .height(52.dp)
                        .testTag("onboarding_next_button")
                ) {
                    Text(
                        text = if (step == 0) stringResource(R.string.btn_continue) else "Save Profile & Begin",
                        style = MaterialTheme.typography.titleSmall
                    )
                }
            }
            Spacer(modifier = Modifier.height(14.dp))
        }
        }
    }
}

@Composable
private fun AtelierChoiceChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    val isDark = com.example.ui.theme.LocalFluentPathDarkTheme.current
    val bg = when {
        selected -> MaterialTheme.colorScheme.primary
        isDark -> com.example.ui.theme.DarkSlateContainer
        else -> WarmSandContainer
    }
    val fg = when {
        selected -> MaterialTheme.colorScheme.onPrimary
        isDark -> Color(0xFFD5E0DE)
        else -> MaterialTheme.colorScheme.onSurfaceVariant
    }

    Surface(
        modifier = modifier
            .minimumInteractiveComponentSize()
            .clip(CircleShape)
            .clickable(onClick = onClick),
        shape = CircleShape,
        color = bg
    ) {
        Box(
            modifier = Modifier.padding(
                horizontal = if (compact) 11.dp else 14.dp,
                vertical = 9.dp
            ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontFamily = JetBrainsMonoFamily,
                    fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium
                ),
                color = fg,
                maxLines = 1
            )
        }
    }
}
