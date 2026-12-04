package com.example.data.ai

enum class ExaminerStage(val stepIndex: Int, val label: String) {
    LOBBY(0, "Exam Room Setup"),
    PART_1_Q1(1, "Part 1 · Interview (1/2)"),
    PART_1_Q2(2, "Part 1 · Interview (2/2)"),
    PART_2_PREP(3, "Part 2 · 1-Min Prep"),
    PART_2_SPEAKING(4, "Part 2 · Long Turn"),
    PART_3_Q1(5, "Part 3 · Discussion (1/2)"),
    PART_3_Q2(6, "Part 3 · Discussion (2/2)"),
    FINAL_REPORT(7, "Mock Band Report")
}

enum class ExamPacing(
    val label: String,
    val subtitle: String,
    val part1Seconds: Int,
    val part2PrepSeconds: Int,
    val part2SpeakSeconds: Int,
    val part3Seconds: Int
) {
    STANDARD(
        label = "Official Pacing",
        subtitle = "45s Part 1 · 60s prep + 2m Part 2 · 60s Part 3",
        part1Seconds = 45,
        part2PrepSeconds = 60,
        part2SpeakSeconds = 120,
        part3Seconds = 60
    ),
    EXPRESS(
        label = "Express Mock",
        subtitle = "30s Part 1 · 30s prep + 60s Part 2 · 45s Part 3",
        part1Seconds = 30,
        part2PrepSeconds = 30,
        part2SpeakSeconds = 60,
        part3Seconds = 45
    )
}

data class ExaminerTopicPack(
    val id: String,
    val theme: String,
    val part1OpeningQuestion: String,
    val part2CueTitle: String,
    val part2CueBullets: List<String>,
    val part3SeedFocus: String
)

val ExaminerTopicBank = listOf(
    ExaminerTopicPack(
        id = "travel_culture",
        theme = "Travel & Cultural Exchange",
        part1OpeningQuestion = "Good afternoon. Let's start by talking about where you live. What do you enjoy most about your neighbourhood, and how has it changed in recent years?",
        part2CueTitle = "Describe a memorable journey or trip you took that changed your perspective.",
        part2CueBullets = listOf(
            "Where you went and who you travelled with",
            "What unexpected moments happened along the way",
            "How you felt during the experience",
            "And explain why this journey still stands out to you today"
        ),
        part3SeedFocus = "the cultural and environmental impact of international tourism"
    ),
    ExaminerTopicPack(
        id = "tech_society",
        theme = "Technology & Modern Life",
        part1OpeningQuestion = "Hello, welcome to your IELTS Speaking test. To begin, what kind of technology do you rely on most during a typical weekday?",
        part2CueTitle = "Describe a piece of technology or app that has genuinely improved how you learn or work.",
        part2CueBullets = listOf(
            "What the technology is and when you started using it",
            "How you use it in your daily routine",
            "What challenges it helped you overcome",
            "And explain whether you think people rely too heavily on tools like this"
        ),
        part3SeedFocus = "automation, AI in education, and digital balance across generations"
    ),
    ExaminerTopicPack(
        id = "work_ambition",
        theme = "Career & Personal Growth",
        part1OpeningQuestion = "Good morning. First, could you tell me whether you are currently working or studying, and what you find most rewarding about it?",
        part2CueTitle = "Describe a difficult skill you worked hard to learn and eventually improved at.",
        part2CueBullets = listOf(
            "What the skill was and why you chose to learn it",
            "What obstacles you faced at the beginning",
            "How you practised consistently to get better",
            "And explain how mastering this skill boosted your confidence"
        ),
        part3SeedFocus = "lifelong learning, career adaptability, and how schools prepare students for work"
    ),
    ExaminerTopicPack(
        id = "cities_environment",
        theme = "Cities & Sustainability",
        part1OpeningQuestion = "Welcome. Let's begin with a few questions about daily surroundings. Do you prefer spending your free time in green parks or lively city centres, and why?",
        part2CueTitle = "Describe a public space or green area in your city that you enjoy visiting.",
        part2CueBullets = listOf(
            "Where this place is located and what it looks like",
            "When you usually visit and who goes there",
            "What activities people do in this space",
            "And explain why public spaces like this matter for urban communities"
        ),
        part3SeedFocus = "urban planning, sustainable transport, and protecting nature in growing cities"
    )
)

data class ExaminerTurnEvaluation(
    val transcript: String,
    val fluencyBand: Double,
    val lexicalBand: Double,
    val grammarBand: Double,
    val pronunciationBand: Double,
    val fillerCount: Int,
    val acousticPronunciationNotes: String,
    val liveMicroNote: String,
    val examinerNextPrompt: String,
    val detectedWeaknessCategory: String? = null
)

data class ExaminerTurnRecord(
    val stage: ExaminerStage,
    val examinerPrompt: String,
    val durationSeconds: Int,
    val usedDirectAudio: Boolean,
    val evaluation: ExaminerTurnEvaluation
)

data class ExaminerFinalReport(
    val overallBand: Double,
    val fluencyCoherence: Double,
    val lexicalResource: Double,
    val grammaticalRange: Double,
    val pronunciation: Double,
    val audioDeliverySummary: String,
    val examinerVerdict: String,
    val topStrengths: List<String>,
    val priorityUpgrades: List<String>,
    val recommendedNextRoute: String,
    val recommendedNextTitle: String
)
