package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.CompareArrows
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.LockOpen
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.IeltsTrack
import com.example.data.model.WritingPrompt
import com.example.data.writing.IeltsWritingCatalog
import com.example.ui.WritingStudioUiState
import com.example.ui.components.AiErrorBanner
import com.example.ui.components.AtelierCard
import com.example.ui.components.AtelierDarkHeroCard
import com.example.ui.components.AtelierSubpageHeader
import com.example.ui.components.AtelierTagPill
import com.example.ui.components.EditorialSectionHeader
import com.example.ui.components.FrostedGlassSurface
import com.example.ui.components.RubricCriterionRow
import com.example.ui.components.adaptiveCardSubtitleColor
import com.example.ui.components.adaptiveCardTitleColor
import java.util.Locale
import com.example.ui.theme.DarkSlateContainer
import com.example.ui.theme.FrauncesFontFamily
import com.example.ui.theme.GentleRose
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.LocalFluentPathDarkTheme
import com.example.ui.theme.MasteryEmerald
import com.example.ui.theme.WarmSandContainer
import kotlinx.coroutines.delay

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
    val isDark = LocalFluentPathDarkTheme.current
    var inWorkspace by rememberSaveable { mutableStateOf(false) }
    var selectedTrack by rememberSaveable { mutableStateOf(IeltsTrack.ACADEMIC) }
    var selectedTaskFilter by rememberSaveable { mutableStateOf("All") }
    var searchQuery by rememberSaveable { mutableStateOf("") }

    var timerRunning by remember { mutableStateOf(false) }
    var remainingSeconds by remember(state.selectedPrompt.id) {
        mutableIntStateOf(state.selectedPrompt.suggestedMinutes * 60)
    }
    var showModelEssay by remember(state.selectedPrompt.id) { mutableStateOf(false) }
    var showPlanner by remember { mutableStateOf(false) }

    val trackTasks = remember(selectedTrack) { IeltsWritingCatalog.tasksForTrack(selectedTrack) }

    if (!inWorkspace) {
        WritingTaskLibraryPane(
            selectedTrack = selectedTrack,
            tasks = trackTasks,
            selectedTaskFilter = selectedTaskFilter,
            searchQuery = searchQuery,
            onSelectTrack = { track ->
                selectedTrack = track
                selectedTaskFilter = "All"
            },
            onSelectTaskFilter = { selectedTaskFilter = it },
            onSearchChange = { searchQuery = it },
            onSelectTask = { prompt ->
                timerRunning = false
                showModelEssay = false
                onSelectPrompt(prompt)
                inWorkspace = true
            },
            onBack = onBack
        )
        return
    }

    BackHandler {
        timerRunning = false
        inWorkspace = false
    }

    LaunchedEffect(timerRunning) {
        while (timerRunning && remainingSeconds > 0) {
            delay(1000)
            remainingSeconds -= 1
        }
    }

    val activeTrackList = remember(state.selectedPrompt.track) {
        IeltsWritingCatalog.tasksForTrack(state.selectedPrompt.track)
    }
    val activeIndex = activeTrackList.indexOfFirst { it.id == state.selectedPrompt.id }
    val prevPrompt = if (activeIndex > 0) activeTrackList[activeIndex - 1] else null
    val nextPrompt = if (activeIndex in 0 until activeTrackList.lastIndex) activeTrackList[activeIndex + 1] else null
    val trackPrefix = if (state.selectedPrompt.track == IeltsTrack.ACADEMIC) "AC" else "GT"
    val taskPositionLabel = if (activeIndex >= 0) {
        String.format(Locale.US, "%s %02d / %d", trackPrefix, activeIndex + 1, activeTrackList.size)
    } else {
        state.selectedPrompt.track.displayName.uppercase(Locale.US)
    }

    val activeDraft = if (state.isRevisionStep) state.revisedDraft else state.originalDraft
    val wordCount = activeDraft.trim().split(Regex("\\s+")).count { it.isNotBlank() }
    val activeEvaluation = if (state.isRevisionStep) state.revisionEvaluation ?: state.evaluation else state.evaluation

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
            // 1. Subpage Header + Timer Pill + Badge
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    AtelierSubpageHeader(
                        title = "Writing Studio",
                        subtitle = "${state.selectedPrompt.track.displayName} · ${state.selectedPrompt.minWords}+ words",
                        onBack = {
                            timerRunning = false
                            inWorkspace = false
                        },
                        backTestTag = "writing_back_button",
                        trailingContent = {
                            OutlinedButton(
                                onClick = { timerRunning = !timerRunning },
                                shape = CircleShape,
                                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                                modifier = Modifier.testTag("writing_timer_toggle")
                            ) {
                                Icon(Icons.Rounded.Timer, contentDescription = null, modifier = Modifier.size(15.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = String.format(Locale.US, "%02d:%02d", remainingSeconds / 60, remainingSeconds % 60),
                                    style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily)
                                )
                            }
                        }
                    )
                    AtelierTagPill(text = "IELTS ${state.selectedPrompt.track.displayName.uppercase(Locale.US)} · $taskPositionLabel")
                    Text(
                        text = "Plan, draft, review and rewrite independently.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // 2. Frosted Active Task Navigator (Previous / 60 Tasks / Next)
            item {
                FrostedGlassSurface(
                    shape = RoundedCornerShape(20.dp),
                    blurRadius = 14.dp,
                    elevation = 3.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp, vertical = 6.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = {
                                prevPrompt?.let {
                                    timerRunning = false
                                    showModelEssay = false
                                    onSelectPrompt(it)
                                }
                            },
                            enabled = prevPrompt != null,
                            modifier = Modifier.testTag("writing_prev_task")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = "Previous writing task"
                            )
                        }

                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.14f),
                            modifier = Modifier
                                .clip(CircleShape)
                                .clickable {
                                    timerRunning = false
                                    inWorkspace = false
                                }
                                .minimumInteractiveComponentSize()
                                .testTag("writing_open_library_button")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.GridView,
                                    contentDescription = "All 60 writing tasks",
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = "$taskPositionLabel · All 60 Tasks",
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontFamily = JetBrainsMonoFamily,
                                        fontWeight = FontWeight.SemiBold
                                    ),
                                    color = adaptiveCardTitleColor()
                                )
                            }
                        }

                        IconButton(
                            onClick = {
                                nextPrompt?.let {
                                    timerRunning = false
                                    showModelEssay = false
                                    onSelectPrompt(it)
                                }
                            },
                            enabled = nextPrompt != null,
                            modifier = Modifier.testTag("writing_next_task")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = "Next writing task"
                            )
                        }
                    }
                }
            }

            // 3. Prompt Card
            item {
                AtelierCard {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "${state.selectedPrompt.taskLabel.uppercase()}: ${state.selectedPrompt.title.uppercase()}",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFamily,
                                letterSpacing = 0.8.sp,
                                fontSize = 10.sp
                            ),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = state.selectedPrompt.promptBody,
                            style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 22.sp),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            // 4. Midnight Forest "NATURAL STRUCTURE" Planner Card
            item {
                AtelierDarkHeroCard(
                    onClick = { showPlanner = !showPlanner }
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "NATURAL STRUCTURE",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFamily = JetBrainsMonoFamily,
                                    letterSpacing = 1.sp,
                                    fontSize = 10.sp
                                ),
                                color = Color(0xFFB5C8C4)
                            )
                            Text(
                                text = if (showPlanner) "HIDE NOTES" else "PLAN OUTLINE",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFamily = JetBrainsMonoFamily,
                                    fontSize = 10.sp
                                ),
                                color = Color(0xFFEFE2AF)
                            )
                        }
                        val structureHeadline = when {
                            state.selectedPrompt.taskLabel.contains("Task 1", ignoreCase = true) &&
                                state.selectedPrompt.track == IeltsTrack.ACADEMIC -> "Paraphrase + Overview + Key Figures"
                            state.selectedPrompt.taskLabel.contains("Task 1", ignoreCase = true) -> "Purpose + 3 Bullet Points + Sign-Off"
                            else -> "Thesis + Body 1 + Body 2 + Conclusion"
                        }
                        Text(
                            text = structureHeadline,
                            style = MaterialTheme.typography.headlineSmall.copy(
                                fontFamily = FrauncesFontFamily,
                                fontWeight = FontWeight.Medium
                            ),
                            color = Color(0xFFFAF7ED)
                        )
                        Text(
                            text = "Organise your response before you write (${state.selectedPrompt.minWords}+ words in ${state.selectedPrompt.suggestedMinutes} min).",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFD6E3E0)
                        )

                        AnimatedVisibility(visible = showPlanner) {
                            OutlinedTextField(
                                value = state.planNotes,
                                onValueChange = onPlanChange,
                                label = { Text("Prep notes") },
                                minLines = 2,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 6.dp)
                            )
                        }
                    }
                }
            }

            // 5. YOUR PREP NOTES / Draft Cards + Editor
            item {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    EditorialSectionHeader(
                        title = "YOUR PREP NOTES",
                        actionLabel = "$wordCount / ${state.selectedPrompt.minWords} words",
                        onActionClick = {}
                    )

                    AtelierCard {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp),
                            horizontalArrangement = Arrangement.spacedBy(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "FIRST DRAFT",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontFamily = JetBrainsMonoFamily,
                                        fontSize = 10.sp
                                    ),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = state.evaluation?.let { String.format("Band %.1f", it.estimatedBand) } ?: "In Draft",
                                    style = MaterialTheme.typography.titleLarge.copy(
                                        fontFamily = FrauncesFontFamily,
                                        fontWeight = FontWeight.Medium
                                    ),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            Text(
                                text = state.evaluation?.coachingSummary ?: "Write your first draft below, then get targeted feedback.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }

                    AtelierCard {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = if (state.isRevisionStep) "INDEPENDENT REWRITE" else "FIRST DRAFT EDITOR",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFamily = JetBrainsMonoFamily,
                                    fontSize = 10.sp
                                ),
                                color = MaterialTheme.colorScheme.primary
                            )
                            OutlinedTextField(
                                value = activeDraft,
                                onValueChange = onDraftChange,
                                minLines = 5,
                                label = { Text(if (state.isRevisionStep) "Revise your draft independently" else "Write your essay response") },
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("writing_editor_input")
                            )
                            if (state.errorMessage != null) {
                                AiErrorBanner(message = state.errorMessage)
                            }
                        }
                    }
                }
            }

            // 6. Get Targeted Revision Feedback Emerald CTA
            item {
                Button(
                    onClick = onEvaluate,
                    enabled = !state.isEvaluating && activeDraft.trim().length >= 25,
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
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
                        Text(
                            text = if (state.isRevisionStep) "Reassess Revised Draft" else "Get Targeted Revision Feedback",
                            style = MaterialTheme.typography.titleSmall
                        )
                    }
                }
            }

            // 7. Evaluation & Revision Diff Card
            activeEvaluation?.let { eval ->
                item {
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
                                Column {
                                    AtelierTagPill(text = "REVISION FEEDBACK")
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = String.format("Est. Band %.1f", eval.estimatedBand),
                                        style = MaterialTheme.typography.headlineMedium.copy(
                                            fontFamily = FrauncesFontFamily,
                                            fontWeight = FontWeight.Medium
                                        ),
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                                Text(
                                    text = "Correction → Rewrite",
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
                                    color = if (isDark) DarkSlateContainer else WarmSandContainer.copy(alpha = 0.65f)
                                ) {
                                    Column(modifier = Modifier.padding(12.dp)) {
                                        Text(issue.category, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.secondary)
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = buildAnnotatedString {
                                                withStyle(
                                                    SpanStyle(
                                                        color = GentleRose,
                                                        textDecoration = TextDecoration.LineThrough,
                                                        fontWeight = FontWeight.Medium
                                                    )
                                                ) { append(issue.originalSnippet) }
                                                append("  →  ")
                                                withStyle(
                                                    SpanStyle(
                                                        color = MasteryEmerald,
                                                        fontWeight = FontWeight.SemiBold
                                                    )
                                                ) { append(issue.correctedSnippet) }
                                            },
                                            style = MaterialTheme.typography.bodyMedium
                                        )
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(issue.explanation, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }
                            }

                            if (!state.isRevisionStep) {
                                OutlinedButton(
                                    onClick = onStartRevision,
                                    shape = CircleShape,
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

            // 8. Gated Worked Model Essay Card
            item {
                AtelierCard {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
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
                                shape = CircleShape,
                                modifier = Modifier.testTag("writing_toggle_model")
                            ) {
                                Text(if (!state.modelUnlocked) "Submit first" else if (showModelEssay) "Hide" else "View")
                            }
                        }
                        if (!state.modelUnlocked) {
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "Submit your own attempt first to unlock the worked model essay.",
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

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}
