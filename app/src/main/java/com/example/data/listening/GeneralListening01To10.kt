package com.example.data.listening

import com.example.data.model.IeltsTrack
import com.example.util.ExaminerAccent

val GeneralListening01To10: List<ListeningDrillTest> = listOf(
    // GT-01 — Inspired by CAM IELTS Test 1 Part 1
    ListeningDrillTest(
        number = 1,
        id = "gt_listen_01_affordable_groceries",
        track = IeltsTrack.GENERAL_TRAINING,
        partLabel = "Part 1 · Everyday Enquiry",
        title = "Finding Affordable Groceries Near Campus",
        subtitle = "Market days, student discount cards, and bulk pantry refills",
        topicTag = "Daily Living",
        recommendedAccent = ExaminerAccent.BRITISH,
        distractorFocus = "Prices, days of week & self-corrections",
        script = "Caller: Hi, I just moved into Oakwood Road and someone said the neighbourhood co-op sells affordable fresh produce. Clerk: Welcome to the area! Yes, our Oakwood Food Co-op is open Tuesday through Sunday—we're closed on Mondays for stocktaking. Fresh vegetables arrive from local farms every Wednesday and Saturday morning, so those are the best days for bargains. Caller: Do I need to pay a membership fee? Clerk: Normally an annual card costs twenty-five pounds—wait, if you hold a valid student or apprentice ID it drops to twelve pounds a year, giving you fifteen percent off dried beans, oats, and rice from our refill bins. Caller: Brilliant! Where exactly is the entrance? Clerk: Just behind the old library on Maple Street—not Elm Street, lots of newcomers mix up the two trees. Bring your own cloth bags, because paper sacks cost thirty pence each.",
        questions = listOf(
            ListeningQuestionItem(
                id = "gt01_q1", number = 1, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "The Oakwood Food Co-op is closed every ________ for stocktaking.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("Monday", "Mondays"),
                audioCue = "we're closed on Mondays for stocktaking.",
                distractorNote = "Tuesday through Sunday are open days."
            ),
            ListeningQuestionItem(
                id = "gt01_q2", number = 2, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Fresh farm vegetables are delivered on Wednesday and ________ mornings.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("Saturday"),
                audioCue = "Fresh vegetables arrive from local farms every Wednesday and Saturday morning",
                distractorNote = "Listen for the second delivery day."
            ),
            ListeningQuestionItem(
                id = "gt01_q3", number = 3, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Annual membership with a valid student ID costs ________ pounds.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("12", "twelve"),
                audioCue = "if you hold a valid student or apprentice ID it drops to twelve pounds a year",
                distractorNote = "25 pounds is the standard non-student fee."
            ),
            ListeningQuestionItem(
                id = "gt01_q4", number = 4, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "The co-op entrance is located behind the old library on ________ Street.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("Maple"),
                audioCue = "behind the old library on Maple Street—not Elm Street",
                distractorNote = "'Elm Street' is a classic street-name distractor."
            ),
            ListeningQuestionItem(
                id = "gt01_q5", number = 5, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Why does the clerk advise bringing reusable cloth bags?",
                options = listOf(
                    "The shop has stopped stocking all bags.",
                    "Paper bags incur a 30-pence fee each.",
                    "Cloth bags earn an extra 15% discount."
                ),
                correctIndex = 1,
                audioCue = "Bring your own cloth bags, because paper sacks cost thirty pence each.",
                distractorNote = "The 15% discount applies to refill bins, not cloth bags."
            )
        )
    ),

    // GT-02 — Inspired by CAM IELTS Test 1 Part 2
    ListeningDrillTest(
        number = 2,
        id = "gt_listen_02_culture_wellness_fair",
        track = IeltsTrack.GENERAL_TRAINING,
        partLabel = "Part 2 · Public Briefing",
        title = "International Culture & Wellness Fair Guide",
        subtitle = "Pavilion locations, free workshops, and shuttle-bus departure gates",
        topicTag = "Community Events",
        recommendedAccent = ExaminerAccent.AUSTRALIAN,
        distractorFocus = "Venue relocations & booking rules",
        script = "Good morning everyone, and welcome to the annual International Culture and Wellness Fair here at Riverside Park. Before you explore, please note two quick venue updates. First, due to overnight rain on the south lawn, the Tai Chi and stretching taster sessions have moved indoors to the Glass Pavilion beside the fountain—so don't head to the south lawn as printed in last week's leaflet. Second, all street-food stalls around the West Courtyard accept contactless cards only this year; cash tokens are no longer sold at the gate. Free cooking demonstrations start on the hour from eleven a.m., and because seating is capped at forty people per demo, please collect a timed wristband from the Information Desk twenty minutes beforehand. Finally, free electric shuttle buses return to Central Station every fifteen minutes from Gate C—just remember the last bus leaves promptly at six-thirty p.m.",
        questions = listOf(
            ListeningQuestionItem(
                id = "gt02_q1", number = 1, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Where will the Tai Chi and stretching sessions now take place?",
                options = listOf("On the south lawn", "Inside the Glass Pavilion", "In the West Courtyard"),
                correctIndex = 1,
                audioCue = "have moved indoors to the Glass Pavilion beside the fountain—so don't head to the south lawn",
                distractorNote = "The printed leaflet location (south lawn) was cancelled due to rain."
            ),
            ListeningQuestionItem(
                id = "gt02_q2", number = 2, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "How can visitors pay at the West Courtyard food stalls this year?",
                options = listOf("Cash tokens bought at the gate", "Contactless payment cards only", "Exact coins only"),
                correctIndex = 1,
                audioCue = "accept contactless cards only this year; cash tokens are no longer sold",
                distractorNote = "Cash tokens were the previous system."
            ),
            ListeningQuestionItem(
                id = "gt02_q3", number = 3, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Visitors wishing to attend a free cooking demo must pick up a timed ________ beforehand.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("wristband"),
                audioCue = "please collect a timed wristband from the Information Desk twenty minutes beforehand.",
                distractorNote = "Exact admission item required."
            ),
            ListeningQuestionItem(
                id = "gt02_q4", number = 4, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Electric shuttle buses to Central Station depart from Gate ________.",
                wordLimitHint = "ONE LETTER ONLY",
                acceptedAnswers = listOf("C", "c"),
                audioCue = "return to Central Station every fifteen minutes from Gate C",
                distractorNote = "Exact gate letter."
            ),
            ListeningQuestionItem(
                id = "gt02_q5", number = 5, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "The final shuttle bus departs promptly at ________ p.m.",
                wordLimitHint = "TIME / NUMBER",
                acceptedAnswers = listOf("6:30", "6.30", "six-thirty", "six thirty"),
                audioCue = "the last bus leaves promptly at six-thirty p.m.",
                distractorNote = "Do not confuse departure frequency (15 min) with final departure time (6:30)."
            )
        )
    ),

    // GT-03 — Inspired by CAM IELTS Test 2 Part 1
    ListeningDrillTest(
        number = 3,
        id = "gt_listen_03_report_binding",
        track = IeltsTrack.GENERAL_TRAINING,
        partLabel = "Part 1 · Service Enquiry",
        title = "Having a Report Professionally Bound",
        subtitle = "Hardback vs spiral binding, paper weights, and express pickup deadlines",
        topicTag = "Services",
        recommendedAccent = ExaminerAccent.BRITISH,
        distractorFocus = "Print options, fees & order references",
        script = "Receptionist: Good afternoon, Parkway Print and Bind. How can I help? Customer: Hello, I need three copies of my ninety-page project report printed and bound by Thursday afternoon. Receptionist: Certainly. Would you like plastic comb binding, wire spiral, or linen hardback? Hardback takes forty-eight hours—actually, our bookbinder is away tomorrow, so hardback wouldn't be ready until Monday. Wire spiral can be completed within three hours. Customer: Wire spiral it is, then—with clear acetate front covers and dark navy card backs. What paper weight do you recommend so colour charts don't bleed through? Receptionist: Standard eighty-gram paper is too thin for charts; I'd upgrade to one-hundred-gram matte paper. That works out to fourteen pounds fifty per copy—Wait, since you're ordering three copies, we apply a ten-percent bundle discount. Just email your PDF to print@parkway.co.uk with reference code BR-409 before noon tomorrow.",
        questions = listOf(
            ListeningQuestionItem(
                id = "gt03_q1", number = 1, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Why does the customer choose wire spiral binding instead of linen hardback?",
                options = listOf(
                    "Hardback covers are out of navy linen.",
                    "The bookbinder is away, delaying hardback until Monday.",
                    "Wire spiral is required by his supervisor."
                ),
                correctIndex = 1,
                audioCue = "our bookbinder is away tomorrow, so hardback wouldn't be ready until Monday.",
                distractorNote = "He needs the copies by Thursday afternoon."
            ),
            ListeningQuestionItem(
                id = "gt03_q2", number = 2, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "The customer requests dark ________ card for the back covers.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("navy"),
                audioCue = "with clear acetate front covers and dark navy card backs.",
                distractorNote = "Clear acetate is for the front; dark navy is for the back."
            ),
            ListeningQuestionItem(
                id = "gt03_q3", number = 3, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "To stop colour charts bleeding through, the shop recommends ________-gram matte paper.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("100", "one hundred"),
                audioCue = "Standard eighty-gram paper is too thin for charts; I'd upgrade to one-hundred-gram matte paper.",
                distractorNote = "80-gram paper is rejected as too thin."
            ),
            ListeningQuestionItem(
                id = "gt03_q4", number = 4, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Ordering three copies qualifies for a ________ percent bundle discount.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("10", "ten"),
                audioCue = "since you're ordering three copies, we apply a ten-percent bundle discount.",
                distractorNote = "Listen for the percentage, not the per-copy price."
            ),
            ListeningQuestionItem(
                id = "gt03_q5", number = 5, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Order reference code to include in the email: ________.",
                wordLimitHint = "LETTERS & NUMBERS",
                acceptedAnswers = listOf("BR-409", "BR409", "BR 409"),
                audioCue = "with reference code BR-409 before noon tomorrow.",
                distractorNote = "Hyphenated and spaced code variants are both accepted."
            )
        )
    ),

    // GT-04 — Inspired by CAM IELTS Test 2 Part 2
    ListeningDrillTest(
        number = 4,
        id = "gt_listen_04_cedarbank_sports",
        track = IeltsTrack.GENERAL_TRAINING,
        partLabel = "Part 2 · Facility Briefing",
        title = "New Facilities at Cedarbank Sports Centre",
        subtitle = "Refurbished climbing wall, quiet swim lanes, and locker token changes",
        topicTag = "Leisure & Sport",
        recommendedAccent = ExaminerAccent.AUSTRALIAN,
        distractorFocus = "Before-and-after facility changes",
        script = "Welcome back to the newly reopened Cedarbank Sports Centre! Following our six-month refurbishment, several areas have changed dramatically. Our old squash courts on the east wing—which had low weekday bookings—have been converted into a bright bouldering and climbing studio suitable for beginners without harnesses. Upstairs, the cardio gym has doubled in size, and we've added a dedicated recovery corner with foam rollers and stretch mats. Downstairs at the twenty-five-metre pool, swimmers asked for calmer mornings, so Tuesdays and Thursdays from seven to nine a.m. are now strictly silent lap-swimming hours with no piped music. One practical reminder for the changing rooms: our lockers no longer take one-pound coins; instead, bring a small padlock or buy one at reception for four pounds. Free fifteen-minute equipment inductions run every evening at six o'clock.",
        questions = listOf(
            ListeningQuestionItem(
                id = "gt04_q1", number = 1, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "The old east-wing squash courts have been transformed into a bouldering and ________ studio.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("climbing"),
                audioCue = "converted into a bright bouldering and climbing studio",
                distractorNote = "Squash courts are the old facility, not the new one."
            ),
            ListeningQuestionItem(
                id = "gt04_q2", number = 2, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "What is special about Tuesday and Thursday mornings (7–9 a.m.) at the swimming pool?",
                options = listOf(
                    "Entry is free for senior residents.",
                    "Sessions are quiet lap-swimming with no background music.",
                    "Lifeguards teach beginner diving lessons."
                ),
                correctIndex = 1,
                audioCue = "strictly silent lap-swimming hours with no piped music.",
                distractorNote = "'Piped music' means background speaker music."
            ),
            ListeningQuestionItem(
                id = "gt04_q3", number = 3, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "What do visitors now need to secure a changing-room locker?",
                options = listOf("A one-pound coin", "A personal padlock", "A magnetic wristband"),
                correctIndex = 1,
                audioCue = "our lockers no longer take one-pound coins; instead, bring a small padlock",
                distractorNote = "One-pound coins are explicitly discontinued."
            ),
            ListeningQuestionItem(
                id = "gt04_q4", number = 4, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Padlocks can be purchased at reception for ________ pounds.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("4", "four"),
                audioCue = "buy one at reception for four pounds.",
                distractorNote = "Listen for the exact padlock price."
            ),
            ListeningQuestionItem(
                id = "gt04_q5", number = 5, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Complimentary equipment ________ take place every evening at 6:00 p.m.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("inductions"),
                audioCue = "Free fifteen-minute equipment inductions run every evening at six o'clock.",
                distractorNote = "Exact plural noun at the end."
            )
        )
    ),

    // GT-05 — Inspired by CAM IELTS Test 3 Part 1
    ListeningDrillTest(
        number = 5,
        id = "gt_listen_05_bike_workshop",
        track = IeltsTrack.GENERAL_TRAINING,
        partLabel = "Part 1 · Club Registration",
        title = "Membership at Ridgeway Bike Workshop",
        subtitle = "DIY repair stands, spare parts policy, and weekend puncture clinics",
        topicTag = "Community Clubs",
        recommendedAccent = ExaminerAccent.BRITISH,
        distractorFocus = "Tool rules & session booking times",
        script = "Coordinator: Ridgeway Community Bike Workshop, Sam speaking. Caller: Hi Sam, I'd like to sign up so I can fix my commuter bike's gears myself. Coordinator: Lovely—just to clarify, we're a do-it-yourself cooperative, so our volunteer mechanics guide you step by step rather than doing the repair for you. A six-month pass is twenty-two pounds, or thirty-eight pounds for a full year, which includes unlimited use of our repair stands and specialist tools. Caller: Do you stock replacement brake cables and inner tubes? Coordinator: Yes, new cables and tubes are sold at wholesale cost—we just ask members not to borrow tools overnight. If you're brand new to maintenance, our free Sunday puncture-and-chain clinic runs from ten-thirty to twelve—wait, this month we shifted it to two p.m. because the farmers' market blocks the car park in the morning. Just wear closed-toe shoes for safety!",
        questions = listOf(
            ListeningQuestionItem(
                id = "gt05_q1", number = 1, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "How do volunteer mechanics help members at Ridgeway Bike Workshop?",
                options = listOf(
                    "They repair members' bicycles overnight.",
                    "They coach members to carry out repairs themselves.",
                    "They visit members' homes by van."
                ),
                correctIndex = 1,
                audioCue = "we're a do-it-yourself cooperative, so our volunteer mechanics guide you step by step rather than doing the repair for you.",
                distractorNote = "Catch the 'rather than' clarification."
            ),
            ListeningQuestionItem(
                id = "gt05_q2", number = 2, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "A full-year workshop membership costs ________ pounds.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("38", "thirty-eight", "thirty eight"),
                audioCue = "thirty-eight pounds for a full year",
                distractorNote = "22 pounds is the six-month pass."
            ),
            ListeningQuestionItem(
                id = "gt05_q3", number = 3, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Replacement brake cables and inner tubes are available at ________ cost.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("wholesale"),
                audioCue = "new cables and tubes are sold at wholesale cost",
                distractorNote = "Exact pricing adjective."
            ),
            ListeningQuestionItem(
                id = "gt05_q4", number = 4, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Why was this month's Sunday maintenance clinic moved to 2:00 p.m.?",
                options = listOf(
                    "Volunteer mechanics attend morning races.",
                    "The farmers' market obstructs the car park in the morning.",
                    "New repair stands arrive at noon."
                ),
                correctIndex = 1,
                audioCue = "shifted it to two p.m. because the farmers' market blocks the car park in the morning.",
                distractorNote = "10:30 was the old morning schedule."
            ),
            ListeningQuestionItem(
                id = "gt05_q5", number = 5, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Safety footwear requirement for all workshop visitors: ________ shoes.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("closed-toe", "closed toe"),
                audioCue = "Just wear closed-toe shoes for safety!",
                distractorNote = "Hyphenated and spaced variants accepted."
            )
        )
    ),

    // GT-06 — Inspired by CAM IELTS Test 3 Part 2
    ListeningDrillTest(
        number = 6,
        id = "gt_listen_06_harbury_hall",
        track = IeltsTrack.GENERAL_TRAINING,
        partLabel = "Part 2 · Community Announcement",
        title = "Reopening of Harbury Community Union Hall",
        subtitle = "Step-free lift access, acoustic curtains, and booking community rooms",
        topicTag = "Community Events",
        recommendedAccent = ExaminerAccent.BRITISH,
        distractorFocus = "Floor plans & booking lead times",
        script = "Thank you all for joining tonight's preview of the restored Harbury Community Hall. Closed for fourteen months following roof repairs, the building now welcomes residents seven days a week. Step-free access was our top priority: a glass passenger lift beside the North Porch now connects the ground-floor café directly to the upstairs rehearsal studio and roof terrace. Inside the Main Assembly Room, we replaced the squeaky folding chairs with stackable timber seating and hung heavy velvet acoustic curtains so choir concerts and film screenings sound crisp. Local residents and non-profit clubs can hire meeting rooms at half the commercial rate, provided bookings are submitted online at least seven days in advance—not forty-eight hours as under the old paper diary. One small housekeeping note: while hot drinks from the café are welcome in the foyer, please keep food and beverages out of the heritage timber auditorium.",
        questions = listOf(
            ListeningQuestionItem(
                id = "gt06_q1", number = 1, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Harbury Community Hall had been closed for ________ months for roof repairs.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("14", "fourteen"),
                audioCue = "Closed for fourteen months following roof repairs",
                distractorNote = "Listen for closure duration in months."
            ),
            ListeningQuestionItem(
                id = "gt06_q2", number = 2, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "The new glass passenger lift is situated beside the ________ Porch.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("North", "north"),
                audioCue = "a glass passenger lift beside the North Porch",
                distractorNote = "Exact compass location."
            ),
            ListeningQuestionItem(
                id = "gt06_q3", number = 3, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Heavy velvet ________ curtains were fitted to improve sound clarity in the Main Assembly Room.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("acoustic"),
                audioCue = "hung heavy velvet acoustic curtains so choir concerts and film screenings sound crisp.",
                distractorNote = "Exact functional adjective."
            ),
            ListeningQuestionItem(
                id = "gt06_q4", number = 4, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Non-profit groups must book meeting rooms online at least ________ days ahead.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("7", "seven"),
                audioCue = "at least seven days in advance—not forty-eight hours as under the old paper diary.",
                distractorNote = "48 hours was the discontinued paper policy."
            ),
            ListeningQuestionItem(
                id = "gt06_q5", number = 5, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Where are visitors NOT permitted to bring café drinks?",
                options = listOf("The ground-floor foyer", "The heritage timber auditorium", "The roof terrace"),
                correctIndex = 1,
                audioCue = "please keep food and beverages out of the heritage timber auditorium.",
                distractorNote = "Drinks are explicitly permitted in the foyer."
            )
        )
    ),

    // GT-07 — Inspired by CAM IELTS Test 4 & 23 Part 1
    ListeningDrillTest(
        number = 7,
        id = "gt_listen_07_brightpaws_pets",
        track = IeltsTrack.GENERAL_TRAINING,
        partLabel = "Part 1 · Service Booking",
        title = "Arranging Pet Care with BrightPaws",
        subtitle = "Home visits, medication schedules, and emergency veterinary contacts",
        topicTag = "Services",
        recommendedAccent = ExaminerAccent.AMERICAN,
        distractorFocus = "Daily rates, medication rules & dates",
        script = "Agent: BrightPaws Pet Sitting, Lauren speaking. Owner: Hi Lauren, I'm travelling to Edinburgh from Friday the 14th until Tuesday the 18th and need someone to visit my senior cat, Milo. Agent: We'd love to help! Do you prefer one thirty-minute visit a day or two visits? One daily visit is eighteen dollars, while two visits—morning and evening—are thirty dollars total. Owner: Definitely two visits, because Milo takes a tiny thyroid tablet crushed into his wet dinner every evening. Agent: No problem at all—our sitters are certified to give oral tablets at no extra charge, though injections carry a small surcharge. Could we book a free ten-minute meet-and-greet at your apartment on Wednesday evening so Milo can sniff his sitter and you can hand over the spare key? Owner: Wednesday at six works great. Also, my vet is Dr Carver at Oaklane Clinic, just two blocks away.",
        questions = listOf(
            ListeningQuestionItem(
                id = "gt07_q1", number = 1, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Two daily home visits from a BrightPaws sitter cost ________ dollars per day.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("30", "thirty"),
                audioCue = "two visits—morning and evening—are thirty dollars total.",
                distractorNote = "18 dollars is for a single visit."
            ),
            ListeningQuestionItem(
                id = "gt07_q2", number = 2, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Milo needs a daily ________ tablet mixed into his evening wet food.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("thyroid"),
                audioCue = "Milo takes a tiny thyroid tablet crushed into his wet dinner",
                distractorNote = "Exact medication type."
            ),
            ListeningQuestionItem(
                id = "gt07_q3", number = 3, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Which type of pet medication involves an additional service fee?",
                options = listOf("Oral tablets", "Injections", "Eye drops"),
                correctIndex = 1,
                audioCue = "give oral tablets at no extra charge, though injections carry a small surcharge.",
                distractorNote = "Oral tablets are free; injections incur a surcharge."
            ),
            ListeningQuestionItem(
                id = "gt07_q4", number = 4, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Free meet-and-greet scheduled for ________ evening at 6:00 p.m.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("Wednesday"),
                audioCue = "Wednesday evening... Wednesday at six works great.",
                distractorNote = "Friday is the departure day; Wednesday is the key handover."
            ),
            ListeningQuestionItem(
                id = "gt07_q5", number = 5, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Emergency veterinary clinic name: ________ Clinic.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("Oaklane"),
                audioCue = "my vet is Dr Carver at Oaklane Clinic",
                distractorNote = "Do not enter the vet's surname ('Carver') for the clinic name."
            )
        )
    ),

    // GT-08 — Inspired by CAM IELTS Test 4 Part 2
    ListeningDrillTest(
        number = 8,
        id = "gt_listen_08_student_cafe_staff",
        track = IeltsTrack.GENERAL_TRAINING,
        partLabel = "Part 2 · Workplace Briefing",
        title = "Staff Retention Briefing at a Local Café",
        subtitle = "Predictable shift rotas, paid barista training, and exam-week flexibility",
        topicTag = "Workplace",
        recommendedAccent = ExaminerAccent.AUSTRALIAN,
        distractorFocus = "Policy changes & what really lowered turnover",
        script = "Welcome to our hospitality managers' workshop. Two years ago, our busy neighbourhood café lost nearly half its part-time baristas every single semester. Initially, we assumed low hourly pay was the sole issue, so we added a small weekend bonus—yet staff kept quitting. Exit interviews finally revealed the real culprit: unpredictable last-minute shift rosters posted on Sunday nights made it impossible for workers to plan classes or family life. We overhauled operations with three zero-drama policies. First, rotas are now published fourteen days in advance via our scheduling app, with peer shift-swapping built in. Second, every new starter receives six hours of paid espresso-calibration training before their first rush shift. Third, during university exam fortnights, student staff can reduce hours to a single four-hour shift without losing their contract. Within twelve months, staff turnover dropped by sixty percent and customer wait times shrank noticeably.",
        questions = listOf(
            ListeningQuestionItem(
                id = "gt08_q1", number = 1, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "What did exit interviews reveal as the primary reason baristas were quitting?",
                options = listOf(
                    "Rude afternoon customers",
                    "Last-minute shift schedules posted late on Sundays",
                    "Broken espresso machines"
                ),
                correctIndex = 1,
                audioCue = "unpredictable last-minute shift rosters posted on Sunday nights made it impossible for workers to plan",
                distractorNote = "Low hourly pay was the manager's incorrect initial assumption."
            ),
            ListeningQuestionItem(
                id = "gt08_q2", number = 2, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Staff rotas are now released ________ days ahead through the scheduling app.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("14", "fourteen"),
                audioCue = "rotas are now published fourteen days in advance",
                distractorNote = "Exact lead time in days."
            ),
            ListeningQuestionItem(
                id = "gt08_q3", number = 3, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "New hires complete ________ hours of paid espresso training before working a rush shift.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("6", "six"),
                audioCue = "every new starter receives six hours of paid espresso-calibration training",
                distractorNote = "Do not confuse training hours (6) with exam minimum shift (4)."
            ),
            ListeningQuestionItem(
                id = "gt08_q4", number = 4, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "During university ________ fortnights, student staff may drop down to one four-hour shift.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("exam"),
                audioCue = "during university exam fortnights, student staff can reduce hours",
                distractorNote = "Exact academic period."
            ),
            ListeningQuestionItem(
                id = "gt08_q5", number = 5, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Over one year, the new policies reduced staff turnover by ________ percent.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("60", "sixty"),
                audioCue = "Within twelve months, staff turnover dropped by sixty percent",
                distractorNote = "Listen for the turnover reduction percentage."
            )
        )
    ),

    // GT-09 — Inspired by CAM IELTS Test 5 Part 1
    ListeningDrillTest(
        number = 9,
        id = "gt_listen_09_northbridge_darkroom",
        track = IeltsTrack.GENERAL_TRAINING,
        partLabel = "Part 1 · Club Registration",
        title = "Joining the Northbridge Photography Darkroom",
        subtitle = "Black-and-white enlargers, chemical safety orientation, and locker rentals",
        topicTag = "Community Clubs",
        recommendedAccent = ExaminerAccent.BRITISH,
        distractorFocus = "Included supplies vs bring-your-own items",
        script = "Staff: Northbridge Community Darkroom, how can I help? Caller: Hi, I shoot 35-millimetre black-and-white film and want to join so I can print my own photos. Staff: Fantastic! Right now we only process black-and-white—colour chemistry is paused until our ventilation upgrade finishes in autumn. Monthly access is thirty-two pounds, which covers all developing chemicals, trays, timers, and six enlarger stations; you simply bring your own photographic printing paper. Caller: Do I need prior darkroom experience? Staff: Even experienced printers must complete our mandatory ninety-minute safety orientation on chemical disposal and light-trap doors before getting a key fob. Orientation runs every Thursday evening at six-thirty. If you don't want to haul bulky folders home, we also rent dry storage lockers for five pounds a month—though right now there's a short two-week waiting list for lockers.",
        questions = listOf(
            ListeningQuestionItem(
                id = "gt09_q1", number = 1, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Why is colour film printing currently unavailable at Northbridge Darkroom?",
                options = listOf(
                    "Colour chemicals are too expensive.",
                    "A ventilation upgrade is not finished until autumn.",
                    "The colour enlargers were lent to a local college."
                ),
                correctIndex = 1,
                audioCue = "colour chemistry is paused until our ventilation upgrade finishes in autumn.",
                distractorNote = "Catch the exact facility reason."
            ),
            ListeningQuestionItem(
                id = "gt09_q2", number = 2, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Monthly darkroom membership costs ________ pounds and includes all chemicals.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("32", "thirty-two", "thirty two"),
                audioCue = "Monthly access is thirty-two pounds",
                distractorNote = "Do not confuse monthly access (£32) with film gauge (35mm)."
            ),
            ListeningQuestionItem(
                id = "gt09_q3", number = 3, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Members must supply their own photographic printing ________.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("paper"),
                audioCue = "you simply bring your own photographic printing paper.",
                distractorNote = "Chemicals, trays, and timers are provided; paper is bring-your-own."
            ),
            ListeningQuestionItem(
                id = "gt09_q4", number = 4, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "All new members must attend a ________-minute safety orientation before receiving a key fob.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("90", "ninety"),
                audioCue = "mandatory ninety-minute safety orientation",
                distractorNote = "Listen for duration in minutes."
            ),
            ListeningQuestionItem(
                id = "gt09_q5", number = 5, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "There is currently a ________-week waiting list to rent a dry storage locker.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("2", "two"),
                audioCue = "there's a short two-week waiting list for lockers.",
                distractorNote = "Do not enter 5 (monthly locker price in pounds)."
            )
        )
    ),

    // GT-10 — Inspired by CAM IELTS Test 5 Part 2
    ListeningDrillTest(
        number = 10,
        id = "gt_listen_10_rooftop_garden",
        track = IeltsTrack.GENERAL_TRAINING,
        partLabel = "Part 2 · Community Briefing",
        title = "Starting a Neighbourhood Rooftop Garden",
        subtitle = "Structural weight checks, lightweight soil mixes, and rainwater collection tanks",
        topicTag = "Community Events",
        recommendedAccent = ExaminerAccent.AMERICAN,
        distractorFocus = "Safety rules & container material choices",
        script = "Thanks for coming to our information evening on the Elm Court Rooftop Garden scheme! Before any resident carries up a trowel, let's walk through three golden safety rules approved by our building's structural engineer. First, weight matters enormously on a flat roof: standard garden topsoil becomes dangerously heavy when soaked by rain, so all raised beds must use our lightweight volcanic-pumice and compost blend—never regular backyard dirt. Second, terracotta clay pots crack in winter frost and can shatter in high gusts; we provide flexible recycled-fabric grow bags positioned along the load-bearing perimeter walls. Third, to save tap water, rainwater from the stairwell roof drains into two five-hundred-litre barrels tucked near the west hatch. Plot holders sign up for one thirty-minute watering rota each fortnight, and everyone shares excess herbs, cherry tomatoes, and salad greens on the lobby swap shelf.",
        questions = listOf(
            ListeningQuestionItem(
                id = "gt10_q1", number = 1, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Why is ordinary backyard soil forbidden on the rooftop garden?",
                options = listOf(
                    "It contains invasive weed seeds.",
                    "It grows dangerously heavy when saturated with rainwater.",
                    "Vegetables cannot root in ordinary topsoil."
                ),
                correctIndex = 1,
                audioCue = "standard garden topsoil becomes dangerously heavy when soaked by rain",
                distractorNote = "Structural weight is the primary constraint."
            ),
            ListeningQuestionItem(
                id = "gt10_q2", number = 2, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Instead of fragile terracotta pots, growers use flexible recycled-________ grow bags.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("fabric"),
                audioCue = "we provide flexible recycled-fabric grow bags",
                distractorNote = "Terracotta clay pots are ruled out."
            ),
            ListeningQuestionItem(
                id = "gt10_q3", number = 3, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Heavy planting beds must be placed along the load-bearing ________ walls.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("perimeter"),
                audioCue = "positioned along the load-bearing perimeter walls.",
                distractorNote = "Exact architectural location."
            ),
            ListeningQuestionItem(
                id = "gt10_q4", number = 4, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Two 500-litre rainwater barrels are situated near the ________ hatch.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("west", "West"),
                audioCue = "two five-hundred-litre barrels tucked near the west hatch.",
                distractorNote = "Exact compass direction."
            ),
            ListeningQuestionItem(
                id = "gt10_q5", number = 5, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Extra herbs and tomatoes are shared with neighbours on the ________ swap shelf.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("lobby"),
                audioCue = "everyone shares excess herbs, cherry tomatoes, and salad greens on the lobby swap shelf.",
                distractorNote = "Exact building location at the end."
            )
        )
    )
)
