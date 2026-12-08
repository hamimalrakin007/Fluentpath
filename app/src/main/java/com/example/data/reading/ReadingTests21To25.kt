package com.example.data.reading

val ReadingTests21To25: List<AcademicReadingTest> = listOf(
    // TEST 21 — Adapted from "Population Viability Analysis"
    AcademicReadingTest(
        number = 21,
        id = "rd_test_21_pva",
        title = "Predicting Survival: Population Viability in Fragmented Forests",
        subtitle = "Extinction probabilities, genetic bottlenecks, and logging recovery horizons",
        category = ReadingCategory.NATURE_ECOLOGY,
        strategyFocus = "Yes/No/NG · Sentence Completion · Multiple Choice",
        recommendedMinutes = 18,
        questionTypesPreview = "Yes/No/NG · Completion · Multiple Choice",
        paragraphs = listOf(
            "A. To decide how timber harvesting and forest management can coexist with wildlife conservation, ecologists rely on Population Viability Analysis (PVA)—a mathematical framework that estimates the probability a given species will survive or go extinct over a specified timeframe. Already central to natural-resource litigation and planning in the United States, PVA holds strong promise for guiding decisions across Australia's native forests. Because extinction is ultimately an irreversible event occurring when the final individual dies, PVA models explicitly incorporate the role of chance.",
            "B. Four overlapping biological processes push small populations toward extinction. The first is demographic stochasticity—random year-to-year fluctuations in birth rates, deaths, and sex ratios. Acting alone, demographic luck poses little threat to a healthy, expanding population exceeding 50 individuals. The second hazard is inbreeding: inside a tiny group of twenty animals containing only one breeding male, close relatives inevitably mate, depressing offspring survival and fertility. Third, small populations steadily shed genetic variation—the essential raw material of natural selection needed to adapt to novel diseases, parasites, or predators.",
            "C. The fourth and often decisive force is environmental volatility and sudden catastrophe. Australia's climate exhibits sharp year-to-year swings—bushfires, severe droughts, floods, and epidemics—that can slash wildlife numbers abruptly, pushing minimum viable population sizes from dozens into the thousands. Spatial layout matters just as much as total headcount: five isolated subpopulations of twenty animals face markedly different odds of survival than a single contiguous cluster of one hundred, because local disasters can wipe out disconnected pockets while preventing recolonisation.",
            "D. When native forests are intensively logged, ecological recovery unfolds on drastically different clocks depending on the organism. Ground-cover plants and shrubs may regenerate within roughly a decade, creating an illusion of swift healing. Arboreal marsupials—tree-dwelling mammals that depend on mature hollows for shelter and nesting—fare far worse, often failing to regain pre-logging densities for well over a century. Because shrinking habitat always reduces population size, erodes genetic diversity, and magnifies vulnerability to catastrophe, expanding the proportion of forest allocated to logging inevitably elevates extinction risk for forest-dependent species."
        ),
        questions = listOf(
            ReadingQuestionItem(
                id = "t21_q1", number = 1,
                groupTitle = "Questions 1–5 · Yes / No / Not Given",
                groupInstruction = "Do the following statements agree with the claims of the writer?",
                typeLabel = "Yes / No / Not Given", strategyTag = "Writer's Claims",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Population Viability Analysis has already played a major role in US resource management decisions.",
                options = listOf("YES", "NO", "NOT GIVEN"),
                correctIndex = 0,
                evidenceQuote = "Already central to natural-resource litigation and planning in the United States",
                explanation = "Paragraph A confirms PVA is already central to US resource planning."
            ),
            ReadingQuestionItem(
                id = "t21_q2", number = 2,
                groupTitle = "Questions 1–5 · Yes / No / Not Given",
                groupInstruction = "Do the following statements agree with the claims of the writer?",
                typeLabel = "Yes / No / Not Given", strategyTag = "Writer's Claims",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Demographic stochasticity alone routinely drives expanding populations of over 50 animals to extinction.",
                options = listOf("YES", "NO", "NOT GIVEN"),
                correctIndex = 1,
                evidenceQuote = "Acting alone, demographic luck poses little threat to a healthy, expanding population exceeding 50 individuals.",
                explanation = "Paragraph B states it poses little threat on its own above 50 individuals."
            ),
            ReadingQuestionItem(
                id = "t21_q3", number = 3,
                groupTitle = "Questions 1–5 · Yes / No / Not Given",
                groupInstruction = "Do the following statements agree with the claims of the writer?",
                typeLabel = "Yes / No / Not Given", strategyTag = "Writer's Claims",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Five isolated subpopulations of twenty animals have identical extinction odds to one connected group of one hundred.",
                options = listOf("YES", "NO", "NOT GIVEN"),
                correctIndex = 1,
                evidenceQuote = "five isolated subpopulations of twenty animals face markedly different odds of survival than a single contiguous cluster of one hundred",
                explanation = "Paragraph C states their survival odds are markedly different."
            ),
            ReadingQuestionItem(
                id = "t21_q4", number = 4,
                groupTitle = "Questions 1–5 · Yes / No / Not Given",
                groupInstruction = "Do the following statements agree with the claims of the writer?",
                typeLabel = "Yes / No / Not Given", strategyTag = "Writer's Claims",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Australian timber companies currently fund most university PVA research.",
                options = listOf("YES", "NO", "NOT GIVEN"),
                correctIndex = 2,
                evidenceQuote = "PVA holds strong promise for guiding decisions across Australia's native forests.",
                explanation = "Funding sources for PVA research are never mentioned."
            ),
            ReadingQuestionItem(
                id = "t21_q5", number = 5,
                groupTitle = "Questions 1–5 · Yes / No / Not Given",
                groupInstruction = "Do the following statements agree with the claims of the writer?",
                typeLabel = "Yes / No / Not Given", strategyTag = "Writer's Claims",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Expanding the area of forest set aside for logging inevitably raises extinction risk for forest-reliant wildlife.",
                options = listOf("YES", "NO", "NOT GIVEN"),
                correctIndex = 0,
                evidenceQuote = "expanding the proportion of forest allocated to logging inevitably elevates extinction risk for forest-dependent species.",
                explanation = "Paragraph D explicitly states this conclusion."
            ),
            ReadingQuestionItem(
                id = "t21_q6", number = 6,
                groupTitle = "Questions 6–9 · Sentence Completion",
                groupInstruction = "Complete each sentence using NO MORE THAN TWO WORDS AND/OR A NUMBER from the passage.",
                typeLabel = "Sentence Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Random birth and death variation rarely endangers an expanding population larger than ________ individuals.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("50", "fifty"),
                evidenceQuote = "poses little threat to a healthy, expanding population exceeding 50 individuals.",
                explanation = "Paragraph B gives the threshold of 50 individuals."
            ),
            ReadingQuestionItem(
                id = "t21_q7", number = 7,
                groupTitle = "Questions 6–9 · Sentence Completion",
                groupInstruction = "Complete each sentence using NO MORE THAN TWO WORDS AND/OR A NUMBER from the passage.",
                typeLabel = "Sentence Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Losing ________ leaves a small population unable to evolve defences against emerging predators or diseases.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("genetic variation", "genetic diversity"),
                evidenceQuote = "small populations steadily shed genetic variation—the essential raw material of natural selection needed to adapt to novel diseases, parasites, or predators.",
                explanation = "Paragraph B names 'genetic variation' (and D also refers to 'genetic diversity')."
            ),
            ReadingQuestionItem(
                id = "t21_q8", number = 8,
                groupTitle = "Questions 6–9 · Sentence Completion",
                groupInstruction = "Complete each sentence using NO MORE THAN TWO WORDS AND/OR A NUMBER from the passage.",
                typeLabel = "Sentence Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Severe fires, droughts, and floods in Australia illustrate the danger of environmental ________.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("volatility"),
                evidenceQuote = "The fourth and often decisive force is environmental volatility and sudden catastrophe.",
                explanation = "Paragraph C uses the term 'environmental volatility'."
            ),
            ReadingQuestionItem(
                id = "t21_q9", number = 9,
                groupTitle = "Questions 6–9 · Sentence Completion",
                groupInstruction = "Complete each sentence using NO MORE THAN TWO WORDS AND/OR A NUMBER from the passage.",
                typeLabel = "Sentence Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Tree-dwelling ________ rely on mature hollows and can take over a century to recover after logging.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("marsupials", "mammals"),
                evidenceQuote = "Arboreal marsupials—tree-dwelling mammals that depend on mature hollows for shelter and nesting",
                explanation = "Paragraph D refers to arboreal marsupials / tree-dwelling mammals."
            ),
            ReadingQuestionItem(
                id = "t21_q10", number = 10,
                groupTitle = "Questions 10–12 · Multiple Choice",
                groupInstruction = "Choose the correct letter, A, B, C, or D.",
                typeLabel = "Multiple Choice", strategyTag = "Detail Check",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "How quickly can ground-cover plants typically return following intensive logging?",
                options = listOf(
                    "Within roughly a decade",
                    "Within a single rainy season",
                    "After more than a century",
                    "Only after artificial reseeding"
                ),
                correctIndex = 0,
                evidenceQuote = "Ground-cover plants and shrubs may regenerate within roughly a decade",
                explanation = "Paragraph D notes ground-cover plants may regenerate within about a decade."
            ),
            ReadingQuestionItem(
                id = "t21_q11", number = 11,
                groupTitle = "Questions 10–12 · Multiple Choice",
                groupInstruction = "Choose the correct letter, A, B, C, or D.",
                typeLabel = "Multiple Choice", strategyTag = "Cause & Effect",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Why can Australia's climate push minimum viable wildlife populations into the thousands?",
                options = listOf(
                    "Australian mammals have unusually short lifespans.",
                    "Extreme swings such as droughts, bushfires, and epidemics can abruptly slash population size.",
                    "Invasive predators eliminate most forest shrubs every winter.",
                    "Tree hollows only form in tropical coastal rainforests."
                ),
                correctIndex = 1,
                evidenceQuote = "Australia's climate exhibits sharp year-to-year swings—bushfires, severe droughts, floods, and epidemics—that can slash wildlife numbers abruptly, pushing minimum viable population sizes from dozens into the thousands.",
                explanation = "Paragraph C links extreme climatic volatility and catastrophes to much higher viable population thresholds."
            ),
            ReadingQuestionItem(
                id = "t21_q12", number = 12,
                groupTitle = "Questions 10–12 · Multiple Choice",
                groupInstruction = "Choose the correct letter, A, B, C, or D.",
                typeLabel = "Multiple Choice", strategyTag = "Main Idea",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Why is swift shrub regrowth described as creating an 'illusion of swift healing'?",
                options = listOf(
                    "Shrubs prevent mature hardwood trees from germinating.",
                    "Superficial plant recovery masks century-long losses in hollow-dependent wildlife.",
                    "Logged soil quickly loses nutrients after ten years.",
                    "PVA software ignores ground vegetation entirely."
                ),
                correctIndex = 1,
                evidenceQuote = "Ground-cover plants and shrubs may regenerate within roughly a decade, creating an illusion of swift healing. Arboreal marsupials... often failing to regain pre-logging densities for well over a century.",
                explanation = "Paragraph D contrasts rapid surface vegetation regrowth with century-scale recovery for arboreal marsupials."
            )
        )
    ),

    // TEST 22 — Adapted from "Telepathy"
    AcademicReadingTest(
        number = 22,
        id = "rd_test_22_telepathy",
        title = "Testing the Unseen: Ganzfeld Trials and Statistical Scepticism",
        subtitle = "Laboratory protocols, meta-analysis debates, and the search for a physical mechanism",
        category = ReadingCategory.SCIENCE_TECH,
        strategyFocus = "Sentence Endings · Table Completion · Summary Completion",
        recommendedMinutes = 18,
        questionTypesPreview = "Sentence Endings · Table · Summary",
        paragraphs = listOf(
            "A. Few topics have divided the scientific community for as long as telepathy—the claimed ability to transfer thoughts directly from one mind to another without ordinary sensory channels. Since the 1970s, parapsychologists have attempted to test such claims under strict laboratory conditions, yet the results continue to spark heated debate even among specialists inside the field.",
            "B. Both sceptics and advocates agree that the most intriguing laboratory data come from the 'ganzfeld' procedure—named after the German term for 'whole field'. Inspired by meditative traditions suggesting quiet awareness aids subtle perception, the method places a 'receiver' in a reclining chair inside an acoustically sealed room, wearing translucent halved-ping-pong-ball eye shields illuminated by soft pink light while listening to steady white noise. In a separate chamber, a 'sender' focuses on one randomly selected target image drawn from a set of four; by pure chance, the receiver should identify the correct picture 25 percent of the time.",
            "C. In 1982, American parapsychologist Charles Honorton reported an average hit rate exceeding 30 percent across early ganzfeld experiments. Critics quickly countered that above-chance results could stem from subtle 'sensory leakage'—such as fingerprints on picture cards—or sloppy experimental controls. Following a rigorous 1985 joint review that noted statistically significant results in roughly 80 percent of studies while demanding airtight safeguards, researchers redesigned the experiment into a computer-controlled 'autoganzfeld' protocol to remove human error. In 1987, Honorton published a sweeping meta-analysis pooling hundreds of trials, which still showed a modest yet statistically significant margin above 25 percent.",
            "D. Sceptics point out that individual follow-up studies still fail to replicate the effect consistently. Defenders reply that a small genuine effect hovering just above 25 percent cannot reliably register as statistically significant inside a tiny 40-person experiment; only pooling many trials via meta-analysis reveals the signal. Even so, mainstream physicists and neuroscientists remain largely unconvinced because no validated physical mechanism explains how brain signals could travel across sealed rooms. Speculative proposals invoking quantum entanglement—confirmed between subatomic particles in physics labs—have never been demonstrated across warm human brains.",
            "E. Meanwhile, preliminary experiments at the University of Edinburgh have shifted attention toward participant traits, reporting that creative and artistic volunteers—and musicians in particular, who achieved a striking 56 percent hit rate in one trial—appeared to outperform general university populations, though researchers caution that larger independent replications remain essential."
        ),
        questions = listOf(
            ReadingQuestionItem(
                id = "t22_q1", number = 1,
                groupTitle = "Questions 1–5 · Matching Sentence Endings",
                groupInstruction = "Complete each sentence with the correct ending, A–G.",
                referenceBox = listOf(
                    "A. uses soft pink light and white noise to induce calm sensory uniformity.",
                    "B. yields an expected accuracy rate of 25 percent by pure chance.",
                    "C. eliminated many forms of human error through computerised controls.",
                    "D. pools numerous small studies to detect faint statistical signals.",
                    "E. lacks a verified physical mechanism accepted by mainstream science.",
                    "F. achieved a 56 percent hit rate in preliminary University of Edinburgh trials.",
                    "G. proved that quantum entanglement operates directly inside human neurons."
                ),
                typeLabel = "Sentence Endings", strategyTag = "Paraphrasing",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "The ganzfeld laboratory environment...",
                options = listOf("A", "B", "C", "D", "E", "F", "G"),
                correctIndex = 0,
                evidenceQuote = "wearing translucent halved-ping-pong-ball eye shields illuminated by soft pink light while listening to steady white noise.",
                explanation = "Matches ending A (Paragraph B)."
            ),
            ReadingQuestionItem(
                id = "t22_q2", number = 2,
                groupTitle = "Questions 1–5 · Matching Sentence Endings",
                groupInstruction = "Complete each sentence with the correct ending, A–G.",
                typeLabel = "Sentence Endings", strategyTag = "Paraphrasing",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Guessing one target image out of a set of four...",
                options = listOf("A", "B", "C", "D", "E", "F", "G"),
                correctIndex = 1,
                evidenceQuote = "one randomly selected target image drawn from a set of four; by pure chance, the receiver should identify the correct picture 25 percent of the time.",
                explanation = "Matches ending B (Paragraph B)."
            ),
            ReadingQuestionItem(
                id = "t22_q3", number = 3,
                groupTitle = "Questions 1–5 · Matching Sentence Endings",
                groupInstruction = "Complete each sentence with the correct ending, A–G.",
                typeLabel = "Sentence Endings", strategyTag = "Paraphrasing",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "The upgraded autoganzfeld procedure...",
                options = listOf("A", "B", "C", "D", "E", "F", "G"),
                correctIndex = 2,
                evidenceQuote = "redesigned the experiment into a computer-controlled 'autoganzfeld' protocol to remove human error.",
                explanation = "Matches ending C (Paragraph C)."
            ),
            ReadingQuestionItem(
                id = "t22_q4", number = 4,
                groupTitle = "Questions 1–5 · Matching Sentence Endings",
                groupInstruction = "Complete each sentence with the correct ending, A–G.",
                typeLabel = "Sentence Endings", strategyTag = "Paraphrasing",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Most mainstream physicists remain sceptical of telepathy because it...",
                options = listOf("A", "B", "C", "D", "E", "F", "G"),
                correctIndex = 4,
                evidenceQuote = "mainstream physicists and neuroscientists remain largely unconvinced because no validated physical mechanism explains how brain signals could travel across sealed rooms.",
                explanation = "Matches ending E (Paragraph D)."
            ),
            ReadingQuestionItem(
                id = "t22_q5", number = 5,
                groupTitle = "Questions 1–5 · Matching Sentence Endings",
                groupInstruction = "Complete each sentence with the correct ending, A–G.",
                typeLabel = "Sentence Endings", strategyTag = "Paraphrasing",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Musicians tested at the University of Edinburgh...",
                options = listOf("A", "B", "C", "D", "E", "F", "G"),
                correctIndex = 5,
                evidenceQuote = "musicians in particular, who achieved a striking 56 percent hit rate in one trial",
                explanation = "Matches ending F (Paragraph E)."
            ),
            ReadingQuestionItem(
                id = "t22_q6", number = 6,
                groupTitle = "Questions 6–9 · Timeline Table Completion",
                groupInstruction = "Complete the research timeline using NO MORE THAN THREE WORDS AND/OR A NUMBER from the passage.",
                typeLabel = "Table Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Year ________ : Charles Honorton reported an average hit rate exceeding 30% in early ganzfeld studies.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("1982"),
                evidenceQuote = "In 1982, American parapsychologist Charles Honorton reported an average hit rate exceeding 30 percent",
                explanation = "Paragraph C gives the year 1982."
            ),
            ReadingQuestionItem(
                id = "t22_q7", number = 7,
                groupTitle = "Questions 6–9 · Timeline Table Completion",
                groupInstruction = "Complete the research timeline using NO MORE THAN THREE WORDS AND/OR A NUMBER from the passage.",
                typeLabel = "Table Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Critics warned early gains might reflect procedural flaws or subtle ________.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("sensory leakage"),
                evidenceQuote = "above-chance results could stem from subtle 'sensory leakage'—such as fingerprints on picture cards",
                explanation = "Paragraph C cites 'sensory leakage'."
            ),
            ReadingQuestionItem(
                id = "t22_q8", number = 8,
                groupTitle = "Questions 6–9 · Timeline Table Completion",
                groupInstruction = "Complete the research timeline using NO MORE THAN THREE WORDS AND/OR A NUMBER from the passage.",
                typeLabel = "Table Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Year ________ : Honorton published a broad review across hundreds of automated trials.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("1987"),
                evidenceQuote = "In 1987, Honorton published a sweeping meta-analysis pooling hundreds of trials",
                explanation = "Paragraph C specifies 1987."
            ),
            ReadingQuestionItem(
                id = "t22_q9", number = 9,
                groupTitle = "Questions 6–9 · Timeline Table Completion",
                groupInstruction = "Complete the research timeline using NO MORE THAN THREE WORDS AND/OR A NUMBER from the passage.",
                typeLabel = "Table Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Statistical technique used to combine many small 40-person trials: ________.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("meta-analysis", "meta analysis"),
                evidenceQuote = "only pooling many trials via meta-analysis reveals the signal.",
                explanation = "Paragraphs C and D name 'meta-analysis'."
            ),
            ReadingQuestionItem(
                id = "t22_q10", number = 10,
                groupTitle = "Questions 10–12 · Summary Completion",
                groupInstruction = "Complete the summary using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Summary Completion", strategyTag = "Paraphrasing",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Controlled testing of ________ began in earnest during the 1970s yet still splits opinion among researchers.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("telepathy"),
                evidenceQuote = "Few topics have divided the scientific community for as long as telepathy... Since the 1970s, parapsychologists have attempted to test such claims",
                explanation = "Paragraph A introduces 'telepathy'."
            ),
            ReadingQuestionItem(
                id = "t22_q11", number = 11,
                groupTitle = "Questions 10–12 · Summary Completion",
                groupInstruction = "Complete the summary using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Summary Completion", strategyTag = "Paraphrasing",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "In German, the laboratory term ________ literally translates as 'whole field'.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("ganzfeld"),
                evidenceQuote = "the 'ganzfeld' procedure—named after the German term for 'whole field'.",
                explanation = "Paragraph B defines 'ganzfeld'."
            ),
            ReadingQuestionItem(
                id = "t22_q12", number = 12,
                groupTitle = "Questions 10–12 · Summary Completion",
                groupInstruction = "Complete the summary using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Summary Completion", strategyTag = "Paraphrasing",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Some theorists speculate about ________, even though it has only been proven in subatomic lab experiments.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("quantum entanglement"),
                evidenceQuote = "Speculative proposals invoking quantum entanglement—confirmed between subatomic particles in physics labs",
                explanation = "Paragraph D names 'quantum entanglement'."
            )
        )
    ),

    // TEST 23 — Adapted from "Air Traffic Control in the USA"
    AcademicReadingTest(
        number = 23,
        id = "rd_test_23_air_traffic_control",
        title = "Layers of the Sky: The Architecture of American Airspace",
        subtitle = "From 1920s signal flags to radar, flight rules, and lettered airspace classes",
        category = ReadingCategory.SCIENCE_TECH,
        strategyFocus = "Short Answer · True/False/NG",
        recommendedMinutes = 18,
        questionTypesPreview = "Short Answer · True/False/NG",
        paragraphs = listOf(
            "A. A catastrophic mid-air collision over the Grand Canyon in 1956 exposed the perils of crowded, loosely coordinated skies and prompted the creation of the United States Federal Aviation Administration (FAA). Tasked with imposing rigorous safety standards nationwide, the FAA built the modern architecture of Air Traffic Control (ATC)—a framework whose rules and procedures quickly became the benchmark for civil aviation around the globe.",
            "B. Rudimentary forms of traffic coordination had existed decades earlier. In the 1920s, early municipal controllers directed landing planes using coloured signal lights, flags, and rotating airway beacons—tools rendered practically useless whenever storms or dense fog rolled in. Radio communication entered traffic control during the 1930s, first taking a shape recognisable to modern pilots around New York City. Although radar technology developed during the Second World War brought sweeping leaps in tracking during the 1940s, nationwide control remained patchy until the arrival of fast commercial jetliners in the 1950s narrowed margins for human error.",
            "C. Far from managing only airport runways, the FAA oversees layered airspace stretching across the entire continent. Controlled airspace blankets the United States above 365 metres (1,200 feet) and drops down to 215 metres around most airports. Recreational pilots flying lightweight aircraft who prefer minimal regulatory interference generally operate in uncontrolled airspace below 365 metres.",
            "D. Aircraft navigate under two primary regulatory regimes. In clear weather with ample visibility, pilots may fly by eyesight under Visual Flight Rules (VFR). Whenever clouds, haze, or darkness obscure the horizon, pilots must transition to Instrument Flight Rules (IFR), relying exclusively on cockpit altitude, speed, and navigation gauges—a mode requiring an advanced instrument rating and continuous ATC separation.",
            "E. To match oversight to traffic density, American airspace is designated by letters. Classes G and F represent uncontrolled skies. Class E covers general controlled airspace away from major terminals up to 5,490 metres—the domain of private planes and regional turboprops. Above 5,490 metres sits Class A, the high-altitude corridor of commercial jets where IFR flight plans and instrument ratings are strictly mandatory regardless of clear skies. Around busy airports, escalating zones—Classes D, C, and B—govern small municipal fields, medium metropolitan airports, and giant hub terminals respectively. Entering Class C requires establishing two-way radio contact without needing formal VFR clearance, whereas entering congested Class B skies demands explicit ATC clearance; pilots who breach Class B without permission risk suspension or revocation of their flying licence."
        ),
        questions = listOf(
            ReadingQuestionItem(
                id = "t23_q1", number = 1,
                groupTitle = "Questions 1–6 · Short-Answer Questions",
                groupInstruction = "Answer using NO MORE THAN THREE WORDS AND/OR A NUMBER from the passage.",
                typeLabel = "Short Answer", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Which US agency was established following the 1956 Grand Canyon mid-air collision?",
                wordLimitHint = "NO MORE THAN THREE WORDS",
                acceptedAnswers = listOf("FAA", "Federal Aviation Administration", "the FAA"),
                evidenceQuote = "prompted the creation of the United States Federal Aviation Administration (FAA).",
                explanation = "Paragraph A identifies the Federal Aviation Administration (FAA)."
            ),
            ReadingQuestionItem(
                id = "t23_q2", number = 2,
                groupTitle = "Questions 1–6 · Short-Answer Questions",
                groupInstruction = "Answer using NO MORE THAN THREE WORDS AND/OR A NUMBER from the passage.",
                typeLabel = "Short Answer", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "In which decade was radio communication first integrated into air traffic control?",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("1930s", "the 1930s"),
                evidenceQuote = "Radio communication entered traffic control during the 1930s",
                explanation = "Paragraph B states the 1930s."
            ),
            ReadingQuestionItem(
                id = "t23_q3", number = 3,
                groupTitle = "Questions 1–6 · Short-Answer Questions",
                groupInstruction = "Answer using NO MORE THAN THREE WORDS AND/OR A NUMBER from the passage.",
                typeLabel = "Short Answer", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Which global conflict produced the radar technology later adopted for aircraft tracking?",
                wordLimitHint = "NO MORE THAN THREE WORDS",
                acceptedAnswers = listOf("Second World War", "the Second World War", "World War II", "WWII"),
                evidenceQuote = "radar technology developed during the Second World War brought sweeping leaps in tracking",
                explanation = "Paragraph B cites the Second World War."
            ),
            ReadingQuestionItem(
                id = "t23_q4", number = 4,
                groupTitle = "Questions 1–6 · Short-Answer Questions",
                groupInstruction = "Answer using NO MORE THAN THREE WORDS AND/OR A NUMBER from the passage.",
                typeLabel = "Short Answer", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "How many primary regulatory regimes (VFR and IFR) govern flight navigation?",
                wordLimitHint = "ONE WORD OR NUMBER",
                acceptedAnswers = listOf("two", "2"),
                evidenceQuote = "Aircraft navigate under two primary regulatory regimes.",
                explanation = "Paragraph D specifies two regimes."
            ),
            ReadingQuestionItem(
                id = "t23_q5", number = 5,
                groupTitle = "Questions 1–6 · Short-Answer Questions",
                groupInstruction = "Answer using NO MORE THAN THREE WORDS AND/OR A NUMBER from the passage.",
                typeLabel = "Short Answer", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Above what altitude (in metres) does high-altitude Class A jet airspace begin?",
                wordLimitHint = "NO MORE THAN TWO WORDS / NUMBER",
                acceptedAnswers = listOf("5490", "5,490", "5490 metres", "5,490 metres", "5490m"),
                evidenceQuote = "Above 5,490 metres sits Class A, the high-altitude corridor of commercial jets",
                explanation = "Paragraph E specifies above 5,490 metres."
            ),
            ReadingQuestionItem(
                id = "t23_q6", number = 6,
                groupTitle = "Questions 1–6 · Short-Answer Questions",
                groupInstruction = "Answer using NO MORE THAN THREE WORDS AND/OR A NUMBER from the passage.",
                typeLabel = "Short Answer", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "What must every pilot obtain before entering congested Class B hub airspace?",
                wordLimitHint = "NO MORE THAN THREE WORDS",
                acceptedAnswers = listOf("explicit ATC clearance", "ATC clearance", "explicit clearance", "permission"),
                evidenceQuote = "entering congested Class B skies demands explicit ATC clearance",
                explanation = "Paragraph E states 'explicit ATC clearance'."
            ),
            ReadingQuestionItem(
                id = "t23_q7", number = 7,
                groupTitle = "Questions 7–12 · True / False / Not Given",
                groupInstruction = "Do the following statements agree with the information in the passage?",
                typeLabel = "True / False / Not Given", strategyTag = "Detail Check",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "The FAA's air traffic control framework became a model adopted by civil aviation worldwide.",
                options = listOf("TRUE", "FALSE", "NOT GIVEN"),
                correctIndex = 0,
                evidenceQuote = "a framework whose rules and procedures quickly became the benchmark for civil aviation around the globe.",
                explanation = "Paragraph A confirms FAA standards served as a global benchmark."
            ),
            ReadingQuestionItem(
                id = "t23_q8", number = 8,
                groupTitle = "Questions 7–12 · True / False / Not Given",
                groupInstruction = "Do the following statements agree with the information in the passage?",
                typeLabel = "True / False / Not Given", strategyTag = "Detail Check",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Signal lights and airway beacons in the 1920s worked reliably during dense fog.",
                options = listOf("TRUE", "FALSE", "NOT GIVEN"),
                correctIndex = 1,
                evidenceQuote = "tools rendered practically useless whenever storms or dense fog rolled in.",
                explanation = "Paragraph B states they became practically useless in storms or dense fog."
            ),
            ReadingQuestionItem(
                id = "t23_q9", number = 9,
                groupTitle = "Questions 7–12 · True / False / Not Given",
                groupInstruction = "Do the following statements agree with the information in the passage?",
                typeLabel = "True / False / Not Given", strategyTag = "Detail Check",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Controlled airspace lowers closer to the ground in the immediate vicinity of airports.",
                options = listOf("TRUE", "FALSE", "NOT GIVEN"),
                correctIndex = 0,
                evidenceQuote = "Controlled airspace blankets the United States above 365 metres (1,200 feet) and drops down to 215 metres around most airports.",
                explanation = "Paragraph C confirms controlled airspace drops from 365m to 215m around most airports."
            ),
            ReadingQuestionItem(
                id = "t23_q10", number = 10,
                groupTitle = "Questions 7–12 · True / False / Not Given",
                groupInstruction = "Do the following statements agree with the information in the passage?",
                typeLabel = "True / False / Not Given", strategyTag = "Detail Check",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Commercial pilots are paid higher salaries when flying in Class A airspace than in Class E airspace.",
                options = listOf("TRUE", "FALSE", "NOT GIVEN"),
                correctIndex = 2,
                evidenceQuote = "Above 5,490 metres sits Class A, the high-altitude corridor of commercial jets",
                explanation = "Pilot pay is never mentioned anywhere in the passage."
            ),
            ReadingQuestionItem(
                id = "t23_q11", number = 11,
                groupTitle = "Questions 7–12 · True / False / Not Given",
                groupInstruction = "Do the following statements agree with the information in the passage?",
                typeLabel = "True / False / Not Given", strategyTag = "Detail Check",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "In clear weather, pilots flying above 5,490 metres are allowed to switch off Instrument Flight Rules.",
                options = listOf("TRUE", "FALSE", "NOT GIVEN"),
                correctIndex = 1,
                evidenceQuote = "Class A, the high-altitude corridor of commercial jets where IFR flight plans and instrument ratings are strictly mandatory regardless of clear skies.",
                explanation = "Paragraph E explicitly states IFR is mandatory in Class A regardless of clear weather."
            ),
            ReadingQuestionItem(
                id = "t23_q12", number = 12,
                groupTitle = "Questions 7–12 · True / False / Not Given",
                groupInstruction = "Do the following statements agree with the information in the passage?",
                typeLabel = "True / False / Not Given", strategyTag = "Detail Check",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Entering Class B airspace without clearance can cost a pilot their flying licence.",
                options = listOf("TRUE", "FALSE", "NOT GIVEN"),
                correctIndex = 0,
                evidenceQuote = "pilots who breach Class B without permission risk suspension or revocation of their flying licence.",
                explanation = "Paragraph E directly confirms this penalty."
            )
        )
    ),

    // TEST 24 — Adapted from "What Do Whales Feel?"
    AcademicReadingTest(
        number = 24,
        id = "rd_test_24_whales_senses",
        title = "Sensory Worlds of Cetaceans: Sight, Touch, and Underwater Sound",
        subtitle = "How marine mammals traded smell for echolocation, tactile bonds, and habitat-tuned vision",
        category = ReadingCategory.NATURE_ECOLOGY,
        strategyFocus = "Note Completion · Yes/No/NG · Matching Headings",
        recommendedMinutes = 18,
        questionTypesPreview = "Note Completion · Yes/No/NG · Headings",
        paragraphs = listOf(
            "A. Adapting to an entirely aquatic existence reshaped the sensory toolkit of whales, dolphins, and porpoises—collectively known as cetaceans. Smell and taste are sharply reduced or absent. Toothed whales lack the brain structures responsible for processing odours altogether, while baleen whales retain only vestigial olfactory tissues of uncertain purpose. Biologists suspect that the evolutionary migration of the blowhole to the crown of the head disrupted traditional nasal pathways, though anatomical studies show some cetaceans still possess functional taste buds.",
            "B. By contrast, cetaceans' sense of touch is frequently underestimated. Trainers note that captive dolphins and whales respond eagerly to gentle stroking, and field observers record frequent skin-to-skin contact between wild mothers and calves. Tactile rubbing plays a prominent part in courtship rituals and maintaining social order within pods. One notable exception exists: captive cetaceans strongly dislike being touched near the exquisitely sensitive rim of the blowhole.",
            "C. Visual ability varies dramatically across species. Observations of a captive grey whale calf, alongside wild humpback and right whales tracking submerged boats, indicate reasonable vision both underwater and above the surface. However, because baleen whales carry their eyes on opposite sides of broad heads, their visual fields barely overlap, ruling out true stereoscopic depth perception.",
            "D. Most oceanic dolphins and porpoises enjoy stereoscopic vision angled downward and forward—ideal for pursuing schooling prey below. Freshwater river dolphins that routinely swim sideways or upside down display the opposite geometry, with upward-and-forward binocular overlap. Bottlenose dolphins demonstrate impressive clarity underwater and can track airborne flying fish or leap accurately to snatch fish from a trainer's outstretched hand, contradicting earlier laboratory claims that dolphin eyesight failed in air.",
            "E. Water clarity accounts for much of this optical diversity. Species inhabiting transparent open seas rely heavily on sight, whereas dolphins living in silt-choked rivers and seasonal floodplains have evolved far weaker eyes. The Chinese baiji and South American boutu possess markedly limited vision, and the Indian susu is virtually blind—its tiny, lensless slit eyes register little more than light intensity and direction.",
            "F. Wherever underwater visibility fades, extraordinary acoustic senses take over. Hearing, vocalisation, and echolocation represent the pinnacle of cetacean perception. Giant baleen whales generally communicate through deep, low-frequency calls—with celebrated exceptions like the intricate, haunting songs of humpbacks and the summer choruses of bowhead whales. Toothed cetaceans emit far wider, higher-frequency vocalisations and sonar clicks (though sperm whales rely chiefly on rhythmic click patterns), prompting ongoing debate over whether complex regional calls constitute whale 'culture'."
        ),
        questions = listOf(
            ReadingQuestionItem(
                id = "t24_q1", number = 1,
                groupTitle = "Questions 1–4 · Note Completion",
                groupInstruction = "Complete the notes using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Note Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Toothed whales completely lack the brain centres needed to process ________.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("odours", "odors", "smell"),
                evidenceQuote = "Toothed whales lack the brain structures responsible for processing odours altogether",
                explanation = "Paragraph A states they lack brain structures for processing odours / smell."
            ),
            ReadingQuestionItem(
                id = "t24_q2", number = 2,
                groupTitle = "Questions 1–4 · Note Completion",
                groupInstruction = "Complete the notes using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Note Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Nasal pathways were likely disrupted as the blowhole migrated to the crown of the ________.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("head"),
                evidenceQuote = "the evolutionary migration of the blowhole to the crown of the head disrupted traditional nasal pathways",
                explanation = "Paragraph A states 'the crown of the head'."
            ),
            ReadingQuestionItem(
                id = "t24_q3", number = 3,
                groupTitle = "Questions 1–4 · Note Completion",
                groupInstruction = "Complete the notes using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Note Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Despite welcoming stroking elsewhere, captive cetaceans avoid contact near the sensitive ________.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("blowhole"),
                evidenceQuote = "captive cetaceans strongly dislike being touched near the exquisitely sensitive rim of the blowhole.",
                explanation = "Paragraph B identifies the blowhole."
            ),
            ReadingQuestionItem(
                id = "t24_q4", number = 4,
                groupTitle = "Questions 1–4 · Note Completion",
                groupInstruction = "Complete the notes using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Note Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Bottlenose dolphins leaping for fish disprove early laboratory claims about weak aerial ________.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("eyesight", "vision", "dolphin eyesight"),
                evidenceQuote = "contradicting earlier laboratory claims that dolphin eyesight failed in air.",
                explanation = "Paragraph D names 'dolphin eyesight'."
            ),
            ReadingQuestionItem(
                id = "t24_q5", number = 5,
                groupTitle = "Questions 5–8 · Yes / No / Not Given",
                groupInstruction = "Do the following statements agree with the information in the passage?",
                typeLabel = "Yes / No / Not Given", strategyTag = "Detail Check",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Physical rubbing contributes to maintaining social order inside cetacean groups.",
                options = listOf("YES", "NO", "NOT GIVEN"),
                correctIndex = 0,
                evidenceQuote = "Tactile rubbing plays a prominent part in courtship rituals and maintaining social order within pods.",
                explanation = "Paragraph B confirms tactile rubbing helps maintain social order."
            ),
            ReadingQuestionItem(
                id = "t24_q6", number = 6,
                groupTitle = "Questions 5–8 · Yes / No / Not Given",
                groupInstruction = "Do the following statements agree with the information in the passage?",
                typeLabel = "Yes / No / Not Given", strategyTag = "Detail Check",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Baleen whales possess sharp stereoscopic depth perception directly ahead of their snouts.",
                options = listOf("YES", "NO", "NOT GIVEN"),
                correctIndex = 1,
                evidenceQuote = "their visual fields barely overlap, ruling out true stereoscopic depth perception.",
                explanation = "Paragraph C explicitly rules out stereoscopic depth perception in baleen whales."
            ),
            ReadingQuestionItem(
                id = "t24_q7", number = 7,
                groupTitle = "Questions 5–8 · Yes / No / Not Given",
                groupInstruction = "Do the following statements agree with the information in the passage?",
                typeLabel = "Yes / No / Not Given", strategyTag = "Detail Check",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Freshwater river dolphins typically live for around thirty years in the wild.",
                options = listOf("YES", "NO", "NOT GIVEN"),
                correctIndex = 2,
                evidenceQuote = "The Chinese baiji and South American boutu possess markedly limited vision",
                explanation = "Lifespan is never mentioned anywhere in the passage."
            ),
            ReadingQuestionItem(
                id = "t24_q8", number = 8,
                groupTitle = "Questions 5–8 · Yes / No / Not Given",
                groupInstruction = "Do the following statements agree with the information in the passage?",
                typeLabel = "Yes / No / Not Given", strategyTag = "Detail Check",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "The Chinese baiji and South American boutu have poor eyesight suited to murky water.",
                options = listOf("YES", "NO", "NOT GIVEN"),
                correctIndex = 0,
                evidenceQuote = "dolphins living in silt-choked rivers and seasonal floodplains have evolved far weaker eyes. The Chinese baiji and South American boutu possess markedly limited vision",
                explanation = "Paragraph E directly confirms their limited eyesight."
            ),
            ReadingQuestionItem(
                id = "t24_q9", number = 9,
                groupTitle = "Questions 9–12 · Matching Headings",
                groupInstruction = "Choose the most suitable heading (i–vi) for Paragraphs A, B, E, and F.",
                referenceBox = listOf(
                    "i. Diminished chemical senses after adapting to marine life",
                    "ii. The social role and limits of tactile sensitivity",
                    "iii. How muddy waterways shaped reduced river-dolphin vision",
                    "iv. Acoustic mastery and vocal diversity beneath the waves",
                    "v. Migration routes of baleen whales across oceans",
                    "vi. Why captive whales lose their hearing abilities"
                ),
                typeLabel = "Matching Headings", strategyTag = "Main Idea",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Paragraph A",
                options = listOf("i", "ii", "iii", "iv", "v", "vi"),
                correctIndex = 0,
                evidenceQuote = "Smell and taste are sharply reduced or absent.",
                explanation = "Paragraph A explains reduced smell and taste in aquatic cetaceans (heading i)."
            ),
            ReadingQuestionItem(
                id = "t24_q10", number = 10,
                groupTitle = "Questions 9–12 · Matching Headings",
                groupInstruction = "Choose the most suitable heading (i–vi) for Paragraphs A, B, E, and F.",
                typeLabel = "Matching Headings", strategyTag = "Main Idea",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Paragraph B",
                options = listOf("i", "ii", "iii", "iv", "v", "vi"),
                correctIndex = 1,
                evidenceQuote = "cetaceans' sense of touch is frequently underestimated... One notable exception exists",
                explanation = "Paragraph B covers social touch and the blowhole sensitivity exception (heading ii)."
            ),
            ReadingQuestionItem(
                id = "t24_q11", number = 11,
                groupTitle = "Questions 9–12 · Matching Headings",
                groupInstruction = "Choose the most suitable heading (i–vi) for Paragraphs A, B, E, and F.",
                typeLabel = "Matching Headings", strategyTag = "Main Idea",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Paragraph E",
                options = listOf("i", "ii", "iii", "iv", "v", "vi"),
                correctIndex = 2,
                evidenceQuote = "dolphins living in silt-choked rivers and seasonal floodplains have evolved far weaker eyes.",
                explanation = "Paragraph E links murky river habitats to minimal vision (heading iii)."
            ),
            ReadingQuestionItem(
                id = "t24_q12", number = 12,
                groupTitle = "Questions 9–12 · Matching Headings",
                groupInstruction = "Choose the most suitable heading (i–vi) for Paragraphs A, B, E, and F.",
                typeLabel = "Matching Headings", strategyTag = "Main Idea",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Paragraph F",
                options = listOf("i", "ii", "iii", "iv", "v", "vi"),
                correctIndex = 3,
                evidenceQuote = "Hearing, vocalisation, and echolocation represent the pinnacle of cetacean perception.",
                explanation = "Paragraph F focuses on cetacean hearing, calls, and echolocation (heading iv)."
            )
        )
    ),

    // TEST 25 — Adapted from "Early Childhood Education"
    AcademicReadingTest(
        number = 25,
        id = "rd_test_25_early_childhood",
        title = "The First Three Years: Home Partnerships in Early Learning",
        subtitle = "Harvard developmental findings, Missouri's home-visit pilot, and policy lessons",
        category = ReadingCategory.MIND_LANGUAGE,
        strategyFocus = "Matching Headings · Note Completion · Yes/No/NG",
        recommendedMinutes = 18,
        questionTypesPreview = "Matching Headings · Completion · Yes/No/NG",
        paragraphs = listOf(
            "A. Seeking fresh solutions to persistent educational gaps, New Zealand education spokesperson Dr Lockwood Smith toured schools and research centres across the United States and Britain to evaluate how early-childhood policies shape lifelong achievement.",
            "B. Within New Zealand, an official working-group report titled Education To Be More had already urged stronger public funding and broader childcare access. Yet despite growing consensus that early learning matters, most families still treated formal preschool as something beginning only at age three.",
            "C. Long-term developmental research challenges that delay. A thirteen-year Harvard University investigation found that by their third birthday, children already comprehend close to 1,000 everyday conversational words. Equally vital, innate curiosity can be nurtured—or blunted—powerfully during the second and third years of life, while foundational social and learning habits crystallise well before kindergarten begins.",
            "D. Across New Zealand, Britain, Australia, and the United States, children raised in lower-income households disproportionately lag behind wealthier peers upon entering primary school. In 1965, the United States launched its ambitious Head Start initiative to close that divide through centre-based preschool starting at age three. Evaluators eventually concluded that the programme fell short of its boldest hopes for two reasons: it intervened after significant developmental gaps had already widened, and it largely omitted parents from reinforcing skills at home.",
            "E. Recognising those flaws, Missouri launched a four-year pilot called Parents as Teachers that shifted focus squarely to birth-to-three development and enlisted families as primary educators. Rather than restricting enrolment to disadvantaged homes, organisers invited roughly 380 demographically varied families—encompassing single-parent, two-parent, dual-income, and stay-at-home households.",
            "F. Trained parent-educators conducted regular home visits, coaching mothers and fathers on language stimulation, motor coordination, and age-appropriate play. Educators also carried out routine hearing and vision screenings, referred potential medical issues early, hosted monthly peer discussion groups, and stocked school-based lending libraries of educational toys and books.",
            "G. When tested at age three, children from the Missouri pilot markedly outperformed matched control-group peers—scoring within the top 15 to 20 percent on verbal expression, auditory comprehension, problem-solving, and general language fluency.",
            "H. Strikingly, conventional demographic 'risk' indicators—including parental youth, limited formal schooling, or single parenthood—showed almost no negative correlation with child outcomes; youngsters from low-income families flourished equally well, and documented child abuse fell near zero. Only severe household stress that damaged the parent-child relationship consistently undermined development.",
            "I. Drawing lessons for New Zealand, Smith concluded that empowering parents during the first three years—supported by practical home visits and family-friendly workplace policies for working parents—treats early family guidance as a social necessity rather than a luxury, breaking cycles of educational disadvantage far more effectively than investing solely in ages three to five."
        ),
        questions = listOf(
            ReadingQuestionItem(
                id = "t25_q1", number = 1,
                groupTitle = "Questions 1–5 · Matching Headings",
                groupInstruction = "Choose the best heading (i–vi) for Paragraphs B, E, F, G, and H.",
                referenceBox = listOf(
                    "i. A domestic reform report alongside the habit of waiting until age three",
                    "ii. Recruiting diverse Missouri families from birth onwards",
                    "iii. Practical home visits, sensory checks, and community resources",
                    "iv. Impressive developmental test gains at age three",
                    "v. Traditional risk factors proved weak compared with family stress",
                    "vi. Why university tuition fees rose in Britain"
                ),
                typeLabel = "Matching Headings", strategyTag = "Main Idea",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Paragraph B",
                options = listOf("i", "ii", "iii", "iv", "v", "vi"),
                correctIndex = 0,
                evidenceQuote = "Education To Be More had already urged stronger public funding... most families still treated formal preschool as something beginning only at age three.",
                explanation = "Paragraph B covers the New Zealand report and the age-three enrolment norm (heading i)."
            ),
            ReadingQuestionItem(
                id = "t25_q2", number = 2,
                groupTitle = "Questions 1–5 · Matching Headings",
                groupInstruction = "Choose the best heading (i–vi) for Paragraphs B, E, F, G, and H.",
                typeLabel = "Matching Headings", strategyTag = "Main Idea",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Paragraph E",
                options = listOf("i", "ii", "iii", "iv", "v", "vi"),
                correctIndex = 1,
                evidenceQuote = "Missouri launched a four-year pilot called Parents as Teachers that shifted focus squarely to birth-to-three... invited roughly 380 demographically varied families",
                explanation = "Paragraph E describes Missouri's diverse birth-to-three pilot cohort (heading ii)."
            ),
            ReadingQuestionItem(
                id = "t25_q3", number = 3,
                groupTitle = "Questions 1–5 · Matching Headings",
                groupInstruction = "Choose the best heading (i–vi) for Paragraphs B, E, F, G, and H.",
                typeLabel = "Matching Headings", strategyTag = "Main Idea",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Paragraph F",
                options = listOf("i", "ii", "iii", "iv", "v", "vi"),
                correctIndex = 2,
                evidenceQuote = "conducted regular home visits... routine hearing and vision screenings... monthly peer discussion groups, and stocked school-based lending libraries",
                explanation = "Paragraph F details the practical home visits, screenings, and resource centres (heading iii)."
            ),
            ReadingQuestionItem(
                id = "t25_q4", number = 4,
                groupTitle = "Questions 1–5 · Matching Headings",
                groupInstruction = "Choose the best heading (i–vi) for Paragraphs B, E, F, G, and H.",
                typeLabel = "Matching Headings", strategyTag = "Main Idea",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Paragraph G",
                options = listOf("i", "ii", "iii", "iv", "v", "vi"),
                correctIndex = 3,
                evidenceQuote = "When tested at age three, children from the Missouri pilot markedly outperformed matched control-group peers",
                explanation = "Paragraph G presents the strong age-three test results (heading iv)."
            ),
            ReadingQuestionItem(
                id = "t25_q5", number = 5,
                groupTitle = "Questions 1–5 · Matching Headings",
                groupInstruction = "Choose the best heading (i–vi) for Paragraphs B, E, F, G, and H.",
                typeLabel = "Matching Headings", strategyTag = "Main Idea",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Paragraph H",
                options = listOf("i", "ii", "iii", "iv", "v", "vi"),
                correctIndex = 4,
                evidenceQuote = "conventional demographic 'risk' indicators... showed almost no negative correlation... Only severe household stress that damaged the parent-child relationship",
                explanation = "Paragraph H contrasts weak demographic risk markers with family stress (heading v)."
            ),
            ReadingQuestionItem(
                id = "t25_q6", number = 6,
                groupTitle = "Questions 6–9 · Note Completion",
                groupInstruction = "Complete the policy summary using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Note Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Dr Lockwood Smith reviewed overseas programmes to inform education reform in ________.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("New Zealand"),
                evidenceQuote = "New Zealand education spokesperson Dr Lockwood Smith toured schools and research centres",
                explanation = "Paragraphs A and I identify New Zealand."
            ),
            ReadingQuestionItem(
                id = "t25_q7", number = 7,
                groupTitle = "Questions 6–9 · Note Completion",
                groupInstruction = "Complete the policy summary using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Note Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "In Missouri, the only factor consistently hindering progress was extreme stress harming the ________.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("parent-child relationship", "parent child relationship"),
                evidenceQuote = "Only severe household stress that damaged the parent-child relationship consistently undermined development.",
                explanation = "Paragraph H specifies 'parent-child relationship'."
            ),
            ReadingQuestionItem(
                id = "t25_q8", number = 8,
                groupTitle = "Questions 6–9 · Note Completion",
                groupInstruction = "Complete the policy summary using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Note Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Smith concluded that supporting parents early should be viewed as a social ________ rather than a luxury.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("necessity"),
                evidenceQuote = "treats early family guidance as a social necessity rather than a luxury",
                explanation = "Paragraph I uses the word 'necessity'."
            ),
            ReadingQuestionItem(
                id = "t25_q9", number = 9,
                groupTitle = "Questions 6–9 · Note Completion",
                groupInstruction = "Complete the policy summary using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Note Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Family-friendly workplace arrangements are also needed to support ________ parents.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("working"),
                evidenceQuote = "supported by practical home visits and family-friendly workplace policies for working parents",
                explanation = "Paragraph I specifies 'working' parents."
            ),
            ReadingQuestionItem(
                id = "t25_q10", number = 10,
                groupTitle = "Questions 10–12 · Yes / No / Not Given",
                groupInstruction = "Do the following statements reflect the claims made in the passage?",
                typeLabel = "Yes / No / Not Given", strategyTag = "Writer's Claims",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Children in the Missouri pilot demonstrated strong language and verbal comprehension skills at age three.",
                options = listOf("YES", "NO", "NOT GIVEN"),
                correctIndex = 0,
                evidenceQuote = "scoring within the top 15 to 20 percent on verbal expression, auditory comprehension, problem-solving, and general language fluency.",
                explanation = "Paragraph G confirms top-tier verbal and language outcomes."
            ),
            ReadingQuestionItem(
                id = "t25_q11", number = 11,
                groupTitle = "Questions 10–12 · Yes / No / Not Given",
                groupInstruction = "Do the following statements reflect the claims made in the passage?",
                typeLabel = "Yes / No / Not Given", strategyTag = "Writer's Claims",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "The Missouri pilot restricted admission exclusively to low-income single-parent households.",
                options = listOf("YES", "NO", "NOT GIVEN"),
                correctIndex = 1,
                evidenceQuote = "Rather than restricting enrolment to disadvantaged homes, organisers invited roughly 380 demographically varied families",
                explanation = "Paragraph E explicitly states enrolment was open to varied family structures and incomes."
            ),
            ReadingQuestionItem(
                id = "t25_q12", number = 12,
                groupTitle = "Questions 10–12 · Yes / No / Not Given",
                groupInstruction = "Do the following statements reflect the claims made in the passage?",
                typeLabel = "Yes / No / Not Given", strategyTag = "Writer's Claims",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Daily nutritional supplements provided during home visits were the main driver of the pilot's test scores.",
                options = listOf("YES", "NO", "NOT GIVEN"),
                correctIndex = 2,
                evidenceQuote = "coaching mothers and fathers on language stimulation, motor coordination, and age-appropriate play.",
                explanation = "Nutritional supplements are never mentioned in the passage."
            )
        )
    )
)
