package com.example.data.model

import com.example.data.local.WeaknessRecordEntity

enum class GrammarTrack(
    val label: String,
    val shortLabel: String,
    val subtitle: String
) {
    ALL(
        label = "All Tracks",
        shortLabel = "All",
        subtitle = "Every practical grammar & fluency track"
    ),
    SPEAKING_FLUENCY(
        label = "Speaking Fluency",
        shortLabel = "Speaking",
        subtitle = "Natural tenses, conditionals & filler control"
    ),
    WRITING_BAND_7(
        label = "Writing Band 7+",
        shortLabel = "Writing",
        subtitle = "Complex clauses, agreement & academic hedging"
    ),
    EVERYDAY_ACCURACY(
        label = "Everyday Accuracy",
        shortLabel = "Everyday",
        subtitle = "Articles, prepositions & uncountable traps"
    ),
    SENTENCE_POWER(
        label = "Sentence Power",
        shortLabel = "Structures",
        subtitle = "Relative clauses, passive voice & precision"
    )
}

data class GrammarTipGuide(
    val track: GrammarTrack,
    val impactBadge: String,
    val quickFormula: String,
    val tips: List<String>,
    val starterPrompts: List<String>
)

object GrammarTrackCatalog {

    private val guidesByCategory: Map<String, GrammarTipGuide> = mapOf(
        "Past-Tense Consistency" to GrammarTipGuide(
            track = GrammarTrack.SPEAKING_FLUENCY,
            impactBadge = "Speaking Part 2 Essential",
            quickFormula = "[Past Time Marker] + Subject + V2 (went / met / realized)",
            tips = listOf(
                "Anchor your story in the very first sentence with a time marker ('Last summer...', 'Two years ago...') so your brain locks into past tense.",
                "Watch the 6 high-frequency slip verbs in speech: go→went, tell→told, feel→felt, meet→met, think→thought, find→found.",
                "When adding a general truth inside a past story, return to past tense on the very next clause ('It was a café that serves great coffee, and we stayed there for hours')."
            ),
            starterPrompts = listOf(
                "Last weekend I went to...",
                "Two years ago, my friend told me..."
            )
        ),
        "Subject–Verb Agreement" to GrammarTipGuide(
            track = GrammarTrack.WRITING_BAND_7,
            impactBadge = "Writing Accuracy Fix",
            quickFormula = "[Uncountable / Singular Head Noun] + has / is / leads to",
            tips = listOf(
                "Find the true head noun before 'of' or 'that': in 'The quality of public services HAS improved', the verb matches 'quality', not 'services'.",
                "Treat 'technology', 'research', 'information', 'equipment', and 'furniture' as singular—never pair them with 'have' or 'are'.",
                "During your 2-minute IELTS Writing proofread, underline every verb ending in -s/-es and check whether its subject is singular or plural."
            ),
            starterPrompts = listOf(
                "Modern technology has transformed...",
                "The number of remote workers is rising because..."
            )
        ),
        "Articles: a / an / the / Ø" to GrammarTipGuide(
            track = GrammarTrack.EVERYDAY_ACCURACY,
            impactBadge = "High-Frequency Fix",
            quickFormula = "General concept = Ø (Education matters) | Specific = the (the education in my city)",
            tips = listOf(
                "Drop 'the' when speaking about plural or uncountable nouns in general: say 'Public transport reduces traffic', NOT 'The public transport'.",
                "Use 'a / an' based on pronunciation sound, not spelling: 'an hour', 'an honest mistake', 'a university', 'a European city'.",
                "Use 'the' whenever the listener knows WHICH exact one you mean—especially before 'of' phrases ('the cost of housing') and superlatives ('the most practical option')."
            ),
            starterPrompts = listOf(
                "Education plays a vital role in...",
                "The cost of living in big cities has..."
            )
        ),
        "Prepositions of Time & Place" to GrammarTipGuide(
            track = GrammarTrack.EVERYDAY_ACCURACY,
            impactBadge = "Everyday Precision",
            quickFormula = "AT (exact time/point) · ON (days/surfaces) · IN (months/years/enclosed)",
            tips = listOf(
                "Use the zoom-in triangle: IN (2026, July, London) → ON (Monday, May 5th, the bus) → AT (7:30 pm, noon, the station).",
                "Drop extra prepositions after transitive verbs: say 'discuss the issue' (not 'discuss about'), 'emphasize quality' (not 'emphasize on'), and 'enter the room' (not 'enter into').",
                "Memorize verb + preposition chunks as one word: 'depend on', 'focus on', 'cope with', 'contribute to', 'benefit from'."
            ),
            starterPrompts = listOf(
                "On weekday mornings, I usually arrive at...",
                "Our team discussed the plan and focused on..."
            )
        ),
        "Present Perfect vs. Past Simple" to GrammarTipGuide(
            track = GrammarTrack.SPEAKING_FLUENCY,
            impactBadge = "Band 7.0+ Fluency",
            quickFormula = "Finished time = Past Simple | Unfinished / Life Experience = have/has + V3",
            tips = listOf(
                "If you mention a finished time word ('yesterday', 'in 2022', 'last month', 'when I was a child'), ALWAYS use Past Simple—never Present Perfect.",
                "Use Present Perfect with 'for', 'since', 'recently', 'so far', and 'ever/never' when the state still continues today ('I have lived here for three years').",
                "Great Speaking Part 1 combo: answer with Present Perfect first, then switch to Past Simple for the specific story ('I have visited Cox's Bazar twice. The first time I went was in 2023...')."
            ),
            starterPrompts = listOf(
                "I have studied English for...",
                "Recently, our city has improved... and last year it..."
            )
        ),
        "Complex Sentences & Subordination" to GrammarTipGuide(
            track = GrammarTrack.WRITING_BAND_7,
            impactBadge = "Band 7.5+ Grammar Range",
            quickFormula = "Although / While + [Clause 1], [Clause 2]  (NO 'but' in Clause 2)",
            tips = listOf(
                "Never use BOTH 'although' and 'but' in the same sentence—pick one! Write 'Although electric cars cost more initially, they save fuel over time.'",
                "Avoid comma splices: never join two full sentences with only a comma; use a connector ('because', 'whereas', 'which') or a semicolon.",
                "Fronting a subordinate clause ('While remote work saves commuting time, it can weaken team cohesion') instantly elevates IELTS Task 2 variety."
            ),
            starterPrompts = listOf(
                "Although online courses are convenient,...",
                "While urban living offers better careers,..."
            )
        ),
        "Conditionals (2nd & 3rd Hypotheticals)" to GrammarTipGuide(
            track = GrammarTrack.SPEAKING_FLUENCY,
            impactBadge = "Part 3 Speculation Boost",
            quickFormula = "2nd: If + Past, would + V1  |  3rd: If + had + V3, would have + V3",
            tips = listOf(
                "Never put 'would' inside the 'if' clause: say 'If governments invested more, pollution would fall' (not 'If governments would invest').",
                "Use 2nd Conditional in IELTS Speaking Part 3 to discuss hypothetical policy or future scenarios smoothly.",
                "Use 'unless' as a clean Band 7.5 shortcut for 'if... not' ('Unless cities expand public transit, congestion will worsen')."
            ),
            starterPrompts = listOf(
                "If local governments invested more in parks,...",
                "If I had started practicing earlier, I would have..."
            )
        ),
        "Relative Clauses (who / which / where)" to GrammarTipGuide(
            track = GrammarTrack.SENTENCE_POWER,
            impactBadge = "Sentence Flow Upgrade",
            quickFormula = "Noun + who / which / where + [Clause without repeating it/there]",
            tips = listOf(
                "Do not repeat the pronoun inside the clause: write 'the mentor who guided me' (not 'who he guided me') and 'the library where I study' (not 'where I study there').",
                "Use commas around extra non-essential information ('Dhaka, which has a vibrant food culture, is growing rapidly') and use 'which' (never 'that') after a comma.",
                "Use sentence-wide ', which + verb' to show results in Writing Task 2 ('Air quality has declined, which poses serious health risks')."
            ),
            starterPrompts = listOf(
                "The neighbourhood where I grew up...",
                "Remote work reduces commuting, which allows..."
            )
        ),
        "Academic Hedging & Modals" to GrammarTipGuide(
            track = GrammarTrack.WRITING_BAND_7,
            impactBadge = "Task 2 Academic Tone",
            quickFormula = "Subject + may / might / tends to / is likely to + [Verb]",
            tips = listOf(
                "Replace absolute words like 'always', 'never', 'everyone', and 'proves' with cautious academic language ('often', 'many residents', 'suggests', 'tends to').",
                "Pair a modal verb with a base verb only—never add 'to' or '-s' after 'may/might/could/should' ('could reduce', not 'could reduces').",
                "Hedging makes your Task 2 argument sound measured, evidence-based, and realistic rather than exaggerated."
            ),
            starterPrompts = listOf(
                "Excessive screen time is likely to...",
                "Subsidizing solar power could significantly..."
            )
        ),
        "Passive Voice for Processes & Trends" to GrammarTipGuide(
            track = GrammarTrack.SENTENCE_POWER,
            impactBadge = "Task 1 & Formal Style",
            quickFormula = "[Object] + is / are / was / has been + Past Participle (V3)",
            tips = listOf(
                "Use passive voice when the process or result matters more than the person doing it—essential for IELTS Academic Writing Task 1 process diagrams.",
                "Always double-check BOTH halves of the passive: a form of 'be' + V3 ('The glass is melted and shaped', not 'is melt').",
                "Mix active and passive naturally: keep personal Speaking answers active ('I built the app'), and use passive for formal reports ('The policy was introduced in 2024')."
            ),
            starterPrompts = listOf(
                "After the plastic bottles are collected, they are...",
                "A new metro line was constructed to..."
            )
        ),
        "Countable vs. Uncountable Nouns" to GrammarTipGuide(
            track = GrammarTrack.EVERYDAY_ACCURACY,
            impactBadge = "Zero-Slip Accuracy",
            quickFormula = "Uncountable = much / little / a piece of (advice, feedback, research)",
            tips = listOf(
                "Memorize the top 8 IELTS uncountable traps that NEVER take '-s' or 'a/an': advice, information, feedback, research, equipment, furniture, luggage, accommodation.",
                "To count an uncountable noun, add a unit word: 'a piece of advice', 'two items of equipment', 'a bit of feedback'.",
                "Match quantifiers cleanly: 'many / a few' for countable plurals ('few opportunities') and 'much / a little / a great deal of' for uncountables ('little evidence')."
            ),
            starterPrompts = listOf(
                "My tutor gave me a helpful piece of advice about...",
                "Although there is little evidence that..., many studies show..."
            )
        ),
        "Lexical Repetition & Fillers" to GrammarTipGuide(
            track = GrammarTrack.SPEAKING_FLUENCY,
            impactBadge = "Band 7.0+ Lexical Range",
            quickFormula = "Replace 'very + basic adj' → precise collocation + calm pause",
            tips = listOf(
                "Swap 'very' + simple adjectives for one sharper word: very good → rewarding/memorable, very big → substantial, very important → crucial.",
                "Trade hesitation fillers ('like', 'actually', 'you know') for a brief 1-second breath or natural buying-time phrase ('That's a fair question—off the top of my head...').",
                "Use natural signposts ('To put it simply,', 'On top of that,', 'What stood out most was...') to sound composed and fluent."
            ),
            starterPrompts = listOf(
                "What stood out most about the experience was...",
                "To put it simply, the biggest advantage is..."
            )
        ),
        "False vs. Not Given Distinction" to GrammarTipGuide(
            track = GrammarTrack.SENTENCE_POWER,
            impactBadge = "Reading Precision",
            quickFormula = "Direct contradiction = FALSE  |  Missing comparison/detail = NOT GIVEN",
            tips = listOf(
                "Ask yourself: 'Can I write the exact opposite sentence from the passage?' If YES → False. If the passage stays silent on that claim → Not Given.",
                "Watch qualifier traps like 'only', 'all', 'first', 'most', and 'always'—changing 'some researchers' to 'all researchers' turns a statement into False.",
                "Never rely on outside world knowledge; judge strictly against the exact words in the text."
            ),
            starterPrompts = listOf(
                "The passage states that only half of participants..., which contradicts...",
                "Because the article does not mention costs, the claim is..."
            )
        )
    )

    fun guideFor(weakness: WeaknessRecordEntity): GrammarTipGuide {
        guidesByCategory[weakness.category]?.let { return it }
        guidesByCategory.entries.firstOrNull { (key, _) ->
            key.equals(weakness.category, ignoreCase = true) ||
                weakness.category.contains(key, ignoreCase = true)
        }?.value?.let { return it }

        val inferredTrack = when (weakness.skillDomain.lowercase()) {
            "speaking" -> GrammarTrack.SPEAKING_FLUENCY
            "writing" -> GrammarTrack.WRITING_BAND_7
            "everyday", "grammar" -> GrammarTrack.EVERYDAY_ACCURACY
            else -> GrammarTrack.SENTENCE_POWER
        }
        return GrammarTipGuide(
            track = inferredTrack,
            impactBadge = "${weakness.skillDomain} Focus",
            quickFormula = "Apply '${weakness.category}' accurately in one complete sentence",
            tips = listOf(
                "Read the target example aloud twice so your ear recognizes the natural rhythm before writing your own sentence.",
                "Keep your first practice sentence concise and realistic—accuracy beats overly long sentences.",
                "Review the exact verb tense, preposition, and subject-verb link before tapping Check My Sentence."
            ),
            starterPrompts = listOf(
                weakness.correction
            )
        )
    }

    fun trackFor(weakness: WeaknessRecordEntity): GrammarTrack = guideFor(weakness).track

    /**
     * Practical, high-frequency English & IELTS grammar tracks seeded idempotently
     * so both fresh installs and existing learners get rich practical patterns with tips.
     */
    fun practicalSeeds(now: Long): List<WeaknessRecordEntity> = listOf(
        WeaknessRecordEntity(
            skillDomain = "Speaking",
            category = "Past-Tense Consistency",
            exampleMistake = "Yesterday I go to university and meet my supervisor.",
            correction = "Yesterday I went to university and met my supervisor.",
            ruleExplanation = "When narrating completed past events (especially IELTS Speaking Part 2), keep irregular verbs consistently in Simple Past rather than slipping into present tense.",
            occurrences = 4,
            masteryPercent = 42,
            nextReviewEpochMs = now - 600_000L,
            lastPracticedEpochMs = now - 86_400_000L
        ),
        WeaknessRecordEntity(
            skillDomain = "Writing",
            category = "Subject–Verb Agreement",
            exampleMistake = "Technology have significantly changed the way people communicate.",
            correction = "Technology has significantly changed the way people communicate.",
            ruleExplanation = "Uncountable singular nouns like 'technology', 'information', and 'research' always take singular verbs ('has', 'is', 'enables').",
            occurrences = 3,
            masteryPercent = 50,
            nextReviewEpochMs = now - 300_000L,
            lastPracticedEpochMs = now - 172_800_000L
        ),
        WeaknessRecordEntity(
            skillDomain = "Everyday",
            category = "Articles: a / an / the / Ø",
            exampleMistake = "The education is a most important factor for the society.",
            correction = "Education is the most important factor for society.",
            ruleExplanation = "Omit 'the' before uncountable or plural nouns used in a general sense ('education', 'society'), and use 'the' with superlatives ('the most important').",
            occurrences = 3,
            masteryPercent = 46,
            nextReviewEpochMs = now - 240_000L,
            lastPracticedEpochMs = now - 120_000_000L
        ),
        WeaknessRecordEntity(
            skillDomain = "Everyday",
            category = "Prepositions of Time & Place",
            exampleMistake = "We discussed about the project in Monday at the morning.",
            correction = "We discussed the project on Monday in the morning.",
            ruleExplanation = "Use 'on' for specific days ('on Monday'), 'in' for parts of the day ('in the morning'), and avoid adding 'about' after transitive verbs like 'discuss'.",
            occurrences = 3,
            masteryPercent = 48,
            nextReviewEpochMs = now - 180_000L,
            lastPracticedEpochMs = now - 140_000_000L
        ),
        WeaknessRecordEntity(
            skillDomain = "Speaking",
            category = "Present Perfect vs. Past Simple",
            exampleMistake = "I have graduated from college in 2022 and live here since three years.",
            correction = "I graduated from college in 2022 and have lived here for three years.",
            ruleExplanation = "Use Past Simple with finished past time expressions ('in 2022'), and Present Perfect with 'for/since' for actions continuing up to now.",
            occurrences = 2,
            masteryPercent = 52,
            nextReviewEpochMs = now - 120_000L,
            lastPracticedEpochMs = now - 180_000_000L
        ),
        WeaknessRecordEntity(
            skillDomain = "Writing",
            category = "Complex Sentences & Subordination",
            exampleMistake = "Although renewable energy is expensive, but it reduces long-term pollution.",
            correction = "Although renewable energy is expensive initially, it reduces long-term pollution.",
            ruleExplanation = "Never pair 'although/even though' with 'but' in the same sentence—one subordinating conjunction already expresses the contrast cleanly.",
            occurrences = 2,
            masteryPercent = 54,
            nextReviewEpochMs = now - 60_000L,
            lastPracticedEpochMs = now - 200_000_000L
        ),
        WeaknessRecordEntity(
            skillDomain = "Speaking",
            category = "Conditionals (2nd & 3rd Hypotheticals)",
            exampleMistake = "If cities would build more bike lanes, traffic will decrease.",
            correction = "If cities built more bike lanes, traffic congestion would decrease.",
            ruleExplanation = "In 2nd Conditional hypotheticals, use Simple Past in the 'if' clause and 'would + base verb' in the result clause—never put 'would' inside the 'if' clause.",
            occurrences = 2,
            masteryPercent = 56,
            nextReviewEpochMs = now,
            lastPracticedEpochMs = now - 210_000_000L
        ),
        WeaknessRecordEntity(
            skillDomain = "Structures",
            category = "Relative Clauses (who / which / where)",
            exampleMistake = "This is the hometown where I grew up there with my grandparents.",
            correction = "This is the hometown where I grew up with my grandparents.",
            ruleExplanation = "The relative adverb 'where' already carries the meaning of 'in that place', so omit redundant words like 'there' or 'it' inside the relative clause.",
            occurrences = 2,
            masteryPercent = 58,
            nextReviewEpochMs = now + 43_200_000L,
            lastPracticedEpochMs = now - 220_000_000L
        ),
        WeaknessRecordEntity(
            skillDomain = "Writing",
            category = "Academic Hedging & Modals",
            exampleMistake = "Social media always ruins teenagers' focus and proves technology is harmful.",
            correction = "Excessive social media use can undermine teenagers' focus and may reduce study productivity.",
            ruleExplanation = "Academic IELTS writing rewards cautious hedging ('may', 'can', 'tends to', 'is likely to') over sweeping generalizations ('always', 'proves').",
            occurrences = 2,
            masteryPercent = 60,
            nextReviewEpochMs = now + 64_800_000L,
            lastPracticedEpochMs = now - 240_000_000L
        ),
        WeaknessRecordEntity(
            skillDomain = "Structures",
            category = "Passive Voice for Processes & Trends",
            exampleMistake = "After the beans harvest, they roast and pack in sealed bags.",
            correction = "After the beans are harvested, they are roasted and packed into sealed bags.",
            ruleExplanation = "In process descriptions and formal reports, form the passive with the correct tense of 'be' + past participle (V3) when the action matters more than the agent.",
            occurrences = 1,
            masteryPercent = 62,
            nextReviewEpochMs = now + 86_400_000L,
            lastPracticedEpochMs = now - 250_000_000L
        ),
        WeaknessRecordEntity(
            skillDomain = "Everyday",
            category = "Countable vs. Uncountable Nouns",
            exampleMistake = "She gave me many useful advices and an important information.",
            correction = "She gave me several useful pieces of advice and some important information.",
            ruleExplanation = "Uncountable nouns like 'advice', 'information', 'feedback', and 'equipment' never take plural '-s' or 'a/an'—pair them with 'some', 'much', or 'a piece of'.",
            occurrences = 2,
            masteryPercent = 57,
            nextReviewEpochMs = now + 86_400_000L,
            lastPracticedEpochMs = now - 255_000_000L
        ),
        WeaknessRecordEntity(
            skillDomain = "Speaking",
            category = "Lexical Repetition & Fillers",
            exampleMistake = "It was very good and like actually very interesting for people.",
            correction = "It was genuinely memorable and deeply engaging for everyone involved.",
            ruleExplanation = "Replacing repeated modifiers ('very good', 'important') and fillers ('like', 'actually') with precise collocations lifts Lexical Resource from Band 6.0 to 7.0+.",
            occurrences = 3,
            masteryPercent = 55,
            nextReviewEpochMs = now,
            lastPracticedEpochMs = now - 259_200_000L
        ),
        WeaknessRecordEntity(
            skillDomain = "Reading",
            category = "False vs. Not Given Distinction",
            exampleMistake = "Marking a missing detail as 'False' instead of 'Not Given'.",
            correction = "Choose 'False' ONLY when the passage directly contradicts the statement.",
            ruleExplanation = "If the passage says a town's population doubled and the statement says it tripled, that is a direct contradiction (False). If population isn't mentioned at all, choose Not Given.",
            occurrences = 2,
            masteryPercent = 64,
            nextReviewEpochMs = now + 86_400_000L,
            lastPracticedEpochMs = now - 345_600_000L
        )
    )
}
