package com.example.data.listening

import com.example.data.model.IeltsTrack
import com.example.util.ExaminerAccent

val AcademicListening11To20: List<ListeningDrillTest> = listOf(
    // AC-11 — Inspired by CAM IELTS Test 6 Part 4
    ListeningDrillTest(
        number = 11,
        id = "ac_listen_11_community_archive",
        track = IeltsTrack.ACADEMIC,
        partLabel = "Part 4 · Heritage Lecture",
        title = "Creating a Digital Community Archive",
        subtitle = "Metadata standards, oral-history consent forms, and open-format preservation",
        topicTag = "History & Media",
        recommendedAccent = ExaminerAccent.BRITISH,
        distractorFocus = "File formats & preservation pitfalls",
        script = "Community archives preserve the everyday letters, shop ledgers, and voice memories that national museums routinely overlook. Yet turning shoeboxes of family memorabilia into a lasting digital collection demands more than a fast flatbed scanner. The number-one cause of failed grassroots archives is poor metadata: scanning five hundred photographs without recording dates, street names, and contributors' permissions quickly creates an unsearchable digital attic. Archival specialists also warn against saving master copies solely as compressed JPEG images, which lose fine detail every time they are re-edited; instead, preservation masters should be captured as uncompressed TIFF files, with smaller copies generated for web browsing. Equally vital is written copyright clearance signed on the very day residents bring items to a scanning clinic—chasing signatures six months later almost always fails. Finally, store redundant backups across at least two geographically separate servers plus an offline hard drive kept in a fireproof cabinet.",
        questions = listOf(
            ListeningQuestionItem(
                id = "ac11_q1", number = 1, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "The most common reason grassroots digital archives fail is inadequate ________.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("metadata"),
                audioCue = "The number-one cause of failed grassroots archives is poor metadata",
                distractorNote = "Not 'scanners'—listen for the primary failure cause."
            ),
            ListeningQuestionItem(
                id = "ac11_q2", number = 2, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Specialists recommend storing archival master images as uncompressed ________ files.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("TIFF", "tiff"),
                audioCue = "preservation masters should be captured as uncompressed TIFF files",
                distractorNote = "JPEG is mentioned first as the format to avoid for masters."
            ),
            ListeningQuestionItem(
                id = "ac11_q3", number = 3, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "When should archivists obtain written copyright clearance from donors?",
                options = listOf(
                    "Six months after the website launches",
                    "On the same day items are brought in for scanning",
                    "Only if photographs are older than fifty years"
                ),
                correctIndex = 1,
                audioCue = "written copyright clearance signed on the very day residents bring items to a scanning clinic",
                distractorNote = "Waiting six months is explicitly warned against."
            ),
            ListeningQuestionItem(
                id = "ac11_q4", number = 4, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Master files should be backed up on at least ________ separate remote servers plus an offline drive.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("2", "two"),
                audioCue = "across at least two geographically separate servers plus an offline hard drive",
                distractorNote = "Listen for the exact server count."
            ),
            ListeningQuestionItem(
                id = "ac11_q5", number = 5, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "The offline backup drive should be stored securely inside a ________ cabinet.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("fireproof"),
                audioCue = "an offline hard drive kept in a fireproof cabinet.",
                distractorNote = "Exact adjective at the close of the talk."
            )
        )
    ),

    // AC-12 — Inspired by CAM IELTS Test 6 Part 3
    ListeningDrillTest(
        number = 12,
        id = "ac_listen_12_pilot_study",
        track = IeltsTrack.ACADEMIC,
        partLabel = "Part 3 · Methods Tutorial",
        title = "Why Researchers Run a Pilot Study",
        subtitle = "Detecting ambiguous survey wording, timing bottlenecks, and data exclusion rules",
        topicTag = "Research Methods",
        recommendedAccent = ExaminerAccent.AMERICAN,
        distractorFocus = "Methodological rule on pilot data",
        script = "Tutor: Before you send your commuter-cycling questionnaire to four hundred residents, have you scheduled a pilot run, Samir? Samir: Honestly, I thought a pilot study might waste an extra week, since our questions look super clear to me. Tutor: That's precisely the trap—authors can never spot their own jargon. Run a small trial with roughly twelve people who resemble your target sample. Watch how long it actually takes them: if a questionnaire you estimated at five minutes stretches to fourteen minutes, completion rates in the main survey will plummet. Samir: Good point. Can we fold those twelve pilot responses straight into our final dataset to boost statistical power? Tutor: Never! Once you revise even two ambiguous questions after piloting, those early answers are no longer comparable. Instead, report your pilot adjustments briefly in the methodology section—examiners love seeing transparent refinement.",
        questions = listOf(
            ListeningQuestionItem(
                id = "ac12_q1", number = 1, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Why was Samir initially hesitant to conduct a pilot study?",
                options = listOf(
                    "He worried it would cost too much to print.",
                    "He felt it would consume a week unnecessarily because his wording seemed clear.",
                    "He could not find enough commuter cyclists."
                ),
                correctIndex = 1,
                audioCue = "I thought a pilot study might waste an extra week, since our questions look super clear to me.",
                distractorNote = "Listen for Samir's initial objection."
            ),
            ListeningQuestionItem(
                id = "ac12_q2", number = 2, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "The tutor recommends testing the survey with around ________ pilot participants.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("12", "twelve"),
                audioCue = "Run a small trial with roughly twelve people who resemble your target sample.",
                distractorNote = "400 is the main survey target, not the pilot size."
            ),
            ListeningQuestionItem(
                id = "ac12_q3", number = 3, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "What happens if the pilot reveals the questionnaire takes fourteen minutes instead of five?",
                options = listOf(
                    "Main-survey completion rates will drop sharply.",
                    "Participants will give more thoughtful answers.",
                    "The university ethics board will cancel the study."
                ),
                correctIndex = 0,
                audioCue = "if a questionnaire you estimated at five minutes stretches to fourteen minutes, completion rates in the main survey will plummet.",
                distractorNote = "'Plummet' paraphrases 'drop sharply'."
            ),
            ListeningQuestionItem(
                id = "ac12_q4", number = 4, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Why does the tutor forbid merging pilot responses into the final dataset?",
                options = listOf(
                    "Pilot volunteers do not sign consent forms.",
                    "Revising wording makes pilot responses incomparable with final data.",
                    "Statistical software rejects samples over four hundred."
                ),
                correctIndex = 1,
                audioCue = "Once you revise even two ambiguous questions after piloting, those early answers are no longer comparable.",
                distractorNote = "Catch the emphatic 'Never!' followed by the methodological explanation."
            ),
            ListeningQuestionItem(
                id = "ac12_q5", number = 5, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Samir should summarise his pilot revisions inside the dissertation's ________ section.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("methodology"),
                audioCue = "report your pilot adjustments briefly in the methodology section",
                distractorNote = "Exact academic report section name."
            )
        )
    ),

    // AC-13 — Inspired by CAM IELTS Test 7 Part 4
    ListeningDrillTest(
        number = 13,
        id = "ac_listen_13_rain_gardens",
        track = IeltsTrack.ACADEMIC,
        partLabel = "Part 4 · Urban Planning Lecture",
        title = "Rain Gardens and Urban Stormwater Control",
        subtitle = "Permeable soil bowls, filtering heavy metals, and easing ageing sewer systems",
        topicTag = "Urban Planning",
        recommendedAccent = ExaminerAccent.AUSTRALIAN,
        distractorFocus = "Design misconception & quantitative reduction",
        script = "Across older cities, asphalt streets and concrete roofs turn heavy downpours into flash runoff that overwhelms nineteenth-century storm sewers. One cost-effective remedy gaining traction from Melbourne to Portland is the urban rain garden. Despite its name, a rain garden is not a soggy pond or permanent wetland; rather, it is a shallow planted depression—typically fifteen to twenty centimetres deep—engineered with sandy, porous soil so captured rainwater infiltrates within twenty-four to forty-eight hours, leaving mosquitoes no standing water in which to breed. Positioned beside downpipes or roadside kerbs, deep-rooted native sedges and rushes act as living filters. Microbial colonies around their roots break down motor oil and trap up to eighty percent of suspended heavy metals like zinc and copper before runoff reaches urban rivers. Better still, municipal trials show linked street-side rain gardens can cut peak storm-drain surge volumes by nearly thirty-five percent while cooling summer footpaths.",
        questions = listOf(
            ListeningQuestionItem(
                id = "ac13_q1", number = 1, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "What common misconception about rain gardens does the lecturer correct?",
                options = listOf(
                    "That they require exotic tropical plants",
                    "That they remain permanently flooded like ponds",
                    "That they can only be built on private farmland"
                ),
                correctIndex = 1,
                audioCue = "Despite its name, a rain garden is not a soggy pond or permanent wetland",
                distractorNote = "Listen for 'Despite its name...' signalling a contrast."
            ),
            ListeningQuestionItem(
                id = "ac13_q2", number = 2, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Porous soil drains captured water within 48 hours, preventing ________ from breeding.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("mosquitoes", "mosquitos"),
                audioCue = "leaving mosquitoes no standing water in which to breed.",
                distractorNote = "Listen for the pest prevented by fast drainage."
            ),
            ListeningQuestionItem(
                id = "ac13_q3", number = 3, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Root microbes can capture up to ________ percent of suspended heavy metals such as zinc.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("80", "eighty"),
                audioCue = "trap up to eighty percent of suspended heavy metals like zinc and copper",
                distractorNote = "Do not confuse 80% pollutant filtration with 35% surge reduction."
            ),
            ListeningQuestionItem(
                id = "ac13_q4", number = 4, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Connected roadside rain gardens can reduce peak storm-drain surges by almost ________ percent.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("35", "thirty-five", "thirty five"),
                audioCue = "cut peak storm-drain surge volumes by nearly thirty-five percent",
                distractorNote = "Focus on the stormwater volume figure."
            ),
            ListeningQuestionItem(
                id = "ac13_q5", number = 5, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Besides stormwater control, what extra urban benefit do street-side rain gardens provide?",
                options = listOf(
                    "They cool adjacent pedestrian footpaths in summer.",
                    "They supply drinking water directly to apartment blocks.",
                    "They generate hydroelectric electricity."
                ),
                correctIndex = 0,
                audioCue = "while cooling summer footpaths.",
                distractorNote = "Catch the secondary benefit at the very end."
            )
        )
    ),

    // AC-14 — Inspired by CAM IELTS Test 7 Part 3
    ListeningDrillTest(
        number = 14,
        id = "ac_listen_14_peer_feedback",
        track = IeltsTrack.ACADEMIC,
        partLabel = "Part 3 · Seminar Discussion",
        title = "Evaluating Peer Feedback on Assignments",
        subtitle = "Rubric checklists, anonymous drafts, and why reviewing improves the reviewer",
        topicTag = "Education",
        recommendedAccent = ExaminerAccent.BRITISH,
        distractorFocus = "Counterintuitive benefit & anonymity",
        script = "Elena: Honestly, Marcus, I used to dread peer-review workshops—I always felt unqualified to critique another student's essay. Marcus: Same here, until I read the educational study we're summarising for Friday's seminar. The authors tracked two hundred undergraduates and found the biggest writing-grade jump didn't come from receiving classmates' comments; it came from actively giving structured feedback to peers. Elena: Wait—so being the reviewer helped more than being reviewed? Marcus: Exactly, because spotting weak topic sentences or unsupported claims in someone else's draft trains you to spot the same flaws in your own work. Two design conditions mattered, though. First, drafts had to be anonymised so friends wouldn't hand out polite, vague praise. Second, reviewers needed a concise three-point rubric focused on argument structure rather than minor comma hunting—otherwise students spent eighty percent of their time fixing spelling instead of logic.",
        questions = listOf(
            ListeningQuestionItem(
                id = "ac14_q1", number = 1, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "According to the study Marcus read, what produced the largest improvement in essay grades?",
                options = listOf(
                    "Receiving detailed grammar edits from classmates",
                    "Actively giving structured feedback on peers' drafts",
                    "Reading model essays written by professors"
                ),
                correctIndex = 1,
                audioCue = "the biggest writing-grade jump didn't come from receiving classmates' comments; it came from actively giving structured feedback to peers.",
                distractorNote = "Classic IELTS contrast between receiving vs giving feedback."
            ),
            ListeningQuestionItem(
                id = "ac14_q2", number = 2, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Why did researchers anonymise student drafts before peer review?",
                options = listOf(
                    "To speed up online file uploads",
                    "To stop friends from writing overly polite, vague remarks",
                    "To hide international students' handwriting"
                ),
                correctIndex = 1,
                audioCue = "drafts had to be anonymised so friends wouldn't hand out polite, vague praise.",
                distractorNote = "Look for the behavioural reason behind anonymity."
            ),
            ListeningQuestionItem(
                id = "ac14_q3", number = 3, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "The study tracked ________ undergraduate students during peer-review workshops.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("200", "two hundred"),
                audioCue = "The authors tracked two hundred undergraduates",
                distractorNote = "Do not confuse sample size (200) with time spent on spelling (80%)."
            ),
            ListeningQuestionItem(
                id = "ac14_q4", number = 4, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Reviewers worked best when given a concise three-point ________ targeting argument structure.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("rubric"),
                audioCue = "reviewers needed a concise three-point rubric focused on argument structure",
                distractorNote = "Exact educational assessment noun."
            ),
            ListeningQuestionItem(
                id = "ac14_q5", number = 5, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Without structured criteria, students spent 80% of workshop time fixing ________ instead of logic.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("spelling"),
                audioCue = "students spent eighty percent of their time fixing spelling instead of logic.",
                distractorNote = "Listen for the closing contrast."
            )
        )
    ),

    // AC-15 — Inspired by CAM IELTS Test 8 & 22 Part 4
    ListeningDrillTest(
        number = 15,
        id = "ac_listen_15_seed_banks",
        track = IeltsTrack.ACADEMIC,
        partLabel = "Part 4 · Botany Lecture",
        title = "Preserving Wild Plant Seeds in Vaults",
        subtitle = "Orthodox drying, sub-zero storage, and why tropical recalcitrant seeds resist freezing",
        topicTag = "Botany",
        recommendedAccent = ExaminerAccent.BRITISH,
        distractorFocus = "Temperature figures & botanical exceptions",
        script = "Global seed banks—such as the Millennium Seed Bank in Sussex and the Svalbard vault inside Arctic permafrost—serve as living insurance against habitat destruction and crop blights. Before seeds enter long-term chambers at minus twenty degrees Celsius, botanists clean them meticulously and dry them inside low-humidity rooms until internal moisture drops below five percent. Without thorough drying, freezing water expands into ice crystals that rupture delicate cell membranes. Properly dried 'orthodox' seeds—including wheat, wild grasses, and desert shrubs—can remain viable for centuries, with staff testing small germination samples every ten years. Yet seed banks cannot save every plant on Earth. Roughly one-fifth of wild flora—especially tropical rainforest trees, avocados, and oaks—produce 'recalcitrant' seeds that die immediately if dried or frozen. Conserving those vulnerable species requires either cryo-preserving tiny excised embryos in liquid nitrogen or protecting intact native ecosystems in the wild.",
        questions = listOf(
            ListeningQuestionItem(
                id = "ac15_q1", number = 1, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Long-term seed bank chambers are maintained at minus ________ degrees Celsius.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("20", "twenty"),
                audioCue = "long-term chambers at minus twenty degrees Celsius",
                distractorNote = "Watch for the negative sign already supplied in the prompt ('minus ___')."
            ),
            ListeningQuestionItem(
                id = "ac15_q2", number = 2, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Why must seeds be dried below 5% moisture prior to freezing?",
                options = listOf(
                    "Wet seeds attract underground insects inside vaults.",
                    "Freezing water creates ice crystals that break cell membranes.",
                    "Dry seeds germinate faster during routine testing."
                ),
                correctIndex = 1,
                audioCue = "Without thorough drying, freezing water expands into ice crystals that rupture delicate cell membranes.",
                distractorNote = "'Rupture' paraphrases 'break'."
            ),
            ListeningQuestionItem(
                id = "ac15_q3", number = 3, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Botanists run small sample ________ tests every ten years to verify stored seeds remain alive.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("germination"),
                audioCue = "with staff testing small germination samples every ten years.",
                distractorNote = "Exact botanical testing term."
            ),
            ListeningQuestionItem(
                id = "ac15_q4", number = 4, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Seeds from avocados, oaks, and many rainforest trees are classified as ________ because they die when frozen.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("recalcitrant"),
                audioCue = "produce 'recalcitrant' seeds that die immediately if dried or frozen.",
                distractorNote = "Contrast 'orthodox' (freezable) with 'recalcitrant' (non-freezable)."
            ),
            ListeningQuestionItem(
                id = "ac15_q5", number = 5, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Outside wild reserves, vulnerable tropical plant embryos can be preserved in liquid ________.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("nitrogen"),
                audioCue = "cryo-preserving tiny excised embryos in liquid nitrogen",
                distractorNote = "Listen for the cryo-preservation medium."
            )
        )
    ),

    // AC-16 — Inspired by CAM IELTS Test 8 Part 3
    ListeningDrillTest(
        number = 16,
        id = "ac_listen_16_study_room",
        track = IeltsTrack.ACADEMIC,
        partLabel = "Part 3 · Design Project",
        title = "Redesigning a University Group Study Room",
        subtitle = "Acoustic felt baffles, writable glass walls, and booking-screen fairness",
        topicTag = "Architecture",
        recommendedAccent = ExaminerAccent.AMERICAN,
        distractorFocus = "Budget trade-offs & practical constraints",
        script = "Aisha: Let's finalise our ergonomics redesign proposal for Room 304 in the student learning commons, Dan. Our budget ceiling is six thousand pounds—not eight thousand as last semester's committee got. Dan: Right, so we have to prioritise high-impact changes. Every focus-group student complained about echoing voices whenever six people talk at once. Installing thick carpet tiles is cheaper than ceiling panels, yet spills from coffee cups ruin carpet fast. Let's specify recycled acoustic felt panels along the upper walls instead. Aisha: Smart. What about the cracked plastic whiteboard? Replacing it with floor-to-ceiling frosted writable glass will cost more upfront, but it never stains with ghost ink and doubles as a privacy screen from the hallway. Dan: Love it. One software tweak too: students hate finding 'booked' rooms sitting empty because someone forgot to cancel. If we mount a small touch tablet outside the door that automatically releases the reservation after ten minutes without a student-card tap, room availability jumps immediately.",
        questions = listOf(
            ListeningQuestionItem(
                id = "ac16_q1", number = 1, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "The maximum budget available for redesigning Room 304 is ________ pounds.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("6000", "6,000", "six thousand"),
                audioCue = "Our budget ceiling is six thousand pounds—not eight thousand",
                distractorNote = "8,000 pounds was last semester's budget."
            ),
            ListeningQuestionItem(
                id = "ac16_q2", number = 2, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Why does Dan reject installing thick carpet tiles to cut echo?",
                options = listOf(
                    "Carpet tiles absorb almost no sound.",
                    "Spilled coffee damages carpet quickly.",
                    "Campus maintenance banned floor adhesives."
                ),
                correctIndex = 1,
                audioCue = "yet spills from coffee cups ruin carpet fast.",
                distractorNote = "Notice the concession 'cheaper... yet spills ruin carpet fast'."
            ),
            ListeningQuestionItem(
                id = "ac16_q3", number = 3, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "To reduce noise, the team will mount recycled ________ panels on the upper walls.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("acoustic felt", "felt"),
                audioCue = "specify recycled acoustic felt panels along the upper walls instead.",
                distractorNote = "Exact material replacing ceiling panels and carpet."
            ),
            ListeningQuestionItem(
                id = "ac16_q4", number = 4, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "What secondary advantage does frosted writable glass offer beyond resisting marker stains?",
                options = listOf(
                    "It acts as a visual privacy screen from the corridor.",
                    "It lowers room air-conditioning bills.",
                    "It displays students' timetable alerts automatically."
                ),
                correctIndex = 0,
                audioCue = "never stains with ghost ink and doubles as a privacy screen from the hallway.",
                distractorNote = "'Hallway' paraphrases 'corridor'."
            ),
            ListeningQuestionItem(
                id = "ac16_q5", number = 5, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "An external door tablet will cancel unclaimed bookings after ________ minutes without a card tap.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("10", "ten"),
                audioCue = "automatically releases the reservation after ten minutes without a student-card tap",
                distractorNote = "Listen for the exact grace period."
            )
        )
    ),

    // AC-17 — Inspired by CAM IELTS Test 9 Part 4
    ListeningDrillTest(
        number = 17,
        id = "ac_listen_17_sea_otters",
        track = IeltsTrack.ACADEMIC,
        partLabel = "Part 4 · Marine Biology Lecture",
        title = "Sea Otters as Kelp-Forest Keystone Species",
        subtitle = "Trophic cascades, purple sea urchins, and insulating dense fur",
        topicTag = "Marine Biology",
        recommendedAccent = ExaminerAccent.AUSTRALIAN,
        distractorFocus = "Biological insulation & food-web chain",
        script = "Unlike seals and whales, Pacific sea otters carry virtually no insulating blubber to protect them against freezing northern waters. Instead, they rely on the densest fur in the animal kingdom—packing up to one million hairs per square inch—coupled with an astonishingly high metabolism that requires eating roughly a quarter of their body weight every single day. That ravenous appetite makes sea otters a textbook keystone species along North Pacific coastlines. Their favourite prey includes purple sea urchins, shellfish, and crabs. Where eighteenth- and nineteenth-century fur trappers wiped out otters, urchin numbers exploded unchecked and mowed down vast underwater kelp forests into barren rock reefs. Conversely, wherever protected otter populations have rebounded—from California to British Columbia—urchin grazing drops dramatically, dense kelp canopies regenerate, coastal erosion slows, and young rockfish regain shelter while kelp absorbs substantial dissolved carbon.",
        questions = listOf(
            ListeningQuestionItem(
                id = "ac17_q1", number = 1, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "How do sea otters stay warm in frigid Pacific waters?",
                options = listOf(
                    "By developing thick layers of whale-like blubber",
                    "Through ultra-dense fur and an unusually rapid metabolism",
                    "By migrating south to tropical coral reefs each winter"
                ),
                correctIndex = 1,
                audioCue = "carry virtually no insulating blubber... rely on the densest fur in the animal kingdom... coupled with an astonishingly high metabolism",
                distractorNote = "Blubber is explicitly ruled out in the opening sentence."
            ),
            ListeningQuestionItem(
                id = "ac17_q2", number = 2, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "To fuel their metabolism, sea otters consume about a ________ of their body weight daily.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("quarter", "fourth"),
                audioCue = "requires eating roughly a quarter of their body weight every single day.",
                distractorNote = "Listen for the daily food fraction."
            ),
            ListeningQuestionItem(
                id = "ac17_q3", number = 3, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Without sea otters, booming populations of purple ________ devastate underwater kelp forests.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("sea urchins", "urchins"),
                audioCue = "Their favourite prey includes purple sea urchins... urchin numbers exploded unchecked and mowed down vast underwater kelp forests",
                distractorNote = "Focus on the specific grazing organism."
            ),
            ListeningQuestionItem(
                id = "ac17_q4", number = 4, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Dense kelp canopies slow down coastal ________ and shelter juvenile rockfish.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("erosion"),
                audioCue = "dense kelp canopies regenerate, coastal erosion slows, and young rockfish regain shelter",
                distractorNote = "Listen for the physical coastal benefit."
            ),
            ListeningQuestionItem(
                id = "ac17_q5", number = 5, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Why are sea otters classified as a 'keystone species' in the lecture?",
                options = listOf(
                    "They are the largest mammals living in the Pacific Ocean.",
                    "Their predation preserves an entire underwater kelp ecosystem.",
                    "They build stone dams along tidal estuaries."
                ),
                correctIndex = 1,
                audioCue = "That ravenous appetite makes sea otters a textbook keystone species... urchin grazing drops dramatically, dense kelp canopies regenerate",
                distractorNote = "Synthesises the trophic cascade effect."
            )
        )
    ),

    // AC-18 — Inspired by CAM IELTS Test 9 Part 3
    ListeningDrillTest(
        number = 18,
        id = "ac_listen_18_campus_signs",
        track = IeltsTrack.ACADEMIC,
        partLabel = "Part 3 · Design Tutorial",
        title = "Designing Clear Campus Wayfinding Signs",
        subtitle = "Minutes-to-walk labels, high-contrast typography, and orientation maps",
        topicTag = "Media & Design",
        recommendedAccent = ExaminerAccent.BRITISH,
        distractorFocus = "Distance units vs walking time",
        script = "Tutor: Tell me what your user-testing group discovered when navigating the north campus with prototype signposts, Kai. Kai: First, visitors completely ignored distances written in metres—nobody walking to an exam knows how long 350 metres takes. Once we replaced metres with estimated walking times, like 'Four-minute walk', wrong turns dropped by half. Tutor: Practical insight. What about your campus map boards? Kai: Originally we oriented every map with North pointing straight up, just like an atlas. Yet half our test users turned left when they needed to go right! Switching to 'heads-up' maps—so whatever building stands directly in front of the viewer sits at the top of the diagram—solved the confusion immediately. We also changed dark grey arrows on navy backgrounds to crisp yellow-on-charcoal lettering so colour-blind and low-vision visitors can read directions cleanly at dusk.",
        questions = listOf(
            ListeningQuestionItem(
                id = "ac18_q1", number = 1, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "What change to signpost labels halved wrong turns during Kai's user tests?",
                options = listOf(
                    "Adding compass bearings beside every building name",
                    "Replacing distances in metres with estimated walking minutes",
                    "Printing signs in three foreign languages"
                ),
                correctIndex = 1,
                audioCue = "Once we replaced metres with estimated walking times, like 'Four-minute walk', wrong turns dropped by half.",
                distractorNote = "Metres were ignored by walkers."
            ),
            ListeningQuestionItem(
                id = "ac18_q2", number = 2, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Traditional maps aligned with ________ at the top caused half of testers to turn the wrong way.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("North", "north"),
                audioCue = "Originally we oriented every map with North pointing straight up",
                distractorNote = "Catch the original rejected orientation."
            ),
            ListeningQuestionItem(
                id = "ac18_q3", number = 3, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "The team switched to ________ maps matching the exact view directly ahead of the pedestrian.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("heads-up", "heads up"),
                audioCue = "Switching to 'heads-up' maps—so whatever building stands directly in front of the viewer sits at the top",
                distractorNote = "Exact wayfinding term."
            ),
            ListeningQuestionItem(
                id = "ac18_q4", number = 4, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Dark grey arrows on navy were replaced by high-contrast yellow lettering on a ________ background.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("charcoal"),
                audioCue = "crisp yellow-on-charcoal lettering so colour-blind and low-vision visitors can read directions cleanly",
                distractorNote = "Avoid 'navy' and 'dark grey'—those were the rejected original colours."
            ),
            ListeningQuestionItem(
                id = "ac18_q5", number = 5, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "High-contrast signs improve readability for low-vision visitors especially at ________.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("dusk"),
                audioCue = "can read directions cleanly at dusk.",
                distractorNote = "Exact time-of-day word at the end."
            )
        )
    ),

    // AC-19 — Inspired by CAM IELTS Test 11 Part 4
    ListeningDrillTest(
        number = 19,
        id = "ac_listen_19_light_pollution",
        track = IeltsTrack.ACADEMIC,
        partLabel = "Part 4 · Environmental Science",
        title = "Light Pollution and Nocturnal Ecosystems",
        subtitle = "Blue-rich LED skyglow, migrating songbirds, and downward-shielded streetlamps",
        topicTag = "Ecology",
        recommendedAccent = ExaminerAccent.AMERICAN,
        distractorFocus = "Unintended LED consequence & lighting fixes",
        script = "Artificial light at night is expanding globally by roughly two percent each year—yet unlike chemical smog, light pollution vanishes the very instant a switch is flipped or a fixture is shielded. When municipalities replaced orange sodium streetlamps with energy-saving white LEDs over the past decade, energy bills fell sharply, yet biologists noticed an unintended ecological spike. Cool white LEDs emit intense short-wavelength blue light that scatters farther through the atmosphere, intensifying urban skyglow and suppressing melatonin in both humans and wildlife. Nocturnal migrants suffer heavily: songbirds navigating by starlight become disoriented around illuminated skyscrapers, while newly hatched sea turtles crawl inland toward beachfront hotel lamps instead of the moonlit ocean. Fortunately, dark-sky engineering offers straightforward fixes: fully shielded fixtures that aim every photon downward below the horizontal plane, warm amber LEDs under 2,700 Kelvin, and motion-activated dimmers along quiet footpaths.",
        questions = listOf(
            ListeningQuestionItem(
                id = "ac19_q1", number = 1, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "What unexpected ecological drawback followed cities switching from orange sodium lamps to cool white LEDs?",
                options = listOf(
                    "White LEDs used more municipal electricity.",
                    "Short-wavelength blue light increased skyglow and suppressed melatonin.",
                    "White LEDs broke down twice as fast in rain."
                ),
                correctIndex = 1,
                audioCue = "Cool white LEDs emit intense short-wavelength blue light that scatters farther through the atmosphere, intensifying urban skyglow and suppressing melatonin",
                distractorNote = "Energy bills actually fell—the drawback was ecological."
            ),
            ListeningQuestionItem(
                id = "ac19_q2", number = 2, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Bright beachfront hotel lights confuse newly hatched ________, drawing them away from the ocean.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("sea turtles", "turtles"),
                audioCue = "newly hatched sea turtles crawl inland toward beachfront hotel lamps instead of the moonlit ocean.",
                distractorNote = "Songbirds are confused by skyscrapers; turtles by beachfront lamps."
            ),
            ListeningQuestionItem(
                id = "ac19_q3", number = 3, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "To cut skyglow, engineers recommend warm ________ LEDs rated below 2,700 Kelvin.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("amber"),
                audioCue = "warm amber LEDs under 2,700 Kelvin",
                distractorNote = "Contrast 'amber' with 'cool white' and 'orange sodium'."
            ),
            ListeningQuestionItem(
                id = "ac19_q4", number = 4, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Global artificial night lighting has been growing by approximately ________ percent annually.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("2", "two"),
                audioCue = "expanding globally by roughly two percent each year",
                distractorNote = "Listen right at the opening of the lecture."
            ),
            ListeningQuestionItem(
                id = "ac19_q5", number = 5, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Why does the lecturer view light pollution more optimistically than chemical pollution?",
                options = listOf(
                    "It disappears immediately once lights are dimmed or shielded.",
                    "It only affects large industrial ports.",
                    "Wildlife adapts to blue light within two weeks."
                ),
                correctIndex = 0,
                audioCue = "unlike chemical smog, light pollution vanishes the very instant a switch is flipped or a fixture is shielded.",
                distractorNote = "Look for the opening comparison with chemical smog."
            )
        )
    ),

    // AC-20 — Inspired by CAM IELTS Test 10 & 21 Part 3
    ListeningDrillTest(
        number = 20,
        id = "ac_listen_20_sustainable_packaging",
        track = IeltsTrack.ACADEMIC,
        partLabel = "Part 3 · Engineering Seminar",
        title = "Investigating Protective Sustainable Packaging",
        subtitle = "Mycelium mushroom foam, drop-test durability, and student purchasing trade-offs",
        topicTag = "Materials Science",
        recommendedAccent = ExaminerAccent.AUSTRALIAN,
        distractorFocus = "Comparative material trade-offs",
        script = "Toby: Let's compare our drop-test scores for the three biodegradable protective packaging prototypes, Mei. First up: corrugated cardboard inserts. They're cheap and widely recycled, yet during the two-metre corner drop test, two out of five ceramic mugs cracked. Mei: Right, cardboard lacks elastic rebound. Moulded starch peanuts cushioned impacts nicely, though once we exposed the box to eighty percent humidity in the climate chamber, the starch softened into sticky mush. Toby: Which brings us to our star performer—mycelium foam grown from agricultural hemp husks bound by fungal roots. All five mugs survived the two-metre drop completely unscathed, and the moulded tray composts in garden soil within forty-five days. Mei: The sole commercial snag right now is manufacturing speed: each mycelium tray takes five full days to grow in moulds, compared with mere seconds for expanded polystyrene. Still, in our student-consumer survey, sixty-eight percent said they'd pay an extra fifty pence for genuinely plastic-free shipping.",
        questions = listOf(
            ListeningQuestionItem(
                id = "ac20_q1", number = 1, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Why did moulded starch packaging fail during Mei's environmental testing?",
                options = listOf(
                    "It shattered on the two-metre corner drop.",
                    "High humidity caused it to soften and turn sticky.",
                    "It could not be composted in ordinary soil."
                ),
                correctIndex = 1,
                audioCue = "once we exposed the box to eighty percent humidity in the climate chamber, the starch softened into sticky mush.",
                distractorNote = "Cardboard failed the drop test; starch failed the humidity test."
            ),
            ListeningQuestionItem(
                id = "ac20_q2", number = 2, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "The best-performing mycelium foam was grown from fungal roots and agricultural ________ husks.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("hemp"),
                audioCue = "mycelium foam grown from agricultural hemp husks bound by fungal roots.",
                distractorNote = "Listen for the specific crop residue."
            ),
            ListeningQuestionItem(
                id = "ac20_q3", number = 3, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Mycelium packaging trays break down naturally in garden soil within ________ days.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("45", "forty-five", "forty five"),
                audioCue = "composts in garden soil within forty-five days.",
                distractorNote = "Do not confuse compost time (45 days) with growing time (5 days)."
            ),
            ListeningQuestionItem(
                id = "ac20_q4", number = 4, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "What is the main commercial obstacle currently slowing mycelium packaging adoption?",
                options = listOf(
                    "Each tray requires five full days to grow inside moulds.",
                    "Students refuse to pay extra for eco-friendly delivery.",
                    "Ceramic mugs still crack during shipping."
                ),
                correctIndex = 0,
                audioCue = "The sole commercial snag right now is manufacturing speed: each mycelium tray takes five full days to grow in moulds",
                distractorNote = "68% of students actually agreed to pay extra."
            ),
            ListeningQuestionItem(
                id = "ac20_q5", number = 5, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "In the student survey, ________ percent were willing to pay an extra 50 pence for plastic-free delivery.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("68", "sixty-eight", "sixty eight"),
                audioCue = "sixty-eight percent said they'd pay an extra fifty pence for genuinely plastic-free shipping.",
                distractorNote = "Listen for the exact survey percentage."
            )
        )
    )
)
