package com.example.data.reading

val ReadingTests16To20: List<AcademicReadingTest> = listOf(
    // TEST 16 — Adapted from "The History of the Tortoise"
    AcademicReadingTest(
        number = 16,
        id = "rd_test_16_tortoise_history",
        title = "Double Returns: Tracing the Evolutionary Path of Tortoises",
        subtitle = "Fossil forelimbs, aquatic lineages, and a surprising return to arid land",
        category = ReadingCategory.NATURE_ECOLOGY,
        strategyFocus = "True/False/NG · Short Answer · Multiple Choice",
        recommendedMinutes = 18,
        questionTypesPreview = "True/False/NG · Short Answer · Multiple Choice",
        paragraphs = listOf(
            "A. Life on Earth originated in the oceans, and for billions of years all living organisms were marine. Plants were the first to colonise dry land, paving the way for animals—including vertebrates, insects, crabs, spiders, snails, and scorpions—to establish terrestrial habitats. Yet evolution rarely runs in a single direction: numerous land-dwelling lineages later returned to the sea. Seals went partway back, feeding at sea while hauling out on beaches to breed, whereas whales, dugongs, and manatees committed entirely to water, retaining lungs for breathing air without ever coming ashore to give birth.",
            "B. Marine turtles also returned to the ocean millions of years ago, though they remain tethered to land during nesting season, dragging themselves onto sandy beaches to bury their eggs. Because they evolved from land-dwelling reptiles, all modern turtles and tortoises trace their ancestry to terrestrial forebears that lived before the heyday of most dinosaurs. Two of the earliest known turtle fossils—Proganochelys quenstedti and Palaeochersis talampayensis—date back to this pre-dinosaur era, raising a crucial puzzle: did those pioneering shelled reptiles live on dry land or in water?",
            "C. For certain extinct marine reptiles, habitat is immediately obvious from anatomy. Ichthyosaurs, for example, evolved streamlined, dolphin-like bodies and flippers that leave no doubt they were open-ocean swimmers. Early turtles, however, offer far subtler skeletal clues. To resolve where ancestral turtles lived, palaeontologists Walter Joyce and Jacques Gauthier of Yale University developed a quantitative method based on forelimb proportions, measuring three key bone ratios across 71 living species of turtles and tortoises.",
            "D. When Joyce and Gauthier plotted those forelimb measurements on triangular graph paper, living species separated neatly into ecological zones. Land-dwelling tortoises clustered tightly near the upper apex—a 'dry cluster'—while fully aquatic turtles grouped toward the base in a 'wet cluster'. Amphibious species that split their lives between ponds and riverbanks fell midway between the two extremes. When the researchers plotted the forelimb ratios of Proganochelys quenstedti and Palaeochersis talampayensis onto the same chart, both ancient fossils landed squarely inside the dry, arid-land cluster.",
            "E. That discovery seemed to settle the question until biologists compared it against the evolutionary family tree of living turtles. Almost every major branch of the modern turtle tree is aquatic, and today's terrestrial tortoises sit nested deep inside water-dwelling lineages rather than branching directly off the ancient dry-land fossils. This arrangement reveals a remarkable 'double return': distant ancestors crawled out of the primeval sea onto land, early turtle descendants subsequently adapted back to marine and freshwater habitats, and only much later did one aquatic branch re-evolve into the desert and savannah tortoises we see today."
        ),
        questions = listOf(
            ReadingQuestionItem(
                id = "t16_q1", number = 1,
                groupTitle = "Questions 1–4 · True / False / Not Given",
                groupInstruction = "Do the following statements agree with the information in the passage?",
                typeLabel = "True / False / Not Given", strategyTag = "Detail Check",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Animals moved onto dry land before plants had established terrestrial habitats.",
                options = listOf("TRUE", "FALSE", "NOT GIVEN"),
                correctIndex = 1,
                evidenceQuote = "Plants were the first to colonise dry land, paving the way for animals",
                explanation = "Paragraph A explicitly states that plants colonised land first, enabling animals to follow."
            ),
            ReadingQuestionItem(
                id = "t16_q2", number = 2,
                groupTitle = "Questions 1–4 · True / False / Not Given",
                groupInstruction = "Do the following statements agree with the information in the passage?",
                typeLabel = "True / False / Not Given", strategyTag = "Detail Check",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Whales and manatees must still come onto beaches to give birth.",
                options = listOf("TRUE", "FALSE", "NOT GIVEN"),
                correctIndex = 1,
                evidenceQuote = "whales, dugongs, and manatees committed entirely to water, retaining lungs for breathing air without ever coming ashore to give birth.",
                explanation = "Paragraph A notes that unlike seals and sea turtles, whales, dugongs, and manatees never come ashore to breed."
            ),
            ReadingQuestionItem(
                id = "t16_q3", number = 3,
                groupTitle = "Questions 1–4 · True / False / Not Given",
                groupInstruction = "Do the following statements agree with the information in the passage?",
                typeLabel = "True / False / Not Given", strategyTag = "Detail Check",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Ichthyosaur fossils are far rarer than early turtle fossils.",
                options = listOf("TRUE", "FALSE", "NOT GIVEN"),
                correctIndex = 2,
                evidenceQuote = "Ichthyosaurs, for example, evolved streamlined, dolphin-like bodies and flippers that leave no doubt they were open-ocean swimmers.",
                explanation = "Paragraph C compares anatomical clarity, not the relative abundance or rarity of the fossils."
            ),
            ReadingQuestionItem(
                id = "t16_q4", number = 4,
                groupTitle = "Questions 1–4 · True / False / Not Given",
                groupInstruction = "Do the following statements agree with the information in the passage?",
                typeLabel = "True / False / Not Given", strategyTag = "Detail Check",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Forelimb measurements placed both Proganochelys quenstedti and Palaeochersis talampayensis in the dry-land cluster.",
                options = listOf("TRUE", "FALSE", "NOT GIVEN"),
                correctIndex = 0,
                evidenceQuote = "both ancient fossils landed squarely inside the dry, arid-land cluster.",
                explanation = "Paragraph D confirms that both early fossil species plotted inside the dry cluster."
            ),
            ReadingQuestionItem(
                id = "t16_q5", number = 5,
                groupTitle = "Questions 5–8 · Short-Answer Questions",
                groupInstruction = "Answer the questions using NO MORE THAN THREE WORDS AND/OR A NUMBER from the passage.",
                typeLabel = "Short Answer", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Which university employed palaeontologists Walter Joyce and Jacques Gauthier?",
                wordLimitHint = "NO MORE THAN THREE WORDS",
                acceptedAnswers = listOf("Yale University", "Yale"),
                evidenceQuote = "palaeontologists Walter Joyce and Jacques Gauthier of Yale University",
                explanation = "Paragraph C identifies their affiliation as Yale University."
            ),
            ReadingQuestionItem(
                id = "t16_q6", number = 6,
                groupTitle = "Questions 5–8 · Short-Answer Questions",
                groupInstruction = "Answer the questions using NO MORE THAN THREE WORDS AND/OR A NUMBER from the passage.",
                typeLabel = "Short Answer", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "How many living species of turtles and tortoises did the researchers measure?",
                wordLimitHint = "NO MORE THAN TWO WORDS / NUMBER",
                acceptedAnswers = listOf("71", "71 species", "71 living species"),
                evidenceQuote = "measuring three key bone ratios across 71 living species of turtles and tortoises.",
                explanation = "Paragraph C specifies a sample of 71 living species."
            ),
            ReadingQuestionItem(
                id = "t16_q7", number = 7,
                groupTitle = "Questions 5–8 · Short-Answer Questions",
                groupInstruction = "Answer the questions using NO MORE THAN THREE WORDS AND/OR A NUMBER from the passage.",
                typeLabel = "Short Answer", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Which group of living turtles plotted midway between the 'dry cluster' and the 'wet cluster'?",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("amphibious species", "amphibious"),
                evidenceQuote = "Amphibious species that split their lives between ponds and riverbanks fell midway between the two extremes.",
                explanation = "Paragraph D states that amphibious species fell halfway between the two clusters."
            ),
            ReadingQuestionItem(
                id = "t16_q8", number = 8,
                groupTitle = "Questions 5–8 · Short-Answer Questions",
                groupInstruction = "Answer the questions using NO MORE THAN THREE WORDS AND/OR A NUMBER from the passage.",
                typeLabel = "Short Answer", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "What geometric type of graph paper was used to display the three forelimb bone ratios?",
                wordLimitHint = "NO MORE THAN THREE WORDS",
                acceptedAnswers = listOf("triangular", "triangular graph paper"),
                evidenceQuote = "When Joyce and Gauthier plotted those forelimb measurements on triangular graph paper",
                explanation = "Paragraph D notes the measurements were plotted on triangular graph paper."
            ),
            ReadingQuestionItem(
                id = "t16_q9", number = 9,
                groupTitle = "Questions 9–11 · Multiple Choice",
                groupInstruction = "Choose the correct letter, A, B, C, or D.",
                typeLabel = "Multiple Choice", strategyTag = "Inference",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Why does the author mention marine turtles laying eggs on sandy beaches?",
                options = listOf(
                    "To illustrate a marine lineage that remains partially tied to terrestrial reproduction",
                    "To argue that marine turtles are younger than whales",
                    "To prove that turtle eggs cannot survive in warm climates",
                    "To contrast sea turtles with amphibious pond species"
                ),
                correctIndex = 0,
                evidenceQuote = "Marine turtles also returned to the ocean millions of years ago, though they remain tethered to land during nesting season",
                explanation = "Paragraph B uses beach nesting to show turtles returned to water while keeping a reproductive link to land."
            ),
            ReadingQuestionItem(
                id = "t16_q10", number = 10,
                groupTitle = "Questions 9–11 · Multiple Choice",
                groupInstruction = "Choose the correct letter, A, B, C, or D.",
                typeLabel = "Multiple Choice", strategyTag = "Synthesis",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "What does the modern turtle family tree reveal about living land tortoises?",
                options = listOf(
                    "They descended continuously on land from Proganochelys without an aquatic phase.",
                    "They evolved from water-dwelling ancestors before returning to dry habitats.",
                    "They are more closely related to ichthyosaurs than to freshwater turtles.",
                    "They are the oldest surviving branch on the entire turtle evolutionary tree."
                ),
                correctIndex = 1,
                evidenceQuote = "today's terrestrial tortoises sit nested deep inside water-dwelling lineages rather than branching directly off the ancient dry-land fossils.",
                explanation = "Paragraph E explains that modern land tortoises arose from an aquatic branch—a second transition onto land."
            ),
            ReadingQuestionItem(
                id = "t16_q11", number = 11,
                groupTitle = "Questions 9–11 · Multiple Choice",
                groupInstruction = "Choose the correct letter, A, B, C, or D.",
                typeLabel = "Multiple Choice", strategyTag = "Main Idea",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Which sequence accurately represents the 'double return' described in Paragraph E?",
                options = listOf(
                    "Land → Ocean → Land → Ocean",
                    "Ocean → Land → Water → Arid Land",
                    "Freshwater → Desert → Ocean → Riverbanks",
                    "Arid Land → Ocean → Beaches → Forests"
                ),
                correctIndex = 1,
                evidenceQuote = "distant ancestors crawled out of the primeval sea onto land, early turtle descendants subsequently adapted back to marine and freshwater habitats, and only much later did one aquatic branch re-evolve into the desert and savannah tortoises",
                explanation = "The sequence moves from primeval sea to land, back to water, and finally back to arid land."
            )
        )
    ),

    // TEST 17 — Adapted from "A Workaholic Economy"
    AcademicReadingTest(
        number = 17,
        id = "rd_test_17_workaholic_economy",
        title = "Overworked by Design: Time, Compensation, and Modern Labour",
        subtitle = "Why productivity gains lengthened workweeks instead of expanding leisure",
        category = ReadingCategory.SOCIETY_ECONOMY,
        strategyFocus = "Yes/No/NG · Multiple Choice · Sentence Endings",
        recommendedMinutes = 18,
        questionTypesPreview = "Yes/No/NG · Multiple Choice · Sentence Endings",
        paragraphs = listOf(
            "A. During the Industrial Revolution, rapid advances in machinery and organisation allowed societies to steadily trim working hours: twelve-hour days across six-day weeks gave way to ten-hour shifts, and eventually to the familiar eight-hour, five-day standard. A generation ago, social planners even worried aloud about how ordinary citizens would fill an anticipated surplus of free time. Yet that leisure boom never arrived. Although average hourly economic output in the United States has roughly doubled since 1945, full-time schedules stayed stubbornly long and began climbing again after the 1970s even as inflation-adjusted wages stagnated. Extra free time accumulated primarily among people who did not want it—the unemployed and involuntarily underemployed.",
            "B. Harvard economist Juliet Schor argues that institutional incentives embedded in modern labour markets actively steer companies away from sharing work more broadly. After 1979, firms emerging from downturns increasingly relied on existing staff working overtime rather than recruiting additional employees—a pattern widely labelled a 'jobless recovery'. Cornell labour economist Ronald Ehrenberg notes that while spreading available hours across more workers appears sensible in theory, practical payroll mechanics push employers in the opposite direction.",
            "C. A major culprit is the way benefits and salaries are structured. Because companies pay fixed per-employee costs—such as health insurance premiums and pension contributions—regardless of whether an individual works thirty-five or fifty-five hours, hiring one additional worker costs substantially more than paying a current employee overtime. For salaried professionals, the distortion is sharper still: in the short run, asking a salaried manager to work sixty-five hours instead of forty incurs virtually no extra payroll expense for the employer.",
            "D. Employees rarely push back by requesting shorter schedules because part-time status often triggers severe career penalties. MIT management scholar Lotte Bailyn observes that in many white-collar roles, supervisors struggle to measure actual creative or analytical output directly, so they fall back on raw hours logged at a desk as a crude proxy for dedication. Ironically, empirical studies cited by Bailyn indicate that shorter-hour and part-time employees frequently deliver higher productivity per hour, experience less burnout, and give organisations valuable backup capacity when colleagues fall ill or travel.",
            "E. Schor adds that long-hour culture reshapes consumer markets as well. As dual-income households working extended weeks became the commercial norm, manufacturers tailored products toward high-spending, time-poor buyers—phasing out simple, inexpensive starter cars and modest bungalows in favour of heavily equipped vehicles, oversized homes, and over-engineered appliances. In effect, the economy reversed the ideal of 'appropriate technology', locking families into high fixed living expenses that demand ever longer hours just to sustain."
        ),
        questions = listOf(
            ReadingQuestionItem(
                id = "t17_q1", number = 1,
                groupTitle = "Questions 1–5 · Yes / No / Not Given",
                groupInstruction = "Do the following statements reflect the claims made in the passage?",
                typeLabel = "Yes / No / Not Given", strategyTag = "Writer's Claims",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "A generation ago, some planners feared citizens might struggle to manage an excess of leisure time.",
                options = listOf("YES", "NO", "NOT GIVEN"),
                correctIndex = 0,
                evidenceQuote = "A generation ago, social planners even worried aloud about how ordinary citizens would fill an anticipated surplus of free time.",
                explanation = "Paragraph A confirms social planners worried about how people would use surplus leisure."
            ),
            ReadingQuestionItem(
                id = "t17_q2", number = 2,
                groupTitle = "Questions 1–5 · Yes / No / Not Given",
                groupInstruction = "Do the following statements reflect the claims made in the passage?",
                typeLabel = "Yes / No / Not Given", strategyTag = "Writer's Claims",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Since 1945, rising hourly productivity in the United States has produced steady declines in full-time working hours.",
                options = listOf("YES", "NO", "NOT GIVEN"),
                correctIndex = 1,
                evidenceQuote = "Although average hourly economic output in the United States has roughly doubled since 1945, full-time schedules stayed stubbornly long and began climbing again after the 1970s",
                explanation = "Paragraph A directly contradicts this claim: hours stayed long and climbed after the 1970s."
            ),
            ReadingQuestionItem(
                id = "t17_q3", number = 3,
                groupTitle = "Questions 1–5 · Yes / No / Not Given",
                groupInstruction = "Do the following statements reflect the claims made in the passage?",
                typeLabel = "Yes / No / Not Given", strategyTag = "Writer's Claims",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "European labour unions have successfully eliminated per-employee benefit distortions.",
                options = listOf("YES", "NO", "NOT GIVEN"),
                correctIndex = 2,
                evidenceQuote = "Because companies pay fixed per-employee costs—such as health insurance premiums and pension contributions",
                explanation = "European unions are never mentioned anywhere in the passage."
            ),
            ReadingQuestionItem(
                id = "t17_q4", number = 4,
                groupTitle = "Questions 1–5 · Yes / No / Not Given",
                groupInstruction = "Do the following statements reflect the claims made in the passage?",
                typeLabel = "Yes / No / Not Given", strategyTag = "Writer's Claims",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Studies referenced by Lotte Bailyn suggest that part-time workers are generally less productive per hour than overworked full-time staff.",
                options = listOf("YES", "NO", "NOT GIVEN"),
                correctIndex = 1,
                evidenceQuote = "shorter-hour and part-time employees frequently deliver higher productivity per hour, experience less burnout",
                explanation = "Paragraph D states the exact opposite: shorter-hour staff often show higher hourly productivity."
            ),
            ReadingQuestionItem(
                id = "t17_q5", number = 5,
                groupTitle = "Questions 1–5 · Yes / No / Not Given",
                groupInstruction = "Do the following statements reflect the claims made in the passage?",
                typeLabel = "Yes / No / Not Given", strategyTag = "Writer's Claims",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Product designs aimed at high-earning, time-pressured households have made modest, low-cost goods harder to find.",
                options = listOf("YES", "NO", "NOT GIVEN"),
                correctIndex = 0,
                evidenceQuote = "phasing out simple, inexpensive starter cars and modest bungalows in favour of heavily equipped vehicles, oversized homes, and over-engineered appliances.",
                explanation = "Paragraph E supports this claim directly."
            ),
            ReadingQuestionItem(
                id = "t17_q6", number = 6,
                groupTitle = "Questions 6–8 · Multiple Choice",
                groupInstruction = "Choose the correct letter, A, B, C, or D.",
                typeLabel = "Multiple Choice", strategyTag = "Cause & Effect",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Why do employers prefer overtime from salaried employees over hiring additional staff?",
                options = listOf(
                    "Salaried staff legally cannot decline weekend shifts.",
                    "Longer hours from salaried staff add almost zero immediate payroll cost.",
                    "New recruits always demand higher base pay than senior workers.",
                    "Overtime guarantees higher creative output across every department."
                ),
                correctIndex = 1,
                evidenceQuote = "asking a salaried manager to work sixty-five hours instead of forty incurs virtually no extra payroll expense for the employer.",
                explanation = "Paragraph C explains that fixed salaries make extra hours effectively free to the firm in the short run."
            ),
            ReadingQuestionItem(
                id = "t17_q7", number = 7,
                groupTitle = "Questions 6–8 · Multiple Choice",
                groupInstruction = "Choose the correct letter, A, B, C, or D.",
                typeLabel = "Multiple Choice", strategyTag = "Inference",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "According to Lotte Bailyn, why do white-collar managers reward long hours at the office?",
                options = listOf(
                    "Long hours are easier to observe than genuine analytical output.",
                    "Clients insist on seeing full offices late into the evening.",
                    "Company software automatically promotes staff who log the most hours.",
                    "Part-time employees cannot attend morning team meetings."
                ),
                correctIndex = 0,
                evidenceQuote = "supervisors struggle to measure actual creative or analytical output directly, so they fall back on raw hours logged at a desk as a crude proxy for dedication.",
                explanation = "Paragraph D explains that hours logged act as a crude proxy because real output is difficult to gauge."
            ),
            ReadingQuestionItem(
                id = "t17_q8", number = 8,
                groupTitle = "Questions 6–8 · Multiple Choice",
                groupInstruction = "Choose the correct letter, A, B, C, or D.",
                typeLabel = "Multiple Choice", strategyTag = "Vocabulary in Context",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "In Paragraph B, what does the phrase 'jobless recovery' refer to?",
                options = listOf(
                    "An economic downturn caused by automated factories",
                    "A post-recession rebound where firms expand overtime instead of hiring",
                    "A government programme that pays unemployed workers to retrain",
                    "A permanent decline in industrial manufacturing employment"
                ),
                correctIndex = 1,
                evidenceQuote = "firms emerging from downturns increasingly relied on existing staff working overtime rather than recruiting additional employees—a pattern widely labelled a 'jobless recovery'.",
                explanation = "Paragraph B defines 'jobless recovery' as relying on overtime from current staff instead of new hiring."
            ),
            ReadingQuestionItem(
                id = "t17_q9", number = 9,
                groupTitle = "Questions 9–12 · Matching Sentence Endings",
                groupInstruction = "Complete each sentence with the correct ending, A–F.",
                referenceBox = listOf(
                    "A. received most of the extra leisure time generated in recent decades.",
                    "B. requires employers to pay fixed health and pension benefits per person.",
                    "C. provides organisations with resilient backup cover during absences.",
                    "D. locks households into high living costs requiring extended workweeks.",
                    "E. eliminated the need for salaried managers after 1979.",
                    "F. proved that ten-hour shifts were less efficient than twelve-hour days."
                ),
                typeLabel = "Sentence Endings", strategyTag = "Paraphrasing",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Unemployed and involuntarily underemployed citizens...",
                options = listOf("A", "B", "C", "D", "E", "F"),
                correctIndex = 0,
                evidenceQuote = "Extra free time accumulated primarily among people who did not want it—the unemployed and involuntarily underemployed.",
                explanation = "Matches ending A from Paragraph A."
            ),
            ReadingQuestionItem(
                id = "t17_q10", number = 10,
                groupTitle = "Questions 9–12 · Matching Sentence Endings",
                groupInstruction = "Complete each sentence with the correct ending, A–F.",
                typeLabel = "Sentence Endings", strategyTag = "Paraphrasing",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Expanding headcount under standard US compensation structures...",
                options = listOf("A", "B", "C", "D", "E", "F"),
                correctIndex = 1,
                evidenceQuote = "Because companies pay fixed per-employee costs—such as health insurance premiums and pension contributions",
                explanation = "Matches ending B from Paragraph C."
            ),
            ReadingQuestionItem(
                id = "t17_q11", number = 11,
                groupTitle = "Questions 9–12 · Matching Sentence Endings",
                groupInstruction = "Complete each sentence with the correct ending, A–F.",
                typeLabel = "Sentence Endings", strategyTag = "Paraphrasing",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Employing a broader pool of shorter-hour staff...",
                options = listOf("A", "B", "C", "D", "E", "F"),
                correctIndex = 2,
                evidenceQuote = "give organisations valuable backup capacity when colleagues fall ill or travel.",
                explanation = "Matches ending C from Paragraph D."
            ),
            ReadingQuestionItem(
                id = "t17_q12", number = 12,
                groupTitle = "Questions 9–12 · Matching Sentence Endings",
                groupInstruction = "Complete each sentence with the correct ending, A–F.",
                typeLabel = "Sentence Endings", strategyTag = "Paraphrasing",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "A market tilted toward oversized homes and over-engineered appliances...",
                options = listOf("A", "B", "C", "D", "E", "F"),
                correctIndex = 3,
                evidenceQuote = "locking families into high fixed living expenses that demand ever longer hours just to sustain.",
                explanation = "Matches ending D from Paragraph E."
            )
        )
    ),

    // TEST 18 — Adapted from "Second Nature"
    AcademicReadingTest(
        number = 18,
        id = "rd_test_18_second_nature",
        title = "Cultivating Character: Can Adult Personality Traits Evolve?",
        subtitle = "Positive psychology, deliberate habits, and reshaping temperament beyond childhood",
        category = ReadingCategory.MIND_LANGUAGE,
        strategyFocus = "Matching People · Sentence Completion · Y/N/NG",
        recommendedMinutes = 18,
        questionTypesPreview = "Matching People · Completion · Yes/No/NG",
        paragraphs = listOf(
            "A. For decades, mainstream psychology treated adult character as virtually fixed in childhood—an enduring temperament shaped by early upbringing and genetics. Yet researchers in positive psychology have challenged that fatalism, cataloguing 24 widely valued character strengths—including kindness, loyalty, optimism, curiosity, and courage—and demonstrating that many can be cultivated deliberately through repeated behavioural habits. While some qualities, such as optimism, respond relatively quickly to structured practice, others demand a willingness to tolerate discomfort and negative emotions.",
            "B. Christopher Peterson of the University of Michigan offers a vivid personal case. Naturally shy as a young academic, he forced himself to adopt animated delivery in university lecture halls until engaging audiences became effortless, spontaneous extroversion. Optimism can also be forged through adversity: after a serious athletic injury ended David Fajgenbaum's university sports career, he channelled his frustration into founding a campus peer-support network for injured and depressed students. Psychologist Suzanne Segerstrom of the University of Kentucky suggests an accessible starting habit—recording three positive events each evening—to train the mind toward constructive action.",
            "C. Cultivating intense focus and mastery requires confronting psychological ceilings. World-champion freediver Tanya Streeter, who set nine world records after 1998 and trained herself to hold her breath for six minutes underwater, credits disciplined mental conditioning rather than raw physical daring alone. Similarly, Paul Silvia at the University of North Carolina emphasises that consuming passions rarely arrive ready-made; sustaining them demands structured discipline, sustained effort, and growing competence. Curiosity researcher Todd Kashdan advises newcomers to laugh lightly at early ignorance and resist playing purely safe—for instance, enjoying an unfamiliar business lunch rather than worrying constantly about embarrassment.",
            "D. Sometimes reshaping character means pausing a prestigious path to rediscover curiosity. Mauro Zappaterra began a doctoral programme at Harvard Medical School in 2004, only to realise he felt disconnected from his research. Taking an eight-month sabbatical in Santa Fe to explore holistic healing approaches, he returned to Boston with renewed purpose and joyfully investigated cerebrospinal fluid and early brain development.",
            "E. Even moral courage can be practised systematically rather than treated as an inborn gift. When workplace analyst Kenneth Pedeleose witnessed a manager relentlessly bullying colleagues, he carefully documented each incident—knowing it risked his own job—and delivered the evidence to a senior director. Clemson University psychologist Cynthia Pury notes that everyday courage rarely stems from fearlessness; rather, it arises from a clear sense of moral obligation, supported by practical strategies such as calming one's nerves and systematically reducing unnecessary personal risk."
        ),
        questions = listOf(
            ReadingQuestionItem(
                id = "t18_q1", number = 1,
                groupTitle = "Questions 1–5 · Matching People",
                groupInstruction = "Match each statement with the correct person, A–F.",
                referenceBox = listOf(
                    "A. Christopher Peterson",
                    "B. David Fajgenbaum",
                    "C. Suzanne Segerstrom",
                    "D. Tanya Streeter",
                    "E. Paul Silvia",
                    "F. Mauro Zappaterra"
                ),
                typeLabel = "Matching People", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Trained himself to overcome shyness until lively lecturing became second nature.",
                options = listOf("A", "B", "C", "D", "E", "F"),
                correctIndex = 0,
                evidenceQuote = "Christopher Peterson of the University of Michigan... Naturally shy as a young academic, he forced himself to adopt animated delivery",
                explanation = "Paragraph B describes Christopher Peterson's shift from shyness to spontaneous extroversion."
            ),
            ReadingQuestionItem(
                id = "t18_q2", number = 2,
                groupTitle = "Questions 1–5 · Matching People",
                groupInstruction = "Match each statement with the correct person, A–F.",
                typeLabel = "Matching People", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Set multiple underwater records by pushing past mental limitations.",
                options = listOf("A", "B", "C", "D", "E", "F"),
                correctIndex = 3,
                evidenceQuote = "World-champion freediver Tanya Streeter, who set nine world records after 1998",
                explanation = "Paragraph C credits Tanya Streeter with nine world records and mental conditioning."
            ),
            ReadingQuestionItem(
                id = "t18_q3", number = 3,
                groupTitle = "Questions 1–5 · Matching People",
                groupInstruction = "Match each statement with the correct person, A–F.",
                typeLabel = "Matching People", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Responded to a career-ending sports injury by creating a student support group.",
                options = listOf("A", "B", "C", "D", "E", "F"),
                correctIndex = 1,
                evidenceQuote = "after a serious athletic injury ended David Fajgenbaum's university sports career, he channelled his frustration into founding a campus peer-support network",
                explanation = "Paragraph B details David Fajgenbaum's initiative."
            ),
            ReadingQuestionItem(
                id = "t18_q4", number = 4,
                groupTitle = "Questions 1–5 · Matching People",
                groupInstruction = "Match each statement with the correct person, A–F.",
                typeLabel = "Matching People", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Paused medical doctoral studies for eight months before returning with fresh enthusiasm.",
                options = listOf("A", "B", "C", "D", "E", "F"),
                correctIndex = 5,
                evidenceQuote = "Mauro Zappaterra began a doctoral programme at Harvard Medical School in 2004... Taking an eight-month sabbatical in Santa Fe",
                explanation = "Paragraph D recounts Mauro Zappaterra's eight-month sabbatical."
            ),
            ReadingQuestionItem(
                id = "t18_q5", number = 5,
                groupTitle = "Questions 1–5 · Matching People",
                groupInstruction = "Match each statement with the correct person, A–F.",
                typeLabel = "Matching People", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Argues that deep passions depend on discipline, hard work, and developing skill.",
                options = listOf("A", "B", "C", "D", "E", "F"),
                correctIndex = 4,
                evidenceQuote = "Paul Silvia at the University of North Carolina emphasises that consuming passions rarely arrive ready-made; sustaining them demands structured discipline, sustained effort, and growing competence.",
                explanation = "Paragraph C attributes this view to Paul Silvia."
            ),
            ReadingQuestionItem(
                id = "t18_q6", number = 6,
                groupTitle = "Questions 6–9 · Sentence Completion",
                groupInstruction = "Complete each sentence using NO MORE THAN THREE WORDS from the passage.",
                typeLabel = "Sentence Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Suzanne Segerstrom recommends writing down three ________ each evening to nurture optimistic habits.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("positive events"),
                evidenceQuote = "recording three positive events each evening—to train the mind toward constructive action.",
                explanation = "Paragraph B specifies 'positive events'."
            ),
            ReadingQuestionItem(
                id = "t18_q7", number = 7,
                groupTitle = "Questions 6–9 · Sentence Completion",
                groupInstruction = "Complete each sentence using NO MORE THAN THREE WORDS from the passage.",
                typeLabel = "Sentence Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Todd Kashdan encourages learners to resist playing purely ________ when entering unfamiliar situations.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("safe"),
                evidenceQuote = "advises newcomers to laugh lightly at early ignorance and resist playing purely safe",
                explanation = "Paragraph C uses the phrase 'resist playing purely safe'."
            ),
            ReadingQuestionItem(
                id = "t18_q8", number = 8,
                groupTitle = "Questions 6–9 · Sentence Completion",
                groupInstruction = "Complete each sentence using NO MORE THAN THREE WORDS from the passage.",
                typeLabel = "Sentence Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Mauro Zappaterra originally enrolled in a doctoral programme at ________ in 2004.",
                wordLimitHint = "NO MORE THAN THREE WORDS",
                acceptedAnswers = listOf("Harvard Medical School", "Harvard Medical"),
                evidenceQuote = "Mauro Zappaterra began a doctoral programme at Harvard Medical School in 2004",
                explanation = "Paragraph D names Harvard Medical School."
            ),
            ReadingQuestionItem(
                id = "t18_q9", number = 9,
                groupTitle = "Questions 6–9 · Sentence Completion",
                groupInstruction = "Complete each sentence using NO MORE THAN THREE WORDS from the passage.",
                typeLabel = "Sentence Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Cynthia Pury argues that everyday courage typically grows out of a sense of ________ rather than an absence of fear.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("moral obligation"),
                evidenceQuote = "everyday courage rarely stems from fearlessness; rather, it arises from a clear sense of moral obligation",
                explanation = "Paragraph E highlights 'moral obligation'."
            ),
            ReadingQuestionItem(
                id = "t18_q10", number = 10,
                groupTitle = "Questions 10–12 · Yes / No / Not Given",
                groupInstruction = "Do the following statements agree with the writer's views?",
                typeLabel = "Yes / No / Not Given", strategyTag = "Writer's Claims",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Every one of the 24 character strengths is equally quick and comfortable to develop.",
                options = listOf("YES", "NO", "NOT GIVEN"),
                correctIndex = 1,
                evidenceQuote = "While some qualities, such as optimism, respond relatively quickly to structured practice, others demand a willingness to tolerate discomfort and negative emotions.",
                explanation = "Paragraph A contrasts traits that respond quickly with harder ones requiring emotional discomfort."
            ),
            ReadingQuestionItem(
                id = "t18_q11", number = 11,
                groupTitle = "Questions 10–12 · Yes / No / Not Given",
                groupInstruction = "Do the following statements agree with the writer's views?",
                typeLabel = "Yes / No / Not Given", strategyTag = "Writer's Claims",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Kenneth Pedeleose received an immediate promotion after reporting the bullying manager.",
                options = listOf("YES", "NO", "NOT GIVEN"),
                correctIndex = 2,
                evidenceQuote = "he carefully documented each incident—knowing it risked his own job—and delivered the evidence to a senior director.",
                explanation = "Paragraph E describes the risk he took and his report, not whether he was promoted."
            ),
            ReadingQuestionItem(
                id = "t18_q12", number = 12,
                groupTitle = "Questions 10–12 · Yes / No / Not Given",
                groupInstruction = "Do the following statements agree with the writer's views?",
                typeLabel = "Yes / No / Not Given", strategyTag = "Writer's Claims",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Practical preparation and risk reduction can help people act courageously in daily life.",
                options = listOf("YES", "NO", "NOT GIVEN"),
                correctIndex = 0,
                evidenceQuote = "supported by practical strategies such as calming one's nerves and systematically reducing unnecessary personal risk.",
                explanation = "Paragraph E directly affirms this claim."
            )
        )
    ),

    // TEST 19 — Adapted from "Research Using Twins"
    AcademicReadingTest(
        number = 19,
        id = "rd_test_19_twin_studies",
        title = "Nature, Nurture, and the Epigenetic Script in Twin Studies",
        subtitle = "From Galton and Bouchard to chemical switches that rewrite identical DNA",
        category = ReadingCategory.SCIENCE_TECH,
        strategyFocus = "Short Answer · Sentence Endings · Flowchart Completion",
        recommendedMinutes = 18,
        questionTypesPreview = "Short Answer · Sentence Endings · Completion",
        paragraphs = listOf(
            "A. Identical twins arise when a single fertilised egg splits early in development, giving both siblings virtually 100 percent identical DNA. Whenever identical twins diverge in appearance or health—such as differences in skin ageing caused by uneven sun exposure—environmental forces are plainly at work. Fraternal twins, by contrast, develop from two separately fertilised eggs and share roughly half their genetic variants, just like ordinary siblings. By comparing how often a trait appears in both identical twins versus both fraternal twins, geneticists can quantify the relative weight of heredity and upbringing.",
            "B. The English polymath Francis Galton first proposed using twins as a natural laboratory in 1875, popularising the enduring phrase 'nature and nurture'. More than a century later, psychologist Thomas Bouchard launched the landmark Minnesota Study of Twins Reared Apart, tracking approximately 137 pairs of identical twins separated in infancy and raised in different households over two decades. Participants completed more than 15,000 psychological, medical, and behavioural questions. Applying the statistical framework of heritability, Bouchard demonstrated that genetics influences personality and cognitive traits far more deeply than mid-century theorists had assumed.",
            "C. Behavioural geneticist Danielle Reed describes Bouchard as a scientific 'trailblazer' whose findings dismantled damaging 1950s assumptions—such as the once-popular belief that conditions like schizophrenia were caused solely by poor mothering. Yet twin research did not stop at dividing traits neatly between genes and environment. Instead, puzzling cases in which genetically identical twins developed different diseases revealed a vital third component: epigenetics.",
            "D. Epigenetics consists of tiny chemical reactions that attach to or detach from DNA, regulating whether particular genes switch on or off, or express themselves louder or softer. Biologists often compare the genome to a grand piano: DNA is the entire keyboard, individual genes are the keys, and epigenetic marks act as the pianist's hands deciding which notes sound and with what volume. During embryonic growth, normal epigenetic signalling directs identical DNA to build specialised heart, brain, and liver cells. Later in life, environmental pressures—from diet and smoking to prenatal stress, which laboratory studies in pregnant rats have shown can alter offspring stress responses—can leave epigenetic changes behind.",
            "E. As Danielle Reed summarises the distinction, our inherited DNA sequence is written in permanent ink, whereas epigenetic instructions are pencilled in the margins—meaning some chemical tags can be erased or reshaped by experience. Rather than ending the nature-versus-nurture debate, modern twin studies have shown how tightly biology and life history converse."
        ),
        questions = listOf(
            ReadingQuestionItem(
                id = "t19_q1", number = 1,
                groupTitle = "Questions 1–4 · Short-Answer Questions",
                groupInstruction = "Answer the questions using NO MORE THAN THREE WORDS from the passage.",
                typeLabel = "Short Answer", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "What biological structure splits early in development to form identical twins?",
                wordLimitHint = "NO MORE THAN THREE WORDS",
                acceptedAnswers = listOf("single fertilised egg", "a single fertilised egg", "fertilised egg", "single fertilized egg", "fertilized egg"),
                evidenceQuote = "Identical twins arise when a single fertilised egg splits early in development",
                explanation = "Paragraph A identifies 'a single fertilised egg'."
            ),
            ReadingQuestionItem(
                id = "t19_q2", number = 2,
                groupTitle = "Questions 1–4 · Short-Answer Questions",
                groupInstruction = "Answer the questions using NO MORE THAN THREE WORDS from the passage.",
                typeLabel = "Short Answer", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Which geneticist praises Thomas Bouchard for dismantling 1950s misconceptions?",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("Danielle Reed"),
                evidenceQuote = "Behavioural geneticist Danielle Reed describes Bouchard as a scientific 'trailblazer'",
                explanation = "Paragraph C names Danielle Reed."
            ),
            ReadingQuestionItem(
                id = "t19_q3", number = 3,
                groupTitle = "Questions 1–4 · Short-Answer Questions",
                groupInstruction = "Answer the questions using NO MORE THAN THREE WORDS from the passage.",
                typeLabel = "Short Answer", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "What single word does Danielle Reed use to characterise Thomas Bouchard?",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("trailblazer"),
                evidenceQuote = "Danielle Reed describes Bouchard as a scientific 'trailblazer'",
                explanation = "Paragraph C quotes her word 'trailblazer'."
            ),
            ReadingQuestionItem(
                id = "t19_q4", number = 4,
                groupTitle = "Questions 1–4 · Short-Answer Questions",
                groupInstruction = "Answer the questions using NO MORE THAN THREE WORDS from the passage.",
                typeLabel = "Short Answer", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "What 1950s explanation for schizophrenia was overturned by twin research?",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("poor mothering"),
                evidenceQuote = "the once-popular belief that conditions like schizophrenia were caused solely by poor mothering.",
                explanation = "Paragraph C cites 'poor mothering'."
            ),
            ReadingQuestionItem(
                id = "t19_q5", number = 5,
                groupTitle = "Questions 5–9 · Matching Sentence Endings",
                groupInstruction = "Match each beginning with the correct ending, A–E.",
                referenceBox = listOf(
                    "A. share roughly half of their genetic variants, like non-twin siblings.",
                    "B. introduced twin studies in 1875 alongside the phrase 'nature and nurture'.",
                    "C. studied around 137 pairs of separated identical twins with over 15,000 questions.",
                    "D. determines how strongly or softly individual genes are expressed.",
                    "E. can alter the stress behaviour of offspring via epigenetic shifts."
                ),
                typeLabel = "Sentence Endings", strategyTag = "Paraphrasing",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Fraternal twins who grow from two separate eggs...",
                options = listOf("A", "B", "C", "D", "E"),
                correctIndex = 0,
                evidenceQuote = "Fraternal twins, by contrast, develop from two separately fertilised eggs and share roughly half their genetic variants",
                explanation = "Matches ending A (Paragraph A)."
            ),
            ReadingQuestionItem(
                id = "t19_q6", number = 6,
                groupTitle = "Questions 5–9 · Matching Sentence Endings",
                groupInstruction = "Match each beginning with the correct ending, A–E.",
                typeLabel = "Sentence Endings", strategyTag = "Paraphrasing",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "The English scientist Francis Galton...",
                options = listOf("A", "B", "C", "D", "E"),
                correctIndex = 1,
                evidenceQuote = "Francis Galton first proposed using twins as a natural laboratory in 1875, popularising the enduring phrase 'nature and nurture'.",
                explanation = "Matches ending B (Paragraph B)."
            ),
            ReadingQuestionItem(
                id = "t19_q7", number = 7,
                groupTitle = "Questions 5–9 · Matching Sentence Endings",
                groupInstruction = "Match each beginning with the correct ending, A–E.",
                typeLabel = "Sentence Endings", strategyTag = "Paraphrasing",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Thomas Bouchard's Minnesota project...",
                options = listOf("A", "B", "C", "D", "E"),
                correctIndex = 2,
                evidenceQuote = "tracking approximately 137 pairs of identical twins separated in infancy... Participants completed more than 15,000 psychological, medical, and behavioural questions.",
                explanation = "Matches ending C (Paragraph B)."
            ),
            ReadingQuestionItem(
                id = "t19_q8", number = 8,
                groupTitle = "Questions 5–9 · Matching Sentence Endings",
                groupInstruction = "Match each beginning with the correct ending, A–E.",
                typeLabel = "Sentence Endings", strategyTag = "Paraphrasing",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "In the grand piano analogy, epigenetic signalling...",
                options = listOf("A", "B", "C", "D", "E"),
                correctIndex = 3,
                evidenceQuote = "epigenetic marks act as the pianist's hands deciding which notes sound and with what volume.",
                explanation = "Matches ending D (Paragraph D)."
            ),
            ReadingQuestionItem(
                id = "t19_q9", number = 9,
                groupTitle = "Questions 5–9 · Matching Sentence Endings",
                groupInstruction = "Match each beginning with the correct ending, A–E.",
                typeLabel = "Sentence Endings", strategyTag = "Paraphrasing",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Experiments on pregnant rats indicate that prenatal stress...",
                options = listOf("A", "B", "C", "D", "E"),
                correctIndex = 4,
                evidenceQuote = "prenatal stress, which laboratory studies in pregnant rats have shown can alter offspring stress responses—can leave epigenetic changes behind.",
                explanation = "Matches ending E (Paragraph D)."
            ),
            ReadingQuestionItem(
                id = "t19_q10", number = 10,
                groupTitle = "Questions 10–12 · Process Completion",
                groupInstruction = "Complete the notes below using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Flowchart Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Stage 1 (Embryonic growth): Normal chemical signalling instructs identical DNA to form specialised heart, brain, and ________.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("liver cells", "liver"),
                evidenceQuote = "directs identical DNA to build specialised heart, brain, and liver cells.",
                explanation = "Paragraph D lists heart, brain, and liver cells."
            ),
            ReadingQuestionItem(
                id = "t19_q11", number = 11,
                groupTitle = "Questions 10–12 · Process Completion",
                groupInstruction = "Complete the notes below using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Flowchart Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Stage 2 (Later life): Lifestyle factors such as uneven ________ can make identical twins' skin age at different rates.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("sun exposure"),
                evidenceQuote = "differences in skin ageing caused by uneven sun exposure",
                explanation = "Paragraph A gives sun exposure as the environmental cause of skin ageing differences."
            ),
            ReadingQuestionItem(
                id = "t19_q12", number = 12,
                groupTitle = "Questions 10–12 · Process Completion",
                groupInstruction = "Complete the notes below using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Flowchart Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Stage 3 (Third component): Unlike DNA written in ________, epigenetic tags act like erasable pencil marks.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("permanent ink", "ink"),
                evidenceQuote = "our inherited DNA sequence is written in permanent ink, whereas epigenetic instructions are pencilled in the margins",
                explanation = "Paragraph E contrasts 'permanent ink' with pencil notes."
            )
        )
    ),

    // TEST 20 — Adapted from "Spoken Corpus Comes to Life"
    AcademicReadingTest(
        number = 20,
        id = "rd_test_20_spoken_corpus",
        title = "Capturing Living Speech: How Corpora Transformed Dictionaries",
        subtitle = "Personal tape recorders, computational linguistics, and everyday idioms",
        category = ReadingCategory.MIND_LANGUAGE,
        strategyFocus = "Short Answer · Sentence Completion · Sentence Endings",
        recommendedMinutes = 18,
        questionTypesPreview = "Short Answer · Completion · Sentence Endings",
        paragraphs = listOf(
            "A. For generations, lexicographers—the scholars who compile dictionaries—were caricatured as dusty, bespectacled professors poring over formal literature in silent libraries. Today, however, dictionary making relies heavily on computational linguistics and the latest technology. Rather than guessing how words ought to be used from canonical prose alone, modern editors analyse vast electronic databases called corpora to capture how language actually lives in everyday conversation.",
            "B. One pioneering spoken-English initiative recruited 150 volunteers from across Britain to wear discreet, waist-mounted personal tape recorders during ordinary daily routines for up to two weeks. By the end of the project, the unspooled magnetic tape stretched roughly 35 times the depth of the Atlantic Ocean. Teams of dedicated audio typists transcribed every recording into a 10-million-word spoken database, preserving not only vocabulary but also pauses, laughter, hesitation noises, humorous wordplay, doubt, and irony.",
            "C. Merged with massive written archives, this spoken corpus helped launch the innovative Language Activator dictionary—hailed by linguist Professor Randolph Quirk as 'the book the world has been waiting for'. Instead of merely defining isolated words alphabetically, the reference organises everyday expressions around core meanings: under the concept of 'eat', for instance, learners discover natural conversational phrases such as 'wolf down' or 'be a picky eater'.",
            "D. Dictionary editorial director Delia Summers emphasises that uncovering such patterns would be impossible without computer analysis. Intuition frequently misleads even native speakers: most people think of 'like' primarily as a verb ('I like swimming'), yet corpus counts reveal it operates far more frequently as a preposition ('walked like a duck'). Even so, raw frequency never guarantees inclusion; skilled editors must still sift out trivial noise. Spoken English also diverges sharply from textbook grammar—phrases such as 'say what you like' are routinely deployed to shut down debate rather than invite disagreement, while ultra-common conversational chunks like 'it is now' rarely appeared in earlier learner dictionaries.",
            "E. According to Professor Geoffrey Leech of Lancaster University, foreign learners stand to gain most from this empirical revolution. Collaborations linking major publishers, university linguistics departments, and the British Library—culminating in the landmark British National Corpus—allow lexicographers to search authentic usage in seconds and equip learners with English as it is genuinely spoken."
        ),
        questions = listOf(
            ReadingQuestionItem(
                id = "t20_q1", number = 1,
                groupTitle = "Questions 1–4 · Short-Answer Questions",
                groupInstruction = "Answer using NO MORE THAN THREE WORDS AND/OR A NUMBER from the passage.",
                typeLabel = "Short Answer", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Besides computational linguistics, what does modern dictionary making rely heavily on?",
                wordLimitHint = "NO MORE THAN THREE WORDS",
                acceptedAnswers = listOf("latest technology", "the latest technology"),
                evidenceQuote = "modern dictionary making relies heavily on computational linguistics and the latest technology.",
                explanation = "Paragraph A names 'the latest technology'."
            ),
            ReadingQuestionItem(
                id = "t20_q2", number = 2,
                groupTitle = "Questions 1–4 · Short-Answer Questions",
                groupInstruction = "Answer using NO MORE THAN THREE WORDS AND/OR A NUMBER from the passage.",
                typeLabel = "Short Answer", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "How many volunteers wore waist-mounted tape recorders in the spoken-English project?",
                wordLimitHint = "NO MORE THAN TWO WORDS / NUMBER",
                acceptedAnswers = listOf("150", "150 volunteers"),
                evidenceQuote = "recruited 150 volunteers from across Britain to wear discreet, waist-mounted personal tape recorders",
                explanation = "Paragraph B states 150 volunteers."
            ),
            ReadingQuestionItem(
                id = "t20_q3", number = 3,
                groupTitle = "Questions 1–4 · Short-Answer Questions",
                groupInstruction = "Answer using NO MORE THAN THREE WORDS AND/OR A NUMBER from the passage.",
                typeLabel = "Short Answer", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Who transcribed the recorded tapes into a 10-million-word database?",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("audio typists"),
                evidenceQuote = "Teams of dedicated audio typists transcribed every recording into a 10-million-word spoken database",
                explanation = "Paragraph B identifies 'audio typists'."
            ),
            ReadingQuestionItem(
                id = "t20_q4", number = 4,
                groupTitle = "Questions 1–4 · Short-Answer Questions",
                groupInstruction = "Answer using NO MORE THAN THREE WORDS AND/OR A NUMBER from the passage.",
                typeLabel = "Short Answer", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Which editorial director noted that native intuition often misjudges how 'like' is used?",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("Delia Summers"),
                evidenceQuote = "Dictionary editorial director Delia Summers emphasises that uncovering such patterns would be impossible without computer analysis.",
                explanation = "Paragraph D attributes this observation to Delia Summers."
            ),
            ReadingQuestionItem(
                id = "t20_q5", number = 5,
                groupTitle = "Questions 5–8 · Sentence Completion",
                groupInstruction = "Complete each sentence using NO MORE THAN THREE WORDS AND/OR A NUMBER from the passage.",
                typeLabel = "Sentence Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Historically, ________ were stereotyped as dusty professors working solely with formal books.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("lexicographers"),
                evidenceQuote = "For generations, lexicographers—the scholars who compile dictionaries—were caricatured as dusty, bespectacled professors",
                explanation = "Paragraph A names 'lexicographers'."
            ),
            ReadingQuestionItem(
                id = "t20_q6", number = 6,
                groupTitle = "Questions 5–8 · Sentence Completion",
                groupInstruction = "Complete each sentence using NO MORE THAN THREE WORDS AND/OR A NUMBER from the passage.",
                typeLabel = "Sentence Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Combined, the volunteers' recording tape measured roughly ________ the depth of the Atlantic Ocean.",
                wordLimitHint = "NO MORE THAN TWO WORDS / NUMBER",
                acceptedAnswers = listOf("35 times"),
                evidenceQuote = "the unspooled magnetic tape stretched roughly 35 times the depth of the Atlantic Ocean.",
                explanation = "Paragraph B states '35 times'."
            ),
            ReadingQuestionItem(
                id = "t20_q7", number = 7,
                groupTitle = "Questions 5–8 · Sentence Completion",
                groupInstruction = "Complete each sentence using NO MORE THAN THREE WORDS AND/OR A NUMBER from the passage.",
                typeLabel = "Sentence Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Corpus data show that the word 'like' functions most frequently as a ________ rather than a verb.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("preposition"),
                evidenceQuote = "corpus counts reveal it operates far more frequently as a preposition ('walked like a duck').",
                explanation = "Paragraph D identifies 'preposition'."
            ),
            ReadingQuestionItem(
                id = "t20_q8", number = 8,
                groupTitle = "Questions 5–8 · Sentence Completion",
                groupInstruction = "Complete each sentence using NO MORE THAN THREE WORDS AND/OR A NUMBER from the passage.",
                typeLabel = "Sentence Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Joint efforts by publishers, universities, and the British Library produced the ________.",
                wordLimitHint = "NO MORE THAN THREE WORDS",
                acceptedAnswers = listOf("British National Corpus"),
                evidenceQuote = "culminating in the landmark British National Corpus",
                explanation = "Paragraph E names the 'British National Corpus'."
            ),
            ReadingQuestionItem(
                id = "t20_q9", number = 9,
                groupTitle = "Questions 9–12 · Matching Sentence Endings",
                groupInstruction = "Complete each sentence with the correct ending, A–F.",
                referenceBox = listOf(
                    "A. praised the Language Activator as the book the world had been awaiting.",
                    "B. often serves in real conversation to end rather than invite disagreement.",
                    "C. preserves conversational pauses, hesitation sounds, and irony.",
                    "D. highlights how foreign learners benefit most from authentic corpus dictionaries.",
                    "E. replaced all human editors with fully automated word-frequency lists.",
                    "F. prohibited volunteers from speaking outside university libraries."
                ),
                typeLabel = "Sentence Endings", strategyTag = "Paraphrasing",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "The 10-million-word spoken database...",
                options = listOf("A", "B", "C", "D", "E", "F"),
                correctIndex = 2,
                evidenceQuote = "preserving not only vocabulary but also pauses, laughter, hesitation noises, humorous wordplay, doubt, and irony.",
                explanation = "Matches ending C (Paragraph B)."
            ),
            ReadingQuestionItem(
                id = "t20_q10", number = 10,
                groupTitle = "Questions 9–12 · Matching Sentence Endings",
                groupInstruction = "Complete each sentence with the correct ending, A–F.",
                typeLabel = "Sentence Endings", strategyTag = "Paraphrasing",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Linguist Professor Randolph Quirk...",
                options = listOf("A", "B", "C", "D", "E", "F"),
                correctIndex = 0,
                evidenceQuote = "hailed by linguist Professor Randolph Quirk as 'the book the world has been waiting for'.",
                explanation = "Matches ending A (Paragraph C)."
            ),
            ReadingQuestionItem(
                id = "t20_q11", number = 11,
                groupTitle = "Questions 9–12 · Matching Sentence Endings",
                groupInstruction = "Complete each sentence with the correct ending, A–F.",
                typeLabel = "Sentence Endings", strategyTag = "Paraphrasing",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "The everyday spoken expression 'say what you like'...",
                options = listOf("A", "B", "C", "D", "E", "F"),
                correctIndex = 1,
                evidenceQuote = "phrases such as 'say what you like' are routinely deployed to shut down debate rather than invite disagreement",
                explanation = "Matches ending B (Paragraph D)."
            ),
            ReadingQuestionItem(
                id = "t20_q12", number = 12,
                groupTitle = "Questions 9–12 · Matching Sentence Endings",
                groupInstruction = "Complete each sentence with the correct ending, A–F.",
                typeLabel = "Sentence Endings", strategyTag = "Paraphrasing",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Professor Geoffrey Leech of Lancaster University...",
                options = listOf("A", "B", "C", "D", "E", "F"),
                correctIndex = 3,
                evidenceQuote = "According to Professor Geoffrey Leech of Lancaster University, foreign learners stand to gain most from this empirical revolution.",
                explanation = "Matches ending D (Paragraph E)."
            )
        )
    )
)
