package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Highlight
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.reading.AcademicReadingCatalog
import com.example.data.reading.AcademicReadingTest
import com.example.data.reading.ReadingDataTable
import com.example.data.reading.ReadingQuestionItem
import com.example.data.reading.ReadingQuestionKind
import com.example.ui.components.AtelierCard
import com.example.ui.components.AtelierTagPill
import com.example.ui.components.FrostedGlassSurface
import com.example.ui.components.adaptiveCardSubtitleColor
import com.example.ui.components.adaptiveCardTitleColor
import com.example.ui.theme.DarkSlateContainer
import com.example.ui.theme.FrauncesFontFamily
import com.example.ui.theme.GentleRose
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.LocalFluentPathDarkTheme
import com.example.ui.theme.MasteryEmerald
import com.example.ui.theme.WarmGold
import com.example.ui.theme.WarmSandContainer
import java.util.Locale

@Composable
internal fun ReadingPassageCard(
    test: AcademicReadingTest,
    fontScaleStep: Int,
    onChangeFontStep: (Int) -> Unit
) {
    val isDark = LocalFluentPathDarkTheme.current
    val bodyFontSize = (14.5f + fontScaleStep * 1.5f).sp
    val bodyLineHeight = (22.5f + fontScaleStep * 2.5f).sp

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
                AtelierTagPill(text = test.category.label.uppercase(Locale.US))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = CircleShape,
                        color = if (isDark) DarkSlateContainer else WarmSandContainer,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clip(CircleShape)
                            .clickable(enabled = fontScaleStep > 0) { onChangeFontStep(fontScaleStep - 1) }
                            .testTag("reading_font_smaller")
                    ) {
                        Text(
                            text = "A-",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFamily,
                                fontWeight = FontWeight.SemiBold
                            ),
                            color = adaptiveCardTitleColor(),
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                    Surface(
                        shape = CircleShape,
                        color = if (isDark) DarkSlateContainer else WarmSandContainer,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clip(CircleShape)
                            .clickable(enabled = fontScaleStep < 2) { onChangeFontStep(fontScaleStep + 1) }
                            .testTag("reading_font_larger")
                    ) {
                        Text(
                            text = "A+",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFamily,
                                fontWeight = FontWeight.SemiBold
                            ),
                            color = adaptiveCardTitleColor(),
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                }
            }

            Text(
                text = test.title,
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontFamily = FrauncesFontFamily,
                    fontWeight = FontWeight.Medium,
                    lineHeight = 30.sp
                ),
                color = adaptiveCardTitleColor()
            )
            Text(
                text = test.subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = adaptiveCardSubtitleColor()
            )

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))

            test.paragraphs.forEach { rawParagraph ->
                val splitIdx = rawParagraph.indexOf(". ")
                val hasLetterPrefix = splitIdx in 1..2 && rawParagraph[0].isUpperCase()
                if (hasLetterPrefix) {
                    val label = rawParagraph.substring(0, splitIdx)
                    val body = rawParagraph.substring(splitIdx + 2)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.primary.copy(alpha = if (isDark) 0.24f else 0.12f)
                        ) {
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontFamily = JetBrainsMonoFamily,
                                    fontWeight = FontWeight.Bold
                                ),
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                        Text(
                            text = body,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontSize = bodyFontSize,
                                lineHeight = bodyLineHeight
                            ),
                            color = adaptiveCardSubtitleColor(),
                            modifier = Modifier.weight(1f)
                        )
                    }
                } else {
                    Text(
                        text = rawParagraph,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontSize = bodyFontSize,
                            lineHeight = bodyLineHeight
                        ),
                        color = adaptiveCardSubtitleColor()
                    )
                }
            }

            test.dataTable?.let { table ->
                Spacer(modifier = Modifier.height(4.dp))
                ReadingEmbeddedDataTable(table = table)
            }
        }
    }
}

@Composable
private fun ReadingEmbeddedDataTable(table: ReadingDataTable) {
    val isDark = LocalFluentPathDarkTheme.current
    FrostedGlassSurface(
        shape = RoundedCornerShape(16.dp),
        blurRadius = 12.dp,
        elevation = 2.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = table.caption,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontFamily = JetBrainsMonoFamily,
                    fontWeight = FontWeight.SemiBold
                ),
                color = MaterialTheme.colorScheme.primary
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(
                        if (isDark) Color.White.copy(alpha = 0.08f)
                        else MaterialTheme.colorScheme.primary.copy(alpha = 0.10f)
                    )
                    .padding(vertical = 8.dp, horizontal = 8.dp)
            ) {
                table.headers.forEachIndexed { idx, header ->
                    Text(
                        text = header,
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFamily = JetBrainsMonoFamily,
                            fontWeight = FontWeight.Bold
                        ),
                        color = adaptiveCardTitleColor(),
                        textAlign = if (idx == 0) TextAlign.Start else TextAlign.Center,
                        modifier = Modifier.weight(if (idx == 0) 1.3f else 1f)
                    )
                }
            }
            table.rows.forEachIndexed { rowIdx, row ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp, horizontal = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    row.forEachIndexed { colIdx, cell ->
                        Text(
                            text = cell,
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontFamily = if (colIdx == 0) MaterialTheme.typography.bodySmall.fontFamily else JetBrainsMonoFamily,
                                fontWeight = if (colIdx == 0 || rowIdx == table.rows.lastIndex) FontWeight.SemiBold else FontWeight.Normal
                            ),
                            color = adaptiveCardTitleColor(),
                            textAlign = if (colIdx == 0) TextAlign.Start else TextAlign.Center,
                            modifier = Modifier.weight(if (colIdx == 0) 1.3f else 1f)
                        )
                    }
                }
                if (rowIdx < table.rows.lastIndex) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.35f))
                }
            }
        }
    }
}

@Composable
internal fun ReadingQuestionGroupBanner(
    question: ReadingQuestionItem
) {
    val isDark = LocalFluentPathDarkTheme.current
    FrostedGlassSurface(
        shape = RoundedCornerShape(18.dp),
        blurRadius = 14.dp,
        elevation = 3.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = question.groupTitle.uppercase(Locale.US),
                style = MaterialTheme.typography.labelSmall.copy(
                    fontFamily = JetBrainsMonoFamily,
                    letterSpacing = 0.8.sp,
                    fontWeight = FontWeight.Bold
                ),
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = question.groupInstruction,
                style = MaterialTheme.typography.bodySmall,
                color = adaptiveCardSubtitleColor()
            )
            if (question.referenceBox.isNotEmpty()) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (isDark) DarkSlateContainer.copy(alpha = 0.72f) else WarmSandContainer.copy(alpha = 0.72f),
                    border = BorderStroke(
                        width = 1.dp,
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        question.referenceBox.forEach { entry ->
                            Text(
                                text = entry,
                                style = MaterialTheme.typography.bodySmall.copy(lineHeight = 19.sp),
                                color = adaptiveCardTitleColor()
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun ReadingQuestionCard(
    question: ReadingQuestionItem,
    selectedChoice: Int?,
    typedAnswer: String,
    submitted: Boolean,
    onSelectChoice: (Int) -> Unit,
    onTypedAnswerChange: (String) -> Unit
) {
    val isDark = LocalFluentPathDarkTheme.current
    val isCompactOptions = question.kind == ReadingQuestionKind.CHOICE &&
        question.options.isNotEmpty() &&
        question.options.all { it.length <= 14 }

    AtelierCard {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Q${question.number} · ${question.typeLabel}",
                    style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                    color = MaterialTheme.colorScheme.secondary
                )
                Text(
                    text = question.strategyTag.uppercase(Locale.US),
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = JetBrainsMonoFamily,
                        fontSize = 10.sp
                    ),
                    color = MaterialTheme.colorScheme.primary
                )
            }

            question.contextLead?.let { lead ->
                Text(
                    text = lead,
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Medium),
                    color = adaptiveCardSubtitleColor()
                )
            }

            Text(
                text = question.prompt,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontFamily = FrauncesFontFamily,
                    fontWeight = FontWeight.Medium,
                    lineHeight = 23.sp
                ),
                color = adaptiveCardTitleColor()
            )

            when (question.kind) {
                ReadingQuestionKind.CHOICE -> {
                    if (isCompactOptions) {
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            question.options.forEachIndexed { optIdx, optLabel ->
                                val isSelected = selectedChoice == optIdx
                                val isCorrectOpt = optIdx == question.correctIndex
                                val pillBg = when {
                                    submitted && isCorrectOpt -> MasteryEmerald
                                    submitted && isSelected && !isCorrectOpt -> GentleRose
                                    isSelected -> MaterialTheme.colorScheme.primary
                                    isDark -> DarkSlateContainer
                                    else -> WarmSandContainer
                                }
                                val textColor = when {
                                    (submitted && (isCorrectOpt || isSelected)) || isSelected -> Color(0xFFFAF7ED)
                                    else -> adaptiveCardTitleColor()
                                }
                                Surface(
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .clip(CircleShape)
                                        .clickable(enabled = !submitted) { onSelectChoice(optIdx) }
                                        .testTag("reading_q${question.number}_opt$optIdx"),
                                    shape = CircleShape,
                                    color = pillBg
                                ) {
                                    Text(
                                        text = optLabel,
                                        style = MaterialTheme.typography.labelMedium.copy(
                                            fontFamily = JetBrainsMonoFamily,
                                            fontWeight = if (isSelected || (submitted && isCorrectOpt)) FontWeight.Bold else FontWeight.Medium
                                        ),
                                        color = textColor,
                                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
                                    )
                                }
                            }
                        }
                    } else {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            question.options.forEachIndexed { optIdx, optionText ->
                                val isSelected = selectedChoice == optIdx
                                val isCorrectOpt = optIdx == question.correctIndex
                                val letter = ('A' + optIdx)
                                val pillBg = when {
                                    submitted && isCorrectOpt -> MasteryEmerald
                                    submitted && isSelected && !isCorrectOpt -> GentleRose
                                    isSelected -> MaterialTheme.colorScheme.primary
                                    isDark -> DarkSlateContainer
                                    else -> WarmSandContainer
                                }
                                val textColor = when {
                                    (submitted && (isCorrectOpt || isSelected)) || isSelected -> Color(0xFFFAF7ED)
                                    else -> adaptiveCardTitleColor()
                                }

                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .minimumInteractiveComponentSize()
                                        .clip(RoundedCornerShape(16.dp))
                                        .clickable(enabled = !submitted) { onSelectChoice(optIdx) }
                                        .testTag("reading_q${question.number}_opt$optIdx"),
                                    shape = RoundedCornerShape(16.dp),
                                    color = pillBg
                                ) {
                                    Text(
                                        text = "$letter  $optionText",
                                        style = MaterialTheme.typography.bodySmall.copy(
                                            lineHeight = 19.sp,
                                            fontWeight = if (isSelected || (submitted && isCorrectOpt)) FontWeight.SemiBold else FontWeight.Normal
                                        ),
                                        color = textColor,
                                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 13.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                ReadingQuestionKind.TEXT_INPUT -> {
                    val textCorrect = submitted && question.isTextAnswerCorrect(typedAnswer)
                    question.wordLimitHint?.let { limit ->
                        AtelierTagPill(text = limit, isGold = true)
                    }
                    OutlinedTextField(
                        value = typedAnswer,
                        onValueChange = { if (!submitted) onTypedAnswerChange(it) },
                        enabled = !submitted,
                        singleLine = true,
                        placeholder = {
                            Text(
                                text = "Type answer from passage...",
                                style = MaterialTheme.typography.bodySmall
                            )
                        },
                        trailingIcon = if (submitted) {
                            {
                                Icon(
                                    imageVector = if (textCorrect) Icons.Rounded.CheckCircle else Icons.Rounded.Close,
                                    contentDescription = if (textCorrect) "Correct answer" else "Incorrect answer",
                                    tint = if (textCorrect) MasteryEmerald else GentleRose
                                )
                            }
                        } else null,
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                            disabledBorderColor = when {
                                !submitted -> MaterialTheme.colorScheme.outlineVariant
                                textCorrect -> MasteryEmerald
                                else -> GentleRose
                            },
                            disabledTextColor = adaptiveCardTitleColor()
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("reading_q${question.number}_input")
                    )

                    if (submitted && !textCorrect) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MasteryEmerald.copy(alpha = if (isDark) 0.20f else 0.12f)
                        ) {
                            Text(
                                text = "Accepted answer: ${question.canonicalTextAnswer}",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontFamily = JetBrainsMonoFamily,
                                    fontWeight = FontWeight.SemiBold
                                ),
                                color = MasteryEmerald,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                            )
                        }
                    }
                }
            }

            if (submitted) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = if (isDark) DarkSlateContainer.copy(alpha = 0.85f) else WarmSandContainer.copy(alpha = 0.65f)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Highlight,
                                contentDescription = "Passage evidence",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "Passage Evidence",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Text(
                            text = "\"${question.evidenceQuote}\"",
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                            color = adaptiveCardTitleColor()
                        )
                        Text(
                            text = question.explanation,
                            style = MaterialTheme.typography.bodySmall,
                            color = adaptiveCardSubtitleColor()
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun ReadingResultsSummaryCard(
    test: AcademicReadingTest,
    correctCount: Int,
    selectedCause: String?,
    hasNextTest: Boolean,
    onSelectCause: (String) -> Unit,
    onRetake: () -> Unit,
    onNextTest: () -> Unit,
    onBackToLibrary: () -> Unit
) {
    val total = test.questions.size
    val band = AcademicReadingCatalog.estimateBand(correctCount, total)
    val mistakeCauses = listOf("Comprehension", "Vocabulary", "Inference", "Paraphrasing", "Time Pressure")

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
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = "Test scored",
                        tint = MasteryEmerald
                    )
                    Text(
                        text = "Score: $correctCount / $total",
                        style = MaterialTheme.typography.titleLarge.copy(fontFamily = FrauncesFontFamily),
                        color = adaptiveCardTitleColor()
                    )
                }
                AtelierTagPill(
                    text = String.format(Locale.US, "EST. BAND %.1f", band),
                    isGold = true
                )
            }

            if (correctCount < total) {
                Text(
                    text = "Log what caused your missed answer(s) for adaptive coaching:",
                    style = MaterialTheme.typography.bodySmall,
                    color = adaptiveCardSubtitleColor()
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    mistakeCauses.forEach { cause ->
                        FilterChip(
                            selected = selectedCause == cause,
                            onClick = { onSelectCause(cause) },
                            label = { Text(cause) }
                        )
                    }
                }
            } else {
                Text(
                    text = "Flawless run! Your evidence verification accuracy has been logged to your adaptive profile.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = adaptiveCardSubtitleColor()
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onRetake,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("reading_retake_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Refresh,
                        contentDescription = "Retake test",
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Retake")
                }

                Button(
                    onClick = if (hasNextTest) onNextTest else onBackToLibrary,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("reading_next_test_button")
                ) {
                    Text(if (hasNextTest) "Next Test" else "All 30 Tests")
                    if (hasNextTest) {
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = "Open next reading test",
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            if (hasNextTest) {
                OutlinedButton(
                    onClick = onBackToLibrary,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("reading_back_library_button")
                ) {
                    Text("Back to 30-Test Reading Library")
                }
            }
        }
    }
}
