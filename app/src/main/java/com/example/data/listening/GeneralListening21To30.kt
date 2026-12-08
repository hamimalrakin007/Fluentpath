package com.example.data.listening

import com.example.data.model.IeltsTrack
import com.example.util.ExaminerAccent

val GeneralListening21To30: List<ListeningDrillTest> = listOf(
    // GT-21 — Inspired by CAM IELTS Test 15 Part 1 & 2
    ListeningDrillTest(
        number = 21,
        id = "gt_listen_21_flat_tool_library",
        track = IeltsTrack.GENERAL_TRAINING,
        partLabel = "Part 1 · Housing & Local Services",
        title = "Flat Hunting & Riverside Tool Library",
        subtitle = "Utility inclusions, tenancy deposits, and borrowing drills from a tool library",
        topicTag = "Housing",
        recommendedAccent = ExaminerAccent.BRITISH,
        distractorFocus = "Bills included vs excluded & loan limits",
        script = "Agent: Harbour Lettings, Priya speaking. Caller: Hi Priya, I'm calling about the one-bedroom flat on Canal Wharf advertised at eight hundred and ninety pounds a month. Are any utility bills included? Agent: Water and high-speed fibre broadband are bundled into the rent, while gas and electricity are metered separately by the tenant. Notice also the flat is unfurnished except for kitchen white goods—so a fridge and washing machine are there, though you'll need your own sofa and bed. Caller: Got it—I'll be assembling flat-pack furniture then! Do you know anywhere nearby to borrow a cordless drill? Agent: Definitely join the Riverside Tool Library just two streets over! For fifteen pounds a year, residents can borrow up to four tools at a time for seven days—just bring a recent utility bill or tenancy agreement as proof of local address when you register.",
        questions = listOf(
            ListeningQuestionItem(
                id = "gt21_q1", number = 1, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Monthly rent for the Canal Wharf one-bedroom flat is ________ pounds.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("890", "eight hundred and ninety", "eight hundred ninety"),
                audioCue = "advertised at eight hundred and ninety pounds a month.",
                distractorNote = "Exact monthly rent."
            ),
            ListeningQuestionItem(
                id = "gt21_q2", number = 2, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Which utilities are included in the monthly rent?",
                options = listOf(
                    "Gas and electricity",
                    "Water and high-speed fibre broadband",
                    "All four household utilities"
                ),
                correctIndex = 1,
                audioCue = "Water and high-speed fibre broadband are bundled into the rent, while gas and electricity are metered separately",
                distractorNote = "Contrast bundled bills with metered tenant bills."
            ),
            ListeningQuestionItem(
                id = "gt21_q3", number = 3, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Which items are already provided inside the unfurnished flat?",
                options = listOf("A double bed and wardrobe", "A refrigerator and washing machine", "A sofa and dining table"),
                correctIndex = 1,
                audioCue = "unfurnished except for kitchen white goods—so a fridge and washing machine are there",
                distractorNote = "Sofa and bed must be supplied by the tenant."
            ),
            ListeningQuestionItem(
                id = "gt21_q4", number = 4, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Members of Riverside Tool Library can borrow up to ________ tools simultaneously for seven days.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("4", "four"),
                audioCue = "borrow up to four tools at a time for seven days",
                distractorNote = "Do not confuse tool cap (4) with loan days (7)."
            ),
            ListeningQuestionItem(
                id = "gt21_q5", number = 5, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "To register at the Tool Library, newcomers must show a utility bill or ________ agreement.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("tenancy"),
                audioCue = "bring a recent utility bill or tenancy agreement as proof of local address",
                distractorNote = "Exact housing document name."
            )
        )
    ),

    // GT-22 — Inspired by CAM IELTS Test 17 Part 1
    ListeningDrillTest(
        number = 22,
        id = "gt_listen_22_storage_space",
        track = IeltsTrack.GENERAL_TRAINING,
        partLabel = "Part 1 · Service Booking",
        title = "Booking Self-Storage Space Before Moving",
        subtitle = "Locker dimensions, climate control, and mandatory insurance cover",
        topicTag = "Services",
        recommendedAccent = ExaminerAccent.AMERICAN,
        distractorFocus = "Unit sizing & insurance rules",
        script = "Clerk: SafeKeep Self-Storage, Jordan speaking. Customer: Hi Jordan, I'm renovating my apartment for two months and need space for roughly twenty cardboard boxes, a bicycle, and a wooden desk. Clerk: People often overbook a huge ten-by-ten unit for that, when a tidy five-by-eight locker holds everything comfortably and saves you thirty dollars a month! Our standard five-by-eight unit is fifty-five dollars monthly, or sixty-eight dollars with climate control—which I'd strongly advise if your wooden desk is antique, since summer humidity can warp timber. Customer: Let's go with climate control then. What are the access hours? Clerk: Keypad gates stay open from six a.m. to ten p.m. daily, and flatbed trolleys sit free right inside the loading bay. Just note we require proof of contents insurance—either a copy of your existing renters' policy or our basic twelve-dollar monthly cover.",
        questions = listOf(
            ListeningQuestionItem(
                id = "gt22_q1", number = 1, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "The clerk recommends a compact ________-by-eight locker instead of an oversized unit.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("5", "five"),
                audioCue = "a tidy five-by-eight locker holds everything comfortably",
                distractorNote = "10-by-10 is rejected as unnecessary."
            ),
            ListeningQuestionItem(
                id = "gt22_q2", number = 2, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "The monthly fee for the climate-controlled locker chosen by the customer is ________ dollars.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("68", "sixty-eight", "sixty eight"),
                audioCue = "sixty-eight dollars with climate control... Let's go with climate control then.",
                distractorNote = "55 dollars is the non-climate-controlled option."
            ),
            ListeningQuestionItem(
                id = "gt22_q3", number = 3, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Why does Jordan suggest paying extra for climate control?",
                options = listOf(
                    "Cardboard boxes dissolve without heating.",
                    "Summer humidity can warp wooden furniture.",
                    "Climate-controlled units have 24-hour gate access."
                ),
                correctIndex = 1,
                audioCue = "summer humidity can warp timber.",
                distractorNote = "Access hours are 6 a.m. to 10 p.m., not 24 hours."
            ),
            ListeningQuestionItem(
                id = "gt22_q4", number = 4, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Free flatbed ________ are stationed inside the loading bay for moving boxes.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("trolleys"),
                audioCue = "flatbed trolleys sit free right inside the loading bay.",
                distractorNote = "Exact moving equipment noun."
            ),
            ListeningQuestionItem(
                id = "gt22_q5", number = 5, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Basic monthly contents ________ through SafeKeep costs twelve dollars if needed.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("insurance", "cover"),
                audioCue = "require proof of contents insurance—either a copy of your existing renters' policy or our basic twelve-dollar monthly cover.",
                distractorNote = "Exact mandatory requirement."
            )
        )
    ),

    // GT-23 — Inspired by CAM IELTS Test 18 Part 2
    ListeningDrillTest(
        number = 23,
        id = "gt_listen_23_five_day_induction",
        track = IeltsTrack.GENERAL_TRAINING,
        partLabel = "Part 2 · Workplace Orientation",
        title = "Five-Day Workplace Skills Induction",
        subtitle = "Shadowing mentors, IT security badges, and feedback review meetings",
        topicTag = "Workplace",
        recommendedAccent = ExaminerAccent.BRITISH,
        distractorFocus = "Day-by-day schedule & dress code",
        script = "Good morning everyone, and congratulations on joining Crestline Logistics! This five-day induction programme is designed so nobody feels thrown into the deep end. On Monday and Tuesday mornings, you'll complete health-and-safety briefings and collect your encrypted security pass from the Fourth-Floor IT Desk—please keep it visible on a lanyard whenever moving between wings. Wednesday is our favourite day: each recruit spends four hours shadowing an experienced peer mentor across warehouse dispatch and customer operations so you see how teams connect. Thursday focuses on client communication software, and unlike formal board meetings, our training rooms follow smart-casual dress—no ties required, though safety boots are issued for the warehouse walk. Finally, on Friday afternoon at two-thirty, you'll sit down for an informal fifteen-minute check-in with your line manager to set your first thirty-day learning goals.",
        questions = listOf(
            ListeningQuestionItem(
                id = "gt23_q1", number = 1, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "New staff pick up their encrypted security passes on the ________ Floor.",
                wordLimitHint = "ONE WORD OR NUMBER",
                acceptedAnswers = listOf("Fourth", "4th", "4"),
                audioCue = "collect your encrypted security pass from the Fourth-Floor IT Desk",
                distractorNote = "Exact floor level."
            ),
            ListeningQuestionItem(
                id = "gt23_q2", number = 2, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "On Wednesday, recruits spend four hours ________ an experienced peer mentor.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("shadowing"),
                audioCue = "each recruit spends four hours shadowing an experienced peer mentor",
                distractorNote = "Exact workplace training verb."
            ),
            ListeningQuestionItem(
                id = "gt23_q3", number = 3, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "What dress code applies inside the induction training rooms?",
                options = listOf("Formal business suits and ties", "Smart-casual attire", "High-visibility vests all week"),
                correctIndex = 1,
                audioCue = "our training rooms follow smart-casual dress—no ties required",
                distractorNote = "Safety boots are only for the warehouse walk."
            ),
            ListeningQuestionItem(
                id = "gt23_q4", number = 4, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Friday's individual check-in with line managers starts at ________ p.m.",
                wordLimitHint = "TIME / NUMBER",
                acceptedAnswers = listOf("2:30", "2.30", "two-thirty", "two thirty"),
                audioCue = "on Friday afternoon at two-thirty, you'll sit down for an informal fifteen-minute check-in",
                distractorNote = "Do not confuse start time (2:30) with duration (15 minutes)."
            ),
            ListeningQuestionItem(
                id = "gt23_q5", number = 5, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "During Friday's review, recruits agree on their initial ________-day learning goals.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("30", "thirty"),
                audioCue = "set your first thirty-day learning goals.",
                distractorNote = "Exact goal horizon."
            )
        )
    ),

    // GT-24 — Inspired by CAM IELTS Test 19 Part 1 & 2
    ListeningDrillTest(
        number = 24,
        id = "gt_listen_24_cycle_tour_quarry",
        track = IeltsTrack.GENERAL_TRAINING,
        partLabel = "Part 1 · Travel Enquiry",
        title = "Cycle Tour Enquiry & Quarry Sculpture Trail",
        subtitle = "Electric-bike upgrades, luggage transfer vans, and limestone trail stops",
        topicTag = "Travel & Leisure",
        recommendedAccent = ExaminerAccent.AUSTRALIAN,
        distractorFocus = "Route difficulty & included transfers",
        script = "Operator: Coastal Pedal Tours, Gemma speaking. Caller: Hi Gemma, my partner and I are looking at your weekend Quarry Sculpture Cycle Trail, though we're occasional riders rather than marathon cyclists! Gemma: You'll be totally fine—it's forty-two kilometres across two leisurely days along mostly flat converted railway paths, with just one gentle climb up to the limestone quarry lookout. If you'd like extra breeze on that hill, we can swap standard hybrids for electric-assist bikes for an extra twenty-five dollars each. Caller: That sounds brilliant. What happens to our overnight suitcases while we ride? Gemma: Our support van collects tagged bags from your inn at nine a.m. and delivers them straight to the harbour guesthouse by three p.m., so you only carry water and a rain shell. The weekend package also includes entry to the outdoor Quarry Sculpture Park and Sunday's picnic hamper—just let us know if you need child seats or vegetarian wraps.",
        questions = listOf(
            ListeningQuestionItem(
                id = "gt24_q1", number = 1, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "The two-day cycle trail covers ________ kilometres mostly along flat old railway paths.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("42", "forty-two", "forty two"),
                audioCue = "it's forty-two kilometres across two leisurely days",
                distractorNote = "Exact distance in kilometres."
            ),
            ListeningQuestionItem(
                id = "gt24_q2", number = 2, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Upgrading to an electric-assist bicycle costs an extra ________ dollars per rider.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("25", "twenty-five", "twenty five"),
                audioCue = "swap standard hybrids for electric-assist bikes for an extra twenty-five dollars each.",
                distractorNote = "Exact e-bike upgrade cost."
            ),
            ListeningQuestionItem(
                id = "gt24_q3", number = 3, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "How are cyclists' overnight suitcases transported between inns?",
                options = listOf(
                    "Carried in rear panniers on the bikes",
                    "Picked up at 9:00 a.m. and delivered by a support van",
                    "Stored at the train station until Sunday night"
                ),
                correctIndex = 1,
                audioCue = "Our support van collects tagged bags from your inn at nine a.m. and delivers them straight to the harbour guesthouse",
                distractorNote = "Riders carry only water and a rain shell."
            ),
            ListeningQuestionItem(
                id = "gt24_q4", number = 4, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "The single mild incline climbs toward the ________ quarry lookout.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("limestone"),
                audioCue = "one gentle climb up to the limestone quarry lookout.",
                distractorNote = "Exact rock type."
            ),
            ListeningQuestionItem(
                id = "gt24_q5", number = 5, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "The tour price includes Quarry Sculpture Park admission plus Sunday's ________ hamper.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("picnic"),
                audioCue = "includes entry to the outdoor Quarry Sculpture Park and Sunday's picnic hamper",
                distractorNote = "Exact meal package word."
            )
        )
    ),

    // GT-25 — Inspired by CAM IELTS Test 20 Part 1 & 2
    ListeningDrillTest(
        number = 25,
        id = "gt_listen_25_hillview_animal_centre",
        track = IeltsTrack.GENERAL_TRAINING,
        partLabel = "Part 2 · Volunteer Briefing",
        title = "Bicycle Repairs & Hillview Animal Centre",
        subtitle = "Trainee shelter guidelines, dog-walking harnesses, and weekend shift rosters",
        topicTag = "Volunteering",
        recommendedAccent = ExaminerAccent.BRITISH,
        distractorFocus = "Strict volunteer safety protocols",
        script = "Welcome to Hillview Animal Rescue Centre! We're thrilled to have twelve new weekend trainees joining us this month. Before we tour the kennels and barn, please note our core safety rules. Every new volunteer starts in the Small Animal Wing—cleaning rabbit hutches and preparing fresh vegetable bowls—for their first three shifts before qualifying for dog-walking duty. When you do graduate to dog walks along our meadow loop, never unclip leads even inside the fenced orchard, and always use our colour-coded harnesses: green means friendly, yellow means nervous around strangers. Remember too that volunteers cycling here can lock bikes inside the covered Courtyard Shed—the workshop next door even runs a free brake-and-tyre safety check on Saturday mornings! Finally, please swap shifts at least twelve hours ahead on the staff portal so no animal misses its morning feed.",
        questions = listOf(
            ListeningQuestionItem(
                id = "gt25_q1", number = 1, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "New trainees spend their first ________ shifts working in the Small Animal Wing.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("3", "three"),
                audioCue = "starts in the Small Animal Wing... for their first three shifts before qualifying for dog-walking",
                distractorNote = "12 is the number of trainees, not shifts."
            ),
            ListeningQuestionItem(
                id = "gt25_q2", number = 2, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "What does a yellow dog harness signify at Hillview Animal Centre?",
                options = listOf(
                    "The dog loves greeting unfamiliar visitors.",
                    "The dog feels nervous around strangers.",
                    "The dog is ready for immediate adoption."
                ),
                correctIndex = 1,
                audioCue = "green means friendly, yellow means nervous around strangers.",
                distractorNote = "Green = friendly; yellow = nervous."
            ),
            ListeningQuestionItem(
                id = "gt25_q3", number = 3, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Volunteers must keep dogs on leads at all times, even inside the fenced ________.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("orchard"),
                audioCue = "never unclip leads even inside the fenced orchard",
                distractorNote = "Exact enclosed area."
            ),
            ListeningQuestionItem(
                id = "gt25_q4", number = 4, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Cyclists can use the covered Courtyard Shed and a free Saturday morning brake-and-________ check.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("tyre", "tire"),
                audioCue = "runs a free brake-and-tyre safety check on Saturday mornings!",
                distractorNote = "Both UK 'tyre' and US 'tire' spellings accepted."
            ),
            ListeningQuestionItem(
                id = "gt25_q5", number = 5, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Shift swaps must be posted on the portal at least ________ hours in advance.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("12", "twelve"),
                audioCue = "swap shifts at least twelve hours ahead on the staff portal",
                distractorNote = "Exact notice window."
            )
        )
    ),

    // GT-26 — Inspired by CAM IELTS Test 22 Part 1 & 2
    ListeningDrillTest(
        number = 26,
        id = "gt_listen_26_laundry_festival",
        track = IeltsTrack.GENERAL_TRAINING,
        partLabel = "Part 1 · Everyday Service",
        title = "Using an Express Laundry & Festival Volunteering",
        subtitle = "Same-day wash-and-fold drop-offs, delicate labels, and town arts festival stewards",
        topicTag = "Services",
        recommendedAccent = ExaminerAccent.AMERICAN,
        distractorFocus = "Turnaround cutoffs & per-kilo fees",
        script = "Attendant: FreshSpin Express Laundry, Tariq speaking. Customer: Hi Tariq, I'm volunteering at the Town Arts Festival all weekend and need a big bag of clothes washed and folded before Friday evening. Attendant: Easy! If you drop your bag off before ten a.m. on Friday, our same-day service has everything folded and ready by five-thirty p.m. Drop-offs after ten a.m. roll over to Saturday morning. Customer: Perfect, I'll come at nine. How do you price it? Attendant: Wash, dry, and fold is three dollars fifty per kilogram with a four-kilogram minimum, and we use unscented hypoallergenic detergent on request at zero extra cost. Just separate any wool sweaters or dry-clean-only jackets before handing over the bag so they don't shrink in hot dryers. Oh, and if you flash your Town Arts Festival volunteer lanyard at the counter, we knock fifteen percent off your total bill!",
        questions = listOf(
            ListeningQuestionItem(
                id = "gt26_q1", number = 1, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "To guarantee same-day pickup by 5:30 p.m., laundry must be dropped off before ________ a.m.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("10", "10:00", "ten"),
                audioCue = "If you drop your bag off before ten a.m. on Friday, our same-day service has everything folded and ready by five-thirty p.m.",
                distractorNote = "Nine is when the caller plans to go; ten is the official cutoff."
            ),
            ListeningQuestionItem(
                id = "gt26_q2", number = 2, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Wash-and-fold pricing has a minimum load requirement of ________ kilograms.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("4", "four"),
                audioCue = "three dollars fifty per kilogram with a four-kilogram minimum",
                distractorNote = "Do not confuse per-kilo price ($3.50) with minimum weight (4 kg)."
            ),
            ListeningQuestionItem(
                id = "gt26_q3", number = 3, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "What does FreshSpin charge for unscented hypoallergenic detergent?",
                options = listOf("An extra two dollars per load", "Nothing—it is provided free on request", "Fifty cents per kilogram"),
                correctIndex = 1,
                audioCue = "unscented hypoallergenic detergent on request at zero extra cost.",
                distractorNote = "Free upon request."
            ),
            ListeningQuestionItem(
                id = "gt26_q4", number = 4, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Customers should pull out any ________ sweaters before handing in their wash bag.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("wool"),
                audioCue = "separate any wool sweaters or dry-clean-only jackets",
                distractorNote = "Exact fabric prone to shrinking."
            ),
            ListeningQuestionItem(
                id = "gt26_q5", number = 5, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Town Arts Festival volunteers receive a ________ percent discount when showing their lanyard.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("15", "fifteen"),
                audioCue = "knock fifteen percent off your total bill!",
                distractorNote = "Exact volunteer discount."
            )
        )
    ),

    // GT-27 — Inspired by CAM IELTS Test 24 Part 2
    ListeningDrillTest(
        number = 27,
        id = "gt_listen_27_westmere_tv_studios",
        track = IeltsTrack.GENERAL_TRAINING,
        partLabel = "Part 2 · Guided Tour",
        title = "Guided Tour of Westmere Television Studios",
        subtitle = "Live newsroom glass gallery, weather green-screen demo, and phone rules",
        topicTag = "Media & Culture",
        recommendedAccent = ExaminerAccent.BRITISH,
        distractorFocus = "Live broadcast etiquette & photo zones",
        script = "Good afternoon, and welcome behind the scenes at Westmere Television Studios! Our seventy-five-minute walking tour visits three active production hubs, so please switch mobile phones completely to silent—not vibrate—before we step through the sound-lock doors, because vibrating phones buzz audibly on studio microphones. Stop one is our glass-walled Observation Gallery overlooking the live afternoon newsroom, where anchors read from optical teleprompters mounted right over camera lenses. Next, we move into Studio Three for a hands-on weather-forecast demonstration; one volunteer from our group can step in front of the bright green backdrop—just remember not to wear a green shirt or you'll turn invisible on screen! Photography is forbidden inside the live control suite, yet snapshots are warmly welcomed on the historic 1960s drama set at the end of the tour, right before our café exit.",
        questions = listOf(
            ListeningQuestionItem(
                id = "gt27_q1", number = 1, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Why must visitors switch mobile phones to silent rather than vibrate?",
                options = listOf(
                    "Vibration disrupts television transmission towers.",
                    "Buzzing phones can be picked up by sensitive studio microphones.",
                    "Tour guides lose track of group questions."
                ),
                correctIndex = 1,
                audioCue = "switch mobile phones completely to silent—not vibrate... because vibrating phones buzz audibly on studio microphones.",
                distractorNote = "Vibrate mode is explicitly rejected."
            ),
            ListeningQuestionItem(
                id = "gt27_q2", number = 2, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "The guided walking tour of Westmere Studios lasts ________ minutes.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("75", "seventy-five", "seventy five"),
                audioCue = "Our seventy-five-minute walking tour",
                distractorNote = "Exact tour length."
            ),
            ListeningQuestionItem(
                id = "gt27_q3", number = 3, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "News anchors read scripts displayed on optical ________ mounted over the lenses.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("teleprompters", "teleprompter"),
                audioCue = "anchors read from optical teleprompters mounted right over camera lenses.",
                distractorNote = "Exact broadcast device."
            ),
            ListeningQuestionItem(
                id = "gt27_q4", number = 4, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Volunteers trying the weather demo in Studio Three should avoid wearing a ________ shirt.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("green"),
                audioCue = "remember not to wear a green shirt or you'll turn invisible on screen!",
                distractorNote = "Matches the chroma-key backdrop colour."
            ),
            ListeningQuestionItem(
                id = "gt27_q5", number = 5, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Where are tour visitors explicitly permitted to take photographs?",
                options = listOf("Inside the live control suite", "On the historic 1960s drama set", "Behind the newsroom teleprompters"),
                correctIndex = 1,
                audioCue = "Photography is forbidden inside the live control suite, yet snapshots are warmly welcomed on the historic 1960s drama set",
                distractorNote = "Control suite = forbidden; 1960s drama set = welcomed."
            )
        )
    ),

    // GT-28 — Inspired by CAM IELTS Test 25 Part 1 & 2
    ListeningDrillTest(
        number = 28,
        id = "gt_listen_28_aldwick_railway",
        track = IeltsTrack.GENERAL_TRAINING,
        partLabel = "Part 2 · Heritage Site Guide",
        title = "Aldwick Railway Centre & Fitness Membership",
        subtitle = "Steam-train departure loops, Victorian signal box tours, and family ticket bundles",
        topicTag = "Travel & Leisure",
        recommendedAccent = ExaminerAccent.BRITISH,
        distractorFocus = "Ticket tiers & platform timings",
        script = "All aboard at the Aldwick Heritage Railway Centre! Before our ten-forty-five steam locomotive pulls out from Platform 1, here's everything you need to make the most of your day pass. Our vintage 1938 steam engine runs a scenic twelve-kilometre loop along the river valley every ninety minutes, pausing for twenty minutes at Millbrook Halt so passengers can stretch their legs and visit the old water tower. Back at the main depot, don't miss the restored Victorian Signal Box—our volunteers demonstrate how thirty-two cast-iron levers once switched express tracks by hand. Family Rover Tickets cost thirty-six pounds for two adults and up to three children, covering unlimited rides all day; if you're only visiting the Locomotive Museum shed without boarding a train, entry is just six pounds. Please keep toddlers well behind the yellow platform line whenever a locomotive approaches.",
        questions = listOf(
            ListeningQuestionItem(
                id = "gt28_q1", number = 1, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "The first steam locomotive departs from Platform 1 at ________ a.m.",
                wordLimitHint = "TIME / NUMBER",
                acceptedAnswers = listOf("10:45", "10.45", "ten-forty-five", "ten forty five"),
                audioCue = "ten-forty-five steam locomotive pulls out from Platform 1",
                distractorNote = "Exact morning departure."
            ),
            ListeningQuestionItem(
                id = "gt28_q2", number = 2, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "The steam train makes a 20-minute stop at Millbrook Halt beside the old ________ tower.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("water"),
                audioCue = "pausing for twenty minutes at Millbrook Halt so passengers can stretch their legs and visit the old water tower.",
                distractorNote = "Exact historic landmark."
            ),
            ListeningQuestionItem(
                id = "gt28_q3", number = 3, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Inside the Victorian Signal Box, volunteers operate ________ cast-iron levers by hand.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("32", "thirty-two", "thirty two"),
                audioCue = "how thirty-two cast-iron levers once switched express tracks by hand.",
                distractorNote = "Avoid 1938 (engine year) and 36 (ticket price)."
            ),
            ListeningQuestionItem(
                id = "gt28_q4", number = 4, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Admission solely to the Locomotive Museum shed without train rides costs ________ pounds.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("6", "six"),
                audioCue = "visiting the Locomotive Museum shed without boarding a train, entry is just six pounds.",
                distractorNote = "36 pounds is the Family Rover train bundle."
            ),
            ListeningQuestionItem(
                id = "gt28_q5", number = 5, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Visitors must stay behind the ________ line on the platform as trains approach.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("yellow"),
                audioCue = "keep toddlers well behind the yellow platform line",
                distractorNote = "Exact safety colour."
            )
        )
    ),

    // GT-29 — Inspired by CAM IELTS Test 27 Part 1 & 2
    ListeningDrillTest(
        number = 29,
        id = "gt_listen_29_renting_furniture",
        track = IeltsTrack.GENERAL_TRAINING,
        partLabel = "Part 1 · Rental Enquiry",
        title = "Renting Apartment Furniture & Northgate Food Centre",
        subtitle = "Short-term living packages, delivery stair fees, and accidental-stain waivers",
        topicTag = "Housing",
        recommendedAccent = ExaminerAccent.AUSTRALIAN,
        distractorFocus = "Minimum contract lengths & delivery fees",
        script = "Advisor: SwiftHome Furniture Rentals, Liam speaking. Caller: Hi Liam, I'm on a nine-month work placement near Northgate Food Centre and don't want to buy brand-new furniture just to sell it later. Advisor: That's our sweet spot! Our minimum rental term is three months, and for a nine-month contract you qualify for our discounted 'Studio Essentials' bundle—bed frame, new mattress, sofa, and study desk—for ninety-five dollars a month instead of one hundred and twenty. Caller: Is the mattress brand new or previously rented? Advisor: Brand new and sealed—we never re-rent mattresses for hygiene reasons, and you can even buy it outright for a small fee when you move out. Delivery and full assembly are included free for ground-floor or lift-access flats; third-floor walk-ups without a lift carry a flat forty-dollar stair fee. Adding our optional eight-dollar damage waiver covers accidental coffee spills and minor scuffs.",
        questions = listOf(
            ListeningQuestionItem(
                id = "gt29_q1", number = 1, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "SwiftHome's shortest available furniture rental contract lasts ________ months.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("3", "three"),
                audioCue = "Our minimum rental term is three months",
                distractorNote = "9 months is the caller's stay, not the company minimum."
            ),
            ListeningQuestionItem(
                id = "gt29_q2", number = 2, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "On a nine-month contract, the Studio Essentials bundle costs ________ dollars per month.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("95", "ninety-five", "ninety five"),
                audioCue = "for ninety-five dollars a month instead of one hundred and twenty.",
                distractorNote = "120 dollars is the undiscounted short-term price."
            ),
            ListeningQuestionItem(
                id = "gt29_q3", number = 3, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "What is SwiftHome's policy regarding mattresses in rental bundles?",
                options = listOf(
                    "Mattresses are steam-cleaned between tenants.",
                    "Every tenant receives a brand-new sealed mattress.",
                    "Tenants must purchase their own mattress separately."
                ),
                correctIndex = 1,
                audioCue = "Brand new and sealed—we never re-rent mattresses for hygiene reasons",
                distractorNote = "Re-renting mattresses is strictly excluded."
            ),
            ListeningQuestionItem(
                id = "gt29_q4", number = 4, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Delivering to a third-floor apartment without a lift incurs a flat ________-dollar stair charge.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("40", "forty"),
                audioCue = "third-floor walk-ups without a lift carry a flat forty-dollar stair fee.",
                distractorNote = "Exact stair surcharge."
            ),
            ListeningQuestionItem(
                id = "gt29_q5", number = 5, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "An optional eight-dollar damage ________ protects against accidental coffee spills.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("waiver"),
                audioCue = "Adding our optional eight-dollar damage waiver covers accidental coffee spills",
                distractorNote = "Exact protection add-on noun."
            )
        )
    ),

    // GT-30 — Inspired by CAM IELTS Test 28 & 29 Part 1 & 2
    ListeningDrillTest(
        number = 30,
        id = "gt_listen_30_driving_night_market",
        track = IeltsTrack.GENERAL_TRAINING,
        partLabel = "Part 1 · Lessons & Local Guide",
        title = "Booking Driving Lessons & Westbridge Night Market",
        subtitle = "Automatic vs manual blocks, provisional licences, and Friday street-closure detours",
        topicTag = "Daily Living",
        recommendedAccent = ExaminerAccent.BRITISH,
        distractorFocus = "Lesson bundles & traffic detours",
        script = "Instructor: ClearRoute Driving School, Hannah speaking. Learner: Hi Hannah, I'm looking to book beginner automatic driving lessons on Friday evenings after five p.m. Hannah: Great choice—our dual-control hybrid automatics are super smooth for learners. Single one-hour lessons are thirty-eight pounds, though booking a ten-hour starter block drops the rate to three hundred and forty pounds total. Just one heads-up about Fridays: from five-thirty p.m., High Street shuts to cars for the bustling Westbridge Night Market, so we'll start your early sessions on the quieter residential loops around Meadow Park instead of the town centre! Learner: Sounds much less stressful! What do I need to bring to lesson one? Hannah: Bring your provisional photo driving licence—we check it legally before you sit in the driver's seat—plus comfortable flat-soled trainers and your glasses if you wear them for reading road signs from twenty metres away.",
        questions = listOf(
            ListeningQuestionItem(
                id = "gt30_q1", number = 1, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "A ten-hour beginner automatic driving bundle costs ________ pounds in total.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("340", "three hundred and forty", "three hundred forty"),
                audioCue = "booking a ten-hour starter block drops the rate to three hundred and forty pounds total.",
                distractorNote = "38 pounds is the single-hour price."
            ),
            ListeningQuestionItem(
                id = "gt30_q2", number = 2, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Why will Friday evening lessons avoid High Street after 5:30 p.m.?",
                options = listOf(
                    "Road resurfacing lasts all month.",
                    "High Street closes to vehicles for the Westbridge Night Market.",
                    "Evening rush-hour buses block learner cars."
                ),
                correctIndex = 1,
                audioCue = "from five-thirty p.m., High Street shuts to cars for the bustling Westbridge Night Market",
                distractorNote = "Exact reason for the residential detour."
            ),
            ListeningQuestionItem(
                id = "gt30_q3", number = 3, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Early Friday sessions will practise on quieter residential streets around ________ Park.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("Meadow"),
                audioCue = "quieter residential loops around Meadow Park",
                distractorNote = "Exact neighbourhood park name."
            ),
            ListeningQuestionItem(
                id = "gt30_q4", number = 4, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Before driving, the learner must legally present a ________ photo driving licence.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("provisional"),
                audioCue = "Bring your provisional photo driving licence",
                distractorNote = "Exact licence adjective."
            ),
            ListeningQuestionItem(
                id = "gt30_q5", number = 5, typeLabel = "Form Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Learners must be able to read road signs clearly from ________ metres away.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("20", "twenty"),
                audioCue = "reading road signs from twenty metres away.",
                distractorNote = "Exact eyesight check distance."
            )
        )
    )
)
