package com.example.data.listening

import com.example.data.model.IeltsTrack
import com.example.util.ExaminerAccent

val GeneralListening11To20: List<ListeningDrillTest> = listOf(
    // GT-11 — Inspired by CAM IELTS Test 6 Part 1
    ListeningDrillTest(
        number = 11,
        id = "gt_listen_11_repair_workshop",
        track = IeltsTrack.GENERAL_TRAINING,
        partLabel = "Part 1 · Service Booking",
        title = "Booking a Community Repair Workshop Slot",
        subtitle = "Small appliances, safety PAT checks, and one-item booking limits",
        topicTag = "Services",
        recommendedAccent = ExaminerAccent.BRITISH,
        distractorFocus = "Excluded items & booking slots",
        script = "Volunteer: Hello, Greenvale Repair Café booking line. Caller: Hi! I have a toaster whose lever won't stay down and a microwave with a broken door latch. Can I bring both this Saturday? Volunteer: We love fixing toasters—they're one of our highest success rates! However, we can't accept microwave ovens because high-voltage capacitors inside stay dangerous even when unplugged. Also, to keep queues fair, each visitor can register one item per session. Caller: Fair enough, I'll bring just the toaster. What time slots are left? Volunteer: Ten a.m. is full, so I can book you in at eleven-fifteen—wait, someone just cancelled their ten-thirty slot, if that's better? Caller: Ten-thirty is ideal. Is there a charge? Volunteer: Labour is completely free, though we welcome a small donation for our tea-and-cake jar, and if a replacement fuse or cord is needed you just cover the part cost. Please bring the toaster's plug clean and free of crumbs!",
        questions = listOf(
            ListeningQuestionItem(
                id = "gt11_q1", number = 1, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Why does the Repair Café refuse to work on microwave ovens?",
                options = listOf(
                    "Replacement door latches are unavailable.",
                    "Internal capacitors retain hazardous electrical charge even when unplugged.",
                    "Microwaves take over two hours to dismantle."
                ),
                correctIndex = 1,
                audioCue = "high-voltage capacitors inside stay dangerous even when unplugged.",
                distractorNote = "Safety exclusion rule."
            ),
            ListeningQuestionItem(
                id = "gt11_q2", number = 2, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "To keep waiting times fair, each visitor may bring only ________ item per session.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("1", "one"),
                audioCue = "each visitor can register one item per session.",
                distractorNote = "Listen for the per-visitor cap."
            ),
            ListeningQuestionItem(
                id = "gt11_q3", number = 3, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Confirmed Saturday appointment time for the caller's toaster: ________ a.m.",
                wordLimitHint = "TIME / NUMBER",
                acceptedAnswers = listOf("10:30", "10.30", "ten-thirty", "ten thirty"),
                audioCue = "someone just cancelled their ten-thirty slot... Ten-thirty is ideal.",
                distractorNote = "10:00 was full and 11:15 was replaced by the cancelled 10:30 slot."
            ),
            ListeningQuestionItem(
                id = "gt11_q4", number = 4, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "What might a visitor actually have to pay for during a repair?",
                options = listOf("Volunteer technician hourly labour", "Any replacement spare part such as a fuse", "A mandatory £5 booking deposit"),
                correctIndex = 1,
                audioCue = "Labour is completely free... if a replacement fuse or cord is needed you just cover the part cost.",
                distractorNote = "Donations are optional; spare parts are paid at cost."
            ),
            ListeningQuestionItem(
                id = "gt11_q5", number = 5, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Before arriving, the caller is asked to empty the toaster of ________.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("crumbs"),
                audioCue = "Please bring the toaster's plug clean and free of crumbs!",
                distractorNote = "Catch the practical tip at the end."
            )
        )
    ),

    // GT-12 — Inspired by CAM IELTS Test 6 Part 2
    ListeningDrillTest(
        number = 12,
        id = "gt_listen_12_lakeside_weekend",
        track = IeltsTrack.GENERAL_TRAINING,
        partLabel = "Part 2 · Activity Orientation",
        title = "Lakeside Activity Weekend Orientation",
        subtitle = "Kayak buoyancy aids, bunkhouse quiet hours, and campfire weather backup",
        topicTag = "Travel & Leisure",
        recommendedAccent = ExaminerAccent.AUSTRALIAN,
        distractorFocus = "Schedule adjustments & gear provided",
        script = "G'day everyone, and welcome to Willowmere Lakeside Camp! Over the next two days we've packed in kayaking, archery, and woodland orienteering. Before we unload the minibuses, here's how everything runs. First, wet-weather jackets and buoyancy vests are already laid out by the boathouse—you don't need to rent them—just make sure you wear old trainers that can get soaked, because flip-flops aren't allowed on the jetty. Lunch is served at twelve-thirty in the Timber Lodge; please let our chef, Rosa, know right now if you have a nut or gluten allergy that wasn't on your booking form. Tonight's acoustic campfire starts at eight p.m. down by the pebble beach, though if gusts pick up above forty kilometres an hour we'll shift indoors to the Games Barn. Finally, bunkhouse quiet hours begin at ten-thirty p.m. so early-morning birdwatchers can get some rest.",
        questions = listOf(
            ListeningQuestionItem(
                id = "gt12_q1", number = 1, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Which footwear is prohibited on the boathouse jetty?",
                options = listOf("Old trainers", "Flip-flops", "Waterproof hiking boots"),
                correctIndex = 1,
                audioCue = "wear old trainers that can get soaked, because flip-flops aren't allowed on the jetty.",
                distractorNote = "Old trainers are recommended; flip-flops are banned."
            ),
            ListeningQuestionItem(
                id = "gt12_q2", number = 2, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Lunch is served at 12:30 inside the ________ Lodge.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("Timber"),
                audioCue = "Lunch is served at twelve-thirty in the Timber Lodge",
                distractorNote = "Exact venue name."
            ),
            ListeningQuestionItem(
                id = "gt12_q3", number = 3, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Participants with unlisted food allergies should speak immediately to the chef, ________.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("Rosa"),
                audioCue = "please let our chef, Rosa, know right now",
                distractorNote = "Listen for the chef's name."
            ),
            ListeningQuestionItem(
                id = "gt12_q4", number = 4, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "If evening winds exceed 40 km/h, the campfire gathering will move into the ________ Barn.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("Games"),
                audioCue = "we'll shift indoors to the Games Barn.",
                distractorNote = "Backup indoor location."
            ),
            ListeningQuestionItem(
                id = "gt12_q5", number = 5, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Bunkhouse quiet hours begin at ________ p.m. to respect early birdwatchers.",
                wordLimitHint = "TIME / NUMBER",
                acceptedAnswers = listOf("10:30", "10.30", "ten-thirty", "ten thirty"),
                audioCue = "bunkhouse quiet hours begin at ten-thirty p.m.",
                distractorNote = "Do not confuse campfire start (8:00) with quiet hours (10:30)."
            )
        )
    ),

    // GT-13 — Inspired by CAM IELTS Test 7 & 18 Part 1
    ListeningDrillTest(
        number = 13,
        id = "gt_listen_13_cookery_course",
        track = IeltsTrack.GENERAL_TRAINING,
        partLabel = "Part 1 · Course Enrolment",
        title = "Signing Up for a Community Cookery Course",
        subtitle = "Knife-skills modules, vegetarian tracks, and bringing takeaway containers",
        topicTag = "Adult Learning",
        recommendedAccent = ExaminerAccent.BRITISH,
        distractorFocus = "Course tracks, dates & included ingredients",
        script = "Admin: Meadowbrook Adult Education Centre, Claire speaking. Caller: Hi Claire, I saw your flyer for the six-week evening cookery course and wanted to check if there are spots left in the Tuesday vegetarian class. Admin: Let me check... Tuesday's vegetarian group actually filled up yesterday, I'm afraid. We still have three spaces in the Thursday 'Quick Weeknight Meals' class, which also offers full plant-based ingredient swaps every week! Caller: Oh, Thursday works even better for me. How much is the tuition? Admin: Eighty-five pounds covers all six two-hour sessions plus every fresh ingredient and printed recipe cards—so there are no hidden grocery charges. Just remember to bring two airtight containers each evening so you can carry your freshly cooked dishes home. Oh, and our very first class focuses entirely on safe knife skills and vegetable prep, starting on the ninth of October in Kitchen Room B.",
        questions = listOf(
            ListeningQuestionItem(
                id = "gt13_q1", number = 1, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Why does the caller enrol in Thursday's class instead of Tuesday's?",
                options = listOf(
                    "Thursday's tuition is half price.",
                    "Tuesday's vegetarian class is already full.",
                    "Tuesday's kitchen is under renovation."
                ),
                correctIndex = 1,
                audioCue = "Tuesday's vegetarian group actually filled up yesterday",
                distractorNote = "Classic IELTS course-availability switch."
            ),
            ListeningQuestionItem(
                id = "gt13_q2", number = 2, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Total fee for all six evening sessions (including ingredients): ________ pounds.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("85", "eighty-five", "eighty five"),
                audioCue = "Eighty-five pounds covers all six two-hour sessions plus every fresh ingredient",
                distractorNote = "Exact course fee."
            ),
            ListeningQuestionItem(
                id = "gt13_q3", number = 3, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Students are asked to bring two ________ containers to take cooked meals home.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("airtight"),
                audioCue = "bring two airtight containers each evening",
                distractorNote = "Exact container adjective."
            ),
            ListeningQuestionItem(
                id = "gt13_q4", number = 4, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "The opening session concentrates on safe ________ skills and vegetable preparation.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("knife"),
                audioCue = "our very first class focuses entirely on safe knife skills",
                distractorNote = "Listen for the Week 1 focus."
            ),
            ListeningQuestionItem(
                id = "gt13_q5", number = 5, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Course start date: ________ October (Kitchen Room B).",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("9", "9th", "ninth"),
                audioCue = "starting on the ninth of October in Kitchen Room B.",
                distractorNote = "Accepts 9, 9th, or ninth."
            )
        )
    ),

    // GT-14 — Inspired by CAM IELTS Test 8 Part 2
    ListeningDrillTest(
        number = 14,
        id = "gt_listen_14_museum_family_days",
        track = IeltsTrack.GENERAL_TRAINING,
        partLabel = "Part 2 · Visitor Guide",
        title = "Family Discovery Days at the Local Museum",
        subtitle = "Hands-on fossil tables, buggy parking, and quiet sensory mornings",
        topicTag = "Community Events",
        recommendedAccent = ExaminerAccent.BRITISH,
        distractorFocus = "Gallery locations & age recommendations",
        script = "Welcome to the Ashworth Heritage Museum's Family Discovery Weekend! All permanent galleries remain free today, and we've added special hands-on zones across three floors. Right inside the Ground Floor Atrium, palaeontology volunteers are hosting a 'Touch a Fossil' table where children can handle real ammonites and mammoth teeth—no advance ticket required. Up on the First Floor inside the Maritime Room, older kids aged eight to twelve can try rope-knotting and brass-compass navigation workshops at eleven and two o'clock. For parents with toddlers, our complimentary buggy park is located just to the left of the cloakroom, while warm bottle-heating stations sit inside the Courtyard Café. Finally, if your family prefers a calmer atmosphere without loud audio displays, our monthly 'Quiet Sensory Morning' runs on the first Sunday of every month from nine to ten-thirty a.m., opening an hour ahead of the general public.",
        questions = listOf(
            ListeningQuestionItem(
                id = "gt14_q1", number = 1, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Children can handle real fossils without a ticket in the Ground Floor ________.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("Atrium", "atrium"),
                audioCue = "Right inside the Ground Floor Atrium, palaeontology volunteers are hosting a 'Touch a Fossil' table",
                distractorNote = "Exact ground-floor space."
            ),
            ListeningQuestionItem(
                id = "gt14_q2", number = 2, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Navigation workshops in the Maritime Room are designed for children aged eight to ________.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("12", "twelve"),
                audioCue = "older kids aged eight to twelve can try rope-knotting and brass-compass navigation",
                distractorNote = "Upper age boundary."
            ),
            ListeningQuestionItem(
                id = "gt14_q3", number = 3, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "The free buggy park is situated immediately to the left of the ________.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("cloakroom"),
                audioCue = "complimentary buggy park is located just to the left of the cloakroom",
                distractorNote = "Watch for exact directional landmark."
            ),
            ListeningQuestionItem(
                id = "gt14_q4", number = 4, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "When does the museum hold its Quiet Sensory Morning?",
                options = listOf(
                    "Every Saturday afternoon",
                    "On the first Sunday of each month from 9:00 to 10:30 a.m.",
                    "Every weekday before noon"
                ),
                correctIndex = 1,
                audioCue = "runs on the first Sunday of every month from nine to ten-thirty a.m.",
                distractorNote = "Listen for exact monthly schedule."
            ),
            ListeningQuestionItem(
                id = "gt14_q5", number = 5, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "What makes Quiet Sensory Morning different from normal visiting hours?",
                options = listOf(
                    "Entry tickets cost half price.",
                    "Loud audio exhibits are muted and doors open an hour early.",
                    "Only fossil galleries remain accessible."
                ),
                correctIndex = 1,
                audioCue = "calmer atmosphere without loud audio displays... opening an hour ahead of the general public.",
                distractorNote = "Permanent galleries are already free."
            )
        )
    ),

    // GT-15 — Inspired by CAM IELTS Test 9 Part 1 & 2
    ListeningDrillTest(
        number = 15,
        id = "gt_listen_15_cinema_magazine_volunteers",
        track = IeltsTrack.GENERAL_TRAINING,
        partLabel = "Part 1 · Volunteer Application",
        title = "Joining the Local Magazine & Cinema Team",
        subtitle = "Usher shifts, film-review deadlines, and complimentary screening perks",
        topicTag = "Volunteering",
        recommendedAccent = ExaminerAccent.AMERICAN,
        distractorFocus = "Role duties & shift expectations",
        script = "Manager: Thanks for applying to volunteer at the Starlight Community Cinema, Devon! We run two volunteer streams—front-of-house ushers and contributors to our monthly print film guide. Which interests you most? Devon: I'd actually love to write short reviews for the monthly guide, and maybe help with tickets on weekends. Manager: Great combo! For the print guide, articles are capped at three hundred words—not five hundred like our website blog—and drafts must land in the editor's inbox by the twentieth of each month. On the cinema side, front-of-house volunteers commit to at least two four-hour shifts per month, scanning tickets and welcoming guests; we never ask volunteers to operate the digital projector, since that requires licensed technicians. As a thank-you, every active volunteer gets two complimentary passes per month plus free filter coffee during shifts.",
        questions = listOf(
            ListeningQuestionItem(
                id = "gt15_q1", number = 1, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Reviews written for the printed monthly film guide have a limit of ________ words.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("300", "three hundred"),
                audioCue = "articles are capped at three hundred words—not five hundred like our website blog",
                distractorNote = "500 words is the website blog cap."
            ),
            ListeningQuestionItem(
                id = "gt15_q2", number = 2, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Monthly guide drafts must be emailed to the editor by the ________ of each month.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("20", "20th", "twentieth"),
                audioCue = "drafts must land in the editor's inbox by the twentieth of each month.",
                distractorNote = "Exact monthly deadline."
            ),
            ListeningQuestionItem(
                id = "gt15_q3", number = 3, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Front-of-house volunteers agree to work at least ________ four-hour shifts every month.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("2", "two"),
                audioCue = "commit to at least two four-hour shifts per month",
                distractorNote = "Do not confuse shift count (2) with shift length (4 hours)."
            ),
            ListeningQuestionItem(
                id = "gt15_q4", number = 4, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Which cinema task is restricted exclusively to licensed technicians?",
                options = listOf("Scanning audience tickets", "Operating the digital projector", "Brewing lobby filter coffee"),
                correctIndex = 1,
                audioCue = "we never ask volunteers to operate the digital projector, since that requires licensed technicians.",
                distractorNote = "Catch the explicit role boundary."
            ),
            ListeningQuestionItem(
                id = "gt15_q5", number = 5, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Active volunteers receive two free cinema ________ every month.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("passes", "tickets"),
                audioCue = "every active volunteer gets two complimentary passes per month",
                distractorNote = "Listen for the volunteer benefit."
            )
        )
    ),

    // GT-16 — Inspired by CAM IELTS Test 10 Part 1 & 2
    ListeningDrillTest(
        number = 16,
        id = "gt_listen_16_photo_travel_day",
        track = IeltsTrack.GENERAL_TRAINING,
        partLabel = "Part 2 · Club Outing Briefing",
        title = "Photography Outing & Local Travel Open Day",
        subtitle = "Coach pickup point, golden-hour coastal walk, and tripod rules",
        topicTag = "Travel & Leisure",
        recommendedAccent = ExaminerAccent.AUSTRALIAN,
        distractorFocus = "Departure times & coastal safety",
        script = "Morning everyone! Just a quick briefing for Saturday's Photography Society day trip to Lighthouse Point and the Harbour Travel Open Day. Our chartered coach departs sharply at eight-fifteen a.m. from Bus Bay 4 outside the Civic Theatre—please arrive ten minutes early because the driver cannot wait on double yellow lines. Bring a spare charged battery and a microfibre lens cloth, as ocean spray gets everywhere along the cliffs. Remember that tripods are welcome on the coastal boardwalk, yet inside the historic lighthouse tower itself tripods are banned to keep the narrow spiral staircase safe. After lunch, we'll spend ninety minutes at the Local Travel Open Day near the pier, where regional rail operators are handing out twenty-percent off-peak voucher codes. Our coach heads home at five-forty-five p.m., right after the golden-hour harbour shoot.",
        questions = listOf(
            ListeningQuestionItem(
                id = "gt16_q1", number = 1, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "The chartered coach departs at 8:15 a.m. from Bus Bay ________ outside the Civic Theatre.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("4", "four"),
                audioCue = "departs sharply at eight-fifteen a.m. from Bus Bay 4",
                distractorNote = "Exact bus bay number."
            ),
            ListeningQuestionItem(
                id = "gt16_q2", number = 2, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Members should pack a spare battery and a microfibre ________ to wipe off sea spray.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("lens cloth", "cloth"),
                audioCue = "a microfibre lens cloth, as ocean spray gets everywhere",
                distractorNote = "Exact accessory mentioned."
            ),
            ListeningQuestionItem(
                id = "gt16_q3", number = 3, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Where are photographers NOT allowed to set up tripods?",
                options = listOf("Along the coastal boardwalk", "Inside the historic lighthouse tower", "By the harbour pier"),
                correctIndex = 1,
                audioCue = "inside the historic lighthouse tower itself tripods are banned to keep the narrow spiral staircase safe.",
                distractorNote = "Tripods are allowed on the boardwalk."
            ),
            ListeningQuestionItem(
                id = "gt16_q4", number = 4, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Regional train companies at the Open Day are offering ________-percent off-peak rail vouchers.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("20", "twenty"),
                audioCue = "handing out twenty-percent off-peak voucher codes.",
                distractorNote = "Exact discount percentage."
            ),
            ListeningQuestionItem(
                id = "gt16_q5", number = 5, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "The return coach leaves for home at ________ p.m.",
                wordLimitHint = "TIME / NUMBER",
                acceptedAnswers = listOf("5:45", "5.45", "five-forty-five", "five forty five"),
                audioCue = "Our coach heads home at five-forty-five p.m.",
                distractorNote = "Exact departure time."
            )
        )
    ),

    // GT-17 — Inspired by CAM IELTS Test 11 Part 1
    ListeningDrillTest(
        number = 17,
        id = "gt_listen_17_chess_club",
        track = IeltsTrack.GENERAL_TRAINING,
        partLabel = "Part 1 · Club Enquiry",
        title = "Registering for the Community Chess Club",
        subtitle = "Beginner ladder games, digital clocks, and library meeting rooms",
        topicTag = "Community Clubs",
        recommendedAccent = ExaminerAccent.BRITISH,
        distractorFocus = "Skill tiers, room names & fees",
        script = "Secretary: Kingswood Chess Club, Arthur speaking. Caller: Hi Arthur, I only know how the pieces move and wondered if your club welcomes total beginners? Secretary: Absolutely! Nearly half our forty members started as casual players. We meet every Wednesday evening from seven to nine-thirty in the Oak Room at the Central Library—not the upstairs study hall, we moved downstairs last winter for better wheelchair access. From seven to seven-forty-five, a senior coach runs an informal puzzles clinic for newcomers before paired games begin. Caller: Do I need to buy my own board or digital chess clock? Secretary: No need at all—the club supplies weighted wooden sets and clocks. Your first two evenings are completely free to try; after that, term dues are just eighteen pounds for twelve weeks, which helps cover room hire and tea biscuits.",
        questions = listOf(
            ListeningQuestionItem(
                id = "gt17_q1", number = 1, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Kingswood Chess Club currently has roughly ________ members.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("40", "forty"),
                audioCue = "Nearly half our forty members started as casual players.",
                distractorNote = "Total membership is 40."
            ),
            ListeningQuestionItem(
                id = "gt17_q2", number = 2, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Wednesday meetings now take place downstairs in the ________ Room at Central Library.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("Oak"),
                audioCue = "in the Oak Room at the Central Library—not the upstairs study hall",
                distractorNote = "Upstairs study hall was the old room."
            ),
            ListeningQuestionItem(
                id = "gt17_q3", number = 3, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "From 7:00 to 7:45 p.m., a coach leads an informal ________ clinic for beginners.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("puzzles", "puzzle"),
                audioCue = "runs an informal puzzles clinic for newcomers",
                distractorNote = "Exact beginner activity."
            ),
            ListeningQuestionItem(
                id = "gt17_q4", number = 4, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Newcomers receive ________ complimentary trial evenings before paying dues.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("2", "two"),
                audioCue = "Your first two evenings are completely free to try",
                distractorNote = "Exact number of free trial sessions."
            ),
            ListeningQuestionItem(
                id = "gt17_q5", number = 5, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Membership dues for a 12-week term are ________ pounds.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("18", "eighteen"),
                audioCue = "term dues are just eighteen pounds for twelve weeks",
                distractorNote = "Do not confuse fee (18) with weeks (12)."
            )
        )
    ),

    // GT-18 — Inspired by CAM IELTS Test 12 Part 1
    ListeningDrillTest(
        number = 18,
        id = "gt_listen_18_booking_studio",
        track = IeltsTrack.GENERAL_TRAINING,
        partLabel = "Part 1 · Venue Booking",
        title = "Booking a Community Rehearsal Studio",
        subtitle = "Off-peak hourly rates, amplifier rentals, and cancellation windows",
        topicTag = "Services",
        recommendedAccent = ExaminerAccent.AMERICAN,
        distractorFocus = "Peak vs off-peak pricing & refund window",
        script = "Receptionist: Soundbox Rehearsal Studios, Marco speaking. Caller: Hi Marco, my four-piece acoustic band needs a medium studio next Tuesday from two to five p.m. Receptionist: Studio B is wide open for Tuesday afternoon! Since your booking finishes before six p.m., you qualify for our off-peak daytime rate of twenty-four dollars an hour instead of the thirty-six-dollar evening rate. Caller: Sweet! Does Studio B already have microphones and a keyboard stand? Receptionist: Two vocal microphones, a PA mixer, and a drum kit shell pack are included free; we rent out keyboard amplifiers or cymbal sets for five dollars per session. To lock in the slot we take a twenty-dollar refundable deposit, and as long as you give at least twenty-four hours' notice to reschedule, you won't lose a penny. Just pull into the rear loading alley off Pine Avenue if you're unloading heavy cases.",
        questions = listOf(
            ListeningQuestionItem(
                id = "gt18_q1", number = 1, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Because the band books before 6:00 p.m., they pay the off-peak rate of ________ dollars per hour.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("24", "twenty-four", "twenty four"),
                audioCue = "off-peak daytime rate of twenty-four dollars an hour instead of the thirty-six-dollar evening rate.",
                distractorNote = "36 dollars is the evening peak rate."
            ),
            ListeningQuestionItem(
                id = "gt18_q2", number = 2, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Which item incurs an extra five-dollar rental charge per session?",
                options = listOf("Two vocal microphones", "A keyboard amplifier", "The PA mixing desk"),
                correctIndex = 1,
                audioCue = "we rent out keyboard amplifiers or cymbal sets for five dollars per session.",
                distractorNote = "Microphones and PA mixer are included free."
            ),
            ListeningQuestionItem(
                id = "gt18_q3", number = 3, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Confirming the booking requires a refundable deposit of ________ dollars.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("20", "twenty"),
                audioCue = "we take a twenty-dollar refundable deposit",
                distractorNote = "Do not confuse deposit ($20) with hourly rate ($24)."
            ),
            ListeningQuestionItem(
                id = "gt18_q4", number = 4, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Rescheduling is free provided the band gives at least ________ hours' notice.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("24", "twenty-four", "twenty four"),
                audioCue = "at least twenty-four hours' notice to reschedule",
                distractorNote = "Exact notice period."
            ),
            ListeningQuestionItem(
                id = "gt18_q5", number = 5, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Heavy gear can be unloaded in the rear alley off ________ Avenue.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("Pine"),
                audioCue = "rear loading alley off Pine Avenue",
                distractorNote = "Exact street name."
            )
        )
    ),

    // GT-19 — Inspired by CAM IELTS Test 13 Part 1
    ListeningDrillTest(
        number = 19,
        id = "gt_listen_19_pottery_course",
        track = IeltsTrack.GENERAL_TRAINING,
        partLabel = "Part 1 · Course Enrolment",
        title = "Enrolling in Evening Pottery Classes",
        subtitle = "Wheel throwing vs hand-building, kiln firing charges, and apron tips",
        topicTag = "Adult Learning",
        recommendedAccent = ExaminerAccent.BRITISH,
        distractorFocus = "Hidden kiln fees & trim fingernails tip",
        script = "Tutor: Kilnfield Ceramic Studio, Nina speaking. Caller: Hello Nina, I'm hoping to join your beginner wheel-throwing pottery course this spring. Nina: Lovely! Our eight-week wheel course runs Mondays at seven p.m., capped at eight learners so everyone gets their own electric wheel. We also offer a hand-building sculpture class on Wednesdays, though it's currently full. Caller: How much does the Monday wheel course cost, and is clay included? Nina: Tuition is one hundred and forty pounds, which includes your first bag of stoneware clay and glaze dipping. The only extra cost is kiln firing, charged by weight at four pounds per kilogram once your mugs or bowls are dried—most beginners spend about twelve pounds across the whole term. Oh, one practical tip before night one: trim your fingernails short and tie back long hair, because long nails dig grooves into wet spinning clay! Aprons are waiting on the pegs here.",
        questions = listOf(
            ListeningQuestionItem(
                id = "gt19_q1", number = 1, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "The Monday wheel-throwing class is capped at ________ learners so each person has a wheel.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("8", "eight"),
                audioCue = "capped at eight learners so everyone gets their own electric wheel.",
                distractorNote = "Exact class size cap."
            ),
            ListeningQuestionItem(
                id = "gt19_q2", number = 2, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Tuition for the eight-week course is ________ pounds, including the first bag of clay.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("140", "one hundred and forty", "one hundred forty"),
                audioCue = "Tuition is one hundred and forty pounds",
                distractorNote = "Exact tuition total."
            ),
            ListeningQuestionItem(
                id = "gt19_q3", number = 3, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Kiln firing is billed separately by weight at ________ pounds per kilogram.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("4", "four"),
                audioCue = "charged by weight at four pounds per kilogram",
                distractorNote = "12 pounds is the estimated term average, not the per-kg rate."
            ),
            ListeningQuestionItem(
                id = "gt19_q4", number = 4, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Why does Nina recommend trimming fingernails short before the first evening?",
                options = listOf(
                    "Clay dust stains nails permanently.",
                    "Long nails carve unwanted grooves into wet spinning clay.",
                    "Studios ban nail polish near electric kilns."
                ),
                correctIndex = 1,
                audioCue = "long nails dig grooves into wet spinning clay!",
                distractorNote = "Listen for the hands-on crafting reason."
            ),
            ListeningQuestionItem(
                id = "gt19_q5", number = 5, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Do learners need to bring their own protective aprons?",
                options = listOf("Yes, every session", "No, aprons are provided at the studio", "Only on glazing night"),
                correctIndex = 1,
                audioCue = "Aprons are waiting on the pegs here.",
                distractorNote = "Catch the final reassuring detail."
            )
        )
    ),

    // GT-20 — Inspired by CAM IELTS Test 14 Part 1 & 2
    ListeningDrillTest(
        number = 20,
        id = "gt_listen_20_marlowe_science_club",
        track = IeltsTrack.GENERAL_TRAINING,
        partLabel = "Part 2 · Visitor Briefing",
        title = "Visiting the Marlowe Science & Outdoor Club",
        subtitle = "Planetarium dome times, hiking-boot loans, and café student discounts",
        topicTag = "Community Events",
        recommendedAccent = ExaminerAccent.AUSTRALIAN,
        distractorFocus = "Show timings & equipment borrowing",
        script = "Welcome to the Marlowe Science Centre and Outdoor Club Open Afternoon! Whether you're here for astronomy or weekend trail walks, let me outline today's highlights. Inside the Science Centre, our brand-new Planetarium Dome screens 'Southern Skies' at one-thirty and three-fifteen—please note that once the dome doors seal for darkness, latecomers cannot enter for safety reasons. Next door in the Gear Shed, our Outdoor Club volunteers are demonstrating how to fit backpacks and lending out waterproof hiking poles free of charge for your first two Sunday rambles. If you're driving, remember the main north car park closes promptly at six p.m., though overflow bays beside the railway bridge remain open until nine. Finally, show your visitor sticker at the Solar Café counter for twenty percent off hot soup and sourdough toasties all afternoon.",
        questions = listOf(
            ListeningQuestionItem(
                id = "gt20_q1", number = 1, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "What strict rule applies to Planetarium Dome screenings?",
                options = listOf(
                    "Children under ten must sit in the back row.",
                    "Latecomers are not admitted once doors seal for darkness.",
                    "Visitors must switch off hearing aids."
                ),
                correctIndex = 1,
                audioCue = "once the dome doors seal for darkness, latecomers cannot enter for safety reasons.",
                distractorNote = "Listen for the safety rule."
            ),
            ListeningQuestionItem(
                id = "gt20_q2", number = 2, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "The Planetarium screens 'Southern Skies' at 1:30 p.m. and ________ p.m.",
                wordLimitHint = "TIME / NUMBER",
                acceptedAnswers = listOf("3:15", "3.15", "three-fifteen", "three fifteen"),
                audioCue = "screens 'Southern Skies' at one-thirty and three-fifteen",
                distractorNote = "Exact second screening time."
            ),
            ListeningQuestionItem(
                id = "gt20_q3", number = 3, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Outdoor Club volunteers lend out waterproof ________ free for newcomers' first two walks.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("hiking poles", "poles"),
                audioCue = "lending out waterproof hiking poles free of charge for your first two Sunday rambles.",
                distractorNote = "Backpacks are demonstrated; hiking poles are lent out."
            ),
            ListeningQuestionItem(
                id = "gt20_q4", number = 4, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Overflow parking beside the railway ________ remains accessible until 9:00 p.m.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("bridge"),
                audioCue = "overflow bays beside the railway bridge remain open until nine.",
                distractorNote = "North car park shuts at 6:00 p.m."
            ),
            ListeningQuestionItem(
                id = "gt20_q5", number = 5, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Showing a visitor sticker at the Solar Café gives ________ percent off soup and toasties.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("20", "twenty"),
                audioCue = "twenty percent off hot soup and sourdough toasties",
                distractorNote = "Exact café discount."
            )
        )
    )
)
