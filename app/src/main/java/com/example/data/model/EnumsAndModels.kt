package com.example.data.model

enum class TeachingMode(
    val displayName: String,
    val shortLabel: String,
    val description: String
) {
    SUPPORTIVE_TUTOR(
        displayName = "Supportive Tutor",
        shortLabel = "Supportive",
        description = "Patient explanations, gentle hints, and confidence building."
    ),
    BALANCED_COACH(
        displayName = "Balanced Coach",
        shortLabel = "Balanced",
        description = "Constructive correction paired with targeted challenges."
    ),
    EXAMINER(
        displayName = "Examiner",
        shortLabel = "Examiner",
        description = "Formal, neutral, timed IELTS assessment without assistance."
    );

    companion object {
        fun fromName(raw: String): TeachingMode =
            entries.firstOrNull { it.name == raw } ?: BALANCED_COACH
    }
}

enum class IeltsTrack(val displayName: String, val subtitle: String) {
    ACADEMIC("Academic", "University admission & professional registration"),
    GENERAL_TRAINING("General Training", "Immigration, work & everyday contexts");

    companion object {
        fun fromName(raw: String): IeltsTrack =
            entries.firstOrNull { it.name == raw } ?: ACADEMIC
    }
}

enum class ProficiencyLevel(val displayName: String, val initialSkillLevel: Int, val baselineBand: Double) {
    BEGINNER("Beginner (A2–B1)", 1, 4.5),
    INTERMEDIATE("Intermediate (B1–B2)", 2, 6.0),
    UPPER_INTERMEDIATE("Upper-Intermediate (B2)", 3, 6.5),
    ADVANCED("Advanced (C1+)", 4, 7.5);

    companion object {
        fun fromName(raw: String): ProficiencyLevel =
            entries.firstOrNull { it.name == raw } ?: INTERMEDIATE
    }
}

enum class VocabStage(val label: String, val promptHint: String) {
    RECOGNITION("1. Recognition", "Identify meaning and nuance"),
    RECALL("2. Active Recall", "Recall without multiple-choice options"),
    SENTENCE("3. Sentence Craft", "Use accurately in a context sentence"),
    CONVERSATION("4. Spoken Usage", "Apply naturally in dialogue"),
    ESSAY("5. IELTS Essay", "Deploy in formal Task 2 argument");

    fun next(): VocabStage {
        val idx = (ordinal + 1).coerceAtMost(entries.lastIndex)
        return entries[idx]
    }

    companion object {
        fun fromName(raw: String): VocabStage =
            entries.firstOrNull { it.name == raw } ?: RECOGNITION
    }
}

enum class SrsRating(val label: String) {
    FORGOT("Forgot"),
    DIFFICULT("Difficult"),
    EASY("Easy")
}

data class AdaptiveRecommendation(
    val zoneLabel: String,
    val actionTitle: String,
    val actionRationale: String,
    val targetRoute: String
)

object AdaptiveEngine {
    /**
     * Section 2.3 Optimal Difficulty Adjustment heuristic (targets ~75-85% success zone).
     */
    fun evaluatePerformance(successRate: Float, topWeaknessCategory: String?): AdaptiveRecommendation {
        if (successRate <= 0f) {
            return AdaptiveRecommendation(
                zoneLabel = "Fresh Baseline (0%)",
                actionTitle = "Complete your first practice drill",
                actionRationale = "Finish one short Listening, Writing, or Speaking task to calibrate your real-time analytics and adaptive plan.",
                targetRoute = "listening_lab"
            )
        }
        val pct = (successRate * 100).toInt()
        val weaknessLabel = topWeaknessCategory ?: "core grammar accuracy"
        return when {
            pct < 50 -> AdaptiveRecommendation(
                zoneLabel = "Foundation Reset ($pct%)",
                actionTitle = "Re-teach $weaknessLabel basics",
                actionRationale = "Recent accuracy is below 50%. Let's rebuild core rules with guided scaffolding before increasing pace.",
                targetRoute = "grammar_engine"
            )
            pct < 70 -> AdaptiveRecommendation(
                zoneLabel = "Guided Scaffolding ($pct%)",
                actionTitle = "Worked examples for $weaknessLabel",
                actionRationale = "Accuracy is $pct%. Using worked examples and fading hints will stabilize recall.",
                targetRoute = "memory"
            )
            pct <= 85 -> AdaptiveRecommendation(
                zoneLabel = "Optimal Learning Zone ($pct%)",
                actionTitle = "Continue targeted IELTS practice",
                actionRationale = "You're right in the 75–85% sweet spot for durable retention. Mix speaking and writing drills today.",
                targetRoute = "speaking_lab"
            )
            pct <= 95 -> AdaptiveRecommendation(
                zoneLabel = "Stretch Zone ($pct%)",
                actionTitle = "Increase task complexity",
                actionRationale = "Strong consistency ($pct%). Try a timed Task 2 essay or Part 3 abstract follow-up.",
                targetRoute = "writing_studio"
            )
            else -> AdaptiveRecommendation(
                zoneLabel = "Exam Readiness ($pct%)",
                actionTitle = "Timed Examiner Simulation",
                actionRationale = "Above 95% consistently! Switch to Examiner mode for unassisted timed performance.",
                targetRoute = "speaking_lab"
            )
        }
    }
}

data class SkillTreeLevel(
    val level: Int,
    val title: String,
    val description: String,
    val keyFocus: String
)

val CurriculumSkillTree = listOf(
    SkillTreeLevel(1, "Foundations", "Core grammar, high-frequency vocabulary, and clear comprehension.", "Sentence structure & tenses"),
    SkillTreeLevel(2, "Everyday Communication", "Practical dialogue, natural phrasing, and everyday listening.", "Real-life fluency & clarity"),
    SkillTreeLevel(3, "Academic English", "Cohesive arguments, paraphrasing, and complex reading strategies.", "Academic register & collocations"),
    SkillTreeLevel(4, "IELTS Mastery", "Task-specific techniques, distractor detection, and rubric precision.", "All 4 IELTS modules"),
    SkillTreeLevel(5, "Exam Readiness", "Independent timed performance under authentic exam constraints.", "Timed full simulations")
)

data class SpeakingPrompt(
    val id: String,
    val part: Int, // 1, 2, or 3
    val topic: String,
    val promptText: String,
    val bulletPoints: List<String>,
    val prepSeconds: Int,
    val speakSeconds: Int
)

val SpeakingPromptBank = listOf(
    SpeakingPrompt(
        id = "sp_p2_journey",
        part = 2,
        topic = "Memorable Journey",
        promptText = "Describe a memorable journey you have taken.",
        bulletPoints = listOf(
            "Where you went and how you travelled",
            "Who accompanied you on the trip",
            "What unexpected or notable things happened",
            "Why this journey remains memorable to you"
        ),
        prepSeconds = 60,
        speakSeconds = 120
    ),
    SpeakingPrompt(
        id = "sp_p1_workstudy",
        part = 1,
        topic = "Work & Study Routine",
        promptText = "Do you prefer studying or working in the morning or later in the day? Why?",
        bulletPoints = listOf(
            "State your preference directly",
            "Give one specific habit or example",
            "Mention how it affects your concentration"
        ),
        prepSeconds = 0,
        speakSeconds = 45
    ),
    SpeakingPrompt(
        id = "sp_p3_tech",
        part = 3,
        topic = "Technology & Human Connection",
        promptText = "Do you think digital communication has strengthened or weakened real-world relationships?",
        bulletPoints = listOf(
            "Consider both long-distance benefits and face-to-face trade-offs",
            "Support with a societal example",
            "Use balanced hedging language (e.g., 'While it enables...')"
        ),
        prepSeconds = 0,
        speakSeconds = 90
    )
)

data class WritingPrompt(
    val id: String,
    val taskLabel: String,
    val track: IeltsTrack,
    val subType: String,
    val minWords: Int,
    val suggestedMinutes: Int,
    val title: String,
    val promptBody: String,
    val starterDraftExample: String,
    val modelEssay: String
)

val WritingPromptBank = listOf(
    WritingPrompt(
        id = "wr_t2_tech",
        taskLabel = "Task 2 · Opinion Essay",
        track = IeltsTrack.ACADEMIC,
        subType = "Opinion Essay",
        minWords = 250,
        suggestedMinutes = 40,
        title = "Digital Devices & Social Interaction",
        promptBody = "Modern technology has dramatically transformed how people communicate, yet some argue it weakens meaningful human relationships. To what extent do you agree or disagree?",
        starterDraftExample = "Technology have significantly changed the way people communicate. Nowadays, technology is very important for people. However, excessive dependence on digital devices may reduce meaningful social interaction.",
        modelEssay = "Digital communication tools have reshaped daily interaction across borders, enabling families and colleagues to stay connected instantaneously. While these platforms offer undeniable convenience, I largely agree that over-reliance on screens can erode the depth of face-to-face relationships.\n\nOn the one hand, instant messaging and video calls mitigate geographic barriers that once isolated migrants and international students. For instance, students studying abroad can share milestones with relatives in real time, preserving emotional bonds that previously faded over distance.\n\nNevertheless, habitual smartphone use during in-person gatherings frequently fragments attention. Research in social psychology suggests that even the visible presence of a phone on a dining table reduces perceived empathy and conversational depth. When brief text reactions replace sustained dialogue, friendships risk becoming performative rather than supportive.\n\nIn conclusion, although digital tools are indispensable for bridging physical distance, individuals must establish deliberate boundaries so that technology supplements rather than displaces genuine human connection."
    ),
    WritingPrompt(
        id = "wr_ac_t1_chart",
        taskLabel = "Academic Task 1 · Bar Chart",
        track = IeltsTrack.ACADEMIC,
        subType = "Bar Chart",
        minWords = 150,
        suggestedMinutes = 20,
        title = "Renewable Energy Share (2010–2024)",
        promptBody = "The bar chart compares the proportion of electricity generated from solar, wind, and hydroelectric sources across three regions between 2010 and 2024. Summarize the information by selecting and reporting the main features, and make comparisons where relevant.\n\nData summary: Northern Europe (Wind 28%→54%, Solar 4%→16%), East Asia (Solar 3%→31%, Hydro 22%→24%), North America (Wind 11%→29%, Solar 2%→21%).",
        starterDraftExample = "The chart show the percentage of renewable electricity in three regions from 2010 to 2024. Overall, wind and solar energy increased noticeably in every region.",
        modelEssay = "The bar chart illustrates shifts in the share of electricity derived from wind, solar, and hydroelectric power across Northern Europe, East Asia, and North America between 2010 and 2024.\n\nOverall, wind and solar generation expanded markedly in all three regions, whereas hydroelectric output remained comparatively stable. Northern Europe maintained the strongest reliance on wind power throughout the period, while East Asia recorded the sharpest surge in solar adoption.\n\nSpecifically, wind energy in Northern Europe nearly doubled from 28% in 2010 to 54% in 2024, accompanied by a fourfold rise in solar from 4% to 16%. By contrast, East Asia saw solar surge tenfold from 3% to 31%, outpacing its modest hydroelectric gain from 22% to 24%. North America followed a balanced upward trajectory, with wind climbing from 11% to 29% and solar rising from 2% to 21%."
    ),
    WritingPrompt(
        id = "wr_gt_t1_letter",
        taskLabel = "General Task 1 · Formal Letter",
        track = IeltsTrack.GENERAL_TRAINING,
        subType = "Formal Letter",
        minWords = 150,
        suggestedMinutes = 20,
        title = "Library Evening Hours Request",
        promptBody = "Your local public library plans to close at 6:00 PM on weekdays instead of 9:00 PM. Write a formal letter to the head librarian explaining why evening hours matter to you, how the change affects working residents, and suggesting a practical compromise.",
        starterDraftExample = "Dear Librarian, I am writing to express my concern about the new closing time. Many working people uses the library in the evening to study.",
        modelEssay = "Dear Head Librarian,\n\nI am writing to respectfully express my concern regarding the proposed reduction of weekday library hours from 9:00 PM to 6:00 PM.\n\nAs a full-time professional preparing for postgraduate language examinations, the quiet study rooms between 6:30 PM and 8:30 PM are my primary workspace. Because most residents commute home after 5:30 PM, an earlier closure would effectively prevent working adults and evening students from accessing both reference materials and high-speed study terminals.\n\nRather than closing early every weekday, perhaps the library could pilot extended hours on Tuesdays and Thursdays while operating reduced staffing with self-checkout kiosks. This would control operational costs while preserving vital community access.\n\nThank you for considering the needs of local evening learners. I look forward to your response.\n\nYours faithfully,\nAlex Rivera"
    )
)

data class ReadingQuestion(
    val id: String,
    val typeLabel: String, // "True / False / Not Given", "Multiple Choice", "Inference"
    val strategyTag: String, // "Scanning", "Paraphrasing", "Inference", "Evidence"
    val statement: String,
    val options: List<String>,
    val correctIndex: Int,
    val evidenceQuote: String,
    val explanation: String
)

data class ReadingPassage(
    val id: String,
    val title: String,
    val track: IeltsTrack,
    val strategyFocus: String,
    val recommendedMinutes: Int,
    val paragraphs: List<String>,
    val questions: List<ReadingQuestion>
)

val ReadingPassageBank = listOf(
    ReadingPassage(
        id = "rd_urban_cooling",
        title = "Urban Microclimates & Living Roofs",
        track = IeltsTrack.ACADEMIC,
        strategyFocus = "Evidence & TFNG Precision",
        recommendedMinutes = 8,
        paragraphs = listOf(
            "A. Between 1990 and 2010, the population of the coastal town of Verdelia doubled as manufacturing hubs expanded inward. Alongside rapid construction, summer surface temperatures climbed by nearly 3.2°C compared with surrounding farmland—a classic urban heat island effect.",
            "B. In 2014, municipal planners introduced a grant encouraging commercial buildings to install shallow-soil 'living roofs' planted with drought-tolerant sedum. Contrary to early skepticism about structural weight, lightweight modular trays added less load than standard gravel ballast while absorbing up to 65% of seasonal storm runoff.",
            "C. Independent thermal audits later confirmed that retrofitted blocks reduced afternoon cooling electricity demand by 18%. However, researchers cautioned that living roofs alone cannot offset rising humidity unless paired with street-level tree canopies and reflective pavements."
        ),
        questions = listOf(
            ReadingQuestion(
                id = "q1",
                typeLabel = "True / False / Not Given",
                strategyTag = "Scanning",
                statement = "Verdelia's population tripled between 1990 and 2010.",
                options = listOf("True", "False", "Not Given"),
                correctIndex = 1,
                evidenceQuote = "Between 1990 and 2010, the population of the coastal town of Verdelia doubled...",
                explanation = "The passage explicitly states the population doubled—directly contradicting 'tripled'. When a passage contradicts a statement, the answer is False (not Not Given)."
            ),
            ReadingQuestion(
                id = "q2",
                typeLabel = "True / False / Not Given",
                strategyTag = "Evidence Identification",
                statement = "Homeowners were legally fined if they refused to install living roofs in 2014.",
                options = listOf("True", "False", "Not Given"),
                correctIndex = 2,
                evidenceQuote = "In 2014, municipal planners introduced a grant encouraging commercial buildings...",
                explanation = "Paragraph B mentions a voluntary grant for commercial buildings, but provides no information about legal fines for homeowners. Therefore, it is Not Given."
            ),
            ReadingQuestion(
                id = "q3",
                typeLabel = "Multiple Choice",
                strategyTag = "Paraphrasing",
                statement = "What concern did early critics raise before modular living roofs were tested?",
                options = listOf(
                    "Excessive water consumption during winter",
                    "Whether building roofs could support the added weight",
                    "High maintenance fees for street-level trees",
                    "Lack of sunlight on commercial blocks"
                ),
                correctIndex = 1,
                evidenceQuote = "Contrary to early skepticism about structural weight, lightweight modular trays added less load...",
                explanation = "'Skepticism about structural weight' paraphrases concern over whether roofs could support the added weight."
            ),
            ReadingQuestion(
                id = "q4",
                typeLabel = "Inference",
                strategyTag = "Inference",
                statement = "What do researchers imply about solving urban heat challenges?",
                options = listOf(
                    "Living roofs are ineffective and should be abandoned",
                    "Cooling demand is unrelated to electricity consumption",
                    "A combination of green infrastructure measures is required",
                    "Reflective pavements should completely replace tree canopies"
                ),
                correctIndex = 2,
                evidenceQuote = "...living roofs alone cannot offset rising humidity unless paired with street-level tree canopies and reflective pavements.",
                explanation = "The phrase 'alone cannot... unless paired with' implies that multiple complementary interventions must be combined."
            )
        )
    ),
    ReadingPassage(
        id = "rd_memory_spacing",
        title = "The Architecture of Distributed Memory",
        track = IeltsTrack.ACADEMIC,
        strategyFocus = "Paraphrasing & Matching",
        recommendedMinutes = 7,
        paragraphs = listOf(
            "A. Cramming vocabulary lists the night before an exam often creates an illusion of mastery because short-term familiarity feels effortless. Yet cognitive studies across 48 second-language experiments consistently reveal steep forgetting curves within 72 hours.",
            "B. By contrast, spacing reviews across expanding intervals—such as one day, three days, and two weeks—forces the brain to reconstruct a memory trace just as it begins to fade. Psychologists refer to this productive effort as 'desirable difficulty.'",
            "C. Crucially, learners who retrieve a word actively without seeing multiple-choice cues retain it far longer than those who merely reread highlighted notes."
        ),
        questions = listOf(
            ReadingQuestion(
                id = "q_m1",
                typeLabel = "Yes / No / Not Given",
                strategyTag = "Paraphrasing",
                statement = "Cramming makes learners feel confident even when long-term retention is weak.",
                options = listOf("Yes", "No", "Not Given"),
                correctIndex = 0,
                evidenceQuote = "Cramming... often creates an illusion of mastery... yet studies reveal steep forgetting curves.",
                explanation = "'Illusion of mastery' matches feeling confident despite weak long-term retention (Yes)."
            ),
            ReadingQuestion(
                id = "q_m2",
                typeLabel = "Multiple Choice",
                strategyTag = "Vocabulary in Context",
                statement = "In Paragraph B, 'desirable difficulty' refers to:",
                options = listOf(
                    "Unfairly hard examination questions",
                    "Productive mental effort required to retrieve fading knowledge",
                    "Memorizing random unrelated words quickly",
                    "Avoiding reviews until a month has passed"
                ),
                correctIndex = 1,
                evidenceQuote = "...forces the brain to reconstruct a memory trace just as it begins to fade. Psychologists refer to this productive effort as 'desirable difficulty.'",
                explanation = "Context defines desirable difficulty directly as the productive effort of reconstructing a fading memory."
            )
        )
    )
)

data class ListeningExercise(
    val id: String,
    val typeLabel: String, // "Distractor Identification", "Number & Spelling Drill", "Dictation", "Academic Lecture"
    val title: String,
    val speakerScript: String,
    val questionPrompt: String,
    val options: List<String>, // empty for free-text dictation/gap-fill
    val expectedAnswer: String,
    val distractorHint: String
)

val ListeningExerciseBank = listOf(
    ListeningExercise(
        id = "ls_distractor_booking",
        typeLabel = "Distractor Identification",
        title = "Library Orientation Booking",
        speakerScript = "Good morning, University Orientation Desk. I originally scheduled your campus library tour for Tuesday the fourteenth at ten thirty, oh wait—I just noticed the archive wing is closed Tuesday morning. Let's move you to Thursday the sixteenth at two fifteen instead. And please bring your student ID card, reference number B R seven four nine.",
        questionPrompt = "When is the student's confirmed library tour?",
        options = listOf(
            "Tuesday 14th at 10:30",
            "Thursday 16th at 2:15",
            "Tuesday 16th at 2:15",
            "Thursday 14th at 10:30"
        ),
        expectedAnswer = "Thursday 16th at 2:15",
        distractorHint = "Watch for self-correction cues like 'oh wait—I just noticed...' IELTS Listening frequently introduces a first date as a distractor before correcting it."
    ),
    ListeningExercise(
        id = "ls_number_spelling",
        typeLabel = "Number & Spelling Drill",
        title = "Accommodation Reference Code",
        speakerScript = "To finalize your hall registration, please note your flat code is K E N four eight two, and the monthly utilities deposit has been updated from ninety pounds to one hundred and fifteen pounds.",
        questionPrompt = "Type the updated monthly utilities deposit amount (number only, e.g., 115):",
        options = emptyList(),
        expectedAnswer = "115",
        distractorHint = "Ninety pounds was the previous rate ('updated from ninety pounds to one hundred and fifteen pounds')."
    ),
    ListeningExercise(
        id = "ls_dictation_academic",
        typeLabel = "Dictation & Shadowing",
        title = "Climate Policy Sentence",
        speakerScript = "Governments should implement sustainable policies to mitigate the long-term impacts of urban congestion.",
        questionPrompt = "Type the exact sentence you hear (focus on 'mitigate' and plural endings):",
        options = emptyList(),
        expectedAnswer = "Governments should implement sustainable policies to mitigate the long-term impacts of urban congestion.",
        distractorHint = "Check the verb 'mitigate', hyphenated 'long-term', and plural 'policies' and 'impacts'."
    ),
    ListeningExercise(
        id = "ls_lecture_summary",
        typeLabel = "Academic Lecture",
        title = "Marine Bioacoustics",
        speakerScript = "In today's marine biology seminar, we'll examine how commercial shipping noise affects whale migration. Early hypotheses assumed whales only changed swimming speed, yet recent hydrophone arrays revealed they actually shift both vocal frequency and foraging depth to avoid busy shipping lanes.",
        questionPrompt = "What did recent hydrophone data reveal about whales near shipping lanes?",
        options = listOf(
            "They only increase their swimming speed",
            "They completely stop migrating during summer",
            "They adjust both vocal frequency and foraging depth",
            "They follow commercial ships for food"
        ),
        expectedAnswer = "They adjust both vocal frequency and foraging depth",
        distractorHint = "'Early hypotheses assumed...' signals a contrast; the real finding follows 'yet recent hydrophone arrays revealed...'."
    )
)

data class RoleplayScenario(
    val id: String,
    val environment: String,
    val title: String,
    val aiRoleName: String,
    val difficultyTag: String,
    val openingLine: String,
    val userGoal: String,
    val usefulPhrases: List<String>
)

val RoleplayScenarioBank = listOf(
    RoleplayScenario(
        id = "rp_airport",
        environment = "Airport",
        title = "Immigration Interview",
        aiRoleName = "Border Officer",
        difficultyTag = "Everyday · B1–B2",
        openingLine = "Good afternoon. May I see your passport and boarding pass? What is the purpose of your visit, and how long will you be staying?",
        userGoal = "Explain your study/travel purpose clearly, state your length of stay, and answer one follow-up calmly.",
        usefulPhrases = listOf("I'm here to attend...", "I'll be staying for...", "Here is my confirmation letter.")
    ),
    RoleplayScenario(
        id = "rp_university",
        environment = "University",
        title = "Office Hours with a Professor",
        aiRoleName = "Dr. Patel (Lecturer)",
        difficultyTag = "Academic · B2–C1",
        openingLine = "Come on in! I saw your email about the research methodology draft. Which section would you like to clarify first?",
        userGoal = "Ask for clarification on your thesis scope and politely request feedback on your sources.",
        usefulPhrases = listOf("Could you clarify whether...", "I'm debating between two approaches...", "Would it be feasible to narrow the scope?")
    ),
    RoleplayScenario(
        id = "rp_workplace",
        environment = "Workplace",
        title = "Job Interview Follow-Up",
        aiRoleName = "Hiring Manager",
        difficultyTag = "Professional · B2–C1",
        openingLine = "Thanks for joining us today. Could you walk me through a challenging project where you had to adapt quickly under a tight deadline?",
        userGoal = "Use past tense accurately (STAR method: Situation, Task, Action, Result).",
        usefulPhrases = listOf("In my previous role, I spearheaded...", "To mitigate the delay, we...", "As a result, we delivered...")
    ),
    RoleplayScenario(
        id = "rp_restaurant",
        environment = "Restaurant",
        title = "Order & Resolve a Complaint",
        aiRoleName = "Restaurant Host",
        difficultyTag = "Everyday · B1",
        openingLine = "Good evening! Here is your grilled salmon and seasonal greens. Is everything alright with your meal?",
        userGoal = "Politely point out a mix-up (e.g., wrong side dish or allergy concern) without sounding rude.",
        usefulPhrases = listOf("Excuse me, I believe there's been a small mix-up...", "Would it be possible to swap this for...", "I really appreciate your help.")
    ),
    RoleplayScenario(
        id = "rp_hospital",
        environment = "Hospital",
        title = "Explain Symptoms to a Doctor",
        aiRoleName = "Dr. Chen (GP)",
        difficultyTag = "Practical · B1–B2",
        openingLine = "Hello, please take a seat. What brings you into the clinic today, and when did the symptoms first start?",
        userGoal = "Describe symptom duration, severity, and ask about recovery steps.",
        usefulPhrases = listOf("I've been experiencing...", "It started about three days ago...", "Should I avoid any specific activities?")
    ),
    RoleplayScenario(
        id = "rp_seminar",
        environment = "Academic Seminar",
        title = "Debate a Controversial Topic",
        aiRoleName = "Seminar Moderator",
        difficultyTag = "Academic · C1",
        openingLine = "Welcome to today's ethics seminar. Should universities prohibit AI writing assistants entirely, or teach students to audit them critically? What's your stance?",
        userGoal = "Present a nuanced claim, acknowledge a counterargument, and justify your conclusion.",
        usefulPhrases = listOf("While I acknowledge the concern that...", "A more pragmatic approach would be...", "This substantiates the view that...")
    ),
    RoleplayScenario(
        id = "rp_landlord",
        environment = "Accommodation",
        title = "Negotiate with a Landlord",
        aiRoleName = "Property Manager",
        difficultyTag = "Practical · B2",
        openingLine = "Hi there, thanks for coming to inspect the apartment. What are your thoughts on the lease terms and monthly rent?",
        userGoal = "Ask about utility bills, maintenance repairs, and negotiate a fair move-in condition.",
        usefulPhrases = listOf("Could you confirm whether utilities are included?", "Before signing, would it be possible to fix...", "I'm happy to commit to a 12-month lease if...")
    ),
    RoleplayScenario(
        id = "rp_social",
        environment = "Social Life",
        title = "Introduce Yourself at a Meetup",
        aiRoleName = "Sam (Local Member)",
        difficultyTag = "Everyday · A2–B2",
        openingLine = "Hey! Is this your first time at the international book and coffee meetup? What brought you to the city?",
        userGoal = "Keep a friendly conversation flowing by answering and asking an open follow-up question.",
        usefulPhrases = listOf("I moved here recently to...", "In my spare time, I love...", "How long have you been part of this group?")
    ),
    RoleplayScenario(
        id = "rp_travel",
        environment = "Travel",
        title = "Rail Station Directions & Delay",
        aiRoleName = "Station Attendant",
        difficultyTag = "Everyday · A2–B1",
        openingLine = "Good afternoon! The 3:15 express to Edinburgh has been delayed by 25 minutes. How can I help you with your connection?",
        userGoal = "Ask about alternative platforms, ticket validity, and transfer timing.",
        usefulPhrases = listOf("Will my existing ticket be valid on...", "Which platform does the alternative train depart from?", "Do I have enough time to transfer?")
    )
) + ExtendedRoleplayScenarios
