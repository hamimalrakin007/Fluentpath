package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.IeltsTrack
import com.example.data.model.ProficiencyLevel
import com.example.data.model.TeachingMode
import com.example.ui.components.editorialBackdrop
import com.example.ui.theme.JetBrainsMonoFamily
import kotlin.math.roundToInt

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun OnboardingScreen(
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
    var proficiency by remember { mutableStateOf(ProficiencyLevel.INTERMEDIATE) }
    var track by remember { mutableStateOf(IeltsTrack.ACADEMIC) }
    var targetBand by remember { mutableDoubleStateOf(7.5) }
    var examDate by remember { mutableStateOf("In 12 weeks") }
    var dailyMinutes by remember { mutableIntStateOf(30) }
    var explanationLanguage by remember { mutableStateOf("English") }
    var teachingMode by remember { mutableStateOf(TeachingMode.BALANCED_COACH) }

    val examOptions = listOf("In 4 weeks", "In 8 weeks", "In 12 weeks", "6+ months", "No fixed date")
    val minuteOptions = listOf(15, 25, 30, 45, 60)
    val languageOptions = listOf("English")

    Box(
        modifier = Modifier
            .fillMaxSize()
            .editorialBackdrop()
            .statusBarsPadding()
            .navigationBarsPadding(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            // Hero editorial artwork
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .clip(RoundedCornerShape(24.dp))
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_hero_study),
                    contentDescription = stringResource(R.string.cd_hero_banner),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(Color.Transparent, Color.Black.copy(alpha = 0.62f))
                            )
                        )
                )
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(16.dp)
                ) {
                    Text(
                        text = "FLUENTPATH AI",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.85f)
                    )
                    Text(
                        text = stringResource(R.string.onboarding_title),
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Step indicator pills
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                repeat(3) { index ->
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(5.dp)
                            .clip(CircleShape)
                            .background(
                                if (index <= step) MaterialTheme.colorScheme.primary
                                else MaterialTheme.colorScheme.surfaceContainerHigh
                            )
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            AnimatedContent(targetState = step, label = "onboardingStep") { currentStep ->
                when (currentStep) {
                    0 -> Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        Text(
                            text = "1. Your starting point",
                            style = MaterialTheme.typography.headlineSmall
                        )
                        OutlinedTextField(
                            value = learnerName,
                            onValueChange = { learnerName = it },
                            label = { Text("Your first name (optional)") },
                            placeholder = { Text("e.g., Maya") },
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("onboarding_name_input")
                        )

                        Text(
                            text = "Current English proficiency",
                            style = MaterialTheme.typography.titleSmall
                        )
                        ProficiencyLevel.entries.forEach { level ->
                            val selected = proficiency == level
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(16.dp))
                                    .clickable { proficiency = level }
                                    .testTag("proficiency_${level.name.lowercase()}"),
                                shape = RoundedCornerShape(16.dp),
                                color = if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface,
                                border = BorderStroke(
                                    width = if (selected) 1.5.dp else 1.dp,
                                    color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                                )
                            ) {
                                Row(
                                    modifier = Modifier.padding(14.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = level.displayName,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = if (selected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = "Level ${level.initialSkillLevel}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }

                        Text(
                            text = "IELTS track",
                            style = MaterialTheme.typography.titleSmall
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            IeltsTrack.entries.forEach { item ->
                                val selected = track == item
                                Surface(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clip(RoundedCornerShape(16.dp))
                                        .clickable { track = item }
                                        .testTag("track_${item.name.lowercase()}"),
                                    shape = RoundedCornerShape(16.dp),
                                    color = if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface,
                                    border = BorderStroke(
                                        if (selected) 1.5.dp else 1.dp,
                                        if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                                    )
                                ) {
                                    Column(modifier = Modifier.padding(12.dp)) {
                                        Text(item.displayName, style = MaterialTheme.typography.titleSmall)
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            item.subtitle,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                    }

                    1 -> Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        Text(
                            text = "2. Goals & study rhythm",
                            style = MaterialTheme.typography.headlineSmall
                        )
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text("Target IELTS Band", style = MaterialTheme.typography.titleMedium)
                                    Text(
                                        text = String.format("Band %.1f", targetBand),
                                        style = MaterialTheme.typography.headlineSmall.copy(fontFamily = JetBrainsMonoFamily),
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                                Slider(
                                    value = targetBand.toFloat(),
                                    onValueChange = { raw ->
                                        targetBand = (raw * 2f).roundToInt() / 2.0
                                    },
                                    valueRange = 5.0f..9.0f,
                                    steps = 7,
                                    modifier = Modifier.testTag("target_band_slider")
                                )
                                Text(
                                    text = "Builds a realistic path from Band ${proficiency.baselineBand} → $targetBand.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        Text("Target exam timeline", style = MaterialTheme.typography.titleSmall)
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            examOptions.forEach { opt ->
                                FilterChip(
                                    selected = examDate == opt,
                                    onClick = { examDate = opt },
                                    label = { Text(opt) }
                                )
                            }
                        }

                        Text("Daily study budget", style = MaterialTheme.typography.titleSmall)
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            minuteOptions.forEach { mins ->
                                FilterChip(
                                    selected = dailyMinutes == mins,
                                    onClick = { dailyMinutes = mins },
                                    label = { Text("$mins min/day") }
                                )
                            }
                        }
                    }

                    else -> Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        Text(
                            text = "3. Psychological coaching style",
                            style = MaterialTheme.typography.headlineSmall
                        )
                        Text(
                            text = "We never punish missed days or shame mistakes. Choose how direct you want your AI coach to sound:",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        TeachingMode.entries.forEach { mode ->
                            val selected = teachingMode == mode
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(18.dp))
                                    .clickable { teachingMode = mode }
                                    .testTag("onboarding_mode_${mode.name.lowercase()}"),
                                shape = RoundedCornerShape(18.dp),
                                color = if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface,
                                border = BorderStroke(
                                    if (selected) 1.5.dp else 1.dp,
                                    if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                                )
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Text(mode.displayName, style = MaterialTheme.typography.titleMedium)
                                    Spacer(modifier = Modifier.height(3.dp))
                                    Text(
                                        mode.description,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }

                        Text("Preferred explanation language", style = MaterialTheme.typography.titleSmall)
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            languageOptions.forEach { lang ->
                                FilterChip(
                                    selected = explanationLanguage == lang,
                                    onClick = { explanationLanguage = lang },
                                    label = { Text(lang) }
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (step > 0) {
                    OutlinedButton(
                        onClick = { step -= 1 },
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .weight(1f)
                            .minimumInteractiveComponentSize()
                            .testTag("onboarding_back_button")
                    ) {
                        Text(stringResource(R.string.btn_back))
                    }
                }
                Button(
                    onClick = {
                        if (step < 2) {
                            step += 1
                        } else {
                            onComplete(
                                learnerName,
                                proficiency,
                                track,
                                targetBand,
                                examDate,
                                dailyMinutes,
                                explanationLanguage,
                                teachingMode
                            )
                        }
                    },
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .weight(if (step > 0) 1.6f else 1f)
                        .minimumInteractiveComponentSize()
                        .testTag("onboarding_next_button")
                ) {
                    Text(
                        text = if (step < 2) stringResource(R.string.btn_continue)
                        else stringResource(R.string.btn_start_learning)
                    )
                }
            }
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}
