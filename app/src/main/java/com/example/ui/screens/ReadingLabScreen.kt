package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Highlight
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.ReadingPassageBank
import com.example.ui.theme.GentleRose
import com.example.ui.theme.MasteryEmerald

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ReadingLabScreen(
    onRecordCompletion: (title: String, correct: Int, total: Int, mistakeCause: String?) -> Unit,
    onBack: () -> Unit
) {
    var passageIdx by remember { mutableIntStateOf(0) }
    val passage = ReadingPassageBank[passageIdx]
    val selectedAnswers = remember(passage.id) { mutableStateMapOf<String, Int>() }
    var submitted by remember(passage.id) { mutableStateOf(false) }
    var selectedCause by remember(passage.id) { mutableStateOf<String?>(null) }

    val strategies = listOf("Skimming", "Scanning", "Paraphrasing", "Inference", "Evidence")
    val mistakeCauses = listOf("Comprehension", "Vocabulary", "Inference", "Question Strategy", "Time Pressure")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.lab_reading_title)) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("reading_back_button")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = stringResource(R.string.cd_back))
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
                // Passage Switcher
                item {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        ReadingPassageBank.forEachIndexed { idx, item ->
                            FilterChip(
                                selected = passageIdx == idx,
                                onClick = { passageIdx = idx },
                                label = { Text(item.title) },
                                modifier = Modifier.testTag("reading_passage_$idx")
                            )
                        }
                    }
                }

                // Reading Strategy Chips
                item {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text("Target Strategies · ${passage.recommendedMinutes} min recommended", style = MaterialTheme.typography.labelMedium)
                            Spacer(modifier = Modifier.height(6.dp))
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                strategies.forEach { strat ->
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = MaterialTheme.colorScheme.surface
                                    ) {
                                        Text(
                                            text = strat,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Passage Text Card
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(22.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(passage.title, style = MaterialTheme.typography.headlineSmall)
                            passage.paragraphs.forEach { para ->
                                Text(text = para, style = MaterialTheme.typography.bodyLarge)
                            }
                        }
                    }
                }

                // Questions
                itemsIndexed(passage.questions) { qIndex, question ->
                    val chosen = selectedAnswers[question.id]
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "Q${qIndex + 1} · ${question.typeLabel}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                Text(
                                    text = question.strategyTag,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            Text(question.statement, style = MaterialTheme.typography.titleMedium)

                            question.options.forEachIndexed { optIdx, optionText ->
                                val isSelected = chosen == optIdx
                                val isCorrectOpt = optIdx == question.correctIndex
                                val bgColor = when {
                                    submitted && isCorrectOpt -> MasteryEmerald.copy(alpha = 0.16f)
                                    submitted && isSelected && !isCorrectOpt -> GentleRose.copy(alpha = 0.15f)
                                    isSelected -> MaterialTheme.colorScheme.primaryContainer
                                    else -> MaterialTheme.colorScheme.surfaceContainerLow
                                }
                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(12.dp))
                                        .clickable(enabled = !submitted) {
                                            selectedAnswers[question.id] = optIdx
                                        }
                                        .testTag("reading_q${qIndex}_opt$optIdx"),
                                    shape = RoundedCornerShape(12.dp),
                                    color = bgColor,
                                    border = BorderStroke(
                                        if (isSelected || (submitted && isCorrectOpt)) 1.5.dp else 1.dp,
                                        when {
                                            submitted && isCorrectOpt -> MasteryEmerald
                                            submitted && isSelected && !isCorrectOpt -> GentleRose
                                            isSelected -> MaterialTheme.colorScheme.primary
                                            else -> MaterialTheme.colorScheme.outlineVariant
                                        }
                                    )
                                ) {
                                    Text(
                                        text = optionText,
                                        style = MaterialTheme.typography.bodyMedium,
                                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)
                                    )
                                }
                            }

                            if (submitted) {
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = MaterialTheme.colorScheme.surfaceContainer
                                ) {
                                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                            Icon(Icons.Rounded.Highlight, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(16.dp))
                                            Text("Passage Evidence", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                                        }
                                        Text("\"${question.evidenceQuote}\"", style = MaterialTheme.typography.bodySmall)
                                        Text(question.explanation, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }
                            }
                        }
                    }
                }

                // Submit & Mistake Attribution Reflection (Section 4.3)
                item {
                    val correctCount = passage.questions.count { q -> selectedAnswers[q.id] == q.correctIndex }
                    if (!submitted) {
                        Button(
                            onClick = {
                                submitted = true
                                if (correctCount == passage.questions.size) {
                                    onRecordCompletion(passage.title, correctCount, passage.questions.size, null)
                                }
                            },
                            enabled = selectedAnswers.size == passage.questions.size,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .minimumInteractiveComponentSize()
                                .testTag("reading_submit_button")
                        ) {
                            Text("Check Answers & Reveal Passage Evidence")
                        }
                    } else {
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(20.dp),
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f))
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = MasteryEmerald)
                                    Text(
                                        text = "Score: $correctCount / ${passage.questions.size}",
                                        style = MaterialTheme.typography.titleLarge
                                    )
                                }
                                if (correctCount < passage.questions.size) {
                                    Text(
                                        text = "Metacognition check — what caused your missed answer(s)?",
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                        mistakeCauses.forEach { cause ->
                                            FilterChip(
                                                selected = selectedCause == cause,
                                                onClick = {
                                                    selectedCause = cause
                                                    onRecordCompletion(passage.title, correctCount, passage.questions.size, cause)
                                                },
                                                label = { Text(cause) }
                                            )
                                        }
                                    }
                                } else {
                                    Text(
                                        text = "Clean sweep! Your evidence verification accuracy has been logged to your adaptive profile.",
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                }
                            }
                        }
                    }
                }

                item { Spacer(modifier = Modifier.height(24.dp)) }
            }
        }
    }
}
