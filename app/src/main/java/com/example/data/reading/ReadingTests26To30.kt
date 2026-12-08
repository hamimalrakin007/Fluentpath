package com.example.data.reading

val ReadingTests26To30: List<AcademicReadingTest> = listOf(
    // TEST 26 — Adapted from "Disappearing Delta"
    AcademicReadingTest(
        number = 26,
        id = "rd_test_26_disappearing_delta",
        title = "Sediment Trapped: Ecological Pressures on the Nile Delta",
        subtitle = "Coastal erosion, irrigation silt traps, and pollution along Egypt's fertile northern rim",
        category = ReadingCategory.NATURE_ECOLOGY,
        strategyFocus = "Short Answer · Multiple Choice · Note Completion",
        recommendedMinutes = 18,
        questionTypesPreview = "Short Answer · Multiple Choice · Notes",
        paragraphs = listOf(
            "A. Along Egypt's northern Mediterranean shoreline, coastal erosion has accelerated to alarming speeds—stripping away up to 100 metres of Nile Delta land per year in the hardest-hit zones. Powerful marine currents relentlessly scour beaches that are no longer replenished by fresh riverborne soil. For decades, environmental commentary placed all the blame squarely on two monumental dams built at Aswan in southern Egypt. Over 7,000 years, the undammed Nile had built a lush 22,000-square-kilometre delta refreshed each summer by floodwaters; once the twentieth-century Aswan High Dam opened to generate hydroelectricity, expand year-round irrigation, and protect Cairo from seasonal inundation, natural silt settled upstream inside Lake Nasser.",
            "B. Yet geological fieldwork tells a subtler story. Smithsonian Institution oceanographer Daniel Jean Stanley sampled Nile water arriving at Cairo after travelling roughly 800 kilometres downstream from Aswan. He discovered that clear, sediment-hungry water released from the dam vigorously scours the riverbed and banks along the way, accumulating more than 850 grams of silt per cubic metre—roughly half its historical pre-dam load. Since almost none of this regained sediment reaches the Mediterranean Sea, it must be getting intercepted inside the delta itself.",
            "C. The bottleneck lies within more than 10,000 kilometres of sluggish irrigation canals criss-crossing the delta plains. As river water slows inside these artificial channels, suspended silt drops to the canal floor. Local farmers periodically dredge the nutrient-rich mud straight back onto surrounding fields or flush excess sediment into four shallow coastal freshwater lagoons bordering the sea.",
            "D. Compounding the loss of coastline is an escalating pollution crisis threatening Egypt's food supply. Both delta farmland and coastal lagoon fisheries now absorb industrial effluent, municipal sewage, and chemical runoff from greater Cairo's population of more than 40 million residents. Geochemist Frederic Siegel of George Washington University analysed sediment cores from Manzalah Lagoon and documented sharp spikes in mercury, lead, copper, and zinc following the High Dam's completion and the spread of cheap industrial power. Simultaneously, agricultural fertiliser runoff fuels dense mats of choking aquatic weeds inside the lagoons, suffocating native fish populations.",
            "E. International environmental bodies warn that degrading Egypt's lagoons could destabilise marine ecosystems across the eastern Mediterranean. In the near term, Stanley suggests releasing carefully timed artificial floods to flush trapped silt and pollutants seaward, while over the longer horizon Egypt will need supplementary freshwater sources such as desalination—though sparing extra water for ecological flushing in an arid, fast-growing nation remains a daunting political challenge."
        ),
        questions = listOf(
            ReadingQuestionItem(
                id = "t26_q1", number = 1,
                groupTitle = "Questions 1–4 · Short-Answer Questions",
                groupInstruction = "Answer using NO MORE THAN THREE WORDS from the passage.",
                typeLabel = "Short Answer", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Where in southern Egypt were the two giant Nile dams constructed?",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("Aswan", "at Aswan"),
                evidenceQuote = "two monumental dams built at Aswan in southern Egypt.",
                explanation = "Paragraph A identifies Aswan."
            ),
            ReadingQuestionItem(
                id = "t26_q2", number = 2,
                groupTitle = "Questions 1–4 · Short-Answer Questions",
                groupInstruction = "Answer using NO MORE THAN THREE WORDS from the passage.",
                typeLabel = "Short Answer", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "In which century did the Aswan High Dam open to generate power and control floods?",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("twentieth century", "twentieth", "20th century", "20th"),
                evidenceQuote = "once the twentieth-century Aswan High Dam opened to generate hydroelectricity",
                explanation = "Paragraph A states the twentieth century."
            ),
            ReadingQuestionItem(
                id = "t26_q3", number = 3,
                groupTitle = "Questions 1–4 · Short-Answer Questions",
                groupInstruction = "Answer using NO MORE THAN THREE WORDS from the passage.",
                typeLabel = "Short Answer", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Which Smithsonian oceanographer sampled Nile water arriving in Cairo?",
                wordLimitHint = "NO MORE THAN THREE WORDS",
                acceptedAnswers = listOf("Daniel Jean Stanley"),
                evidenceQuote = "Smithsonian Institution oceanographer Daniel Jean Stanley sampled Nile water arriving at Cairo",
                explanation = "Paragraph B names Daniel Jean Stanley."
            ),
            ReadingQuestionItem(
                id = "t26_q4", number = 4,
                groupTitle = "Questions 1–4 · Short-Answer Questions",
                groupInstruction = "Answer using NO MORE THAN THREE WORDS from the passage.",
                typeLabel = "Short Answer", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "What natural material does clear water released below Aswan pick up from the riverbed?",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("silt", "sediment"),
                evidenceQuote = "accumulating more than 850 grams of silt per cubic metre",
                explanation = "Paragraph B states the water accumulates silt / sediment."
            ),
            ReadingQuestionItem(
                id = "t26_q5", number = 5,
                groupTitle = "Questions 5–8 · Multiple Choice",
                groupInstruction = "Choose the correct letter, A, B, C, or D.",
                typeLabel = "Multiple Choice", strategyTag = "Detail Check",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "For roughly how long had the free-flowing Nile built up the delta before the High Dam?",
                options = listOf("800 years", "4,000 years", "7,000 years", "22,000 years"),
                correctIndex = 2,
                evidenceQuote = "Over 7,000 years, the undammed Nile had built a lush 22,000-square-kilometre delta",
                explanation = "Paragraph A specifies 7,000 years."
            ),
            ReadingQuestionItem(
                id = "t26_q6", number = 6,
                groupTitle = "Questions 5–8 · Multiple Choice",
                groupInstruction = "Choose the correct letter, A, B, C, or D.",
                typeLabel = "Multiple Choice", strategyTag = "Detail Check",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Who regularly removes settled silt from the slow-moving irrigation canals?",
                options = listOf(
                    "Smithsonian oceanographers",
                    "Local farmers",
                    "Mediterranean fishing crews",
                    "Dam hydroelectricity engineers"
                ),
                correctIndex = 1,
                evidenceQuote = "Local farmers periodically dredge the nutrient-rich mud straight back onto surrounding fields",
                explanation = "Paragraph C notes that local farmers dredge the mud onto fields."
            ),
            ReadingQuestionItem(
                id = "t26_q7", number = 7,
                groupTitle = "Questions 5–8 · Multiple Choice",
                groupInstruction = "Choose the correct letter, A, B, C, or D.",
                typeLabel = "Multiple Choice", strategyTag = "Detail Check",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Where did Frederic Siegel detect sharp post-dam increases in heavy metals?",
                options = listOf(
                    "Inside Lake Nasser upstream of Aswan",
                    "In Manzalah Lagoon",
                    "Along the Cairo riverbank",
                    "In deep Mediterranean trenches"
                ),
                correctIndex = 1,
                evidenceQuote = "analysed sediment cores from Manzalah Lagoon and documented sharp spikes in mercury, lead, copper, and zinc",
                explanation = "Paragraph D specifies Manzalah Lagoon."
            ),
            ReadingQuestionItem(
                id = "t26_q8", number = 8,
                groupTitle = "Questions 5–8 · Multiple Choice",
                groupInstruction = "Choose the correct letter, A, B, C, or D.",
                typeLabel = "Multiple Choice", strategyTag = "Inference",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "What short-term measure does Daniel Jean Stanley propose to push silt and toxins out to sea?",
                options = listOf(
                    "Dismantling the Aswan High Dam completely",
                    "Closing all 10,000 kilometres of irrigation canals",
                    "Releasing carefully timed artificial floods",
                    "Banning commercial fishing in coastal lagoons"
                ),
                correctIndex = 2,
                evidenceQuote = "In the near term, Stanley suggests releasing carefully timed artificial floods to flush trapped silt and pollutants seaward",
                explanation = "Paragraph E names carefully timed artificial floods as the near-term measure."
            ),
            ReadingQuestionItem(
                id = "t26_q9", number = 9,
                groupTitle = "Questions 9–12 · Note Completion",
                groupInstruction = "Complete the ecological summary using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Note Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Over 10,000 km of slow irrigation canals lace across the ________, trapping river silt.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("delta plains", "delta"),
                evidenceQuote = "more than 10,000 kilometres of sluggish irrigation canals criss-crossing the delta plains.",
                explanation = "Paragraph C names the 'delta plains'."
            ),
            ReadingQuestionItem(
                id = "t26_q10", number = 10,
                groupTitle = "Questions 9–12 · Note Completion",
                groupInstruction = "Complete the ecological summary using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Note Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Excess canal mud is frequently flushed into four shallow coastal freshwater ________.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("lagoons"),
                evidenceQuote = "flush excess sediment into four shallow coastal freshwater lagoons bordering the sea.",
                explanation = "Paragraph C specifies 'lagoons'."
            ),
            ReadingQuestionItem(
                id = "t26_q11", number = 11,
                groupTitle = "Questions 9–12 · Note Completion",
                groupInstruction = "Complete the ecological summary using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Note Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Alongside lead, copper, and zinc, Manzalah Lagoon sediments show rising levels of ________.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("mercury"),
                evidenceQuote = "sharp spikes in mercury, lead, copper, and zinc",
                explanation = "Paragraph D lists mercury first among the four heavy metals."
            ),
            ReadingQuestionItem(
                id = "t26_q12", number = 12,
                groupTitle = "Questions 9–12 · Note Completion",
                groupInstruction = "Complete the ecological summary using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Note Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Dense aquatic weeds choking lagoon fisheries are fuelled by ________ fertiliser runoff.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("agricultural"),
                evidenceQuote = "Simultaneously, agricultural fertiliser runoff fuels dense mats of choking aquatic weeds",
                explanation = "Paragraph D specifies 'agricultural' fertiliser runoff."
            )
        )
    ),

    // TEST 27 — Adapted from "Henry Moore"
    AcademicReadingTest(
        number = 27,
        id = "rd_test_27_henry_moore",
        title = "Carving Modern Form: The Artistic Evolution of Henry Moore",
        subtitle = "From Castleford classrooms and museum casts to monumental bronze abstraction",
        category = ReadingCategory.HISTORY_CULTURE,
        strategyFocus = "Yes/No/NG · Note Completion · Multiple Choice",
        recommendedMinutes = 18,
        questionTypesPreview = "Yes/No/NG · Note Completion · Multiple Choice",
        paragraphs = listOf(
            "A. Widely celebrated as Britain's foremost twentieth-century sculptor, Henry Moore was born in Castleford, near Leeds, as the seventh child of Raymond Moore and Mary Baker. Attending Castleford Grammar School between 1909 and 1915, he discovered an intense passion for visual art under the encouragement of his art teacher, Alice Gostick. Although Moore already longed to sculpt, he dutifully trained as a schoolteacher to honour his father's wishes before serving in France during the First World War in 1917.",
            "B. Demobilised after the war, Moore spent two formative years at Leeds School of Art. Because the institution initially lacked a sculpture instructor, his first year consisted entirely of drawing; only in his second year did a sculpture tutor arrive. His talent soon earned a scholarship to London's Royal College of Art in September 1921. Frequent visits to London galleries—above all the British Museum—introduced him to ancient Egyptian and African carvings, pulling his artistic imagination decisively away from polished European classical conventions.",
            "C. While travelling in France in 1925, Moore encountered a plaster cast of a striking Mayan stone rain-spirit figure at the Trocadero Museum in Paris. The reclining male form—knees drawn upward and head turned sharply to one side—appeared utterly unlike anything he had seen before, sparking his lifelong fascination with stone reclining figures, mother-and-child compositions, and carved masks. Appointed sculpture instructor at the Royal College in 1926, he joined the avant-garde collective Unit One in 1933 to champion modern art and architecture across Britain.",
            "D. As Moore ventured boldly into abstraction, his 1931 solo exhibition at London's Leicester Galleries delighted fellow sculptors yet triggered scathing reviews from conservative critics. Facing institutional friction, he resigned from the Royal College of Art and founded the sculpture department at Chelsea School of Art. Inspired by Pablo Picasso during the 1930s, he increasingly distorted or abandoned literal human anatomy in favour of organic curves and hollow spaces.",
            "E. When Second World War shortages of stone and metal halted large-scale carving in 1940, Moore moved to a farmhouse twenty miles north of London and created poignant drawings of Londoners sheltering in underground stations, returning to Castleford in 1942 to sketch coal miners at work. In 1944, a commission from the town of Harlow for a family group launched a new commercial era: casting sculptures in limited bronze editions of seven to nine pieces allowed Moore to sell to international collectors and finance monumental public works. Following a 1951 journey to Greece, angular bronze standing figures and stark warrior forms confirmed his restless originality—a legacy now safeguarded by the Henry Moore Foundation."
        ),
        questions = listOf(
            ReadingQuestionItem(
                id = "t27_q1", number = 1,
                groupTitle = "Questions 1–5 · Yes / No / Not Given",
                groupInstruction = "Do the following statements agree with the information in the passage?",
                typeLabel = "Yes / No / Not Given", strategyTag = "Detail Check",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Immediately after leaving Castleford Grammar School, Moore defied his father and enrolled in sculpture school.",
                options = listOf("YES", "NO", "NOT GIVEN"),
                correctIndex = 1,
                evidenceQuote = "he dutifully trained as a schoolteacher to honour his father's wishes before serving in France",
                explanation = "Paragraph A states he trained as a schoolteacher to satisfy his father."
            ),
            ReadingQuestionItem(
                id = "t27_q2", number = 2,
                groupTitle = "Questions 1–5 · Yes / No / Not Given",
                groupInstruction = "Do the following statements agree with the information in the passage?",
                typeLabel = "Yes / No / Not Given", strategyTag = "Detail Check",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Moore studied sculpture throughout his first year at Leeds School of Art.",
                options = listOf("YES", "NO", "NOT GIVEN"),
                correctIndex = 1,
                evidenceQuote = "his first year consisted entirely of drawing; only in his second year did a sculpture tutor arrive.",
                explanation = "Paragraph B states his first year consisted entirely of drawing."
            ),
            ReadingQuestionItem(
                id = "t27_q3", number = 3,
                groupTitle = "Questions 1–5 · Yes / No / Not Given",
                groupInstruction = "Do the following statements agree with the information in the passage?",
                typeLabel = "Yes / No / Not Given", strategyTag = "Detail Check",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "The Mayan rain-spirit plaster cast in Paris was already hugely popular with French museum visitors.",
                options = listOf("YES", "NO", "NOT GIVEN"),
                correctIndex = 2,
                evidenceQuote = "Moore encountered a plaster cast of a striking Mayan stone rain-spirit figure at the Trocadero Museum in Paris.",
                explanation = "The cast's popularity among general museum visitors is never mentioned."
            ),
            ReadingQuestionItem(
                id = "t27_q4", number = 4,
                groupTitle = "Questions 1–5 · Yes / No / Not Given",
                groupInstruction = "Do the following statements agree with the information in the passage?",
                typeLabel = "Yes / No / Not Given", strategyTag = "Detail Check",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Moore felt the Mayan reclining figure closely resembled traditional European sculptures.",
                options = listOf("YES", "NO", "NOT GIVEN"),
                correctIndex = 1,
                evidenceQuote = "The reclining male form—knees drawn upward and head turned sharply to one side—appeared utterly unlike anything he had seen before",
                explanation = "Paragraph C explicitly says it appeared utterly unlike anything he had seen before."
            ),
            ReadingQuestionItem(
                id = "t27_q5", number = 5,
                groupTitle = "Questions 1–5 · Yes / No / Not Given",
                groupInstruction = "Do the following statements agree with the information in the passage?",
                typeLabel = "Yes / No / Not Given", strategyTag = "Detail Check",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Unit One was formed to promote modern art and architecture in Britain.",
                options = listOf("YES", "NO", "NOT GIVEN"),
                correctIndex = 0,
                evidenceQuote = "he joined the avant-garde collective Unit One in 1933 to champion modern art and architecture across Britain.",
                explanation = "Paragraph C confirms Unit One's mission."
            ),
            ReadingQuestionItem(
                id = "t27_q6", number = 6,
                groupTitle = "Questions 6–9 · Note Completion",
                groupInstruction = "Complete the career notes using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Note Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "After hostile reviews of his abstract exhibition, Moore ________ from the Royal College of Art.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("resigned"),
                evidenceQuote = "Facing institutional friction, he resigned from the Royal College of Art",
                explanation = "Paragraph D states he 'resigned'."
            ),
            ReadingQuestionItem(
                id = "t27_q7", number = 7,
                groupTitle = "Questions 6–9 · Note Completion",
                groupInstruction = "Complete the career notes using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Note Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "In 1940, wartime shortages of ________ and metal paused large-scale sculpture.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("stone"),
                evidenceQuote = "When Second World War shortages of stone and metal halted large-scale carving in 1940",
                explanation = "Paragraph E names 'stone' and metal."
            ),
            ReadingQuestionItem(
                id = "t27_q8", number = 8,
                groupTitle = "Questions 6–9 · Note Completion",
                groupInstruction = "Complete the career notes using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Note Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Returning to Castleford in 1942, Moore produced drawings of ________ at work.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("coal miners", "miners"),
                evidenceQuote = "returning to Castleford in 1942 to sketch coal miners at work.",
                explanation = "Paragraph E cites 'coal miners'."
            ),
            ReadingQuestionItem(
                id = "t27_q9", number = 9,
                groupTitle = "Questions 6–9 · Note Completion",
                groupInstruction = "Complete the career notes using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Note Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Selling limited bronze editions to international ________ enabled Moore to fund monumental public sculptures.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("collectors"),
                evidenceQuote = "allowed Moore to sell to international collectors and finance monumental public works.",
                explanation = "Paragraph E states 'international collectors'."
            ),
            ReadingQuestionItem(
                id = "t27_q10", number = 10,
                groupTitle = "Questions 10–12 · Multiple Choice",
                groupInstruction = "Choose the correct letter, A, B, C, or D.",
                typeLabel = "Multiple Choice", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Where did Moore begin studying on a scholarship in September 1921?",
                options = listOf(
                    "Leeds School of Art",
                    "Royal College of Art",
                    "Chelsea School of Art",
                    "Trocadero Museum"
                ),
                correctIndex = 1,
                evidenceQuote = "His talent soon earned a scholarship to London's Royal College of Art in September 1921.",
                explanation = "Paragraph B names London's Royal College of Art."
            ),
            ReadingQuestionItem(
                id = "t27_q11", number = 11,
                groupTitle = "Questions 10–12 · Multiple Choice",
                groupInstruction = "Choose the correct letter, A, B, C, or D.",
                typeLabel = "Multiple Choice", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Which 1944 commission marked Moore's shift toward casting limited bronze editions?",
                options = listOf(
                    "A stone rain-spirit for Paris",
                    "A family group for the town of Harlow",
                    "Underground shelter murals for London",
                    "Greek warrior statues for Castleford"
                ),
                correctIndex = 1,
                evidenceQuote = "In 1944, a commission from the town of Harlow for a family group launched a new commercial era: casting sculptures in limited bronze editions",
                explanation = "Paragraph E specifies the Harlow family group commission."
            ),
            ReadingQuestionItem(
                id = "t27_q12", number = 12,
                groupTitle = "Questions 10–12 · Multiple Choice",
                groupInstruction = "Choose the correct letter, A, B, C, or D.",
                typeLabel = "Multiple Choice", strategyTag = "Detail Check",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "What style characterised Moore's 1950s works following his visit to Greece?",
                options = listOf(
                    "Classical marble portraits of British monarchs",
                    "Angular bronze standing figures and stark warrior forms",
                    "Miniature clay masks inspired by Alice Gostick",
                    "Charcoal sketches of industrial factories"
                ),
                correctIndex = 1,
                evidenceQuote = "Following a 1951 journey to Greece, angular bronze standing figures and stark warrior forms confirmed his restless originality",
                explanation = "Paragraph E describes his angular bronze standing figures and warrior forms."
            )
        )
    ),

    // TEST 28 — Adapted from "Effects of Noise" (includes embedded Data Table!)
    AcademicReadingTest(
        number = 28,
        id = "rd_test_28_effects_of_noise",
        title = "Predictability and Control: Psychological Impacts of Urban Noise",
        subtitle = "Adaptation limits, proofreading after-effects, and chronic exposure near airports",
        category = ReadingCategory.MIND_LANGUAGE,
        strategyFocus = "Paragraph Match · Sentence Endings · Data Table",
        recommendedMinutes = 18,
        questionTypesPreview = "Paragraph Match · Sentence Endings · Table",
        paragraphs = listOf(
            "A. In general, human beings adapt with remarkable speed to modest or brief bouts of background noise. In a classic laboratory investigation by David Glass and Jerome Singer (1972), volunteers exposed to loud bursts of sound showed an initial spike in physical arousal, yet within roughly four minutes their physiological stress markers and problem-solving speed returned to match those of participants working in silence.",
            "B. That rapid adaptation, however, collapses when attention must be divided across simultaneous demands. Donald Broadbent (1957) demonstrated that loud noise significantly degrades accuracy when operators monitor three separate instrument dials at once—an experimental analogue of air-traffic controllers or pilots managing complex cockpits. Likewise, Jay Finkelman and David Glass (1970) found that unpredictable noise did not impair steering a moving line on its own, yet markedly disrupted performance the moment participants also had to recite numbers aloud while tracking.",
            "C. More decisive than sheer decibel level is whether a sound pattern can be anticipated. Glass and Singer systematically contrasted loud and soft noise bursts delivered either at regular, predictable one-minute intervals or on erratic, unpredictable schedules to determine which dimension imposed the heavier cognitive toll.",
            "D. Surprisingly, participants rated predictable and unpredictable bursts equally irritating while the sound was playing, and proofreading speed during the exposure barely diverged. The real divergence surfaced immediately afterward (see Table 1 below): volunteers who had endured unpredictable noise committed far more proofreading errors once silence returned. Strikingly, even soft unpredictable noise produced a higher post-noise error rate than loud predictable noise.",
            "E. Closely allied to predictability is perceived personal control. In a companion experiment, Glass and Singer gave one group of volunteers a simple button capable of switching the irritating noise off, while asking them to leave it on unless unbearable. Merely believing they possessed an escape switch dramatically slashed performance after-effects—even though not a single participant ever pressed the button.",
            "F. While brief laboratory noise produces fleeting after-effects, chronic everyday exposure inflicts enduring developmental costs. Sheldon Cohen and colleagues (1980) compared elementary schoolchildren attending classrooms beneath busy Los Angeles International Airport flight paths against demographically matched pupils in quiet neighbourhoods. Airport-zone pupils exhibited elevated blood pressure, weaker puzzle persistence, and heightened distractibility—with zero sign of adaptation: the longer children stayed at the noisy school, the deeper the deficit grew. A one-year follow-up study (Cohen et al., 1981) revealed that even students transferred to quieter schools continued displaying elevated distractibility."
        ),
        dataTable = ReadingDataTable(
            caption = "Table 1 · Proofreading Errors After Noise Exposure (Glass & Singer, 1972)",
            headers = listOf("Noise Intensity", "Unpredictable", "Predictable", "Average"),
            rows = listOf(
                listOf("Loud", "40.1", "31.8", "35.9"),
                listOf("Soft", "36.7", "27.4", "32.1"),
                listOf("Average", "38.4", "29.6", "—")
            )
        ),
        questions = listOf(
            ReadingQuestionItem(
                id = "t28_q1", number = 1,
                groupTitle = "Questions 1–6 · Matching Paragraph Information",
                groupInstruction = "Which paragraph (A–F) contains the following information?",
                typeLabel = "Paragraph Matching", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Evidence that believing one can stop a noise reduces harm even when the switch is never touched.",
                options = listOf("A", "B", "C", "D", "E", "F"),
                correctIndex = 4,
                evidenceQuote = "Merely believing they possessed an escape switch dramatically slashed performance after-effects—even though not a single participant ever pressed the button.",
                explanation = "Paragraph E presents the perceived-control switch experiment."
            ),
            ReadingQuestionItem(
                id = "t28_q2", number = 2,
                groupTitle = "Questions 1–6 · Matching Paragraph Information",
                groupInstruction = "Which paragraph (A–F) contains the following information?",
                typeLabel = "Paragraph Matching", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Proof that volunteers recover physiological calm within four minutes of routine laboratory bursts.",
                options = listOf("A", "B", "C", "D", "E", "F"),
                correctIndex = 0,
                evidenceQuote = "within roughly four minutes their physiological stress markers and problem-solving speed returned to match those of participants working in silence.",
                explanation = "Paragraph A reports the four-minute physiological adaptation."
            ),
            ReadingQuestionItem(
                id = "t28_q3", number = 3,
                groupTitle = "Questions 1–6 · Matching Paragraph Information",
                groupInstruction = "Which paragraph (A–F) contains the following information?",
                typeLabel = "Paragraph Matching", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Long-term findings linking airport flight-path noise to elevated blood pressure in primary students.",
                options = listOf("A", "B", "C", "D", "E", "F"),
                correctIndex = 5,
                evidenceQuote = "Airport-zone pupils exhibited elevated blood pressure, weaker puzzle persistence, and heightened distractibility",
                explanation = "Paragraph F details Cohen et al.'s Los Angeles airport school study."
            ),
            ReadingQuestionItem(
                id = "t28_q4", number = 4,
                groupTitle = "Questions 1–6 · Matching Paragraph Information",
                groupInstruction = "Which paragraph (A–F) contains the following information?",
                typeLabel = "Paragraph Matching", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "A comparison showing how noise harms multitasking tasks similar to flying an aircraft.",
                options = listOf("A", "B", "C", "D", "E", "F"),
                correctIndex = 1,
                evidenceQuote = "operators monitor three separate instrument dials at once—an experimental analogue of air-traffic controllers or pilots",
                explanation = "Paragraph B summarises Broadbent (1957) and Finkelman & Glass (1970)."
            ),
            ReadingQuestionItem(
                id = "t28_q5", number = 5,
                groupTitle = "Questions 1–6 · Matching Paragraph Information",
                groupInstruction = "Which paragraph (A–F) contains the following information?",
                typeLabel = "Paragraph Matching", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Data showing soft erratic bursts caused more post-test errors than loud regular bursts.",
                options = listOf("A", "B", "C", "D", "E", "F"),
                correctIndex = 3,
                evidenceQuote = "even soft unpredictable noise produced a higher post-noise error rate than loud predictable noise.",
                explanation = "Paragraph D (and Table 1: 36.7 vs 31.8) highlights this exact comparison."
            ),
            ReadingQuestionItem(
                id = "t28_q6", number = 6,
                groupTitle = "Questions 1–6 · Matching Paragraph Information",
                groupInstruction = "Which paragraph (A–F) contains the following information?",
                typeLabel = "Paragraph Matching", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "An explanation of the experimental design contrasting one-minute regular bursts with irregular timings.",
                options = listOf("A", "B", "C", "D", "E", "F"),
                correctIndex = 2,
                evidenceQuote = "contrasted loud and soft noise bursts delivered either at regular, predictable one-minute intervals or on erratic, unpredictable schedules",
                explanation = "Paragraph C outlines Glass and Singer's predictability design."
            ),
            ReadingQuestionItem(
                id = "t28_q7", number = 7,
                groupTitle = "Questions 7–12 · Matching Sentence Endings",
                groupInstruction = "Complete each sentence with the correct ending, A–F (referring to the text and Table 1).",
                referenceBox = listOf(
                    "A. impaired performance only once volunteers added number recitation to tracking.",
                    "B. produced an average of 38.4 proofreading errors across loud and soft trials.",
                    "C. resulted in 27.4 proofreading errors—the lowest error rate in Table 1.",
                    "D. showed no reduction in distractibility even a year after moving to quieter schools.",
                    "E. were rated equally annoying during exposure despite divergent after-effects.",
                    "F. worsened steadily the longer children remained enrolled near flight paths."
                ),
                typeLabel = "Sentence Endings", strategyTag = "Data & Paraphrase",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "In Finkelman and Glass's 1970 study, unpredictable noise...",
                options = listOf("A", "B", "C", "D", "E", "F"),
                correctIndex = 0,
                evidenceQuote = "unpredictable noise did not impair steering a moving line on its own, yet markedly disrupted performance the moment participants also had to recite numbers aloud",
                explanation = "Matches ending A (Paragraph B)."
            ),
            ReadingQuestionItem(
                id = "t28_q8", number = 8,
                groupTitle = "Questions 7–12 · Matching Sentence Endings",
                groupInstruction = "Complete each sentence with the correct ending, A–F.",
                typeLabel = "Sentence Endings", strategyTag = "Data & Paraphrase",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "According to Table 1, unpredictable noise overall...",
                options = listOf("A", "B", "C", "D", "E", "F"),
                correctIndex = 1,
                evidenceQuote = "Table 1: Unpredictable Average = 38.4",
                explanation = "Matches ending B directly from Table 1."
            ),
            ReadingQuestionItem(
                id = "t28_q9", number = 9,
                groupTitle = "Questions 7–12 · Matching Sentence Endings",
                groupInstruction = "Complete each sentence with the correct ending, A–F.",
                typeLabel = "Sentence Endings", strategyTag = "Data & Paraphrase",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Soft predictable noise in Table 1...",
                options = listOf("A", "B", "C", "D", "E", "F"),
                correctIndex = 2,
                evidenceQuote = "Table 1: Soft + Predictable = 27.4",
                explanation = "Matches ending C directly from Table 1."
            ),
            ReadingQuestionItem(
                id = "t28_q10", number = 10,
                groupTitle = "Questions 7–12 · Matching Sentence Endings",
                groupInstruction = "Complete each sentence with the correct ending, A–F.",
                typeLabel = "Sentence Endings", strategyTag = "Data & Paraphrase",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Predictable and unpredictable bursts in Glass and Singer's test...",
                options = listOf("A", "B", "C", "D", "E", "F"),
                correctIndex = 4,
                evidenceQuote = "participants rated predictable and unpredictable bursts equally irritating while the sound was playing... The real divergence surfaced immediately afterward",
                explanation = "Matches ending E (Paragraph D)."
            ),
            ReadingQuestionItem(
                id = "t28_q11", number = 11,
                groupTitle = "Questions 7–12 · Matching Sentence Endings",
                groupInstruction = "Complete each sentence with the correct ending, A–F.",
                typeLabel = "Sentence Endings", strategyTag = "Data & Paraphrase",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Unlike short laboratory sessions, chronic airport noise effects...",
                options = listOf("A", "B", "C", "D", "E", "F"),
                correctIndex = 5,
                evidenceQuote = "with zero sign of adaptation: the longer children stayed at the noisy school, the deeper the deficit grew.",
                explanation = "Matches ending F (Paragraph F)."
            ),
            ReadingQuestionItem(
                id = "t28_q12", number = 12,
                groupTitle = "Questions 7–12 · Matching Sentence Endings",
                groupInstruction = "Complete each sentence with the correct ending, A–F.",
                typeLabel = "Sentence Endings", strategyTag = "Data & Paraphrase",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "In Cohen et al.'s 1981 follow-up, transferred pupils...",
                options = listOf("A", "B", "C", "D", "E", "F"),
                correctIndex = 3,
                evidenceQuote = "A one-year follow-up study (Cohen et al., 1981) revealed that even students transferred to quieter schools continued displaying elevated distractibility.",
                explanation = "Matches ending D (Paragraph F)."
            )
        )
    ),

    // TEST 29 — Adapted from "Biological Control of Pests"
    AcademicReadingTest(
        number = 29,
        id = "rd_test_29_biological_control",
        title = "Beyond the Chemical Treadmill: Natural Pest Management",
        subtitle = "Pesticide resistance, global predator clearinghouses, and ecological triumphs",
        category = ReadingCategory.NATURE_ECOLOGY,
        strategyFocus = "Matching Headings · Sentence Completion · Multiple Choice",
        recommendedMinutes = 18,
        questionTypesPreview = "Matching Headings · Completion · Multiple Choice",
        paragraphs = listOf(
            "A. Indiscriminate reliance on synthetic pesticides has backfired across global agriculture, endangering ecosystems and human health while breeding chemical-resistant super-pests. Surveys by the Food and Agriculture Organization (FAO) have documented more than 300 agricultural pest species capable of shrugging off broad-spectrum chemicals, alongside over 100 disease-carrying insect species immune to standard insecticides.",
            "B. Worse still, heavy spraying eradicates beneficial natural predators right alongside target pests, locking growers into what ecologists dub the 'treadmill syndrome': genetically resilient survivors multiply unchecked in predator-free fields, compelling farmers to apply ever stronger and more frequent chemical doses.",
            "C. Central American cotton estates during the mid-twentieth century offer a textbook warning. In the 1940s, growers sprayed insecticides roughly eight times per year. By the mid-1950s, three newly resistant pest strains had emerged, forcing farmers to spray 28 times every growing season.",
            "D. By the mid-1960s, four additional resistant strains had joined the outbreak, driving spraying up to an astonishing 70 applications per season and swallowing half of all cotton production budgets.",
            "E. Health risks compound the economic toll. Hundreds of commercial pesticides entered markets with inadequate toxicity testing and have since been linked to cancer, genetic mutations, and organ damage—prompting the US Natural Resources Defense Council to flag compounds such as DDT among the most hazardous agricultural chemicals ever deployed.",
            "F. Against this grim backdrop, biological control—enlisting living natural enemies to curb pests—has gained urgent momentum. Unlike synthetic sprays, well-chosen biological agents are inexpensive, non-polluting, self-dispersing across fields, and self-sustaining over generations with minimal toxic side effects.",
            "G. A cornerstone of this global effort is the Commonwealth Institute of Biological Control (CIBC), headquartered in Bangalore with field stations worldwide. Operating as a non-profit scientific clearinghouse, CIBC identifies, breeds, and rigorously screens natural predators before clearing biological shipments across borders.",
            "H. CIBC's portfolio spans continents: it introduced a Mexican seed-feeding weevil to suppress invasive Parthenium weed in India and Australia, and breeds parasitic insects to check fruit-tree scale pests across India and the United States. In Hyderabad, the Regional Research Laboratory (RRL)—backed by CIBC—trialled an Argentinian weevil against choking water hyacinth; lead researcher Kaiser Jamil reported that the insect spares food crops entirely while just two adult weevils can destroy a weed cluster within four to five days.",
            "I. Real-world victories reinforce the promise of ecological control. During the late 1960s, Sri Lankan coconut plantations ravaged by leaf-mining hispid beetles were rescued by a tiny larval parasite imported from Singapore. In the United States, an Indian natural predator named Neodumetia sangawani curbed destructive Rhodes grass scale. And in southern India, Kerala Agricultural University deployed the Brazilian beetle Neochetina bruchi to clear a 12-kilometre canal clogged by Salvinia molesta—locally nicknamed 'African Payal'—an invasive water fern that had smothered more than 30,000 hectares of Kerala rice paddies."
        ),
        questions = listOf(
            ReadingQuestionItem(
                id = "t29_q1", number = 1,
                groupTitle = "Questions 1–5 · Matching Headings",
                groupInstruction = "Choose the best heading (i–vi) for Paragraphs C, E, G, H, and I.",
                referenceBox = listOf(
                    "i. Escalating cotton spraying as resistant strains multiplied",
                    "ii. Severe health dangers of inadequately tested chemical sprays",
                    "iii. A global non-profit hub screening and supplying natural predators",
                    "iv. Targeted insect deployments against weeds and fruit-tree pests",
                    "v. Landmark international rescues from Sri Lanka to Kerala",
                    "vi. Why synthetic fertilisers replaced organic compost"
                ),
                typeLabel = "Matching Headings", strategyTag = "Main Idea",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Paragraph C",
                options = listOf("i", "ii", "iii", "iv", "v", "vi"),
                correctIndex = 0,
                evidenceQuote = "In the 1940s, growers sprayed insecticides roughly eight times per year. By the mid-1950s, three newly resistant pest strains had emerged, forcing farmers to spray 28 times",
                explanation = "Paragraph C tracks escalating Central American cotton spraying (heading i)."
            ),
            ReadingQuestionItem(
                id = "t29_q2", number = 2,
                groupTitle = "Questions 1–5 · Matching Headings",
                groupInstruction = "Choose the best heading (i–vi) for Paragraphs C, E, G, H, and I.",
                typeLabel = "Matching Headings", strategyTag = "Main Idea",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Paragraph E",
                options = listOf("i", "ii", "iii", "iv", "v", "vi"),
                correctIndex = 1,
                evidenceQuote = "inadequate toxicity testing and have since been linked to cancer, genetic mutations, and organ damage",
                explanation = "Paragraph E addresses health hazards and DDT warnings (heading ii)."
            ),
            ReadingQuestionItem(
                id = "t29_q3", number = 3,
                groupTitle = "Questions 1–5 · Matching Headings",
                groupInstruction = "Choose the best heading (i–vi) for Paragraphs C, E, G, H, and I.",
                typeLabel = "Matching Headings", strategyTag = "Main Idea",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Paragraph G",
                options = listOf("i", "ii", "iii", "iv", "v", "vi"),
                correctIndex = 2,
                evidenceQuote = "Operating as a non-profit scientific clearinghouse, CIBC identifies, breeds, and rigorously screens natural predators",
                explanation = "Paragraph G profiles CIBC's role as an international clearinghouse (heading iii)."
            ),
            ReadingQuestionItem(
                id = "t29_q4", number = 4,
                groupTitle = "Questions 1–5 · Matching Headings",
                groupInstruction = "Choose the best heading (i–vi) for Paragraphs C, E, G, H, and I.",
                typeLabel = "Matching Headings", strategyTag = "Main Idea",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Paragraph H",
                options = listOf("i", "ii", "iii", "iv", "v", "vi"),
                correctIndex = 3,
                evidenceQuote = "introduced a Mexican seed-feeding weevil... parasitic insects to check fruit-tree scale pests... trialled an Argentinian weevil against choking water hyacinth",
                explanation = "Paragraph H describes specific insect trials against weeds and orchard pests (heading iv)."
            ),
            ReadingQuestionItem(
                id = "t29_q5", number = 5,
                groupTitle = "Questions 1–5 · Matching Headings",
                groupInstruction = "Choose the best heading (i–vi) for Paragraphs C, E, G, H, and I.",
                typeLabel = "Matching Headings", strategyTag = "Main Idea",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Paragraph I",
                options = listOf("i", "ii", "iii", "iv", "v", "vi"),
                correctIndex = 4,
                evidenceQuote = "Sri Lankan coconut plantations... In the United States... And in southern India, Kerala Agricultural University",
                explanation = "Paragraph I showcases international biological control successes (heading v)."
            ),
            ReadingQuestionItem(
                id = "t29_q6", number = 6,
                groupTitle = "Questions 6–9 · Sentence Completion",
                groupInstruction = "Complete each sentence using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Sentence Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Killing beneficial predators alongside pests traps farmers inside the ________.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("treadmill syndrome"),
                evidenceQuote = "locking growers into what ecologists dub the 'treadmill syndrome'",
                explanation = "Paragraph B names the 'treadmill syndrome'."
            ),
            ReadingQuestionItem(
                id = "t29_q7", number = 7,
                groupTitle = "Questions 6–9 · Sentence Completion",
                groupInstruction = "Complete each sentence using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Sentence Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Well-chosen biological control agents are non-polluting, inexpensive, self-sustaining, and ________ across fields.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("self-dispersing", "self dispersing"),
                evidenceQuote = "inexpensive, non-polluting, self-dispersing across fields, and self-sustaining over generations",
                explanation = "Paragraph F uses 'self-dispersing'."
            ),
            ReadingQuestionItem(
                id = "t29_q8", number = 8,
                groupTitle = "Questions 6–9 · Sentence Completion",
                groupInstruction = "Complete each sentence using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Sentence Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Researchers in Hyderabad tested an ________ that destroys water hyacinth without harming food crops.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("Argentinian weevil"),
                evidenceQuote = "trialled an Argentinian weevil against choking water hyacinth; lead researcher Kaiser Jamil reported that the insect spares food crops",
                explanation = "Paragraph H names the 'Argentinian weevil'."
            ),
            ReadingQuestionItem(
                id = "t29_q9", number = 9,
                groupTitle = "Questions 6–9 · Sentence Completion",
                groupInstruction = "Complete each sentence using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Sentence Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "An Indian predator species called ________ brought Rhodes grass scale under control in the United States.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("Neodumetia sangawani"),
                evidenceQuote = "an Indian natural predator named Neodumetia sangawani curbed destructive Rhodes grass scale.",
                explanation = "Paragraph I identifies 'Neodumetia sangawani'."
            ),
            ReadingQuestionItem(
                id = "t29_q10", number = 10,
                groupTitle = "Questions 10–12 · Multiple Choice",
                groupInstruction = "Choose the correct letter, A, B, C, or D.",
                typeLabel = "Multiple Choice", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "By what local nickname was the invasive fern Salvinia molesta known in Kerala?",
                options = listOf("Parthenium weed", "African Payal", "Water hyacinth", "Rhodes scale"),
                correctIndex = 1,
                evidenceQuote = "Salvinia molesta—locally nicknamed 'African Payal'",
                explanation = "Paragraph I gives the local nickname 'African Payal'."
            ),
            ReadingQuestionItem(
                id = "t29_q11", number = 11,
                groupTitle = "Questions 10–12 · Multiple Choice",
                groupInstruction = "Choose the correct letter, A, B, C, or D.",
                typeLabel = "Multiple Choice", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Which biological agent cleared a 12-kilometre weed-choked canal in Kerala?",
                options = listOf(
                    "A larval parasite from Singapore",
                    "A Mexican seed-feeding weevil",
                    "The Brazilian beetle Neochetina bruchi",
                    "The Indian predator Neodumetia sangawani"
                ),
                correctIndex = 2,
                evidenceQuote = "Kerala Agricultural University deployed the Brazilian beetle Neochetina bruchi to clear a 12-kilometre canal",
                explanation = "Paragraph I credits Neochetina bruchi."
            ),
            ReadingQuestionItem(
                id = "t29_q12", number = 12,
                groupTitle = "Questions 10–12 · Multiple Choice",
                groupInstruction = "Choose the correct letter, A, B, C, or D.",
                typeLabel = "Multiple Choice", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "During which decade did Central American cotton growers spray insecticides roughly eight times per year?",
                options = listOf("1940s", "1950s", "1960s", "1970s"),
                correctIndex = 0,
                evidenceQuote = "In the 1940s, growers sprayed insecticides roughly eight times per year.",
                explanation = "Paragraph C specifies the 1940s."
            )
        )
    ),

    // TEST 30 — Adapted from "Flying Tortoises"
    AcademicReadingTest(
        number = 30,
        id = "rd_test_30_flying_tortoises",
        title = "Airborne Rescue: Restoring Giant Tortoises to Sierra Negra",
        subtitle = "Captive breeding, maritime exploitation, and a helicopter airlift over Isabela Island",
        category = ReadingCategory.NATURE_ECOLOGY,
        strategyFocus = "Multiple Choice · Note Completion · One-Word Completion",
        recommendedMinutes = 18,
        questionTypesPreview = "Multiple Choice · Notes · One-Word Fill",
        paragraphs = listOf(
            "A. Across Isabela Island in the Galapagos archipelago, rugged volcanic plains carpeted in spiny cacti separate the misty interior from the Pacific Ocean. Five towering volcanoes punctuate the island, yet lush upland vegetation clings mainly to the fertile flanks of Sierra Negra. Roughly five million years after the volcanic islands rose from the sea, ancestral tortoises drifted over from mainland South America on ocean currents. Free from large land predators, they diversified across separate islands into at least 14 distinct subspecies—some exceeding 400 kilograms, stretching 1.8 metres in length, and living past a century.",
            "B. Before humans arrived, millions of giant tortoises roamed the archipelago. That sanctuary shattered in the seventeenth century when passing pirates began harvesting them for provisions. Exploitation intensified sharply during the 1790s as whaling fleets discovered that immobile tortoises could survive for months inside ship holds without food or water, providing fresh meat at sea or yielding prized high-grade oil. By the dawn of the twentieth century, more than 200,000 tortoises had been hauled away. Later human settlers cleared native brush for agriculture and introduced destructive invasive species—pigs, goats, rats, dogs, ants, and aggressive weeds—driving numbers down until only 11 subspecies remained.",
            "C. Determined to reverse the decline, conservationists opened a captive breeding centre near Puerto Villamil on Isabela in 1989. The facility succeeded so spectacularly that it soon confronted acute overcrowding. Juvenile tortoises cannot be released immediately: they must grow to at least five years of age and reach 4.5 kilograms before their shells harden enough to deter introduced predators. Yet keeping them much longer makes the reptiles too heavy for rangers to backpack across treacherous lava trails.",
            "D. An unlikely breakthrough occurred in November 2010, when Galapagos National Park liaison officer Godfrey Merlin met a visiting yacht captain and helicopter pilot in a Puerto Ayora cafe on Santa Cruz Island. Together they devised an audacious plan to airlift 300 captive-bred juveniles directly onto the remote slopes of Sierra Negra. The owners of the 67-metre yacht White Cloud generously donated their aircraft—a converted air ambulance with wide rear cargo doors—along with crew and logistics at zero cost.",
            "E. Engineers designed a custom transport crate capable of carrying 33 tortoises—roughly 150 kilograms, right near the helicopter's safe payload limit—on every sortie. Conservation volunteers worked around the clock for three days weighing, tagging, and preparing juveniles while park rangers hacked away volcanic boulders, spiny cacti, and dense brush to clear makeshift landing pads. Hours after touching down on their ancestral mountain slopes, one newly released youngster paused beside a wild tortoise more than a hundred years old—a quiet emblem of an ancient lineage given a second lease on life."
        ),
        questions = listOf(
            ReadingQuestionItem(
                id = "t30_q1", number = 1,
                groupTitle = "Questions 1–4 · Multiple Choice",
                groupInstruction = "Choose the correct letter, A, B, C, or D.",
                typeLabel = "Multiple Choice", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Which ocean borders Isabela Island's volcanic plains?",
                options = listOf("Atlantic Ocean", "Indian Ocean", "Pacific Ocean", "Southern Ocean"),
                correctIndex = 2,
                evidenceQuote = "rugged volcanic plains carpeted in spiny cacti separate the misty interior from the Pacific Ocean.",
                explanation = "Paragraph A names the Pacific Ocean."
            ),
            ReadingQuestionItem(
                id = "t30_q2", number = 2,
                groupTitle = "Questions 1–4 · Multiple Choice",
                groupInstruction = "Choose the correct letter, A, B, C, or D.",
                typeLabel = "Multiple Choice", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Into how many distinct subspecies did ancestral Galapagos tortoises originally diversify?",
                options = listOf("At least 5", "At least 11", "At least 14", "At least 33"),
                correctIndex = 2,
                evidenceQuote = "they diversified across separate islands into at least 14 distinct subspecies",
                explanation = "Paragraph A specifies at least 14 distinct subspecies (11 survive today)."
            ),
            ReadingQuestionItem(
                id = "t30_q3", number = 3,
                groupTitle = "Questions 1–4 · Multiple Choice",
                groupInstruction = "Choose the correct letter, A, B, C, or D.",
                typeLabel = "Multiple Choice", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "When did millions of giant tortoises inhabit the Galapagos islands?",
                options = listOf(
                    "During the 1790s whaling boom",
                    "Before humans arrived on the islands",
                    "Shortly after 1989",
                    "Only after Sierra Negra erupted"
                ),
                correctIndex = 1,
                evidenceQuote = "Before humans arrived, millions of giant tortoises roamed the archipelago.",
                explanation = "Paragraph B states millions roamed before humans arrived."
            ),
            ReadingQuestionItem(
                id = "t30_q4", number = 4,
                groupTitle = "Questions 1–4 · Multiple Choice",
                groupInstruction = "Choose the correct letter, A, B, C, or D.",
                typeLabel = "Multiple Choice", strategyTag = "Detail Check",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Besides serving as fresh shipboard meat, what commercial product did whalers extract from giant tortoises?",
                options = listOf("Shell jewellery", "High-grade oil", "Leather boots", "Medicinal powder"),
                correctIndex = 1,
                evidenceQuote = "providing fresh meat at sea or yielding prized high-grade oil.",
                explanation = "Paragraph B mentions prized high-grade oil."
            ),
            ReadingQuestionItem(
                id = "t30_q5", number = 5,
                groupTitle = "Questions 5–8 · Note Completion",
                groupInstruction = "Complete the historical timeline using NO MORE THAN TWO WORDS AND/OR A NUMBER from the passage.",
                typeLabel = "Note Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Over 200,000 tortoises were taken from the islands before the start of the ________ century.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("twentieth", "20th"),
                evidenceQuote = "By the dawn of the twentieth century, more than 200,000 tortoises had been hauled away.",
                explanation = "Paragraph B specifies the twentieth century."
            ),
            ReadingQuestionItem(
                id = "t30_q6", number = 6,
                groupTitle = "Questions 5–8 · Note Completion",
                groupInstruction = "Complete the historical timeline using NO MORE THAN TWO WORDS AND/OR A NUMBER from the passage.",
                typeLabel = "Note Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Before pirates and whalers arrived, millions of tortoises populated the entire ________.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("archipelago"),
                evidenceQuote = "Before humans arrived, millions of giant tortoises roamed the archipelago.",
                explanation = "Paragraph B uses 'archipelago'."
            ),
            ReadingQuestionItem(
                id = "t30_q7", number = 7,
                groupTitle = "Questions 5–8 · Note Completion",
                groupInstruction = "Complete the historical timeline using NO MORE THAN TWO WORDS AND/OR A NUMBER from the passage.",
                typeLabel = "Note Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Settlers degraded remaining tortoise habitats by clearing native vegetation for ________.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("agriculture"),
                evidenceQuote = "Later human settlers cleared native brush for agriculture",
                explanation = "Paragraph B names 'agriculture'."
            ),
            ReadingQuestionItem(
                id = "t30_q8", number = 8,
                groupTitle = "Questions 5–8 · Note Completion",
                groupInstruction = "Complete the historical timeline using NO MORE THAN TWO WORDS AND/OR A NUMBER from the passage.",
                typeLabel = "Note Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "A successful captive breeding centre opened near Puerto Villamil in ________.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("1989"),
                evidenceQuote = "opened a captive breeding centre near Puerto Villamil on Isabela in 1989.",
                explanation = "Paragraph C specifies 1989."
            ),
            ReadingQuestionItem(
                id = "t30_q9", number = 9,
                groupTitle = "Questions 9–12 · Sentence Completion (One Word Only)",
                groupInstruction = "Complete each sentence using ONE WORD ONLY from the passage.",
                typeLabel = "One-Word Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "The Puerto Villamil breeding centre worked so effectively that it began experiencing severe ________.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("overcrowding"),
                evidenceQuote = "The facility succeeded so spectacularly that it soon confronted acute overcrowding.",
                explanation = "Paragraph C states 'overcrowding'."
            ),
            ReadingQuestionItem(
                id = "t30_q10", number = 10,
                groupTitle = "Questions 9–12 · Sentence Completion (One Word Only)",
                groupInstruction = "Complete each sentence using ONE WORD ONLY from the passage.",
                typeLabel = "One-Word Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Young tortoises must be at least ________ years old before their shells are tough enough for release.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("five", "5"),
                evidenceQuote = "they must grow to at least five years of age and reach 4.5 kilograms",
                explanation = "Paragraph C states 'five' years of age."
            ),
            ReadingQuestionItem(
                id = "t30_q11", number = 11,
                groupTitle = "Questions 9–12 · Sentence Completion (One Word Only)",
                groupInstruction = "Complete each sentence using ONE WORD ONLY from the passage.",
                typeLabel = "One-Word Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "The donated helicopter had previously operated as an air ________ featuring wide rear cargo doors.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("ambulance"),
                evidenceQuote = "a converted air ambulance with wide rear cargo doors",
                explanation = "Paragraph D describes it as a converted air 'ambulance'."
            ),
            ReadingQuestionItem(
                id = "t30_q12", number = 12,
                groupTitle = "Questions 9–12 · Sentence Completion (One Word Only)",
                groupInstruction = "Complete each sentence using ONE WORD ONLY from the passage.",
                typeLabel = "One-Word Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Shortly after landing, one released youngster stood beside a wild tortoise over a ________ years old.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("hundred", "100"),
                evidenceQuote = "one newly released youngster paused beside a wild tortoise more than a hundred years old",
                explanation = "Paragraph E states 'more than a hundred years old'."
            )
        )
    )
)
