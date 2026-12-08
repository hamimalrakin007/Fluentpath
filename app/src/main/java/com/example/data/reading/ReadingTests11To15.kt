package com.example.data.reading

val ReadingTests11To15: List<AcademicReadingTest> = listOf(
    // TEST 11 — Adapted from "European Transport System"
    AcademicReadingTest(
        number = 11,
        id = "rd_test_11_european_transport",
        title = "Rebalancing Freight and Passenger Mobility Across Europe",
        subtitle = "Road congestion, CO2 trajectories, and three EU policy scenarios",
        category = ReadingCategory.SOCIETY_ECONOMY,
        strategyFocus = "Paragraph Match · Matching Dates · T/F/NG",
        recommendedMinutes = 18,
        questionTypesPreview = "Paragraph Match · Date Match · True/False/NG",
        paragraphs = listOf(
            "A. Sustained economic expansion is difficult to picture without dependable transport networks. Although digital tools such as remote work and online services trim some commuting trips, overall mobility demand keeps climbing. For passenger travel, the decisive driver has been surging private car ownership: vehicles on European Union roads expanded by roughly three million cars per year between 1990 and 2010, with further fleet growth projected over the subsequent decade.",
            "B. In freight logistics, expansion stems primarily from how European manufacturing reorganised after internal borders vanished. Over two decades, the EU transitioned from a warehouse-heavy 'stock' model to a just-in-time 'flow' economy, relocating labour-intensive factories to lower-cost regions even when components must travel hundreds or thousands of kilometres before final assembly and delivery.",
            "C. Rapid economic growth in nations seeking EU membership is poised to amplify traffic further, especially on highways. By 1998, several candidate states were already exporting twice their 1990 freight volume and importing five times as much. Although many accession countries inherited rail-centred networks, modal share has tilted dramatically toward highways since 1990: between 1990 and 1998, road freight rose by 19.4 percent while rail haulage plunged by 43.5 percent—even though candidate rail shares remained higher on average than inside existing member states.",
            "D. A renewed commitment to sustainable growth endorsed by the Gothenburg European Council seeks to reorient EU transport policy by weaving environmental goals into social planning and rebalancing transport modes. While its core targets were set for 2020, planners viewed those measures as the opening phase of a thirty-year transition extending to 2040.",
            "E. In 1998, transport energy use accounted for 28 percent of EU carbon dioxide emissions—the leading greenhouse gas. Without decisive policy intervention, transport CO2 output was forecast to climb by 50 percent to 1,113 billion tonnes by 2020, up from 739 billion tonnes in 1990. Road traffic bears primary responsibility, generating 84 percent of transport-related CO2, making cleaner fuels and higher vehicle efficiency urgent ecological and engineering priorities.",
            "F. Reversing half a century of road-first expansion will not happen overnight. Rail freight's market share has shrunk to barely 8 percent, with cross-border cargo trains averaging a sluggish 18 kilometres per hour. Policy analysts have consequently outlined three strategic options.",
            "G. The first approach focuses exclusively on road pricing—raising highway charges without companion investments in alternative modes. Higher costs could restrain road growth in the short run by encouraging fuller lorry loads and shared car trips, yet without revitalising rail or waterways, greener transport modes cannot step in to absorb demand.",
            "H. The second strategy combines road pricing with operational reforms to boost efficiency across rail, sea, and inland water networks, yet stops short of funding new track infrastructure or cross-border integration. While slightly more effective than pricing alone, it leaves congested highway corridors carrying the bulk of freight and emissions.",
            "I. The third—an integrated package—pairs fair road pricing with revitalised alternative services and targeted investment in the Trans-European rail and intermodal network. This comprehensive path could restore alternative modes to their 1998 market shares and begin decoupling economic growth from relentless road traffic without restricting the movement of citizens or goods."
        ),
        questions = listOf(
            ReadingQuestionItem(
                id = "t11_q1", number = 1,
                groupTitle = "Questions 1–5 · Matching Paragraph Information",
                groupInstruction = "Which paragraph (A–I) contains the following information? You may use any letter more than once.",
                typeLabel = "Paragraph Matching", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "The primary force behind rising passenger travel has been the rapid expansion of private car ownership.",
                options = listOf("A", "B", "C", "D", "E", "F", "G", "H", "I"),
                correctIndex = 0,
                evidenceQuote = "For passenger travel, the decisive driver has been surging private car ownership",
                explanation = "Paragraph A identifies private car growth as the key driver of passenger demand."
            ),
            ReadingQuestionItem(
                id = "t11_q2", number = 2,
                groupTitle = "Questions 1–5 · Matching Paragraph Information",
                groupInstruction = "Which paragraph (A–I) contains the following information?",
                typeLabel = "Paragraph Matching", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Many nations applying to join the EU historically relied on rail-focused transport systems.",
                options = listOf("A", "B", "C", "D", "E", "F", "G", "H", "I"),
                correctIndex = 2,
                evidenceQuote = "Although many accession countries inherited rail-centred networks",
                explanation = "Paragraph C discusses candidate countries' rail-centred legacy."
            ),
            ReadingQuestionItem(
                id = "t11_q3", number = 3,
                groupTitle = "Questions 1–5 · Matching Paragraph Information",
                groupInstruction = "Which paragraph (A–I) contains the following information?",
                typeLabel = "Paragraph Matching", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Freight growth reflects Europe's shift from a stock-based economy to long-distance flow manufacturing.",
                options = listOf("A", "B", "C", "D", "E", "F", "G", "H", "I"),
                correctIndex = 1,
                evidenceQuote = "the EU transitioned from a warehouse-heavy 'stock' model to a just-in-time 'flow' economy",
                explanation = "Paragraph B explains the shift from a 'stock' economy to a 'flow' economy."
            ),
            ReadingQuestionItem(
                id = "t11_q4", number = 4,
                groupTitle = "Questions 1–5 · Matching Paragraph Information",
                groupInstruction = "Which paragraph (A–I) contains the following information?",
                typeLabel = "Paragraph Matching", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Cross-border freight trains in Europe currently average only 18 kilometres per hour.",
                options = listOf("A", "B", "C", "D", "E", "F", "G", "H", "I"),
                correctIndex = 5,
                evidenceQuote = "with cross-border cargo trains averaging a sluggish 18 kilometres per hour.",
                explanation = "Paragraph F cites the 8% rail market share and 18 km/h average train speed."
            ),
            ReadingQuestionItem(
                id = "t11_q5", number = 5,
                groupTitle = "Questions 1–5 · Matching Paragraph Information",
                groupInstruction = "Which paragraph (A–I) contains the following information?",
                typeLabel = "Paragraph Matching", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "An integrated policy pairing road charges with Trans-European infrastructure investment could decouple growth from road congestion.",
                options = listOf("A", "B", "C", "D", "E", "F", "G", "H", "I"),
                correctIndex = 8,
                evidenceQuote = "The third—an integrated package—pairs fair road pricing with revitalised alternative services and targeted investment in the Trans-European rail",
                explanation = "Paragraph I outlines the third, integrated strategy."
            ),
            ReadingQuestionItem(
                id = "t11_q6", number = 6,
                groupTitle = "Questions 6–9 · Matching Dates",
                groupInstruction = "Match each statement with the correct year (A–C). You may use any letter more than once.",
                referenceBox = listOf("A. 1990", "B. 1998", "C. 2020"),
                typeLabel = "Date Matching", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "The baseline year in which EU transport CO2 emissions stood at 739 billion tonnes.",
                options = listOf("A · 1990", "B · 1998", "C · 2020"),
                correctIndex = 0,
                evidenceQuote = "up from 739 billion tonnes in 1990.",
                explanation = "Paragraph E cites 739 billion tonnes in 1990."
            ),
            ReadingQuestionItem(
                id = "t11_q7", number = 7,
                groupTitle = "Questions 6–9 · Matching Dates",
                groupInstruction = "Match each statement with the correct year (A–C).",
                typeLabel = "Date Matching", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "The target year for fully achieving the Gothenburg Council's initial sustainable transport goals.",
                options = listOf("A · 1990", "B · 1998", "C · 2020"),
                correctIndex = 2,
                evidenceQuote = "While its core targets were set for 2020",
                explanation = "Paragraph D specifies 2020 as the core target year."
            ),
            ReadingQuestionItem(
                id = "t11_q8", number = 8,
                groupTitle = "Questions 6–9 · Matching Dates",
                groupInstruction = "Match each statement with the correct year (A–C).",
                typeLabel = "Date Matching", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "The year by which several candidate nations had doubled their 1990 export freight volumes.",
                options = listOf("A · 1990", "B · 1998", "C · 2020"),
                correctIndex = 1,
                evidenceQuote = "By 1998, several candidate states were already exporting twice their 1990 freight volume",
                explanation = "Paragraph C states this milestone was reached by 1998."
            ),
            ReadingQuestionItem(
                id = "t11_q9", number = 9,
                groupTitle = "Questions 6–9 · Matching Dates",
                groupInstruction = "Match each statement with the correct year (A–C).",
                typeLabel = "Date Matching", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "The year in which transport energy accounted for 28 percent of EU CO2 output.",
                options = listOf("A · 1990", "B · 1998", "C · 2020"),
                correctIndex = 1,
                evidenceQuote = "In 1998, transport energy use accounted for 28 percent of EU carbon dioxide emissions",
                explanation = "Paragraph E links the 28 percent figure to 1998."
            ),
            ReadingQuestionItem(
                id = "t11_q10", number = 10,
                groupTitle = "Questions 10–12 · True / False / Not Given",
                groupInstruction = "Do the following statements agree with the information in the passage?",
                typeLabel = "True / False / Not Given", strategyTag = "Detail Verification",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Road traffic produces 84 percent of transport-related carbon dioxide emissions.",
                options = listOf("True", "False", "Not Given"),
                correctIndex = 0,
                evidenceQuote = "Road traffic bears primary responsibility, generating 84 percent of transport-related CO2",
                explanation = "Paragraph E directly confirms the 84 percent figure (True)."
            ),
            ReadingQuestionItem(
                id = "t11_q11", number = 11,
                groupTitle = "Questions 10–12 · True / False / Not Given",
                groupInstruction = "Do the following statements agree with the information in the passage?",
                typeLabel = "True / False / Not Given", strategyTag = "Trap Detection",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "The second policy strategy combines road pricing with measures designed to weaken alternative transport modes.",
                options = listOf("True", "False", "Not Given"),
                correctIndex = 1,
                evidenceQuote = "The second strategy combines road pricing with operational reforms to boost efficiency across rail, sea, and inland water networks",
                explanation = "Paragraph H says it aims to boost efficiency across other modes, contradicting 'weaken' (False)."
            ),
            ReadingQuestionItem(
                id = "t11_q12", number = 12,
                groupTitle = "Questions 10–12 · True / False / Not Given",
                groupInstruction = "Do the following statements agree with the information in the passage?",
                typeLabel = "True / False / Not Given", strategyTag = "Evidence Check",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "New automobiles are significantly more expensive to buy in EU candidate countries than in Western Europe.",
                options = listOf("True", "False", "Not Given"),
                correctIndex = 2,
                evidenceQuote = "Rapid economic growth in nations seeking EU membership is poised to amplify traffic further",
                explanation = "The passage never compares retail car prices between candidate states and Western Europe (Not Given)."
            )
        )
    ),

    // TEST 12 — Adapted from "William Gilbert and Magnetism"
    AcademicReadingTest(
        number = 12,
        id = "rd_test_12_william_gilbert",
        title = "William Gilbert and the Birth of Experimental Magnetism",
        subtitle = "From Elizabethan court physician to founder of modern electrical science",
        category = ReadingCategory.HISTORY_CULTURE,
        strategyFocus = "Table Completion · Paragraph Match · Summary",
        recommendedMinutes = 18,
        questionTypesPreview = "Table Fill · Paragraph Match · Summary",
        paragraphs = listOf(
            "A. The sixteenth and seventeenth centuries produced two towering architects of experimental science: Galileo Galilei and the English physician William Gilbert. Celebrated by historians as the founder of electrical and magnetic science, Gilbert served at Queen Elizabeth I's court while advancing knowledge far beyond antiquity. Before his work, understanding of electricity and magnetism scarcely exceeded ancient Greek observations that lodestone pulled iron and rubbed amber or jet attracted light scraps of paper. Even today, Gilbert rarely receives the household fame accorded to Galileo.",
            "B. Born before Galileo on 24 May 1544 into a prominent family in Colchester, England, Gilbert attended local grammar school before studying medicine at St John's College, Cambridge. After graduating in 1573, he travelled across continental Europe and eventually established a thriving medical practice in London.",
            "C. Gilbert rose to the highest ranks of English medicine, serving as president of the Royal College of Physicians. Appointed personal physician to Queen Elizabeth I and later knighted, he cared for the monarch until her death in 1603. Appointed shortly afterward to serve King James I, Gilbert died on 10 December 1603—just months into his new royal post.",
            "D. Although Gilbert initially explored chemistry, he turned away from the subject because of its entanglement with alchemical mysticism such as transmuting base metals into gold. Drawn instead to physics and classical writings on magnetic lodestones, he worked during a decisive maritime era: following the defeat of the Spanish Armada in 1588, England emerged as a major ocean-going power whose navigators depended on magnetic compasses without knowing why needles pointed north. Myths abounded—from magnetic polar mountains in Homer's Odyssey to Columbus's hunch about the Pole Star. Beginning in 1580, Gilbert spent nearly twenty years conducting ingenious experiments to uncover magnetism's true laws.",
            "E. His experimental findings laid enduring foundations for modern physics. Gilbert coined the term 'electric' and dismantled popular superstitions—such as the maritime myth that rubbing garlic on lodestone ruined its magnetism, a belief so entrenched that helmsmen were barred from eating garlic near the binnacle. He demonstrated that friction with fur or resin could electrify numerous substances, named the opposite ends of magnets the 'north' and 'south' poles, showed how like poles repel while unlike poles attract, and confirmed that magnets always pull ordinary iron. Though he left the deeper link between electricity and magnetism unfinished—and it remained for the French scientist Charles du Fay to identify positive and negative electrical charges—Gilbert opened the field.",
            "F. Gilbert also challenged orthodox astronomy. Sympathetic to Copernican ideas, he speculated that distant stars stood at varying distances and might host Earth-like planets. He proposed that compasses align northward because the Earth itself behaves as a giant spherical magnet whose magnetic poles roughly match its rotational axis. In a striking leap, he even suggested that the Moon might orbit Earth through a magnetic attraction—perhaps the earliest modern hint that an invisible physical force could govern celestial orbits.",
            "G. Equally revolutionary was Gilbert's insistence on hands-on observation and controlled experimentation rather than relying purely on deductive reasoning and ancient authority. In recognition of his pioneering method and discoveries, scientists later named the unit of magnetomotive force—also known as magnetic potential—the 'gilbert' in his honour."
        ),
        questions = listOf(
            ReadingQuestionItem(
                id = "t12_q1", number = 1,
                groupTitle = "Questions 1–4 · Chronology Table Completion",
                groupInstruction = "Complete the timeline notes using NO MORE THAN THREE WORDS AND/OR A NUMBER from the passage.",
                contextLead = "Timeline of William Gilbert's Life",
                typeLabel = "Table Completion", strategyTag = "Date Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Year William Gilbert was born in Colchester: ______.",
                wordLimitHint = "NO MORE THAN THREE WORDS / A NUMBER",
                acceptedAnswers = listOf("1544", "24 May 1544"),
                evidenceQuote = "Born before Galileo on 24 May 1544 into a prominent family in Colchester",
                explanation = "Paragraph B records his birth date as 24 May 1544."
            ),
            ReadingQuestionItem(
                id = "t12_q2", number = 2,
                groupTitle = "Questions 1–4 · Chronology Table Completion",
                groupInstruction = "Complete the timeline notes using NO MORE THAN THREE WORDS AND/OR A NUMBER from the passage.",
                typeLabel = "Table Completion", strategyTag = "Date Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Year Gilbert graduated in medicine from St John's College, Cambridge: ______.",
                wordLimitHint = "NO MORE THAN THREE WORDS / A NUMBER",
                acceptedAnswers = listOf("1573"),
                evidenceQuote = "After graduating in 1573, he travelled across continental Europe",
                explanation = "Paragraph B states Gilbert graduated in 1573."
            ),
            ReadingQuestionItem(
                id = "t12_q3", number = 3,
                groupTitle = "Questions 1–4 · Chronology Table Completion",
                groupInstruction = "Complete the timeline notes using NO MORE THAN THREE WORDS AND/OR A NUMBER from the passage.",
                typeLabel = "Table Completion", strategyTag = "Date Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Year the Spanish Armada was defeated, accelerating English seafaring: ______.",
                wordLimitHint = "NO MORE THAN THREE WORDS / A NUMBER",
                acceptedAnswers = listOf("1588"),
                evidenceQuote = "following the defeat of the Spanish Armada in 1588",
                explanation = "Paragraph D dates the Spanish Armada's defeat to 1588."
            ),
            ReadingQuestionItem(
                id = "t12_q4", number = 4,
                groupTitle = "Questions 1–4 · Chronology Table Completion",
                groupInstruction = "Complete the timeline notes using NO MORE THAN THREE WORDS AND/OR A NUMBER from the passage.",
                typeLabel = "Table Completion", strategyTag = "Date Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Starting in 1580, Gilbert spent nearly ______ running ingenious experiments on magnetism.",
                wordLimitHint = "NO MORE THAN THREE WORDS / A NUMBER",
                acceptedAnswers = listOf("twenty years", "20 years"),
                evidenceQuote = "Beginning in 1580, Gilbert spent nearly twenty years conducting ingenious experiments",
                explanation = "Paragraph D specifies nearly twenty years."
            ),
            ReadingQuestionItem(
                id = "t12_q5", number = 5,
                groupTitle = "Questions 5–9 · Matching Paragraph Information",
                groupInstruction = "Which paragraph (A–G) contains the following information?",
                typeLabel = "Paragraph Matching", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Gilbert's status as the founder of electrical and magnetic science despite receiving less fame than Galileo.",
                options = listOf("A", "B", "C", "D", "E", "F", "G"),
                correctIndex = 0,
                evidenceQuote = "Celebrated by historians as the founder of electrical and magnetic science... rarely receives the household fame accorded to Galileo.",
                explanation = "Paragraph A introduces Gilbert's stature alongside Galileo."
            ),
            ReadingQuestionItem(
                id = "t12_q6", number = 6,
                groupTitle = "Questions 5–9 · Matching Paragraph Information",
                groupInstruction = "Which paragraph (A–G) contains the following information?",
                typeLabel = "Paragraph Matching", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Gilbert's preference for controlled experiments over pure ancient deduction.",
                options = listOf("A", "B", "C", "D", "E", "F", "G"),
                correctIndex = 6,
                evidenceQuote = "Gilbert's insistence on hands-on observation and controlled experimentation rather than relying purely on deductive reasoning",
                explanation = "Paragraph G highlights his experimental methodology."
            ),
            ReadingQuestionItem(
                id = "t12_q7", number = 7,
                groupTitle = "Questions 5–9 · Matching Paragraph Information",
                groupInstruction = "Which paragraph (A–G) contains the following information?",
                typeLabel = "Paragraph Matching", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "The origin of the word 'electric' and why sailors avoided garlic near ship compasses.",
                options = listOf("A", "B", "C", "D", "E", "F", "G"),
                correctIndex = 4,
                evidenceQuote = "Gilbert coined the term 'electric' and dismantled popular superstitions—such as the maritime myth that rubbing garlic on lodestone",
                explanation = "Paragraph E covers the word 'electric' and the garlic superstition."
            ),
            ReadingQuestionItem(
                id = "t12_q8", number = 8,
                groupTitle = "Questions 5–9 · Matching Paragraph Information",
                groupInstruction = "Which paragraph (A–G) contains the following information?",
                typeLabel = "Paragraph Matching", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Gilbert's hypothesis that distant stars might be orbited by Earth-like planets.",
                options = listOf("A", "B", "C", "D", "E", "F", "G"),
                correctIndex = 5,
                evidenceQuote = "he speculated that distant stars stood at varying distances and might host Earth-like planets.",
                explanation = "Paragraph F details his astronomical speculations."
            ),
            ReadingQuestionItem(
                id = "t12_q9", number = 9,
                groupTitle = "Questions 5–9 · Matching Paragraph Information",
                groupInstruction = "Which paragraph (A–G) contains the following information?",
                typeLabel = "Paragraph Matching", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Why Gilbert abandoned his early interest in chemistry.",
                options = listOf("A", "B", "C", "D", "E", "F", "G"),
                correctIndex = 3,
                evidenceQuote = "he turned away from the subject because of its entanglement with alchemical mysticism",
                explanation = "Paragraph D explains his shift away from chemistry due to alchemy."
            ),
            ReadingQuestionItem(
                id = "t12_q10", number = 10,
                groupTitle = "Questions 10–12 · Summary Completion",
                groupInstruction = "Complete the summary using NO MORE THAN TWO WORDS from the passage.",
                contextLead = "Legacy of William Gilbert",
                typeLabel = "Summary Completion", strategyTag = "Detail Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "French scientist ______ later identified that electricity consists of positive and negative charges.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("Charles du Fay", "du Fay"),
                evidenceQuote = "it remained for the French scientist Charles du Fay to identify positive and negative electrical charges",
                explanation = "Paragraph E credits Charles du Fay."
            ),
            ReadingQuestionItem(
                id = "t12_q11", number = 11,
                groupTitle = "Questions 10–12 · Summary Completion",
                groupInstruction = "Complete the summary using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Summary Completion", strategyTag = "Detail Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "The unit of magnetomotive force, also termed ______, was named the 'gilbert' in his honour.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("magnetic potential"),
                evidenceQuote = "the unit of magnetomotive force—also known as magnetic potential—the 'gilbert' in his honour.",
                explanation = "Paragraph G gives 'magnetic potential' as the alternative term."
            ),
            ReadingQuestionItem(
                id = "t12_q12", number = 12,
                groupTitle = "Questions 10–12 · Summary Completion",
                groupInstruction = "Complete the summary using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Summary Completion", strategyTag = "Detail Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Gilbert passed away on 10 December 1603 shortly after becoming personal physician to ______.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("King James", "King James I", "James I"),
                evidenceQuote = "Appointed shortly afterward to serve King James I, Gilbert died on 10 December 1603",
                explanation = "Paragraph C names King James I."
            )
        )
    ),

    // TEST 13 — Adapted from "Bring Back the Big Cats"
    AcademicReadingTest(
        number = 13,
        id = "rd_test_13_big_cats",
        title = "Rewilding Britain: Ecological Arguments for the Eurasian Lynx",
        subtitle = "Predator reintroduction, dynamic ecosystems, and woodland regeneration",
        category = ReadingCategory.NATURE_ECOLOGY,
        strategyFocus = "Multiple Choice · Summary · Y/N/NG",
        recommendedMinutes = 18,
        questionTypesPreview = "Multiple Choice · Summary · Yes/No/NG",
        paragraphs = listOf(
            "A. A growing chorus of ecologists argues that the moment has arrived to return lost native wildlife to Britain. Around AD 598, an early poem described hunters pursuing an enigmatic beast named the 'llewyn'. Its identity remained a puzzle until 2006, when a carbon-dated bone unearthed in Kinsey Cave in northern England matched that era. Until then, naturalists had assumed the Eurasian lynx—a spotted wildcat with tufted ears—vanished from Britain at least 6,000 years ago, before farming spread. Further bone finds in Yorkshire and Scotland confirmed that the mysterious llewyn was indeed the lynx, moving its likely British extinction date forward by roughly 5,000 years.",
            "B. Cultural echoes endured even later: a ninth-century carved stone cross on the Scottish Isle of Eigg depicts a mounted hunter chasing a speckled, tassel-eared cat alongside deer, boar, and aurochs, complete with the lynx's unmistakable stubby tail. Today, the lynx has become the flagship emblem of a bold conservation philosophy reshaping British environmentalism: rewilding.",
            "C. Rewilding seeks large-scale recovery of degraded natural processes—restoring trees to stripped hillsides, allowing trawled seabeds to regenerate, freeing dammed rivers, and reintroducing missing keystone animals. A landmark insight of modern ecology is that ecosystems stripped of apex predators behave fundamentally differently from intact ones: top predators trigger cascading changes down the entire food web, creating living niches for hundreds of smaller organisms. Paradoxically, carnivores become life-bringers.",
            "D. These discoveries challenge traditional British conservation, which often invests heavily in freezing arbitrary snapshots of plant and animal communities in place—preserving nature like specimens sealed in a jar of pickles. Living landscapes, however, rely not merely on species lists but on dynamic, shifting interactions frequently animated by large predators.",
            "E. Marine ecology reveals an even sharper lesson. Eighteenth-century coastal records describe immense shoals of fish pursued by fin and sperm whales within sight of England's cliffs. Setting aside extensive no-take marine reserves would dramatically rebuild fish stocks in surrounding waters, suggesting that commercial trawling's insistence on scraping every seabed ultimately undermines its own livelihood.",
            "F. Unlike many environmental campaigns framed around restriction and gloom, rewilding rallies supporters around an affirmative, hopeful vision—what people stand for rather than what they oppose—explaining its rapid rise in public enthusiasm across Britain.",
            "G. Crucially, the Eurasian lynx poses no danger to people: there is no documented case of a healthy lynx attacking a human. Instead, it specialises in hunting roe deer, whose unchecked explosion across Britain over recent decades has prevented young saplings from regrowing into native woodlands. Lynx also flush out non-native sika deer that hide inside dense forestry plantations where human hunters cannot reach them. Because lynx cling to deep forest cover, they pose minimal risk to sheep grazing in open pastures.",
            "H. Conservationists have proposed trialling lynx reintroduction in Scotland's Cairngorm Mountains within twenty years, arguing that where native woods return, the cats will thrive. Viewed from continental Europe, the idea is scarcely radical: lynx have already been successfully re-established across the Jura, Vosges, Alps, and German uplands, tripling the European population since 1970 to nearly 10,000 animals. As marginal hill farming receded across Europe, wildlife bounced back and rural towns discovered that ecotourism pays far more than hunting. Only Britain has lagged behind—though attitudes are shifting as projects like Trees for Life in the Highlands point toward a wilder future."
        ),
        questions = listOf(
            ReadingQuestionItem(
                id = "t13_q1", number = 1,
                groupTitle = "Questions 1–5 · Multiple Choice",
                groupInstruction = "Choose the correct letter, A, B, C, or D.",
                typeLabel = "Multiple Choice", strategyTag = "Detail Comprehension",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "What did the 2006 discovery of lynx bones in northern England reveal?",
                options = listOf(
                    "The animal had a noticeably longer tail than continental lynx",
                    "The arrival of early agriculture directly wiped out British lynx",
                    "Lynx survived in Britain thousands of years longer than scientists previously thought",
                    "Lynx were first imported to Britain from Germany in the ninth century"
                ),
                correctIndex = 2,
                evidenceQuote = "moving its likely British extinction date forward by roughly 5,000 years.",
                explanation = "Paragraph A explains that the 2006 finds proved lynx lived in Britain around AD 598—5,000 years later than assumed."
            ),
            ReadingQuestionItem(
                id = "t13_q2", number = 2,
                groupTitle = "Questions 1–5 · Multiple Choice",
                groupInstruction = "Choose the correct letter, A, B, C, or D.",
                typeLabel = "Multiple Choice", strategyTag = "Paraphrasing",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "According to Paragraph C, what effect do large predators have on ecosystems?",
                options = listOf(
                    "They enrich overall biodiversity by triggering dynamic food-web interactions",
                    "They permanently reduce the number of woodland plant species",
                    "They alter their hunting habits only when rivers are dammed",
                    "They prevent smaller scavengers from finding ecological niches"
                ),
                correctIndex = 0,
                evidenceQuote = "top predators trigger cascading changes down the entire food web, creating living niches for hundreds of smaller organisms.",
                explanation = "Paragraph C calls large carnivores 'life-bringers' that sustain niches for hundreds of species."
            ),
            ReadingQuestionItem(
                id = "t13_q3", number = 3,
                groupTitle = "Questions 1–5 · Multiple Choice",
                groupInstruction = "Choose the correct letter, A, B, C, or D.",
                typeLabel = "Multiple Choice", strategyTag = "Inference",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "What criticism does the writer make of traditional British conservation in Paragraph D?",
                options = listOf(
                    "It focused exclusively on rare marine mammals",
                    "It relied on a static approach that tries to stop natural change",
                    "It received almost no public or private funding",
                    "It reintroduced too many non-native deer species"
                ),
                correctIndex = 1,
                evidenceQuote = "often invests heavily in freezing arbitrary snapshots of plant and animal communities in place—preserving nature like specimens sealed in a jar of pickles.",
                explanation = "The 'jar of pickles' metaphor critiques a static, misguided effort to prevent natural change."
            ),
            ReadingQuestionItem(
                id = "t13_q4", number = 4,
                groupTitle = "Questions 1–5 · Multiple Choice",
                groupInstruction = "Choose the correct letter, A, B, C, or D.",
                typeLabel = "Multiple Choice", strategyTag = "Inference",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "According to Paragraph E, protecting large marine reserves from trawling would ultimately:",
                options = listOf(
                    "Bankrupt nearby coastal fishing fleets",
                    "Benefit the fishing industry by replenishing catches in adjacent waters",
                    "Drive fin and sperm whales away from the English coast",
                    "Force fishermen to switch exclusively to freshwater rivers"
                ),
                correctIndex = 1,
                evidenceQuote = "Setting aside extensive no-take marine reserves would dramatically rebuild fish stocks in surrounding waters",
                explanation = "Paragraph E argues marine reserves boost surrounding catches, benefiting fisheries."
            ),
            ReadingQuestionItem(
                id = "t13_q5", number = 5,
                groupTitle = "Questions 1–5 · Multiple Choice",
                groupInstruction = "Choose the correct letter, A, B, C, or D.",
                typeLabel = "Multiple Choice", strategyTag = "Main Idea",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "How does rewilding differ from many earlier environmental campaigns?",
                options = listOf(
                    "It communicates an inspiring, positive vision of what supporters favour",
                    "It avoids engaging with rural communities or landowners",
                    "It relies entirely on international legal treaties",
                    "It focuses strictly on urban parks rather than uplands"
                ),
                correctIndex = 0,
                evidenceQuote = "rewilding rallies supporters around an affirmative, hopeful vision—what people stand for rather than what they oppose",
                explanation = "Paragraph F contrasts rewilding's positive, appealing message with gloomier campaigns."
            ),
            ReadingQuestionItem(
                id = "t13_q6", number = 6,
                groupTitle = "Questions 6–9 · Summary Completion",
                groupInstruction = "Complete the summary using NO MORE THAN TWO WORDS from the passage.",
                contextLead = "Ecological Benefits of Reintroducing the Lynx",
                typeLabel = "Summary Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "There is no documented record of a healthy lynx posing a threat to ______.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("people", "humans", "a human"),
                evidenceQuote = "the Eurasian lynx poses no danger to people: there is no documented case of a healthy lynx attacking a human.",
                explanation = "Paragraph G confirms lynx pose no danger to people/humans."
            ),
            ReadingQuestionItem(
                id = "t13_q7", number = 7,
                groupTitle = "Questions 6–9 · Summary Completion",
                groupInstruction = "Complete the summary using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Summary Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "By preying on ______, whose numbers have surged in recent decades, lynx allow young trees to regenerate.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("roe deer", "deer"),
                evidenceQuote = "it specialises in hunting roe deer, whose unchecked explosion across Britain over recent decades has prevented young saplings from regrowing",
                explanation = "Paragraph G names roe deer as the lynx's specialist prey."
            ),
            ReadingQuestionItem(
                id = "t13_q8", number = 8,
                groupTitle = "Questions 6–9 · Summary Completion",
                groupInstruction = "Complete the summary using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Summary Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Because lynx prefer dense forest cover, they pose minimal danger to ______ kept in open pastures.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("sheep"),
                evidenceQuote = "Because lynx cling to deep forest cover, they pose minimal risk to sheep grazing in open pastures.",
                explanation = "Paragraph G specifies sheep."
            ),
            ReadingQuestionItem(
                id = "t13_q9", number = 9,
                groupTitle = "Questions 6–9 · Summary Completion",
                groupInstruction = "Complete the summary using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Summary Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Reintroduction efforts are linked to broader plans to restore native ______ to bare British uplands.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("woodlands", "woods", "trees"),
                evidenceQuote = "prevented young saplings from regrowing into native woodlands... where native woods return, the cats will thrive.",
                explanation = "Paragraphs G and H link lynx recovery to restoring native woodlands/woods."
            ),
            ReadingQuestionItem(
                id = "t13_q10", number = 10,
                groupTitle = "Questions 10–12 · Yes / No / Not Given",
                groupInstruction = "Do the following statements agree with the views of the writer?",
                typeLabel = "Yes / No / Not Given", strategyTag = "Trap Detection",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Britain would be the first European nation to reintroduce the Eurasian lynx.",
                options = listOf("Yes", "No", "Not Given"),
                correctIndex = 1,
                evidenceQuote = "lynx have already been successfully re-established across the Jura, Vosges, Alps, and German uplands",
                explanation = "Paragraph H shows several European nations have already reintroduced lynx (No)."
            ),
            ReadingQuestionItem(
                id = "t13_q11", number = 11,
                groupTitle = "Questions 10–12 · Yes / No / Not Given",
                groupInstruction = "Do the following statements agree with the views of the writer?",
                typeLabel = "Yes / No / Not Given", strategyTag = "Detail Verification",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Changes in hill farming across mainland Europe helped wildlife habitats expand.",
                options = listOf("Yes", "No", "Not Given"),
                correctIndex = 0,
                evidenceQuote = "As marginal hill farming receded across Europe, wildlife bounced back",
                explanation = "Paragraph H confirms declining hill farming allowed wildlife to spread (Yes)."
            ),
            ReadingQuestionItem(
                id = "t13_q12", number = 12,
                groupTitle = "Questions 10–12 · Yes / No / Not Given",
                groupInstruction = "Do the following statements agree with the views of the writer?",
                typeLabel = "Yes / No / Not Given", strategyTag = "Paraphrasing",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Protecting reintroduced wildlife can generate commercial income for rural areas through tourism.",
                options = listOf("Yes", "No", "Not Given"),
                correctIndex = 0,
                evidenceQuote = "rural towns discovered that ecotourism pays far more than hunting.",
                explanation = "Paragraph H notes that wildlife ecotourism brings stronger economic returns than hunting (Yes)."
            )
        )
    ),

    // TEST 14 — Adapted from "Adam's Wine"
    AcademicReadingTest(
        number = 14,
        id = "rd_test_14_adams_wine",
        title = "Water's Double Edge: Floods, Scarcity, and Climate Realities",
        subtitle = "Humanity's uneasy pact with rivers, storms, and a warming future",
        category = ReadingCategory.NATURE_ECOLOGY,
        strategyFocus = "Matching Headings · Multiple Choice · T/F/NG",
        recommendedMinutes = 18,
        questionTypesPreview = "Matching Headings · Multiple Choice · T/F/NG",
        paragraphs = listOf(
            "A. Water sustains all life yet can obliterate it in moments. Covering most of Earth's surface, it shaped human evolution and—according to climate forecasts—will dictate global stability even more decisively in coming decades.",
            "B. Throughout history, humanity's bond with water has been deeply ambivalent. Rivers and coasts furnished drinking supplies, fish, transport corridors, and bustling trade routes. Yet because survival compelled settlements to cluster near shorelines and floodplains, that partnership has repeatedly turned perilous, exposing communities to sudden devastation.",
            "C. Severe floods and punishing droughts are hardly recent anomalies. Across millennia, fertile valleys have withered into dust, thriving lakes have vanished, and grassy savannas have shifted into deserts. What feels genuinely modern is not nature's power to reshape landscapes, but our bewildered surprise whenever extreme events interrupt daily life.",
            "D. Instant global media now broadcast climatic upheavals worldwide as they unfold, reminding viewers that distant floods ripple across international food and insurance markets. Curiously, witnessing similar crises abroad can offer a strange psychological consolation when storms strike closer to home.",
            "E. In 2002, catastrophic European floods inflicted billions of euros in damage. Along exposed coastlines, surging waves battered seawalls and swept buildings into the sea; inland, rivers swollen by torrential rains and stripped of hillside tree cover burst their banks and submerged entire towns.",
            "F. Constructing taller concrete embankments along rivers offers an expensive short-term fix, yet simpler natural strategies exist. Replanting upland forests—from European watersheds to the Himalayan foothills—slows runoff and helps shield densely populated lowlands such as the Ganges Delta at a fraction of the cost. Meanwhile, nations increasingly acknowledge that greenhouse gas emissions amplify climate risks, though far stronger action remains necessary.",
            "G. Looking ahead, United Nations projections warned that up to two-thirds of the global population could face freshwater stress by 2025. In many regions, that future has already arrived: while storms inundate one continent, drought fuels fierce competition elsewhere. In spring 2002, the Rio Grande failed to reach the Gulf of Mexico for the first time in half a century, prompting analysts to warn that freshwater could rival oil as a source of geopolitical tension.",
            "H. Bleak forecasts extend to melting polar ice sheets, threatening to submerge low-lying island nations and dense coastal plains. Tropical destinations beloved by holidaymakers risk becoming uninhabitable no-go zones, while popular Mediterranean resorts could turn intolerably hot—leaving observers deeply pessimistic about erratic weather trends.",
            "I. Critics occasionally dismiss such warnings as alarmist, yet mounting real-world damage makes realism hard to distinguish from pessimism. Destructive floods now rotate across continents with the shifting seasons, raising living costs and ecological anxiety—a turbulent reality societies will increasingly have to live with."
        ),
        questions = listOf(
            ReadingQuestionItem(
                id = "t14_q1", number = 1,
                groupTitle = "Questions 1–6 · Matching Headings",
                groupInstruction = "Choose the most suitable heading for paragraphs B, C, E, F, G, and H from the list below.",
                referenceBox = listOf(
                    "i. Environmental upheaval has always accompanied human history",
                    "ii. Growing competition over dwindling freshwater supplies",
                    "iii. Sea surges and swollen rivers inflict widespread damage",
                    "iv. Practical and affordable alternatives for flood prevention",
                    "v. Humanity's uneasy historical partnership with water",
                    "vi. Bleak projections for coastlines and warming holiday spots",
                    "vii. How global television coverage calms anxious viewers",
                    "viii. Water as the primary ingredient in ancient agriculture"
                ),
                typeLabel = "Matching Headings", strategyTag = "Skimming",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Choose the best heading for Paragraph B:",
                options = listOf("i", "ii", "iii", "iv", "v", "vi", "vii", "viii"),
                correctIndex = 4,
                evidenceQuote = "Throughout history, humanity's bond with water has been deeply ambivalent.",
                explanation = "Paragraph B explores humanity's beneficial yet perilous relationship with water (v)."
            ),
            ReadingQuestionItem(
                id = "t14_q2", number = 2,
                groupTitle = "Questions 1–6 · Matching Headings",
                groupInstruction = "Choose the most suitable heading from the list above.",
                typeLabel = "Matching Headings", strategyTag = "Skimming",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Choose the best heading for Paragraph C:",
                options = listOf("i", "ii", "iii", "iv", "v", "vi", "vii", "viii"),
                correctIndex = 0,
                evidenceQuote = "Severe floods and punishing droughts are hardly recent anomalies. Across millennia, fertile valleys have withered into dust",
                explanation = "Paragraph C argues dramatic environmental shifts have always occurred (i)."
            ),
            ReadingQuestionItem(
                id = "t14_q3", number = 3,
                groupTitle = "Questions 1–6 · Matching Headings",
                groupInstruction = "Choose the most suitable heading from the list above.",
                typeLabel = "Matching Headings", strategyTag = "Skimming",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Choose the best heading for Paragraph E:",
                options = listOf("i", "ii", "iii", "iv", "v", "vi", "vii", "viii"),
                correctIndex = 2,
                evidenceQuote = "surging waves battered seawalls... inland, rivers swollen by torrential rains... submerged entire towns.",
                explanation = "Paragraph E recounts how coastal waves and swollen rivers devastated Europe in 2002 (iii)."
            ),
            ReadingQuestionItem(
                id = "t14_q4", number = 4,
                groupTitle = "Questions 1–6 · Matching Headings",
                groupInstruction = "Choose the most suitable heading from the list above.",
                typeLabel = "Matching Headings", strategyTag = "Skimming",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Choose the best heading for Paragraph F:",
                options = listOf("i", "ii", "iii", "iv", "v", "vi", "vii", "viii"),
                correctIndex = 3,
                evidenceQuote = "Replanting upland forests... helps shield densely populated lowlands... at a fraction of the cost.",
                explanation = "Paragraph F contrasts expensive river walls with upland reforestation for flood defence (iv)."
            ),
            ReadingQuestionItem(
                id = "t14_q5", number = 5,
                groupTitle = "Questions 1–6 · Matching Headings",
                groupInstruction = "Choose the most suitable heading from the list above.",
                typeLabel = "Matching Headings", strategyTag = "Skimming",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Choose the best heading for Paragraph G:",
                options = listOf("i", "ii", "iii", "iv", "v", "vi", "vii", "viii"),
                correctIndex = 1,
                evidenceQuote = "two-thirds of the global population could face freshwater stress... drought fuels fierce competition",
                explanation = "Paragraph G centres on freshwater scarcity and regional water rivalry (ii)."
            ),
            ReadingQuestionItem(
                id = "t14_q6", number = 6,
                groupTitle = "Questions 1–6 · Matching Headings",
                groupInstruction = "Choose the most suitable heading from the list above.",
                typeLabel = "Matching Headings", strategyTag = "Skimming",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Choose the best heading for Paragraph H:",
                options = listOf("i", "ii", "iii", "iv", "v", "vi", "vii", "viii"),
                correctIndex = 5,
                evidenceQuote = "Bleak forecasts extend to melting polar ice sheets... popular Mediterranean resorts could turn intolerably hot",
                explanation = "Paragraph H presents bleak forecasts for coastal regions and tourist destinations (vi)."
            ),
            ReadingQuestionItem(
                id = "t14_q7", number = 7,
                groupTitle = "Questions 7–8 · Multiple Choice",
                groupInstruction = "Choose the correct letter, A, B, C, or D.",
                typeLabel = "Multiple Choice", strategyTag = "Inference",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "What does the writer imply in Paragraph C about daily news reports of natural disasters?",
                options = listOf(
                    "Environmental upheavals have occurred throughout history and should not astonish us",
                    "Modern television exaggerates the scale of historical deserts",
                    "Ancient civilisations never experienced severe droughts",
                    "Public fear has stopped all coastal construction"
                ),
                correctIndex = 0,
                evidenceQuote = "What feels genuinely modern is not nature's power to reshape landscapes, but our bewildered surprise",
                explanation = "Paragraph C suggests dramatic environmental shifts are ancient and should not amaze us."
            ),
            ReadingQuestionItem(
                id = "t14_q8", number = 8,
                groupTitle = "Questions 7–8 · Multiple Choice",
                groupInstruction = "Choose the correct letter, A, B, C, or D.",
                typeLabel = "Multiple Choice", strategyTag = "Paraphrasing",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "What is the writer's conclusion in Paragraph I?",
                options = listOf(
                    "Pessimism about climate trends is entirely baseless",
                    "Societies will have to adapt to recurring seasonal disasters backed by real evidence",
                    "Flooding affects only European river basins",
                    "Living costs have fallen as a result of climate adaptation"
                ),
                correctIndex = 1,
                evidenceQuote = "mounting real-world damage makes realism hard to distinguish from pessimism... a turbulent reality societies will increasingly have to live with.",
                explanation = "Paragraph I argues real evidence justifies concern and societies must adjust to recurring seasonal disasters."
            ),
            ReadingQuestionItem(
                id = "t14_q9", number = 9,
                groupTitle = "Questions 9–11 · True / False / Not Given",
                groupInstruction = "Do the following statements agree with the information in the passage?",
                typeLabel = "True / False / Not Given", strategyTag = "Detail Verification",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Humanity's historical relationship with water has always included both benefits and dangers.",
                options = listOf("True", "False", "Not Given"),
                correctIndex = 0,
                evidenceQuote = "humanity's bond with water has been deeply ambivalent... furnished drinking supplies... yet... turned perilous",
                explanation = "Paragraph B confirms this dual relationship (True)."
            ),
            ReadingQuestionItem(
                id = "t14_q10", number = 10,
                groupTitle = "Questions 9–11 · True / False / Not Given",
                groupInstruction = "Do the following statements agree with the information in the passage?",
                typeLabel = "True / False / Not Given", strategyTag = "Number Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Projections cited in Paragraph G warn that half of the world's population will experience freshwater stress by 2025.",
                options = listOf("True", "False", "Not Given"),
                correctIndex = 1,
                evidenceQuote = "United Nations projections warned that up to two-thirds of the global population could face freshwater stress by 2025.",
                explanation = "The passage says two-thirds, contradicting 'half' (False)."
            ),
            ReadingQuestionItem(
                id = "t14_q11", number = 11,
                groupTitle = "Questions 9–11 · True / False / Not Given",
                groupInstruction = "Do the following statements agree with the information in the passage?",
                typeLabel = "True / False / Not Given", strategyTag = "Detail Verification",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Destructive flooding shifts across different continents as the seasons turn.",
                options = listOf("True", "False", "Not Given"),
                correctIndex = 0,
                evidenceQuote = "Destructive floods now rotate across continents with the shifting seasons",
                explanation = "Paragraph I directly confirms this statement (True)."
            )
        )
    ),

    // TEST 15 — Adapted from "Great Migrations"
    AcademicReadingTest(
        number = 15,
        id = "rd_test_15_great_migrations",
        title = "Instinct and Corridors: The Science of Animal Migration",
        subtitle = "Competing biological definitions and protecting pronghorn bottlenecks",
        category = ReadingCategory.NATURE_ECOLOGY,
        strategyFocus = "Note Fill · Paragraph Match · Short Answer",
        recommendedMinutes = 18,
        questionTypesPreview = "Note Fill · Paragraph Match · Short Answer",
        paragraphs = listOf(
            "A. Animal migration entails far more than casual wandering. Broadly, it refers to regular—often seasonal—journeys guided by inherited instinct whose payoff arrives only at the destination. Evolutionary biologist Hugh Dingle identifies five traits that appear in varying combinations across migrations: prolonged travel beyond familiar home ranges; relatively straight rather than meandering paths; specialised preparation such as heavy pre-journey feeding; dedicated energy allocation; and unwavering focus that resists distractions along the route.",
            "B. Consider the Arctic tern on its epic 20,000-kilometre voyage from southern South America to the high Arctic. If an observer tosses a fish from a boat, opportunistic coastal gulls swoop greedily for the handout, whereas the migrating tern ignores it entirely and flies onward.",
            "C. Driven by a deep biological imperative, the tern defers feeding, resting, and mating until journey's end. Every watt of effort serves a single objective: reaching its destination on schedule.",
            "D. That reward awaits along Arctic shorelines where flocks converge at the precise window of summer abundance to lay eggs and raise chicks.",
            "E. Biologists nonetheless define migration differently depending on the species they study. Joel Berger of the University of Montana, who tracks the American pronghorn and other large mammals, prefers a crisp practical definition: seasonal round-trip movements between a home range and another habitat to exploit resources unavailable year-round in one place.",
            "F. Yet narrower definitions miss remarkable migrations at smaller scales. Microscopic ocean zooplankton migrate vertically every day—rising toward sunlit waters at night to feed and sinking into darker depths by day to dodge predators. Aphids, after exhausting tender shoots on one plant, produce winged offspring that fly to a fresh host plant and never return to their birthplace.",
            "G. Because Dingle studies insects, his five-trait framework is intentionally broader than Berger's. It captures how departing aphids become drawn to blue skylight at launch, then switch attraction toward yellow plant hues when ready to land.",
            "H. Heavy pre-flight feeding in migratory birds fits Dingle's model too, uniting phenomena as varied as Serengeti wildebeest herds and tiny aphids under shared evolutionary logic. Across nearly every taxon, however, human land development is increasingly severing ancient migration corridors.",
            "I. The American pronghorn—resembling an antelope though evolutionarily distinct—is the fastest land mammal in the Western Hemisphere. One herd summers in the mountain meadows of Grand Teton National Park, then follows a rigid, narrow trail across rivers down to wind-scoured sagebrush plains for winter. Their survival hinges on passing three tight geographic bottlenecks each spring and autumn; blocked from crossing, the animals risk starving in deep mountain snow.",
            "J. Relying on keen distance vision and sprinting speed to evade predators, pronghorns require open terrain. At one critical bottleneck where wooded hills narrow into a V-shaped valley, private home construction has squeezed the open corridor to barely 150 metres wide—threatening to sever the herd's lifeline completely.",
            "K. Conservation scientists and US National Park Service managers are now working to protect migratory behaviours themselves, not merely isolated reserves. A National Forest has formally designated the pronghorn's route across public land as a protected corridor, yet federal agencies hold no authority over private plots inside key bottlenecks. For long-distance migrants crossing multiple national borders, preserving safe passage will demand both scientific insight and political resolve."
        ),
        questions = listOf(
            ReadingQuestionItem(
                id = "t15_q1", number = 1,
                groupTitle = "Questions 1–4 · Note Completion",
                groupInstruction = "Complete the notes using NO MORE THAN TWO WORDS from the passage.",
                contextLead = "Key Features of Migration",
                typeLabel = "Note Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Hugh Dingle notes that migration involves specialised preparation such as heavy ______ before departure.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("pre-journey feeding", "feeding", "pre-flight feeding"),
                evidenceQuote = "specialised preparation such as heavy pre-journey feeding",
                explanation = "Paragraph A cites heavy pre-journey feeding (and Paragraph H mentions pre-flight feeding)."
            ),
            ReadingQuestionItem(
                id = "t15_q2", number = 2,
                groupTitle = "Questions 1–4 · Note Completion",
                groupInstruction = "Complete the notes using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Note Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Ocean zooplankton migrate ______ every single day.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("vertically"),
                evidenceQuote = "Microscopic ocean zooplankton migrate vertically every day",
                explanation = "Paragraph F specifies that zooplankton migrate vertically."
            ),
            ReadingQuestionItem(
                id = "t15_q3", number = 3,
                groupTitle = "Questions 1–4 · Note Completion",
                groupInstruction = "Complete the notes using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Note Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Dingle's five-trait definition is intentionally broader than ______'s model.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("Berger", "Joel Berger"),
                evidenceQuote = "his five-trait framework is intentionally broader than Berger's.",
                explanation = "Paragraph G contrasts Dingle's framework with Berger's."
            ),
            ReadingQuestionItem(
                id = "t15_q4", number = 4,
                groupTitle = "Questions 1–4 · Note Completion",
                groupInstruction = "Complete the notes using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Note Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "A ______ has formally designated the pronghorn's route across public land as a protected corridor.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("National Forest"),
                evidenceQuote = "A National Forest has formally designated the pronghorn's route across public land as a protected corridor",
                explanation = "Paragraph K credits a National Forest."
            ),
            ReadingQuestionItem(
                id = "t15_q5", number = 5,
                groupTitle = "Questions 5–9 · Matching Paragraph Information",
                groupInstruction = "Which paragraph (A–K) contains the following information?",
                typeLabel = "Paragraph Matching", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "A migrating seabird ignores a tossed fish while local gulls dive eagerly for it.",
                options = listOf("A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K"),
                correctIndex = 1,
                evidenceQuote = "opportunistic coastal gulls swoop greedily for the handout, whereas the migrating tern ignores it entirely",
                explanation = "Paragraph B illustrates single-minded focus with the Arctic tern and gulls."
            ),
            ReadingQuestionItem(
                id = "t15_q6", number = 6,
                groupTitle = "Questions 5–9 · Matching Paragraph Information",
                groupInstruction = "Which paragraph (A–K) contains the following information?",
                typeLabel = "Paragraph Matching", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Winged insect offspring fly to a new host plant without ever returning to where they started.",
                options = listOf("A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K"),
                correctIndex = 5,
                evidenceQuote = "Aphids, after exhausting tender shoots on one plant, produce winged offspring that fly to a fresh host plant and never return",
                explanation = "Paragraph F describes one-way aphid migration."
            ),
            ReadingQuestionItem(
                id = "t15_q7", number = 7,
                groupTitle = "Questions 5–9 · Matching Paragraph Information",
                groupInstruction = "Which paragraph (A–K) contains the following information?",
                typeLabel = "Paragraph Matching", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "How aphids shift sensitivity from blue skylight to yellow hues during their flight.",
                options = listOf("A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K"),
                correctIndex = 6,
                evidenceQuote = "departing aphids become drawn to blue skylight at launch, then switch attraction toward yellow plant hues when ready to land.",
                explanation = "Paragraph G details aphids' light-colour responses."
            ),
            ReadingQuestionItem(
                id = "t15_q8", number = 8,
                groupTitle = "Questions 5–9 · Matching Paragraph Information",
                groupInstruction = "Which paragraph (A–K) contains the following information?",
                typeLabel = "Paragraph Matching", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Private houses narrowing a V-shaped migration valley to just 150 metres across.",
                options = listOf("A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K"),
                correctIndex = 9,
                evidenceQuote = "private home construction has squeezed the open corridor to barely 150 metres wide",
                explanation = "Paragraph J describes the 150-metre bottleneck."
            ),
            ReadingQuestionItem(
                id = "t15_q9", number = 9,
                groupTitle = "Questions 5–9 · Matching Paragraph Information",
                groupInstruction = "Which paragraph (A–K) contains the following information?",
                typeLabel = "Paragraph Matching", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Why the pronghorn is noted as the swiftest land mammal in the Western Hemisphere.",
                options = listOf("A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K"),
                correctIndex = 8,
                evidenceQuote = "The American pronghorn—resembling an antelope though evolutionarily distinct—is the fastest land mammal in the Western Hemisphere.",
                explanation = "Paragraph I introduces the pronghorn's speed and seasonal range."
            ),
            ReadingQuestionItem(
                id = "t15_q10", number = 10,
                groupTitle = "Questions 10–12 · Short Answer Questions",
                groupInstruction = "Answer using NO MORE THAN THREE WORDS from the passage.",
                typeLabel = "Short Answer", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Which biologist proposed five defining traits of animal migration?",
                wordLimitHint = "NO MORE THAN THREE WORDS",
                acceptedAnswers = listOf("Hugh Dingle", "Dingle"),
                evidenceQuote = "Evolutionary biologist Hugh Dingle identifies five traits",
                explanation = "Paragraph A names Hugh Dingle."
            ),
            ReadingQuestionItem(
                id = "t15_q11", number = 11,
                groupTitle = "Questions 10–12 · Short Answer Questions",
                groupInstruction = "Answer using NO MORE THAN THREE WORDS from the passage.",
                typeLabel = "Short Answer", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Which bird undertakes a 20,000-kilometre flight from southern South America to the Arctic?",
                wordLimitHint = "NO MORE THAN THREE WORDS",
                acceptedAnswers = listOf("Arctic tern", "the Arctic tern"),
                evidenceQuote = "Consider the Arctic tern on its epic 20,000-kilometre voyage from southern South America to the high Arctic.",
                explanation = "Paragraph B identifies the Arctic tern."
            ),
            ReadingQuestionItem(
                id = "t15_q12", number = 12,
                groupTitle = "Questions 10–12 · Short Answer Questions",
                groupInstruction = "Answer using NO MORE THAN THREE WORDS from the passage.",
                typeLabel = "Short Answer", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "How do ocean zooplankton reach their food at night?",
                wordLimitHint = "NO MORE THAN THREE WORDS",
                acceptedAnswers = listOf("rising", "rising upward", "upward movement", "migrate vertically"),
                evidenceQuote = "rising toward sunlit waters at night to feed and sinking into darker depths by day",
                explanation = "Paragraph F states zooplankton rise toward surface waters at night to feed."
            )
        )
    )
)
