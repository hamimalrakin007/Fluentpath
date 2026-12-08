package com.example.ui.screens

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.MoreHoriz
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ai.LocalModelLoadPhase
import com.example.data.ai.LocalTutorEngineStatus
import com.example.data.local.LearnerProfileEntity
import com.example.data.model.IeltsTrack
import com.example.data.model.ProficiencyLevel
import com.example.data.model.TeachingMode
import com.example.ui.components.AtelierBrandHeader
import com.example.ui.components.AtelierCard
import com.example.ui.theme.DarkSlateContainer
import com.example.ui.theme.FrauncesFontFamily
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.LocalFluentPathDarkTheme
import com.example.ui.theme.WarmSandContainer

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SettingsScreen(
    profile: LearnerProfileEntity,
    localTutorStatus: LocalTutorEngineStatus,
    isDarkMode: Boolean,
    onToggleTheme: () -> Unit,
    onSelectTeachingMode: (TeachingMode) -> Unit,
    onSaveStudySettings: (IeltsTrack, Double, Int, String, String, ProficiencyLevel?) -> Unit,
    onOpenLocalTutorSetup: () -> Unit,
    onOpenPlacementTest: () -> Unit = {},
    onResetForNewUser: () -> Unit = {}
) {
    val isDark = LocalFluentPathDarkTheme.current
    var showResetConfirmDialog by remember { mutableStateOf(false) }
    var editProficiency by remember(profile.proficiencyLevel) {
        mutableStateOf(
            ProficiencyLevel.entries.firstOrNull { it.name == profile.proficiencyLevel }
                ?: ProficiencyLevel.INTERMEDIATE
        )
    }
    var editTrack by remember(profile.ieltsTrack) { mutableStateOf(IeltsTrack.fromName(profile.ieltsTrack)) }
    var editTarget by remember(profile.targetOverallBand) { mutableDoubleStateOf(profile.targetOverallBand) }
    var editMinutes by remember(profile.dailyStudyMinutes) { mutableIntStateOf(profile.dailyStudyMinutes) }
    var editExamDate by remember(profile.examDateLabel) { mutableStateOf(profile.examDateLabel) }
    var editLang by remember(profile.explanationLanguage) { mutableStateOf(profile.explanationLanguage.ifBlank { "English" }) }
    var showProfilePickers by remember { mutableStateOf(false) }
    var savedBanner by remember { mutableStateOf(false) }

    val currentMode = remember(profile.teachingMode) { TeachingMode.fromName(profile.teachingMode) }
    val cefrLabel = when (editProficiency) {
        ProficiencyLevel.BEGINNER -> "A2"
        ProficiencyLevel.INTERMEDIATE -> "B1"
        ProficiencyLevel.UPPER_INTERMEDIATE -> "B2"
        ProficiencyLevel.ADVANCED -> "C1"
    }

    val timelineOptions = listOf("In 4 weeks" to "4 weeks", "In 8 weeks" to "8 weeks", "In 12 weeks" to "12 weeks")
    val minuteOptions = listOf(15, 30, 45, 60)

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. Header matching Mockup 18
            item {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    AtelierBrandHeader(
                        title = "Settings",
                        subtitle = "Personalise your path",
                        trailingContent = {
                            IconButton(onClick = onOpenLocalTutorSetup) {
                                Icon(
                                    imageVector = Icons.Rounded.MoreHoriz,
                                    contentDescription = "Open Local Tutor settings",
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = "Learner Profile Settings",
                            style = MaterialTheme.typography.headlineLarge.copy(
                                fontFamily = FrauncesFontFamily,
                                fontWeight = FontWeight.Medium,
                                fontSize = 27.sp
                            ),
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "Keep your learning plan up to date.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // 2. IELTS PROFILE Card
            item {
                AtelierCard {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "IELTS PROFILE",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFamily,
                                letterSpacing = 0.9.sp,
                                fontSize = 10.sp
                            ),
                            color = MaterialTheme.colorScheme.primary
                        )

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { showProfilePickers = !showProfilePickers }
                                .padding(vertical = 2.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Current English proficiency",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = cefrLabel,
                                    style = MaterialTheme.typography.titleSmall.copy(fontFamily = JetBrainsMonoFamily),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Icon(
                                    imageVector = Icons.Rounded.Edit,
                                    contentDescription = "Edit proficiency",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                        }

                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { showProfilePickers = !showProfilePickers }
                                .padding(vertical = 2.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Target IELTS Band",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = String.format("%.1f", editTarget),
                                    style = MaterialTheme.typography.titleSmall.copy(fontFamily = JetBrainsMonoFamily),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Icon(
                                    imageVector = Icons.Rounded.Edit,
                                    contentDescription = "Edit target band",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                        }

                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .minimumInteractiveComponentSize()
                                .clickable { onOpenPlacementTest() }
                                .padding(vertical = 2.dp)
                                .testTag("settings_epa_placement"),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "15-Min English Placement Test",
                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "Optional · 4 skills CEFR A1–C1 check (10-set deck)",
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

                        if (showProfilePickers) {
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                val levels = listOf(
                                    ProficiencyLevel.BEGINNER to "A2",
                                    ProficiencyLevel.INTERMEDIATE to "B1",
                                    ProficiencyLevel.UPPER_INTERMEDIATE to "B2",
                                    ProficiencyLevel.ADVANCED to "C1"
                                )
                                levels.forEach { (lvl, code) ->
                                    SettingsChoicePill(
                                        label = code,
                                        selected = editProficiency == lvl,
                                        onClick = { editProficiency = lvl; savedBanner = false }
                                    )
                                }
                            }
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                listOf(6.5, 7.0, 7.5, 8.0, 8.5).forEach { band ->
                                    SettingsChoicePill(
                                        label = String.format("%.1f", band),
                                        selected = kotlin.math.abs(editTarget - band) < 0.05,
                                        onClick = { editTarget = band; savedBanner = false }
                                    )
                                }
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                IeltsTrack.entries.forEach { t ->
                                    SettingsChoicePill(
                                        label = t.displayName,
                                        selected = editTrack == t,
                                        onClick = { editTrack = t; savedBanner = false }
                                    )
                                }
                            }
                        }

                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Dark Appearance",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Switch(
                                checked = isDarkMode,
                                onCheckedChange = { onToggleTheme() },
                                colors = SwitchDefaults.colors(
                                    checkedThumbColor = MaterialTheme.colorScheme.onPrimary,
                                    checkedTrackColor = MaterialTheme.colorScheme.primary
                                ),
                                modifier = Modifier.testTag("settings_theme_switch")
                            )
                        }
                    }
                }
            }

            // 3. TARGET EXAM TIMELINE Card
            item {
                AtelierCard {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "TARGET EXAM TIMELINE",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFamily,
                                letterSpacing = 0.9.sp,
                                fontSize = 10.sp
                            ),
                            color = MaterialTheme.colorScheme.primary
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            timelineOptions.forEach { (stored, label) ->
                                SettingsChoicePill(
                                    label = label,
                                    selected = editExamDate.contains(label, ignoreCase = true),
                                    onClick = { editExamDate = stored; savedBanner = false },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }

            // 4. DAILY STUDY BUDGET Card
            item {
                AtelierCard {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "DAILY STUDY BUDGET",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFamily,
                                letterSpacing = 0.9.sp,
                                fontSize = 10.sp
                            ),
                            color = MaterialTheme.colorScheme.primary
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            minuteOptions.forEach { mins ->
                                SettingsChoicePill(
                                    label = "$mins min",
                                    selected = editMinutes == mins,
                                    onClick = { editMinutes = mins; savedBanner = false },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }

            // 5. PREFERRED EXPLANATION LANGUAGE Card
            item {
                AtelierCard {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "PREFERRED EXPLANATION LANGUAGE",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFamily,
                                letterSpacing = 0.9.sp,
                                fontSize = 10.sp
                            ),
                            color = MaterialTheme.colorScheme.primary
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            listOf("English", "Bangla").forEach { lang ->
                                SettingsChoicePill(
                                    label = lang,
                                    selected = editLang.equals(lang, ignoreCase = true),
                                    onClick = { editLang = lang; savedBanner = false }
                                )
                            }
                        }
                    }
                }
            }

            // 6. COACHING MODE Card
            item {
                AtelierCard {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "COACHING MODE",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFamily,
                                letterSpacing = 0.9.sp,
                                fontSize = 10.sp
                            ),
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = currentMode.displayName,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontFamily = FrauncesFontFamily,
                                fontWeight = FontWeight.Medium
                            ),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = currentMode.description,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            TeachingMode.entries.forEach { mode ->
                                SettingsChoicePill(
                                    label = mode.shortLabel,
                                    selected = currentMode == mode,
                                    onClick = { onSelectTeachingMode(mode) },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }

            // 7. Local AI Tutor Settings link Card
            item {
                val badge = when (localTutorStatus.phase) {
                    LocalModelLoadPhase.READY -> "OFFLINE READY →"
                    LocalModelLoadPhase.DOWNLOADING -> "${localTutorStatus.progressPercent}% →"
                    else -> "MANAGE →"
                }
                AtelierCard(
                    onClick = onOpenLocalTutorSetup,
                    modifier = Modifier.testTag("settings_local_tutor_link")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Local AI Tutor & Voice",
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontFamily = FrauncesFontFamily,
                                    fontWeight = FontWeight.Medium
                                ),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "${localTutorStatus.selectedTier.shortLabel} · ${localTutorStatus.backend.label}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Text(
                            text = badge,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFamily,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        )
                    }
                }
            }

            // 8. Save Profile Changes Emerald Button
            item {
                Button(
                    onClick = {
                        onSaveStudySettings(
                            editTrack,
                            editTarget,
                            editMinutes,
                            editExamDate,
                            editLang,
                            editProficiency
                        )
                        savedBanner = true
                    },
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("settings_save_button")
                ) {
                    Text(
                        text = if (savedBanner) "Profile Changes Saved" else "Save Profile Changes",
                        style = MaterialTheme.typography.titleSmall
                    )
                }
            }

            // 9. Start Fresh as New User
            item {
                OutlinedButton(
                    onClick = { showResetConfirmDialog = true },
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("settings_reset_new_user")
                ) {
                    Text(
                        text = "Start Fresh as New User",
                        style = MaterialTheme.typography.titleSmall
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }

    if (showResetConfirmDialog) {
        AlertDialog(
            onDismissRequest = { showResetConfirmDialog = false },
            title = { Text("Start fresh as a new user?") },
            text = {
                Text(
                    "This clears all completed sessions, writing drafts, streaks, and analytics back to 0% and restarts onboarding for a new learner."
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showResetConfirmDialog = false
                        onResetForNewUser()
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error,
                        contentColor = MaterialTheme.colorScheme.onError
                    )
                ) {
                    Text("Restart from 0%")
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetConfirmDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
private fun SettingsChoicePill(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isDark = LocalFluentPathDarkTheme.current
    val bg = when {
        selected -> MaterialTheme.colorScheme.primary
        isDark -> DarkSlateContainer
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
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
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
