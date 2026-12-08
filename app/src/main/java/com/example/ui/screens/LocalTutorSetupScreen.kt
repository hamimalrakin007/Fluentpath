package com.example.ui.screens

import android.content.Context
import android.content.Intent
import android.speech.tts.TextToSpeech
import android.webkit.WebView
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.R
import com.example.data.ai.LocalModelLoadPhase
import com.example.data.ai.LocalTutorEngineStatus
import com.example.data.ai.LocalTutorModelTier
import com.example.data.local.LearnerProfileEntity
import com.example.data.model.TeachingMode
import com.example.ui.components.AtelierCard
import com.example.ui.components.AtelierSubpageHeader
import com.example.ui.components.AtelierTagPill
import com.example.ui.theme.DarkSlateContainer
import com.example.ui.theme.FrauncesFontFamily
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.LocalFluentPathDarkTheme
import com.example.ui.theme.OxfordTealDark
import com.example.ui.theme.OxfordTealDeep
import com.example.ui.theme.WarmSandContainer
import com.example.util.ExaminerAccent
import com.example.util.TtsSpeaker

private const val TUTOR_UI_PREFS = "fluentpath_tutor_prefs"
private const val KEY_AUTO_SPEAK = "auto_speak_replies"

/**
 * Local Tutor Setup Screen matching Mockup 13 (13_local_tutor_setup):
 * On-device model management, offline voice installation & test, auto-speak toggle, and coaching mode.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LocalTutorSetupScreen(
    profile: LearnerProfileEntity,
    engineStatus: LocalTutorEngineStatus,
    webViewFactory: ((Context) -> WebView)? = null,
    onSelectModel: (LocalTutorModelTier, Boolean) -> Unit,
    onDownloadModel: (LocalTutorModelTier) -> Unit,
    onClearModel: () -> Unit,
    onSelectTeachingMode: (TeachingMode) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val isDark = LocalFluentPathDarkTheme.current
    val prefs = remember { context.getSharedPreferences(TUTOR_UI_PREFS, Context.MODE_PRIVATE) }
    var autoSpeakEnabled by remember { mutableStateOf(prefs.getBoolean(KEY_AUTO_SPEAK, false)) }
    var voiceNotice by remember { mutableStateOf<String?>(null) }

    val ttsSpeaker = remember { TtsSpeaker(context) }
    DisposableEffect(Unit) {
        onDispose { ttsSpeaker.shutdown() }
    }

    val currentMode = remember(profile.teachingMode) { TeachingMode.fromName(profile.teachingMode) }
    val isReady = engineStatus.phase == LocalModelLoadPhase.READY
    val isDownloading = engineStatus.phase == LocalModelLoadPhase.DOWNLOADING

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        if (webViewFactory != null) {
            AndroidView(
                factory = webViewFactory,
                modifier = Modifier
                    .size(1.dp)
                    .alpha(0f)
            )
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. Subpage Header (Mockup 13)
            item {
                AtelierSubpageHeader(
                    title = "Local Tutor",
                    subtitle = "On-device learning",
                    onBack = onBack,
                    backTestTag = "local_setup_back_button"
                )
            }

            // 2. Hero Card with Speech/Wave Illustration + CACHED OFFLINE pill (Mockup 13)
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    shadowElevation = 6.dp
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(172.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_labs_banner),
                            contentDescription = "Your tutor on your device",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.horizontalGradient(
                                        listOf(
                                            OxfordTealDeep.copy(alpha = 0.94f),
                                            OxfordTealDark.copy(alpha = 0.78f),
                                            OxfordTealDeep.copy(alpha = 0.35f)
                                        )
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .align(Alignment.CenterStart)
                                .padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            AtelierTagPill(
                                text = when {
                                    isReady || engineStatus.isCachedOffline -> "CACHED OFFLINE"
                                    isDownloading -> "CACHING · ${engineStatus.progressPercent}%"
                                    else -> "READY TO CACHE"
                                },
                                onDarkSurface = true
                            )
                            Text(
                                text = "Your tutor. On your device.",
                                style = MaterialTheme.typography.headlineMedium.copy(
                                    fontFamily = FrauncesFontFamily,
                                    fontWeight = FontWeight.Medium
                                ),
                                color = Color(0xFFFAF7ED)
                            )
                            Text(
                                text = "Download once, then practise offline.",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFD5E1DE)
                            )
                        }
                    }
                }
            }

            // 3. LOCAL MODEL Card (Mockup 13)
            item {
                AtelierCard {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "LOCAL MODEL",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFamily,
                                letterSpacing = 0.9.sp,
                                fontSize = 10.sp
                            ),
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "On-device language model",
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontFamily = FrauncesFontFamily,
                                fontWeight = FontWeight.Medium
                            ),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Download the model once to use the Tutor offline. Model storage uses device space.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            LocalTutorModelTier.entries.forEach { tier ->
                                val selected = engineStatus.selectedTier == tier
                                Surface(
                                    shape = CircleShape,
                                    color = if (selected) MaterialTheme.colorScheme.primary else if (isDark) DarkSlateContainer else WarmSandContainer,
                                    modifier = Modifier
                                        .clip(CircleShape)
                                        .clickable { onSelectModel(tier, isReady) }
                                        .testTag("setup_model_tier_${tier.key.lowercase()}")
                                ) {
                                    Text(
                                        text = "${tier.shortLabel} (${tier.approxSizeLabel})",
                                        style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                                        color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.padding(horizontal = 11.dp, vertical = 6.dp)
                                    )
                                }
                            }
                        }

                        if (isDownloading) {
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(
                                    text = "${engineStatus.statusText} (${engineStatus.progressPercent}%)",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                LinearProgressIndicator(
                                    progress = { (engineStatus.progressPercent / 100f).coerceIn(0f, 1f) },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(8.dp)
                                        .clip(CircleShape)
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = if (isDark) DarkSlateContainer else WarmSandContainer
                            ) {
                                Text(
                                    text = when (engineStatus.phase) {
                                        LocalModelLoadPhase.READY -> "READY · ${engineStatus.selectedTier.shortLabel.uppercase()}"
                                        LocalModelLoadPhase.DOWNLOADING -> "DOWNLOADING ${engineStatus.progressPercent}%"
                                        LocalModelLoadPhase.UNSUPPORTED -> "UNSUPPORTED"
                                        LocalModelLoadPhase.ERROR -> "NEEDS RETRY"
                                        LocalModelLoadPhase.IDLE -> if (engineStatus.isCachedOffline) "CACHED" else "NOT INSTALLED"
                                    },
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontFamily = JetBrainsMonoFamily,
                                        fontSize = 10.sp
                                    ),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp)
                                )
                            }

                            if (isReady || engineStatus.isCachedOffline) {
                                OutlinedButton(
                                    onClick = onClearModel,
                                    shape = CircleShape,
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .testTag("local_setup_clear_model")
                                ) {
                                    Text(
                                        text = "CLEAR LOCAL MODEL",
                                        style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily)
                                    )
                                }
                            } else {
                                Button(
                                    onClick = { onDownloadModel(engineStatus.selectedTier) },
                                    enabled = !isDownloading,
                                    shape = CircleShape,
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = MaterialTheme.colorScheme.primary,
                                        contentColor = MaterialTheme.colorScheme.onPrimary
                                    ),
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .testTag("local_setup_download_model")
                                ) {
                                    Text(
                                        text = if (isDownloading) "DOWNLOADING..." else "DOWNLOAD MODEL",
                                        style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 4. OFFLINE VOICE Card (Mockup 13)
            item {
                AtelierCard {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "OFFLINE VOICE",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFamily,
                                letterSpacing = 0.9.sp,
                                fontSize = 10.sp
                            ),
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "Hear replies aloud",
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontFamily = FrauncesFontFamily,
                                fontWeight = FontWeight.Medium
                            ),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Install an offline English voice to hear Tutor replies without a network connection.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        voiceNotice?.let {
                            Text(it, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = if (isDark) DarkSlateContainer else WarmSandContainer,
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .clickable {
                                        ttsSpeaker.speak(
                                            "Hello! Your offline English tutor voice is ready.",
                                            ExaminerAccent.BRITISH,
                                            key = "local_voice_test"
                                        )
                                        voiceNotice = "Playing English voice preview."
                                    }
                            ) {
                                Text(
                                    text = "VOICE OPTIONAL · TEST",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontFamily = JetBrainsMonoFamily,
                                        fontSize = 10.sp
                                    ),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp)
                                )
                            }

                            Button(
                                onClick = {
                                    val launched = runCatching {
                                        context.startActivity(
                                            Intent(TextToSpeech.Engine.ACTION_INSTALL_TTS_DATA)
                                                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                        )
                                    }.isSuccess
                                    voiceNotice = if (launched) {
                                        "Opened system offline voice data installer."
                                    } else {
                                        "On-device TTS is ready to preview directly."
                                    }
                                },
                                shape = CircleShape,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary,
                                    contentColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("local_setup_install_voice")
                            ) {
                                Text(
                                    text = "INSTALL VOICE",
                                    style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily)
                                )
                            }
                        }
                    }
                }
            }

            // 5. LOCAL TUTOR SETTINGS Card (Mockup 13)
            item {
                AtelierCard {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "LOCAL TUTOR SETTINGS",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFamily,
                                letterSpacing = 0.9.sp,
                                fontSize = 10.sp
                            ),
                            color = MaterialTheme.colorScheme.primary
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Enable auto-speak replies",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Switch(
                                checked = autoSpeakEnabled,
                                onCheckedChange = { checked ->
                                    autoSpeakEnabled = checked
                                    prefs.edit().putBoolean(KEY_AUTO_SPEAK, checked).apply()
                                },
                                colors = SwitchDefaults.colors(
                                    checkedThumbColor = MaterialTheme.colorScheme.onPrimary,
                                    checkedTrackColor = MaterialTheme.colorScheme.primary
                                ),
                                modifier = Modifier.testTag("local_setup_autospeak_switch")
                            )
                        }

                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    val modes = TeachingMode.entries
                                    val next = modes[(modes.indexOf(currentMode) + 1) % modes.size]
                                    onSelectTeachingMode(next)
                                }
                                .padding(vertical = 4.dp)
                                .testTag("local_setup_teaching_mode_row"),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Teaching Mode",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "${currentMode.shortLabel.uppercase()} →",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFamily = JetBrainsMonoFamily,
                                    fontWeight = FontWeight.SemiBold
                                ),
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }

            item {
                Text(
                    text = "Local model settings",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item { Spacer(modifier = Modifier.height(14.dp)) }
        }
    }
}
