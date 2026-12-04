package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CompareArrows
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.LockOpen
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.WritingPrompt
import com.example.data.model.WritingPromptBank
import com.example.ui.WritingStudioUiState
import com.example.ui.components.AiErrorBanner
import com.example.ui.components.RubricCriterionRow
import com.example.ui.theme.GentleRose
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.MasteryEmerald
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun WritingStudioScreen(
    state: WritingStudioUiState,
    onSelectPrompt: (WritingPrompt) -> Unit,
    onPlanChange: (String) -> Unit,
    onDraftChange: (String) -> Unit,
    onEvaluate: () -> Unit,
    onStartRevision: () -> Unit,
    onBack: () -> Unit
) {
    var timerRunning by remember { mutableStateOf(false) }
    var remainingSeconds by remember(state.selectedPrompt.id) {
        mutableIntStateOf(state.selectedPrompt.suggestedMinutes * 60)
    }
    var showModelEssay by remember(state.selectedPrompt.id) { mutableStateOf(false) }
    var showPlanner by remember { mutableStateOf(false) }

    LaunchedEffect(timerRunning) {
        while (timerRunning && remainingSeconds > 0) {
            delay(1000)
            remainingSeconds -= 1
        }
    }

    val activeDraft = if (state.isRevisionStep) state.revisedDraft else state.originalDraft
    val wordCount = activeDraft.trim().split(Regex("\\s+")).count { it.isNotBlank() }
    val activeEvaluation = if (state.isRevisionStep) state.revisionEvaluation ?: state.evaluation else state.evaluation

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.lab_writing_title)) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("writing_back_button")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = stringResource(R.string.cd_back))
                    }
                },
                actions = {
                    OutlinedButton(
                        onClick = { timerRunning = !timerRunning },
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                        modifier = Modifier.padding(end = 12.dp).testTag("writing_timer_toggle")
                    ) {
                        Icon(Icons.Rounded.Timer, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = String.format("%02d:%02d", remainingSeconds / 60, remainingSeconds % 60),
                            style = MaterialTheme.typography.labelMedium.copy(fontFamily = JetBrainsMonoFamily)
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 720.dp),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Task Picker
                item {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        WritingPromptBank.forEach { prompt ->
                            FilterChip(
                                selected = state.selectedPrompt.id == prompt.id,
                                onClick = {
                                    timerRunning = false
                                    showModelEssay = false
                                    onSelectPrompt(prompt)
                                },
                                label = { Text(prompt.taskLabel) },
                                modifier = Modifier.testTag("writing_prompt_${prompt.id}")
                            )
                        }
                    }
                }

                // Task Prompt Card
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "${state.selectedPrompt.taskLabel} · Min ${state.selectedPrompt.minWords} words",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(state.selectedPrompt.title, style = MaterialTheme.typography.titleLarge)
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = state.selectedPrompt.promptBody,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            OutlinedButton(
                                onClick = { showPlanner = !showPlanner },
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Text(if (showPlanner) "Hide Essay Planner" else "Open Essay Planner (Thesis & Ideas)")
                            }
                            if (showPlanner) {
                                Spacer(modifier = Modifier.height(8.dp))
                                OutlinedTextField(
                                    value = state.planNotes,
                                    onValueChange = onPlanChange,
                                    label = { Text("Outline: Thesis + Body 1 + Body 2") },
                                    minLines = 2,
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                    }
                }

                // Writing / Revision Editor
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = if (state.isRevisionStep) "STEP 2 · INDEPENDENT REWRITE" else "STEP 1 · FIRST DRAFT",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = "$wordCount / ${state.selectedPrompt.minWords} words",
                                    style = MaterialTheme.typography.labelMedium.copy(fontFamily = JetBrainsMonoFamily),
                                    color = if (wordCount >= state.selectedPrompt.minWords) MasteryEmerald else MaterialTheme.colorScheme.secondary
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            OutlinedTextField(
                                value = activeDraft,
                                onValueChange = onDraftChange,
                                minLines = 6,
                                label = { Text(if (state.isRevisionStep) "Revise your draft independently" else "Write your response") },
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("writing_editor_input")
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Button(
                                onClick = onEvaluate,
                                enabled = !state.isEvaluating && activeDraft.trim().length >= 25,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .minimumInteractiveComponentSize()
                                    .testTag("writing_evaluate_button")
                            ) {
                                if (state.isEvaluating) {
                                    CircularProgressIndicator(
                                        modifier = Modifier.size(18.dp),
                                        strokeWidth = 2.dp,
                                        color = MaterialTheme.colorScheme.onPrimary
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("Analyzing Grammar & Argument...")
                                } else {
                                    Text(if (state.isRevisionStep) "Reassess Revised Draft" else "Get Targeted Revision Feedback")
                                }
                            }
                            if (state.errorMessage != null) {
                                Spacer(modifier = Modifier.height(10.dp))
                                AiErrorBanner(message = state.errorMessage)
                            }
                        }
                    }
                }

                // Feedback & Inline Revision Highlights (Section 4.2)
                activeEvaluation?.let { eval ->
                    item {
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(22.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f))
                        ) {
                            Column(
                                modifier = Modifier.padding(18.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text("REVISION FEEDBACK", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                                        Text(
                                            text = String.format("Est. Band %.1f", eval.estimatedBand),
                                            style = MaterialTheme.typography.headlineLarge.copy(fontFamily = JetBrainsMonoFamily),
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                    Text(
                                        text = "Correction → Rewrite → Compare",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }

                                Text(eval.coachingSummary, style = MaterialTheme.typography.bodyMedium)

                                RubricCriterionRow("Task Response / Achievement", eval.taskResponseBand)
                                RubricCriterionRow("Coherence & Cohesion", eval.coherenceBand)
                                RubricCriterionRow("Lexical Resource", eval.lexicalBand)
                                RubricCriterionRow("Grammatical Range & Accuracy", eval.grammarBand)

                                eval.inlineIssues.forEach { issue ->
                                    Surface(
                                        shape = RoundedCornerShape(14.dp),
                                        color = MaterialTheme.colorScheme.surfaceContainer
                                    ) {
                                        Column(modifier = Modifier.padding(12.dp)) {
                                            Text(
                                                text = issue.category,
                                                style = MaterialTheme.typography.labelMedium,
                                                color = MaterialTheme.colorScheme.secondary
                                            )
                                            Spacer(modifier = Modifier.height(4.dp))
                                            Text(
                                                text = buildAnnotatedString {
                                                    withStyle(
                                                        SpanStyle(
                                                            color = GentleRose,
                                                            textDecoration = TextDecoration.LineThrough,
                                                            fontWeight = FontWeight.Medium
                                                        )
                                                    ) {
                                                        append(issue.originalSnippet)
                                                    }
                                                    append("  →  ")
                                                    withStyle(
                                                        SpanStyle(
                                                            color = MasteryEmerald,
                                                            fontWeight = FontWeight.SemiBold
                                                        )
                                                    ) {
                                                        append(issue.correctedSnippet)
                                                    }
                                                },
                                                style = MaterialTheme.typography.bodyMedium
                                            )
                                            Spacer(modifier = Modifier.height(4.dp))
                                            Text(
                                                text = issue.explanation,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }
                                }

                                if (!state.isRevisionStep) {
                                    Button(
                                        onClick = onStartRevision,
                                        shape = RoundedCornerShape(14.dp),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .minimumInteractiveComponentSize()
                                            .testTag("writing_start_revision_button")
                                    ) {
                                        Icon(Icons.Rounded.CompareArrows, contentDescription = null, modifier = Modifier.size(18.dp))
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text("Attempt Independent Rewrite")
                                    }
                                }
                            }
                        }
                    }
                }

                // Version Comparison Card when revised
                if (state.isRevisionStep && state.revisionEvaluation != null) {
                    item {
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(20.dp),
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f))
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("Version Comparison", style = MaterialTheme.typography.titleMedium)
                                Text(
                                    text = "First Draft: Band ${state.evaluation?.estimatedBand ?: 6.0}  →  Revised Draft: Band ${state.revisionEvaluation.estimatedBand}",
                                    style = MaterialTheme.typography.labelLarge.copy(fontFamily = JetBrainsMonoFamily),
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text("Original:", style = MaterialTheme.typography.labelMedium)
                                Text(state.originalDraft, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text("Revised:", style = MaterialTheme.typography.labelMedium)
                                Text(state.revisedDraft, style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }

                // Gated Worked Model Essay (Section 4.2: unlocked only after an honest attempt)
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Icon(
                                        imageVector = if (state.modelUnlocked) Icons.Rounded.LockOpen else Icons.Rounded.Lock,
                                        contentDescription = null,
                                        tint = if (state.modelUnlocked) MasteryEmerald else MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Text("Worked Model Essay (Band 8.0+)", style = MaterialTheme.typography.titleSmall)
                                }
                                OutlinedButton(
                                    onClick = { showModelEssay = !showModelEssay },
                                    enabled = state.modelUnlocked,
                                    modifier = Modifier.testTag("writing_toggle_model")
                                ) {
                                    Text(if (!state.modelUnlocked) "Submit draft first" else if (showModelEssay) "Hide" else "View")
                                }
                            }
                            if (!state.modelUnlocked) {
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "Active writing rule: submit your own attempt first to unlock the worked model essay.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            } else if (showModelEssay) {
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(state.selectedPrompt.modelEssay, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                }

                item { Spacer(modifier = Modifier.height(24.dp)) }
            }
        }
    }
}
