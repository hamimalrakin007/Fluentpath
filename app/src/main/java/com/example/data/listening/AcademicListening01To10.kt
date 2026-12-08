package com.example.data.listening

import com.example.data.model.IeltsTrack
import com.example.util.ExaminerAccent

val AcademicListening01To10: List<ListeningDrillTest> = listOf(
    // AC-01 — Inspired by CAM IELTS Test 1 Part 4
    ListeningDrillTest(
        number = 1,
        id = "ac_listen_01_caffeine_sleep",
        track = IeltsTrack.ACADEMIC,
        partLabel = "Part 4 · University Lecture",
        title = "Caffeine, Sleep Debt, and Concentration",
        subtitle = "Adenosine receptors, late-afternoon half-life, and exam recall performance",
        topicTag = "Psychology",
        recommendedAccent = ExaminerAccent.BRITISH,
        distractorFocus = "Time half-life & physiological misconceptions",
        script = "Good morning everyone. Today's cognitive psychology lecture examines how caffeine interacts with cumulative sleep debt among university students. Many undergraduates assume coffee actually generates fresh mental energy. In reality, caffeine simply blocks adenosine—a chemical messenger that accumulates in the brain throughout the day to signal drowsiness. Once caffeine wears off, all that pent-up adenosine floods the receptors at once, creating the notorious afternoon crash. Timing matters more than dose alone. While peak alertness occurs roughly forty-five minutes after drinking espresso, caffeine's average half-life is about five hours—not two hours as students frequently guess. That means a double latte at four in the afternoon leaves half its stimulant circulating at nine p.m., fragmenting deep slow-wave sleep. In our department's 2024 memory trial, rested students outperformed sleep-deprived peers who drank three coffees by twenty-two percent on complex recall tasks. Crucially, the caffeinated group rated their own focus as excellent, revealing that stimulants mask fatigue without restoring memory consolidation.",
        questions = listOf(
            ListeningQuestionItem(
                id = "ac01_q1", number = 1, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Caffeine prevents drowsiness by blocking a brain chemical called ________.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("adenosine"),
                audioCue = "caffeine simply blocks adenosine—a chemical messenger that accumulates in the brain",
                distractorNote = "Listen for the exact scientific noun rather than 'energy'."
            ),
            ListeningQuestionItem(
                id = "ac01_q2", number = 2, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Peak alertness typically arrives about ________ minutes after drinking espresso.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("45", "forty-five", "forty five"),
                audioCue = "peak alertness occurs roughly forty-five minutes after drinking espresso",
                distractorNote = "Do not confuse peak onset (45 minutes) with half-life (5 hours)."
            ),
            ListeningQuestionItem(
                id = "ac01_q3", number = 3, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "What is caffeine's average half-life in the body according to the lecturer?",
                options = listOf("About two hours", "About five hours", "About nine hours"),
                correctIndex = 1,
                audioCue = "caffeine's average half-life is about five hours—not two hours as students frequently guess.",
                distractorNote = "'Two hours' is explicitly rejected as a common student misconception."
            ),
            ListeningQuestionItem(
                id = "ac01_q4", number = 4, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "What surprising finding emerged from the department's 2024 memory trial?",
                options = listOf(
                    "Caffeinated students scored 22% higher on complex recall.",
                    "Rested students felt less confident than caffeinated students.",
                    "Sleep-deprived coffee drinkers misjudged how well they were performing."
                ),
                correctIndex = 2,
                audioCue = "the caffeinated group rated their own focus as excellent, revealing that stimulants mask fatigue without restoring memory consolidation.",
                distractorNote = "Rested students—not caffeinated ones—scored 22% higher."
            ),
            ListeningQuestionItem(
                id = "ac01_q5", number = 5, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Late-afternoon caffeine primarily disrupts deep slow-wave sleep and harms memory ________.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("consolidation"),
                audioCue = "stimulants mask fatigue without restoring memory consolidation.",
                distractorNote = "Listen carefully for the final summary noun at the close of the lecture."
            )
        )
    ),

    // AC-02 — Inspired by CAM IELTS Test 1 Part 3
    ListeningDrillTest(
        number = 2,
        id = "ac_listen_02_sleep_experiment",
        track = IeltsTrack.ACADEMIC,
        partLabel = "Part 3 · Research Tutorial",
        title = "A Classroom Experiment on Sleep and Study Habits",
        subtitle = "Designing participant logs, controlling variables, and refining sample size",
        topicTag = "Research Methods",
        recommendedAccent = ExaminerAccent.AUSTRALIAN,
        distractorFocus = "Speaker disagreement & revised decisions",
        script = "Tutor: Welcome back, Maya and Liam. Let's review your draft proposal for the undergraduate sleep-and-study experiment. Maya: Originally we planned to recruit sixty volunteers across four faculties, but after checking ethics deadlines we scaled it back to thirty-six first-year students from Engineering alone. Tutor: Smart move on manageability, though narrowing to one faculty limits generalisability. How will you track sleep duration? Liam: We considered handing out paper diaries, yet students always forget to fill them in accurately. Instead, the psychology lab offered to lend us thirty-six wrist actigraphs—well, actually thirty-two are working, so four students will still have to use a verified smartphone app. Maya: For the study-outcome measure, we'll compare vocabulary quiz scores at nine a.m. rather than self-reported concentration ratings. Tutor: Good decision—objective quiz metrics carry far more weight. One warning, though: ask participants to log evening screen brightness too, because blue light is a classic confounding variable you haven't controlled yet.",
        questions = listOf(
            ListeningQuestionItem(
                id = "ac02_q1", number = 1, typeLabel = "Short Answer",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "How many student volunteers do Maya and Liam now plan to recruit?",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("36", "thirty-six", "thirty six"),
                audioCue = "we scaled it back to thirty-six first-year students",
                distractorNote = "Sixty was their original plan before checking ethics deadlines."
            ),
            ListeningQuestionItem(
                id = "ac02_q2", number = 2, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "What reservation does the tutor express about sampling only Engineering students?",
                options = listOf(
                    "It will delay ethics approval.",
                    "It restricts how broadly findings can be applied.",
                    "Engineering students rarely volunteer for sleep trials."
                ),
                correctIndex = 1,
                audioCue = "narrowing to one faculty limits generalisability.",
                distractorNote = "'Limits generalisability' paraphrases restricting how broadly findings apply."
            ),
            ListeningQuestionItem(
                id = "ac02_q3", number = 3, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Because only thirty-two wrist actigraphs work, four participants will track sleep using a ________.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("smartphone app", "verified smartphone app", "app"),
                audioCue = "four students will still have to use a verified smartphone app.",
                distractorNote = "Paper diaries were rejected earlier in the turn."
            ),
            ListeningQuestionItem(
                id = "ac02_q4", number = 4, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "How will the students evaluate academic performance after sleep tracking?",
                options = listOf(
                    "Morning vocabulary quiz results",
                    "Self-reported concentration diaries",
                    "End-of-semester Engineering exam marks"
                ),
                correctIndex = 0,
                audioCue = "we'll compare vocabulary quiz scores at nine a.m. rather than self-reported concentration ratings.",
                distractorNote = "Notice 'rather than' ruling out self-reported concentration ratings."
            ),
            ListeningQuestionItem(
                id = "ac02_q5", number = 5, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "The tutor advises logging evening screen brightness to control for ________ as a confounding variable.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("blue light"),
                audioCue = "because blue light is a classic confounding variable you haven't controlled yet.",
                distractorNote = "Watch for the final tutor recommendation."
            )
        )
    ),

    // AC-03 — Inspired by CAM IELTS Test 2 Part 4
    ListeningDrillTest(
        number = 3,
        id = "ac_listen_03_restoring_peatlands",
        track = IeltsTrack.ACADEMIC,
        partLabel = "Part 4 · Environmental Lecture",
        title = "Restoring Peatlands and Carbon Storage",
        subtitle = "Sphagnum moss, drainage ditches, and rewetting northern bogs",
        topicTag = "Ecology",
        recommendedAccent = ExaminerAccent.BRITISH,
        distractorFocus = "Percentages & restoration sequence",
        script = "In today's seminar on natural climate solutions, we turn to peatlands. Although peat bogs cover barely three percent of Earth's land surface, they lock away roughly twice as much carbon as all the world's forests combined. This remarkable storage depends on waterlogged, oxygen-poor conditions where dead sphagnum moss decays extraordinarily slowly. Historically, however, governments across Britain and Northern Europe subsidised farmers to dig deep drainage ditches so bogland could be converted into pasture or commercial forestry. Once water drains out, oxygen enters the peat, triggering microbial breakdown that transforms a carbon sink into a major source of carbon dioxide and increases downstream flood risk. Modern restoration starts not by planting trees—which actually dry out bog soils further—but by installing biodegradable timber dams or peat plugs across old drainage channels. Within three to five years of rewetting, water tables rebound, wildfire severity drops sharply, and rare wading birds such as golden plovers return to breed.",
        questions = listOf(
            ListeningQuestionItem(
                id = "ac03_q1", number = 1, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Peatlands occupy only about ________ percent of the planet's land area.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("3", "three"),
                audioCue = "peat bogs cover barely three percent of Earth's land surface",
                distractorNote = "Listen for the land-coverage percentage, not carbon ratio ('twice')."
            ),
            ListeningQuestionItem(
                id = "ac03_q2", number = 2, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Carbon builds up because waterlogged conditions prevent dead ________ from decaying quickly.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("sphagnum moss", "moss"),
                audioCue = "where dead sphagnum moss decays extraordinarily slowly.",
                distractorNote = "Either 'sphagnum moss' or 'moss' fits the two-word cap."
            ),
            ListeningQuestionItem(
                id = "ac03_q3", number = 3, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Why does the lecturer advise against planting trees on damaged peat bogs?",
                options = listOf(
                    "Tree roots attract grazing livestock.",
                    "Trees draw moisture out and dry the peat further.",
                    "Saplings cannot survive northern winter frosts."
                ),
                correctIndex = 1,
                audioCue = "starts not by planting trees—which actually dry out bog soils further",
                distractorNote = "Catch the parenthetical warning embedded inside the contrast."
            ),
            ListeningQuestionItem(
                id = "ac03_q4", number = 4, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Conservationists block old drainage ditches using peat plugs or biodegradable ________.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("timber dams", "dams"),
                audioCue = "by installing biodegradable timber dams or peat plugs across old drainage channels.",
                distractorNote = "Listen for the exact material paired with peat plugs."
            ),
            ListeningQuestionItem(
                id = "ac03_q5", number = 5, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Which ecological benefit appears within three to five years of rewetting?",
                options = listOf(
                    "Commercial timber harvests resume.",
                    "Wildfire risk decreases and wading birds return.",
                    "All drainage channels refill with ocean saltwater."
                ),
                correctIndex = 1,
                audioCue = "wildfire severity drops sharply, and rare wading birds such as golden plovers return to breed.",
                distractorNote = "Look for the paraphrased ecological recovery outcomes."
            )
        )
    ),

    // AC-04 — Inspired by CAM IELTS Test 2 Part 3
    ListeningDrillTest(
        number = 4,
        id = "ac_listen_04_campus_notices",
        track = IeltsTrack.ACADEMIC,
        partLabel = "Part 3 · Seminar Discussion",
        title = "Planning an Audit of Campus Noticeboards",
        subtitle = "Visual clutter, QR engagement tracking, and student communication habits",
        topicTag = "Media & Design",
        recommendedAccent = ExaminerAccent.AMERICAN,
        distractorFocus = "Eliminated options & division of duties",
        script = "Chloe: So, Ben, for our media-studies audit of campus noticeboards, which locations should we sample? I initially picked the sports pavilion and the chemistry wing. Ben: The sports pavilion is being repainted all month, so half its boards are covered in plastic sheeting. Let's replace it with the main library foyer and keep the chemistry wing—plus add the dining hall corridor for contrast. Chloe: Great. How should we measure whether students actually read posters? Standing nearby with a clipboard will make people self-conscious. Ben: True. What if we ask three student societies to include unique short URLs—actually, QR codes are quicker for pedestrians—so we can log scans anonymously over two weeks? Chloe: Clever! And we should also photograph every board on Monday mornings to calculate what percentage of flyers are already out of date. Ben: Deal. I'll handle the QR analytics dashboard if you photograph the boards and code the typography readability scores.",
        questions = listOf(
            ListeningQuestionItem(
                id = "ac04_q1", number = 1, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Why do the students exclude the sports pavilion from their audit?",
                options = listOf(
                    "Very few undergraduates visit it on weekdays.",
                    "Renovation painting has covered its noticeboards.",
                    "The sports department refused research permission."
                ),
                correctIndex = 1,
                audioCue = "The sports pavilion is being repainted all month, so half its boards are covered in plastic sheeting.",
                distractorNote = "Eliminated first choice—classic IELTS Part 3 distractor."
            ),
            ListeningQuestionItem(
                id = "ac04_q2", number = 2, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "To replace the sports pavilion, Ben suggests auditing the main ________.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("library foyer", "library"),
                audioCue = "Let's replace it with the main library foyer and keep the chemistry wing",
                distractorNote = "Do not enter 'dining hall'—that was added as a third site."
            ),
            ListeningQuestionItem(
                id = "ac04_q3", number = 3, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Instead of short URLs, the students decide to track poster engagement using ________.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("QR codes", "qr code"),
                audioCue = "unique short URLs—actually, QR codes are quicker for pedestrians",
                distractorNote = "Catch the mid-sentence self-correction after 'actually'."
            ),
            ListeningQuestionItem(
                id = "ac04_q4", number = 4, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Why will Chloe photograph every noticeboard on Monday mornings?",
                options = listOf(
                    "To measure how many displayed posters are expired",
                    "To count how many students walk past at peak hours",
                    "To redesign the university's official logo colours"
                ),
                correctIndex = 0,
                audioCue = "photograph every board on Monday mornings to calculate what percentage of flyers are already out of date.",
                distractorNote = "'Out of date' paraphrases 'expired'."
            ),
            ListeningQuestionItem(
                id = "ac04_q5", number = 5, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Which task will Ben take responsibility for?",
                options = listOf(
                    "Scoring poster typography readability",
                    "Managing the QR analytics dashboard",
                    "Interviewing pedestrians with a clipboard"
                ),
                correctIndex = 1,
                audioCue = "I'll handle the QR analytics dashboard if you photograph the boards and code the typography readability scores.",
                distractorNote = "Distinguish Ben's role ('I'll handle') from Chloe's role ('if you...')."
            )
        )
    ),

    // AC-05 — Inspired by CAM IELTS Test 3 Part 4
    ListeningDrillTest(
        number = 5,
        id = "ac_listen_05_urban_honeybees",
        track = IeltsTrack.ACADEMIC,
        partLabel = "Part 4 · Ecology Lecture",
        title = "Urban Honeybees and Pollination Corridors",
        subtitle = "Rooftop apiaries, pesticide-free city flora, and competition with wild solitary bees",
        topicTag = "Ecology",
        recommendedAccent = ExaminerAccent.BRITISH,
        distractorFocus = "Balanced caveats & unexpected side effects",
        script = "Over the past decade, rooftop beekeeping has surged across London, Paris, and Melbourne, with hotels and office towers installing hives to signal green credentials. Surprisingly, urban honeybees often produce larger honey yields and suffer fewer colony losses than rural hives. Cities offer two unexpected advantages: first, municipal parks and balcony planters provide a staggered succession of ornamental blossoms from early spring through late autumn, avoiding the boom-and-bust nectar famines of single-crop farmland. Second, urban areas typically apply far lower volumes of agricultural neonicotinoid pesticides. Yet entomologists now sound an important note of caution. Honeybees are domesticated livestock, not an endangered wildlife species. When city centres pack dozens of high-density hives onto neighbouring roofs, tens of thousands of honeybees can outcompete native solitary bees and bumblebees for limited pollen, while occasionally spreading viral mites at shared flowers. Ecologists therefore recommend planting diverse native meadow strips before adding any new urban hives.",
        questions = listOf(
            ListeningQuestionItem(
                id = "ac05_q1", number = 1, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Why do urban honeybees often avoid nectar shortages seen in rural farmland?",
                options = listOf(
                    "City beekeepers feed them sugar syrup year-round.",
                    "City gardens and parks bloom continuously across several seasons.",
                    "Urban winters are completely free of frost."
                ),
                correctIndex = 1,
                audioCue = "municipal parks and balcony planters provide a staggered succession of ornamental blossoms from early spring through late autumn",
                distractorNote = "Paraphrase of 'staggered succession of blossoms' vs monoculture farmland."
            ),
            ListeningQuestionItem(
                id = "ac05_q2", number = 2, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "City bees face lower exposure to agricultural ________ than rural colonies.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("pesticides", "neonicotinoid pesticides"),
                audioCue = "urban areas typically apply far lower volumes of agricultural neonicotinoid pesticides.",
                distractorNote = "Either 'pesticides' or 'neonicotinoid pesticides' is accepted."
            ),
            ListeningQuestionItem(
                id = "ac05_q3", number = 3, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "What ecological problem can overcrowding rooftops with honeybee hives create?",
                options = listOf(
                    "It reduces native bird populations around hotels.",
                    "It increases competition for pollen with wild solitary bees.",
                    "It prevents ornamental flowers from producing nectar."
                ),
                correctIndex = 1,
                audioCue = "tens of thousands of honeybees can outcompete native solitary bees and bumblebees for limited pollen",
                distractorNote = "Listen for the shift after 'Yet entomologists now sound an important note of caution'."
            ),
            ListeningQuestionItem(
                id = "ac05_q4", number = 4, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Dense honeybee colonies can also transmit viral ________ to wild pollinators at shared flowers.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("mites"),
                audioCue = "while occasionally spreading viral mites at shared flowers.",
                distractorNote = "Focus on the specific biological threat mentioned."
            ),
            ListeningQuestionItem(
                id = "ac05_q5", number = 5, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Before installing more hives, ecologists advise creating diverse native ________.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("meadow strips", "meadows"),
                audioCue = "Ecologists therefore recommend planting diverse native meadow strips before adding any new urban hives.",
                distractorNote = "Listen for the closing recommendation."
            )
        )
    ),

    // AC-06 — Inspired by CAM IELTS Test 3 Part 3
    ListeningDrillTest(
        number = 6,
        id = "ac_listen_06_food_waste_assignment",
        track = IeltsTrack.ACADEMIC,
        partLabel = "Part 3 · Project Review",
        title = "Campus Food-Waste Measurement Assignment",
        subtitle = "Trayless dining trials, bin-weighing methodology, and surprise plate-waste drivers",
        topicTag = "Sustainability",
        recommendedAccent = ExaminerAccent.AUSTRALIAN,
        distractorFocus = "Unexpected data findings & rejected interventions",
        script = "Priya: Have you finished analysing the cafeteria bin weights from our sustainability assignment, Owen? Owen: Just wrapped it up, and one result completely overturned my hypothesis. I assumed salad-bar leftovers caused most of the waste, yet starchy side dishes—especially chips and rice—accounted for nearly forty-four percent by weight. Priya: Really? Why so much rice and chips? Owen: Because kitchen staff serve oversized default scoops unless students ask for smaller portions. We also tested removing plastic trays during week two. That single change cut total plate waste by eighteen percent—not the thirty percent our textbook claimed, still impressive though. Priya: What about the reminder posters beside the dish return? Owen: Honestly, those posters barely moved the needle—waste stayed flat whenever trays were put back. For our presentation slides, let's propose two practical policies for catering management: keep dining halls trayless and introduce half-portion options at the hot counter.",
        questions = listOf(
            ListeningQuestionItem(
                id = "ac06_q1", number = 1, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Which food category unexpectedly generated the largest share of waste by weight?",
                options = listOf("Salad-bar vegetables", "Starchy side dishes", "Packaged desserts"),
                correctIndex = 1,
                audioCue = "starchy side dishes—especially chips and rice—accounted for nearly forty-four percent by weight.",
                distractorNote = "Salad-bar leftovers were Owen's incorrect initial hypothesis."
            ),
            ListeningQuestionItem(
                id = "ac06_q2", number = 2, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Removing plastic dining trays reduced overall plate waste by ________ percent.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("18", "eighteen"),
                audioCue = "cut total plate waste by eighteen percent—not the thirty percent our textbook claimed",
                distractorNote = "Avoid '30' (the textbook claim) and '44' (starchy waste share)."
            ),
            ListeningQuestionItem(
                id = "ac06_q3", number = 3, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "How effective were the awareness posters near the dish return?",
                options = listOf(
                    "They worked almost as well as removing trays.",
                    "They had virtually no measurable impact.",
                    "They caused students to stop ordering hot meals."
                ),
                correctIndex = 1,
                audioCue = "those posters barely moved the needle—waste stayed flat whenever trays were put back.",
                distractorNote = "'Barely moved the needle' is an idiom meaning almost no effect."
            ),
            ListeningQuestionItem(
                id = "ac06_q4", number = 4, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Oversized default ________ from kitchen staff contributed heavily to leftover chips and rice.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("scoops", "portions"),
                audioCue = "kitchen staff serve oversized default scoops unless students ask for smaller portions.",
                distractorNote = "Listen closely for the exact cause Owen gives."
            ),
            ListeningQuestionItem(
                id = "ac06_q5", number = 5, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Alongside trayless dining, the students will recommend introducing ________ options at the hot counter.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("half-portion", "half portion"),
                audioCue = "introduce half-portion options at the hot counter.",
                distractorNote = "Hyphenated words normalize seamlessly."
            )
        )
    ),

    // AC-07 — Inspired by CAM IELTS Test 4 & 10 Part 4
    ListeningDrillTest(
        number = 7,
        id = "ac_listen_07_natural_cork",
        track = IeltsTrack.ACADEMIC,
        partLabel = "Part 4 · Materials Lecture",
        title = "How Natural Cork Is Harvested and Processed",
        subtitle = "Mediterranean oak bark, cellular elasticity, and sustainable nine-year cycles",
        topicTag = "Materials Science",
        recommendedAccent = ExaminerAccent.BRITISH,
        distractorFocus = "Harvest intervals & structural properties",
        script = "Today we look at one of nature's most extraordinary renewable materials: cork, harvested from the outer bark of the Mediterranean cork oak, Quercus suber. Unlike timber logging, harvesting cork never fells the tree. Skilled strippers use crescent-shaped axes to peel away the outer bark during summer months—strictly between May and August—when sap flow lets the layer detach without wounding the living trunk beneath. Patience is essential: a young oak must grow for twenty-five years before its first 'virgin' harvest, which is too coarse for wine stoppers and goes instead into flooring and acoustic insulation. Only after the third stripping—with mandatory nine-year rest intervals between harvests—does the bark achieve the velvety smoothness required for fine wine corks. Under a microscope, a single cubic centimetre contains nearly forty million honeycomb-like cells filled with an air-like gas and coated in suberin, a waxy substance that makes cork waterproof, fire-retardant, and remarkably elastic.",
        questions = listOf(
            ListeningQuestionItem(
                id = "ac07_q1", number = 1, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Workers strip outer oak bark only between May and ________ to avoid harming the living trunk.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("August"),
                audioCue = "strictly between May and August—when sap flow lets the layer detach",
                distractorNote = "Listen for the closing month of the summer harvest window."
            ),
            ListeningQuestionItem(
                id = "ac07_q2", number = 2, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "A cork oak must mature for ________ years before its first 'virgin' stripping.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("25", "twenty-five", "twenty five"),
                audioCue = "a young oak must grow for twenty-five years before its first 'virgin' harvest",
                distractorNote = "Do not confuse first-harvest age (25) with subsequent cycles (9)."
            ),
            ListeningQuestionItem(
                id = "ac07_q3", number = 3, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "What is the coarse bark from the very first harvest mainly used for?",
                options = listOf(
                    "Premium sparkling wine stoppers",
                    "Flooring and acoustic insulation",
                    "Paper pulp and packaging twine"
                ),
                correctIndex = 1,
                audioCue = "which is too coarse for wine stoppers and goes instead into flooring and acoustic insulation.",
                distractorNote = "Wine stoppers are explicitly excluded for the first harvest."
            ),
            ListeningQuestionItem(
                id = "ac07_q4", number = 4, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Harvesters must leave a mandatory ________-year interval between bark strippings.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("9", "nine"),
                audioCue = "with mandatory nine-year rest intervals between harvests",
                distractorNote = "Listen for the recurring cycle duration."
            ),
            ListeningQuestionItem(
                id = "ac07_q5", number = 5, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Cork's waterproof quality comes from a natural waxy coating called ________.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("suberin"),
                audioCue = "coated in suberin, a waxy substance that makes cork waterproof",
                distractorNote = "Focus on the exact chemical name."
            )
        )
    ),

    // AC-08 — Inspired by CAM IELTS Test 4 Part 3
    ListeningDrillTest(
        number = 8,
        id = "ac_listen_08_film_equipment",
        track = IeltsTrack.ACADEMIC,
        partLabel = "Part 3 · Academic Discussion",
        title = "Research Project on the History of Film Equipment",
        subtitle = "Nitrate film hazards, portable 16mm cameras, and sound-synchronisation breakthroughs",
        topicTag = "History & Media",
        recommendedAccent = ExaminerAccent.AMERICAN,
        distractorFocus = "Chronology & narrowing scope",
        script = "Noah: Hannah, Dr Patel said our outline on the history of cinema cameras tries to cram in too many eras. We need to trim it down. Hannah: Agreed. Instead of starting with Victorian magic lanterns, let's begin in the 1920s when studios shifted from hand-cranked cameras to motorised blimped cameras—those heavy soundproof casings needed once synchronised dialogue arrived. Noah: Good idea, because early microphones picked up camera whirring immediately. Then for our second section, I really want to highlight the lightweight 16-millimetre portable cameras of the late 1950s. They freed documentary makers to film on city streets instead of rigid studio stages. Hannah: Definitely—and let's add a brief note on why archives still struggle with early celluloid nitrate film. It wasn't just fragile; nitrate stock actually self-ignites if stored too warmly, which is why so many silent classics vanished before safety acetate film took over. Noah: Brilliant angle. I'll pull technical schematics from the national film archive while you draft the documentary case studies.",
        questions = listOf(
            ListeningQuestionItem(
                id = "ac08_q1", number = 1, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "What feedback did Dr Patel give on the students' initial project outline?",
                options = listOf(
                    "It lacked enough visual schematics.",
                    "It attempted to cover too many historical periods.",
                    "It focused excessively on silent films."
                ),
                correctIndex = 1,
                audioCue = "Dr Patel said our outline on the history of cinema cameras tries to cram in too many eras.",
                distractorNote = "'Cram in too many eras' paraphrases covering too many historical periods."
            ),
            ListeningQuestionItem(
                id = "ac08_q2", number = 2, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Heavy soundproof camera casings were introduced in the 1920s because early ________ recorded motor noise.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("microphones"),
                audioCue = "because early microphones picked up camera whirring immediately.",
                distractorNote = "Listen for the exact recording hardware."
            ),
            ListeningQuestionItem(
                id = "ac08_q3", number = 3, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "How did portable 16mm cameras transform filmmaking in the late 1950s?",
                options = listOf(
                    "They made colour animation much cheaper.",
                    "They enabled documentary crews to shoot freely on real streets.",
                    "They eliminated the need for electrical batteries."
                ),
                correctIndex = 1,
                audioCue = "They freed documentary makers to film on city streets instead of rigid studio stages.",
                distractorNote = "Contrast 'city streets' with 'rigid studio stages'."
            ),
            ListeningQuestionItem(
                id = "ac08_q4", number = 4, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Archivists lost many silent films because early celluloid ________ film can self-ignite in warm storage.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("nitrate"),
                audioCue = "nitrate stock actually self-ignites if stored too warmly",
                distractorNote = "Do not enter 'acetate'—that was the safer replacement."
            ),
            ListeningQuestionItem(
                id = "ac08_q5", number = 5, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Noah will gather technical ________ from the national film archive.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("schematics"),
                audioCue = "I'll pull technical schematics from the national film archive",
                distractorNote = "Catch the exact document type Noah is sourcing."
            )
        )
    ),

    // AC-09 — Inspired by CAM IELTS Test 5 Part 4
    ListeningDrillTest(
        number = 9,
        id = "ac_listen_09_campus_footbridges",
        track = IeltsTrack.ACADEMIC,
        partLabel = "Part 4 · Engineering Lecture",
        title = "Engineering Resilient Campus Footbridges",
        subtitle = "Synchronous lateral sway, tuned mass dampers, and lightweight composite decks",
        topicTag = "Engineering",
        recommendedAccent = ExaminerAccent.BRITISH,
        distractorFocus = "Cause of sway & engineering remedies",
        script = "When civil engineers design slender pedestrian footbridges across university rivers or arterial roads, raw load strength is rarely the trickiest hurdle. Far trickier is vibration control. In June 2000, London's celebrated Millennium Footbridge famously closed just two days after opening because crowds walking across it triggered unexpected sideways oscillation. Crucially, the bridge was not collapsing from weight; rather, tiny lateral movements caused pedestrians to adjust their stride subconsciously in unison—a feedback loop known as synchronous lateral excitation. Modern footbridge designers prevent this phenomenon in two complementary ways. First, during design, finite-element software ensures the bridge's natural frequency stays well clear of normal walking rhythms around two steps per second. Second, engineers install concealed tuned mass dampers—heavy steel counterweights suspended on springs beneath the deck that swing out of phase to absorb vibration energy. Meanwhile, fibre-reinforced polymer decks are gaining popularity on university campuses because they weigh a quarter as much as concrete and resist winter de-icing salt corrosion.",
        questions = listOf(
            ListeningQuestionItem(
                id = "ac09_q1", number = 1, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "What actually caused the famous swaying on London's Millennium Footbridge in 2000?",
                options = listOf(
                    "Excessive pedestrian weight overloading the cables",
                    "Pedestrians unconsciously matching their footsteps to sideways motion",
                    "Strong winter gusts blowing down the river"
                ),
                correctIndex = 1,
                audioCue = "tiny lateral movements caused pedestrians to adjust their stride subconsciously in unison—a feedback loop known as synchronous lateral excitation.",
                distractorNote = "Excessive weight is explicitly ruled out."
            ),
            ListeningQuestionItem(
                id = "ac09_q2", number = 2, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Engineers keep a bridge's natural frequency away from average human walking rhythms of about ________ steps per second.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("2", "two"),
                audioCue = "normal walking rhythms around two steps per second.",
                distractorNote = "Listen for the exact rhythm figure."
            ),
            ListeningQuestionItem(
                id = "ac09_q3", number = 3, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Hidden beneath the deck, ________ absorb vibrations by swinging opposite to the bridge's motion.",
                wordLimitHint = "NO MORE THAN THREE WORDS",
                acceptedAnswers = listOf("tuned mass dampers", "steel counterweights", "dampers"),
                audioCue = "install concealed tuned mass dampers—heavy steel counterweights suspended on springs",
                distractorNote = "Both 'tuned mass dampers' and 'steel counterweights' accurately name the device."
            ),
            ListeningQuestionItem(
                id = "ac09_q4", number = 4, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Why are fibre-reinforced polymer decks attractive for modern campus footbridges?",
                options = listOf(
                    "They are far lighter than concrete and resist salt corrosion.",
                    "They eliminate the need for bridge handrails.",
                    "They cost half as much as timber planks."
                ),
                correctIndex = 0,
                audioCue = "they weigh a quarter as much as concrete and resist winter de-icing salt corrosion.",
                distractorNote = "Look for the two combined material advantages."
            ),
            ListeningQuestionItem(
                id = "ac09_q5", number = 5, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Fibre-reinforced decks withstand corrosion triggered by winter de-icing ________.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("salt"),
                audioCue = "resist winter de-icing salt corrosion.",
                distractorNote = "Single exact word from the closing clause."
            )
        )
    ),

    // AC-10 — Inspired by CAM IELTS Test 5 Part 3
    ListeningDrillTest(
        number = 10,
        id = "ac_listen_10_seating_choices",
        track = IeltsTrack.ACADEMIC,
        partLabel = "Part 3 · Research Tutorial",
        title = "Studying Library Seating Choices and Focus",
        subtitle = "Territorial spacing, natural daylight preference, and power-socket clustering",
        topicTag = "Architecture",
        recommendedAccent = ExaminerAccent.AUSTRALIAN,
        distractorFocus = "Surprising top factor & observational ethics",
        script = "Supervisor: Let's look at your preliminary findings on where undergraduates choose to sit in the central library, Zara. Zara: Before observing, I expected quiet acoustic zones to be the number-one priority. Surprisingly, access to mains power sockets topped every other factor—nearly seventy-four percent of solo students bypassed empty window tables if no outlet was within arm's reach. Supervisor: Fascinating! What about natural daylight? Zara: Daylight ranked second, especially among students reading printed books rather than laptops, because bright glare actually drove laptop users away from south-facing glass between noon and two p.m. I also noticed strong territorial spacing: when a four-seat table already has one occupant, the next newcomer almost always sits diagonally opposite rather than directly beside them. Supervisor: Very clear spatial psychology. For your final write-up, just make sure you anonymise your seating heat-maps and drop any reference to students' clothing colours so nobody can be identified.",
        questions = listOf(
            ListeningQuestionItem(
                id = "ac10_q1", number = 1, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Which factor ranked highest in determining where solo students sat?",
                options = listOf("Quiet acoustic insulation", "Proximity to electrical power sockets", "Direct southern sunlight"),
                correctIndex = 1,
                audioCue = "access to mains power sockets topped every other factor",
                distractorNote = "Quiet acoustic zones were Zara's pre-study expectation, not the actual result."
            ),
            ListeningQuestionItem(
                id = "ac10_q2", number = 2, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Almost ________ percent of solo learners skipped empty window seats lacking nearby outlets.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("74", "seventy-four", "seventy four"),
                audioCue = "nearly seventy-four percent of solo students bypassed empty window tables if no outlet was within arm's reach.",
                distractorNote = "Listen accurately for 74%."
            ),
            ListeningQuestionItem(
                id = "ac10_q3", number = 3, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Why did laptop users avoid south-facing windows around midday?",
                options = listOf(
                    "The wireless signal dropped near the glass.",
                    "Strong sunlight glare made screens difficult to read.",
                    "Heating vents under the windows were too noisy."
                ),
                correctIndex = 1,
                audioCue = "bright glare actually drove laptop users away from south-facing glass between noon and two p.m.",
                distractorNote = "Contrast printed-book readers with laptop users."
            ),
            ListeningQuestionItem(
                id = "ac10_q4", number = 4, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "At a four-seat table with one person seated, a second student typically sits ________ opposite.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("diagonally"),
                audioCue = "the next newcomer almost always sits diagonally opposite rather than directly beside them.",
                distractorNote = "Exact adverb describing spatial spacing."
            ),
            ListeningQuestionItem(
                id = "ac10_q5", number = 5, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "To protect student anonymity, the supervisor advises removing notes about ________ colours.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("clothing"),
                audioCue = "drop any reference to students' clothing colours so nobody can be identified.",
                distractorNote = "Catch the ethical instruction at the end."
            )
        )
    )
)
