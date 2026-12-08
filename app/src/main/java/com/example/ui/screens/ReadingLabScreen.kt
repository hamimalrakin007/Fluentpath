package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.reading.AcademicReadingCatalog
import com.example.data.reading.AcademicReadingTest
import com.example.data.reading.ReadingCategory
import com.example.data.reading.ReadingQuestionItem
import com.example.data.reading.ReadingQuestionKind
import com.example.ui.components.AtelierDarkHeroCard
import com.example.ui.components.AtelierSubpageHeader
import com.example.ui.components.AtelierTagPill
import com.example.ui.components.FrostedGlassSurface
import com.example.ui.components.TactileGlassCardButton
import com.example.ui.components.adaptiveCardSubtitleColor
import com.example.ui.components.adaptiveCardTitleColor
import com.example.ui.theme.DarkSlateContainer
import com.example.ui.theme.FrauncesFontFamily
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.LocalFluentPathDarkTheme
import com.example.ui.theme.MasteryEmerald
import com.example.ui.theme.OxfordTeal
import com.example.ui.theme.WarmGold
import com.example.ui.theme.WarmSandContainer
import kotlinx.coroutines.delay
import java.util.Locale

private enum class ReadingPaneTab(val label: String) {
    ALL("All"),
    PASSAGE("Passage"),
    QUESTIONS("Questions")
}

@Composable
fun ReadingLabScreen(
    onRecordCompletion: (title: String, correct: Int, total: Int, mistakeCause: String?) -> Unit,
    onBack: () -> Unit
) {
    val allTests = remember { AcademicReadingCatalog.allTests }
    var activeTestNumber by rememberSaveable { mutableStateOf<Int?>(null) }
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var selectedCategory by rememberSaveable { mutableStateOf(ReadingCategory.ALL) }
    val completedScores = remember { mutableStateMapOf<Int, Pair<Int, Int>>() }

    val activeTest = activeTestNumber?.let { num -> allTests.firstOrNull { it.number == num } }

    if (activeTest != null) {
        BackHandler { activeTestNumber = null }
        ReadingActiveTestWorkspace(
            test = activeTest,
            totalTests = allTests.size,
            onBackToLibrary = { activeTestNumber = null },
            onOpenNextTest = {
                val next = allTests.firstOrNull { it.number == activeTest.number + 1 }
                activeTestNumber = next?.number
            },
            onRecordResult = { title, correct, total, cause ->
                completedScores[activeTest.number] = correct to total
                onRecordCompletion(title, correct, total, cause)
            }
        )
    } else {
        ReadingLibraryScreen(
            allTests = allTests,
            searchQuery = searchQuery,
            selectedCategory = selectedCategory,
            completedScores = completedScores,
            onSearchChange = { searchQuery = it },
            onSelectCategory = { selectedCategory = it },
            onSelectTest = { activeTestNumber = it.number },
            onBack = onBack
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ReadingLibraryScreen(
    allTests: List<AcademicReadingTest>,
    searchQuery: String,
    selectedCategory: ReadingCategory,
    completedScores: Map<Int, Pair<Int, Int>>,
    onSearchChange: (String) -> Unit,
    onSelectCategory: (ReadingCategory) -> Unit,
    onSelectTest: (AcademicReadingTest) -> Unit,
    onBack: () -> Unit
) {
    val filteredTests = remember(allTests, searchQuery, selectedCategory) {
        val q = searchQuery.trim().lowercase(Locale.US)
        allTests.filter { test ->
            val catMatch = selectedCategory == ReadingCategory.ALL || test.category == selectedCategory
            val queryMatch = q.isEmpty() ||
                test.title.lowercase(Locale.US).contains(q) ||
                test.subtitle.lowercase(Locale.US).contains(q) ||
                test.questionTypesPreview.lowercase(Locale.US).contains(q) ||
                "test ${test.number}".contains(q) ||
                String.format(Locale.US, "%02d", test.number).contains(q)
            catMatch && queryMatch
        }
    }

    val strategies = listOf("SKIMMING", "SCANNING", "INFERENCE", "PARAPHRASING")

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    AtelierSubpageHeader(
                        title = "Reading Lab",
                        subtitle = "${allTests.size} Academic Reading Tests",
                        onBack = onBack,
                        backTestTag = "reading_back_button"
                    )
                    AtelierTagPill(text = "IELTS ACADEMIC · 30 PASSAGES")
                    Text(
                        text = "Read actively, locate passage evidence, and master every IELTS question type.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            item {
                AtelierDarkHeroCard {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "READING STRATEGY",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFamily = JetBrainsMonoFamily,
                                    letterSpacing = 1.sp,
                                    fontSize = 10.sp
                                ),
                                color = Color(0xFFB5C8C4)
                            )
                            AtelierTagPill(
                                text = "${completedScores.size} / ${allTests.size} DONE",
                                isGold = true
                            )
                        }
                        Text(
                            text = "30 refreshed academic passages covering Headings, T/F/NG, Y/N/NG, Matching, Tables, and Word-Limit Completion.",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontFamily = FrauncesFontFamily,
                                lineHeight = 23.sp
                            ),
                            color = Color(0xFFFAF7ED)
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            strategies.forEach { strat ->
                                AtelierTagPill(
                                    text = strat,
                                    isGold = false,
                                    onDarkSurface = true
                                )
                            }
                        }
                    }
                }
            }

            item {
                FrostedGlassSurface(
                    shape = RoundedCornerShape(18.dp),
                    blurRadius = 14.dp,
                    elevation = 3.dp
                ) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = onSearchChange,
                        singleLine = true,
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Rounded.Search,
                                contentDescription = "Search reading tests",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        },
                        trailingIcon = if (searchQuery.isNotEmpty()) {
                            {
                                IconButton(onClick = { onSearchChange("") }) {
                                    Icon(
                                        imageVector = Icons.Rounded.Close,
                                        contentDescription = "Clear search"
                                    )
                                }
                            }
                        } else null,
                        placeholder = {
                            Text(
                                text = "Search topic, test number, or question type...",
                                style = MaterialTheme.typography.bodySmall
                            )
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color.Transparent,
                            unfocusedBorderColor = Color.Transparent
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("reading_search_input")
                    )
                }
            }

            item {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(vertical = 2.dp)
                ) {
                    items(ReadingCategory.entries) { category ->
                        FilterChip(
                            selected = selectedCategory == category,
                            onClick = { onSelectCategory(category) },
                            label = { Text(category.label) },
                            modifier = Modifier.testTag("reading_category_${category.name.lowercase(Locale.US)}")
                        )
                    }
                }
            }

            item {
                Text(
                    text = "SHOWING ${filteredTests.size} OF ${allTests.size} TESTS",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = JetBrainsMonoFamily,
                        letterSpacing = 0.8.sp,
                        fontSize = 10.sp
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            items(filteredTests, key = { it.id }) { test ->
                val result = completedScores[test.number]
                ReadingTestLibraryCard(
                    test = test,
                    completedResult = result,
                    onClick = { onSelectTest(test) }
                )
            }

            item { Spacer(modifier = Modifier.height(20.dp)) }
        }
    }
}

@Composable
private fun ReadingTestLibraryCard(
    test: AcademicReadingTest,
    completedResult: Pair<Int, Int>?,
    onClick: () -> Unit
) {
    val testNumLabel = String.format(Locale.US, "TEST %02d", test.number)
    TactileGlassCardButton(
        accentColor = if (completedResult != null) MasteryEmerald else OxfordTeal,
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("reading_test_card_${test.number}")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AtelierTagPill(text = testNumLabel, isGold = true)
                    Text(
                        text = test.category.label.uppercase(Locale.US),
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFamily = JetBrainsMonoFamily,
                            fontSize = 10.sp
                        ),
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                if (completedResult != null) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = "Completed",
                            tint = MasteryEmerald,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "${completedResult.first}/${completedResult.second}",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFamily,
                                fontWeight = FontWeight.Bold
                            ),
                            color = MasteryEmerald
                        )
                    }
                } else {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = "Start $testNumLabel",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            Text(
                text = test.title,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontFamily = FrauncesFontFamily,
                    fontWeight = FontWeight.Medium,
                    lineHeight = 22.sp
                ),
                color = adaptiveCardTitleColor(),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = test.subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = adaptiveCardSubtitleColor(),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = test.questionTypesPreview,
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = JetBrainsMonoFamily,
                        fontSize = 10.sp
                    ),
                    color = MaterialTheme.colorScheme.secondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "${test.questions.size} Qs · ${test.recommendedMinutes}m",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = JetBrainsMonoFamily,
                        fontSize = 10.sp
                    ),
                    color = adaptiveCardSubtitleColor()
                )
            }
        }
    }
}

@Composable
private fun ReadingActiveTestWorkspace(
    test: AcademicReadingTest,
    totalTests: Int,
    onBackToLibrary: () -> Unit,
    onOpenNextTest: () -> Unit,
    onRecordResult: (title: String, correct: Int, total: Int, mistakeCause: String?) -> Unit
) {
    val isDark = LocalFluentPathDarkTheme.current
    val selectedChoices = remember(test.id) { mutableStateMapOf<String, Int>() }
    val typedAnswers = remember(test.id) { mutableStateMapOf<String, String>() }
    var submitted by remember(test.id) { mutableStateOf(false) }
    var selectedCause by remember(test.id) { mutableStateOf<String?>(null) }
    var activeTab by remember(test.id) { mutableStateOf(ReadingPaneTab.ALL) }
    var fontScaleStep by rememberSaveable { mutableIntStateOf(0) }

    var remainingSeconds by remember(test.id) { mutableIntStateOf(test.recommendedMinutes * 60) }
    var timerRunning by remember(test.id) { mutableStateOf(true) }

    LaunchedEffect(test.id, timerRunning, submitted) {
        while (timerRunning && !submitted && remainingSeconds > 0) {
            delay(1000L)
            remainingSeconds -= 1
        }
    }

    val answeredCount = test.questions.count { q ->
        when (q.kind) {
            ReadingQuestionKind.CHOICE -> selectedChoices[q.id] != null
            ReadingQuestionKind.TEXT_INPUT -> !typedAnswers[q.id].isNullOrBlank()
        }
    }

    val correctCount = test.questions.count { q ->
        when (q.kind) {
            ReadingQuestionKind.CHOICE -> selectedChoices[q.id] == q.correctIndex
            ReadingQuestionKind.TEXT_INPUT -> q.isTextAnswerCorrect(typedAnswers[q.id].orEmpty())
        }
    }

    val submitTest: () -> Unit = {
        submitted = true
        timerRunning = false
        onRecordResult(test.title, correctCount, test.questions.size, null)
    }

    val retakeTest: () -> Unit = {
        selectedChoices.clear()
        typedAnswers.clear()
        submitted = false
        selectedCause = null
        remainingSeconds = test.recommendedMinutes * 60
        timerRunning = true
    }

    val mins = remainingSeconds / 60
    val secs = remainingSeconds % 60
    val formattedTime = String.format(Locale.US, "%02d:%02d", mins, secs)

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isWideSplit = maxWidth >= 760.dp

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Top bar with Back to Library + Test index + Live Timer
            AtelierSubpageHeader(
                title = String.format(Locale.US, "Test %02d / %02d", test.number, totalTests),
                subtitle = "$answeredCount / ${test.questions.size} answered",
                onBack = onBackToLibrary,
                backTestTag = "reading_workspace_back",
                trailingContent = {
                    FrostedGlassSurface(
                        shape = CircleShape,
                        blurRadius = 12.dp,
                        elevation = 2.dp,
                        onClick = { if (!submitted) timerRunning = !timerRunning }
                    ) {
                        Row(
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Icon(
                                imageVector = if (timerRunning && !submitted) Icons.Rounded.Timer else Icons.Rounded.PlayArrow,
                                contentDescription = if (timerRunning) "Pause timer" else "Resume timer",
                                tint = if (remainingSeconds < 120) WarmGold else MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = formattedTime,
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontFamily = JetBrainsMonoFamily,
                                    fontWeight = FontWeight.SemiBold
                                ),
                                color = adaptiveCardTitleColor()
                            )
                            if (!submitted) {
                                Icon(
                                    imageVector = if (timerRunning) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                                    contentDescription = if (timerRunning) "Pause countdown" else "Start countdown",
                                    tint = adaptiveCardSubtitleColor(),
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                        }
                    }
                }
            )

            // Mobile segmented switcher (hidden on tablet split screen)
            if (!isWideSplit) {
                FrostedGlassSurface(
                    shape = CircleShape,
                    blurRadius = 14.dp,
                    elevation = 3.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(4.dp),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        ReadingPaneTab.entries.forEach { tab ->
                            val selected = activeTab == tab
                            Surface(
                                shape = CircleShape,
                                color = if (selected) MaterialTheme.colorScheme.primary else Color.Transparent,
                                modifier = Modifier
                                    .weight(1f)
                                    .minimumInteractiveComponentSize()
                                    .clip(CircleShape)
                                    .clickable { activeTab = tab }
                                    .testTag("reading_tab_${tab.name.lowercase(Locale.US)}")
                            ) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier.padding(vertical = 10.dp)
                                ) {
                                    Text(
                                        text = if (tab == ReadingPaneTab.QUESTIONS) "${tab.label} (${test.questions.size})" else tab.label,
                                        style = MaterialTheme.typography.labelMedium.copy(
                                            fontFamily = JetBrainsMonoFamily,
                                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                                        ),
                                        color = if (selected) Color(0xFFFAF7ED) else adaptiveCardSubtitleColor()
                                    )
                                }
                            }
                        }
                    }
                }
            }

            if (isWideSplit) {
                // Canonical tablet List/Passage + Questions side-by-side split pane
                Row(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    LazyColumn(
                        modifier = Modifier
                            .weight(1.05f)
                            .fillMaxHeight(),
                        verticalArrangement = Arrangement.spacedBy(14.dp),
                        contentPadding = PaddingValues(bottom = 24.dp)
                    ) {
                        item {
                            ReadingPassageCard(
                                test = test,
                                fontScaleStep = fontScaleStep,
                                onChangeFontStep = { fontScaleStep = it }
                            )
                        }
                    }

                    LazyColumn(
                        modifier = Modifier
                            .weight(0.95f)
                            .fillMaxHeight(),
                        verticalArrangement = Arrangement.spacedBy(14.dp),
                        contentPadding = PaddingValues(bottom = 24.dp)
                    ) {
                        renderQuestionListItems(
                            test = test,
                            selectedChoices = selectedChoices,
                            typedAnswers = typedAnswers,
                            submitted = submitted,
                            answeredCount = answeredCount,
                            correctCount = correctCount,
                            totalTests = totalTests,
                            selectedCause = selectedCause,
                            onSelectChoice = { id, idx -> selectedChoices[id] = idx },
                            onTypedChange = { id, value -> typedAnswers[id] = value },
                            onSubmit = submitTest,
                            onSelectCause = { cause ->
                                selectedCause = cause
                                onRecordResult(test.title, correctCount, test.questions.size, cause)
                            },
                            onRetake = retakeTest,
                            onNextTest = onOpenNextTest,
                            onBackToLibrary = onBackToLibrary
                        )
                    }
                }
            } else {
                // Mobile single-column scroll (All, Passage-only, or Questions-only)
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                    contentPadding = PaddingValues(bottom = 24.dp)
                ) {
                    if (activeTab == ReadingPaneTab.ALL || activeTab == ReadingPaneTab.PASSAGE) {
                        item(key = "passage_${test.id}") {
                            ReadingPassageCard(
                                test = test,
                                fontScaleStep = fontScaleStep,
                                onChangeFontStep = { fontScaleStep = it }
                            )
                        }
                    }

                    if (activeTab == ReadingPaneTab.PASSAGE) {
                        item {
                            Button(
                                onClick = { activeTab = ReadingPaneTab.QUESTIONS },
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                            ) {
                                Text("Continue to Questions (${test.questions.size})")
                                Spacer(modifier = Modifier.width(6.dp))
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                    contentDescription = "Open questions"
                                )
                            }
                        }
                    }

                    if (activeTab == ReadingPaneTab.ALL || activeTab == ReadingPaneTab.QUESTIONS) {
                        renderQuestionListItems(
                            test = test,
                            selectedChoices = selectedChoices,
                            typedAnswers = typedAnswers,
                            submitted = submitted,
                            answeredCount = answeredCount,
                            correctCount = correctCount,
                            totalTests = totalTests,
                            selectedCause = selectedCause,
                            onSelectChoice = { id, idx -> selectedChoices[id] = idx },
                            onTypedChange = { id, value -> typedAnswers[id] = value },
                            onSubmit = submitTest,
                            onSelectCause = { cause ->
                                selectedCause = cause
                                onRecordResult(test.title, correctCount, test.questions.size, cause)
                            },
                            onRetake = retakeTest,
                            onNextTest = onOpenNextTest,
                            onBackToLibrary = onBackToLibrary
                        )
                    }
                }
            }
        }
    }
}

private fun androidx.compose.foundation.lazy.LazyListScope.renderQuestionListItems(
    test: AcademicReadingTest,
    selectedChoices: Map<String, Int>,
    typedAnswers: Map<String, String>,
    submitted: Boolean,
    answeredCount: Int,
    correctCount: Int,
    totalTests: Int,
    selectedCause: String?,
    onSelectChoice: (String, Int) -> Unit,
    onTypedChange: (String, String) -> Unit,
    onSubmit: () -> Unit,
    onSelectCause: (String) -> Unit,
    onRetake: () -> Unit,
    onNextTest: () -> Unit,
    onBackToLibrary: () -> Unit
) {
    val questions: List<ReadingQuestionItem> = test.questions
    questions.forEachIndexed { idx, question ->
        val showGroupBanner = idx == 0 || questions[idx - 1].groupTitle != question.groupTitle
        if (showGroupBanner) {
            item(key = "group_${question.id}") {
                ReadingQuestionGroupBanner(question = question)
            }
        }
        item(key = question.id) {
            ReadingQuestionCard(
                question = question,
                selectedChoice = selectedChoices[question.id],
                typedAnswer = typedAnswers[question.id].orEmpty(),
                submitted = submitted,
                onSelectChoice = { optIdx -> onSelectChoice(question.id, optIdx) },
                onTypedAnswerChange = { value -> onTypedChange(question.id, value) }
            )
        }
    }

    item(key = "submit_or_results_${test.id}") {
        if (!submitted) {
            Button(
                onClick = onSubmit,
                enabled = answeredCount > 0,
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .testTag("reading_submit_button")
            ) {
                Text(
                    text = if (answeredCount == test.questions.size) {
                        "Submit All ${test.questions.size} Answers"
                    } else {
                        "Submit Answers ($answeredCount / ${test.questions.size} Answered)"
                    },
                    style = MaterialTheme.typography.titleSmall
                )
            }
        } else {
            ReadingResultsSummaryCard(
                test = test,
                correctCount = correctCount,
                selectedCause = selectedCause,
                hasNextTest = test.number < totalTests,
                onSelectCause = onSelectCause,
                onRetake = onRetake,
                onNextTest = onNextTest,
                onBackToLibrary = onBackToLibrary
            )
        }
    }
}
