package com.example.data.epa

/**
 * Sets 1 through 5 of the 10-set English Proficiency Assessment (EPA) deck.
 * Set 1 is the exact canonical 15-minute placement test from the specification.
 * Sets 2–5 follow the identical 10-MCQ Grammar & Vocab (A1→C1), 1 Reading + 5 MCQs,
 * 1 Listening audio script + 5 MCQs, 80–120 word Writing, and 45–60s Speaking format.
 */
internal val EpaSets1To5: List<EpaTestSet> = listOf(
    // ==================== SET 1 (Canonical Reference Test) ====================
    EpaTestSet(
        id = "epa_set_01",
        setNumber = 1,
        themeTitle = "Modern Work & Everyday Communication",
        grammarQuestions = listOf(
            EpaMcqQuestion(1, "My brother ___ in Dhaka.", listOf("live", "lives", "living", "lived"), 1),
            EpaMcqQuestion(2, "We ___ dinner when the lights went out.", listOf("have", "had", "were having", "are having"), 2),
            EpaMcqQuestion(3, "I've known Sara ___ 2021.", listOf("for", "since", "during", "from"), 1),
            EpaMcqQuestion(4, "If it rains tomorrow, we ___ at home.", listOf("stayed", "stay", "will stay", "would stayed"), 2),
            EpaMcqQuestion(5, "She asked me where I ___ the previous evening.", listOf("am", "have been", "had been", "will be"), 2),
            EpaMcqQuestion(6, "The final report ___ by Friday.", listOf("will complete", "will be completed", "has completing", "completes"), 1),
            EpaMcqQuestion(7, "Despite ___ little experience, he handled the task well.", listOf("have", "having", "to have", "had"), 1),
            EpaMcqQuestion(8, "The two accounts were so ___ that it was difficult to decide which was accurate.", listOf("contradictory", "convenient", "temporary", "ordinary"), 0),
            EpaMcqQuestion(9, "No sooner ___ the meeting begun than the fire alarm sounded.", listOf("did", "had", "has", "was"), 1),
            EpaMcqQuestion(10, "The evidence was too ___ to support a firm conclusion.", listOf("fragmentary", "unanimous", "adjacent", "deliberate"), 0)
        ),
        reading = EpaReadingSection(
            title = "The Changing Nature of Work",
            paragraphs = listOf(
                "Many companies now allow employees to work from home for part of the week. Supporters say this saves commuting time and gives people more control over their working day.",
                "However, remote work can make communication less spontaneous. A quick question that might take seconds in an office can turn into a long series of messages. New employees may also find it harder to understand team routines when they rarely observe colleagues.",
                "Some organizations therefore combine home working with regular in-person meetings. The aim is not simply to choose between home and office, but to decide which tasks benefit from each setting."
            ),
            questions = listOf(
                EpaMcqQuestion(
                    11,
                    "What is the main idea of the passage?",
                    listOf(
                        "Remote work should replace traditional offices.",
                        "Remote work has benefits and challenges that require thoughtful management.",
                        "Employees are always less productive at home.",
                        "New employees should not work remotely."
                    ),
                    1
                ),
                EpaMcqQuestion(
                    12,
                    "What is one advantage of remote work?",
                    listOf(
                        "More spontaneous communication.",
                        "Less responsibility.",
                        "Saving commuting time.",
                        "More office meetings."
                    ),
                    2
                ),
                EpaMcqQuestion(
                    13,
                    "Why might new employees struggle with remote work?",
                    listOf(
                        "They have too many meetings.",
                        "They have fewer opportunities to observe team routines.",
                        "They cannot use computers.",
                        "They have less work to do."
                    ),
                    1
                ),
                EpaMcqQuestion(
                    14,
                    "What does \"spontaneous\" mean in this context?",
                    listOf(
                        "Happening naturally without planning.",
                        "Carefully organized in advance.",
                        "Difficult to understand.",
                        "Completely unnecessary."
                    ),
                    0
                ),
                EpaMcqQuestion(
                    15,
                    "What can be inferred from the passage?",
                    listOf(
                        "Every company should use the same working arrangement.",
                        "Office work is always better than remote work.",
                        "Work arrangements should suit the tasks being performed.",
                        "Remote work should be avoided for new employees."
                    ),
                    2
                )
            )
        ),
        listening = EpaListeningSection(
            title = "Team Training Schedule Update",
            spokenScript = "Hello everyone, this is Nadia from Operations with a quick update about our project planning training session. We originally booked it for Wednesday at ten A M, but several team members have client calls that morning. So we have moved the training session to Thursday, and it will now begin at two P M sharp. Please note we are no longer using Room two oh four; instead, we will meet in Room three oh four on the third floor. You do not need to print any reports, as everything is digital—just make sure you bring a laptop so you can try the live exercises. Finally, I am still finalizing two charts, so the updated slides will be emailed to everyone tomorrow morning before nine. Thanks, and see you on Thursday.",
            questions = listOf(
                EpaMcqQuestion(16, "On which day has the training session been moved?", listOf("Wednesday", "Thursday", "Friday", "Saturday"), 1),
                EpaMcqQuestion(17, "What time will the session begin?", listOf("10 AM", "12 PM", "2 PM", "4 PM"), 2),
                EpaMcqQuestion(18, "Where will the session take place?", listOf("Room 102", "Room 204", "Room 304", "Online"), 2),
                EpaMcqQuestion(19, "What should participants bring?", listOf("A notebook", "A tablet", "A laptop", "A printed report"), 2),
                EpaMcqQuestion(20, "When will the updated slides be emailed?", listOf("This afternoon", "Tomorrow morning", "Friday evening", "Next week"), 1)
            )
        ),
        writing = EpaWritingTask(
            topicLead = "Some people prefer learning online, while others learn better in a classroom.",
            promptQuestion = "Which do you prefer? Give two reasons and one example to support your opinion.",
            topicKeywords = listOf("online", "classroom", "learn", "teacher", "flexible", "focus", "student", "course")
        ),
        speaking = EpaSpeakingTask(
            topic = "Describe a time you had to solve an unexpected problem.",
            bulletPrompts = listOf(
                "What happened?",
                "What did you do?",
                "What was difficult about it?",
                "What did you learn from the experience?"
            ),
            topicKeywords = listOf("problem", "happened", "solution", "difficult", "learned", "fixed", "helped", "plan")
        )
    ),

    // ==================== SET 2 ====================
    EpaTestSet(
        id = "epa_set_02",
        setNumber = 2,
        themeTitle = "Cities, Parks & Daily Mobility",
        grammarQuestions = listOf(
            EpaMcqQuestion(1, "The train to Chattogram ___ at seven every morning.", listOf("leave", "leaves", "leaving", "left"), 1),
            EpaMcqQuestion(2, "While she ___ for the bus, she noticed an old classmate.", listOf("waits", "waited", "was waiting", "has waited"), 2),
            EpaMcqQuestion(3, "They have lived in that apartment ___ six years.", listOf("since", "for", "from", "during"), 1),
            EpaMcqQuestion(4, "If you study consistently, your confidence ___ quickly.", listOf("grew", "will grow", "would grew", "growing"), 1),
            EpaMcqQuestion(5, "He told us that he ___ the application the day before.", listOf("submits", "has submitted", "had submitted", "will submit"), 2),
            EpaMcqQuestion(6, "The new footbridge ___ before the monsoon season begins.", listOf("will finish", "will be finished", "is finishing", "finished"), 1),
            EpaMcqQuestion(7, "Instead of ___ a taxi, we walked through the park.", listOf("take", "taking", "to take", "took"), 1),
            EpaMcqQuestion(8, "The committee's proposal was praised as highly ___ because it fit the existing budget.", listOf("feasible", "fragile", "hostile", "obscure"), 0),
            EpaMcqQuestion(9, "Hardly ___ she entered the hall when the keynote speaker began.", listOf("did", "had", "has", "was"), 1),
            EpaMcqQuestion(10, "His explanation was so ___ that everyone grasped the policy immediately.", listOf("lucid", "tedious", "ambiguous", "erratic"), 0)
        ),
        reading = EpaReadingSection(
            title = "Pocket Parks in Dense Cities",
            paragraphs = listOf(
                "As urban neighborhoods grow taller and denser, finding space for large public parks becomes expensive and rare. In response, city planners increasingly create 'pocket parks'—small green spaces built on unused corners, narrow alleys, or former parking lots.",
                "Although a pocket park may be smaller than a tennis court, studies show it still lowers street temperatures and reduces mental fatigue for nearby residents. Office workers often use these benches during lunch breaks, while older neighbors gather there in the evening.",
                "Yet small parks need thoughtful upkeep. Without reliable lighting, seating, and regular cleaning, a neglected corner can quickly feel uninviting. The most successful pocket parks involve local shops and residents in deciding what plants and facilities belong there."
            ),
            questions = listOf(
                EpaMcqQuestion(
                    11,
                    "What is the passage mainly about?",
                    listOf(
                        "Why large parks should be replaced by parking lots.",
                        "How small urban green spaces help communities when properly maintained.",
                        "The cost of building tennis courts in major cities.",
                        "Why office workers avoid going outdoors at lunchtime."
                    ),
                    1
                ),
                EpaMcqQuestion(
                    12,
                    "Where are pocket parks commonly built?",
                    listOf(
                        "Only outside city limits.",
                        "Inside private office lobbies.",
                        "On small unused lots, corners, or former parking spaces.",
                        "On top of major highways."
                    ),
                    2
                ),
                EpaMcqQuestion(
                    13,
                    "According to the passage, what is one benefit of pocket parks?",
                    listOf(
                        "They lower local street temperatures and ease mental fatigue.",
                        "They eliminate traffic congestion completely.",
                        "They generate large tax revenues for shops.",
                        "They replace the need for public transport."
                    ),
                    0
                ),
                EpaMcqQuestion(
                    14,
                    "What does \"uninviting\" mean in the third paragraph?",
                    listOf(
                        "Very expensive to enter.",
                        "Not welcoming or pleasant to spend time in.",
                        "Too crowded during weekends.",
                        "Difficult to find on a map."
                    ),
                    1
                ),
                EpaMcqQuestion(
                    15,
                    "What makes a pocket park more likely to succeed?",
                    listOf(
                        "Keeping it closed in the evening.",
                        "Removing all benches so people keep walking.",
                        "Involving nearby residents and businesses in planning and upkeep.",
                        "Banning plants that require water."
                    ),
                    2
                )
            )
        ),
        listening = EpaListeningSection(
            title = "Central Library Digital Workshop",
            spokenScript = "Good afternoon, thank you for calling the Central City Library events line. Here is the schedule for this week's free Digital Research Workshop. Because of building repairs on Monday, the workshop will take place on Tuesday afternoon, starting at three thirty P M and finishing at five. Please head straight to the Media Lab on the second floor, rather than the ground-floor reading room. Computers are already provided at every desk, so you only need to bring your library card to sign in. Space is limited to twenty guests, and we will send out the practice resource links by email on Monday evening. We look forward to seeing you there.",
            questions = listOf(
                EpaMcqQuestion(16, "On which day will the workshop take place?", listOf("Monday", "Tuesday", "Wednesday", "Thursday"), 1),
                EpaMcqQuestion(17, "What time does the workshop start?", listOf("2:00 PM", "3:00 PM", "3:30 PM", "5:00 PM"), 2),
                EpaMcqQuestion(18, "Where in the library will the workshop be held?", listOf("Ground-floor reading room", "Media Lab on the second floor", "Third-floor archive", "Main lobby"), 1),
                EpaMcqQuestion(19, "What should attendees bring with them?", listOf("Their own laptop", "A library card", "A printed textbook", "A USB drive"), 1),
                EpaMcqQuestion(20, "When will the resource links be emailed?", listOf("Monday evening", "Tuesday morning", "Wednesday afternoon", "Friday night"), 0)
            )
        ),
        writing = EpaWritingTask(
            topicLead = "Some cities invest heavily in public transport, while others focus on wider roads for private cars.",
            promptQuestion = "Which investment is better for a growing city? Give two reasons and one example to support your view.",
            topicKeywords = listOf("transport", "bus", "train", "cars", "traffic", "city", "pollution", "commute")
        ),
        speaking = EpaSpeakingTask(
            topic = "Describe a useful practical skill you learned outside school.",
            bulletPrompts = listOf(
                "What skill did you learn?",
                "How did you learn it?",
                "What challenge did you face while learning?",
                "How does this skill help you today?"
            ),
            topicKeywords = listOf("skill", "learned", "practice", "challenge", "useful", "today", "improved")
        )
    ),

    // ==================== SET 3 ====================
    EpaTestSet(
        id = "epa_set_03",
        setNumber = 3,
        themeTitle = "Rest, Focus & Teamwork",
        grammarQuestions = listOf(
            EpaMcqQuestion(1, "She usually ___ coffee after lunch.", listOf("drink", "drinks", "drinking", "drank"), 1),
            EpaMcqQuestion(2, "They ___ across the bridge when the storm started.", listOf("drive", "drove", "were driving", "are driving"), 2),
            EpaMcqQuestion(3, "We haven't visited our grandparents ___ last winter.", listOf("for", "since", "during", "until"), 1),
            EpaMcqQuestion(4, "If you leave now, you ___ the opening speech.", listOf("catch", "caught", "will catch", "would caught"), 2),
            EpaMcqQuestion(5, "The manager asked whether we ___ the client feedback yet.", listOf("review", "have reviewed", "had reviewed", "will review"), 2),
            EpaMcqQuestion(6, "All safety checks ___ before the flight departs.", listOf("must complete", "must be completed", "are completing", "completed"), 1),
            EpaMcqQuestion(7, "She apologized for ___ late to the orientation.", listOf("arrive", "arriving", "to arrive", "arrived"), 1),
            EpaMcqQuestion(8, "Long-term sleep loss can ___ a person's ability to judge risks accurately.", listOf("impair", "expand", "restore", "confirm"), 0),
            EpaMcqQuestion(9, "Seldom ___ such widespread agreement been reached so rapidly.", listOf("did", "has", "was", "were"), 1),
            EpaMcqQuestion(10, "The researcher offered a ___ critique that improved the final study.", listOf("trenchant", "negligible", "redundant", "arbitrary"), 0)
        ),
        reading = EpaReadingSection(
            title = "Why Sleep Sharpens Memory",
            paragraphs = listOf(
                "Students preparing for exams often sacrifice sleep to gain extra hours of revision. While staying awake late may feel productive in the short term, neuroscience research suggests it frequently backfires.",
                "During deep sleep, the brain actively replays newly learned information and transfers fragile short-term notes into more durable long-term memory. Without enough rest, attention wanders and solving unfamiliar problems becomes noticeably slower.",
                "Even short, consistent sleep routines outperform irregular marathon study nights. Reviewing key ideas calmly in the evening and sleeping seven to eight hours allows the brain to consolidate what was practiced."
            ),
            questions = listOf(
                EpaMcqQuestion(
                    11,
                    "What is the main message of the passage?",
                    listOf(
                        "Staying awake all night is the fastest way to pass exams.",
                        "Adequate sleep plays an essential role in strengthening memory and focus.",
                        "Short-term notes are always better than long-term memory.",
                        "Students should stop studying in the evening."
                    ),
                    1
                ),
                EpaMcqQuestion(
                    12,
                    "What happens during deep sleep according to paragraph two?",
                    listOf(
                        "The brain erases everything learned during the day.",
                        "Newly learned information is replayed and moved into durable memory.",
                        "People forget how to solve familiar tasks.",
                        "Energy consumption stops completely."
                    ),
                    1
                ),
                EpaMcqQuestion(
                    13,
                    "What is one effect of insufficient rest?",
                    listOf(
                        "Faster problem solving.",
                        "Stronger long-term recall.",
                        "Wandering attention and slower thinking on new problems.",
                        "Higher motivation during morning exams."
                    ),
                    2
                ),
                EpaMcqQuestion(
                    14,
                    "What does \"consolidate\" most closely mean here?",
                    listOf(
                        "Weaken gradually.",
                        "Strengthen and make more permanent.",
                        "Postpone until next week.",
                        "Question or doubt."
                    ),
                    1
                ),
                EpaMcqQuestion(
                    15,
                    "Which study habit would the author most likely recommend?",
                    listOf(
                        "Studying for twelve hours straight before the test with no sleep.",
                        "Consistent evening review paired with seven to eight hours of sleep.",
                        "Skipping revision completely on weekdays.",
                        "Drinking extra caffeine instead of resting."
                    ),
                    1
                )
            )
        ),
        listening = EpaListeningSection(
            title = "Community Volunteer Orientation",
            spokenScript = "Hi volunteers, this is Tariq calling from the Green River Cleanup initiative. Just a reminder about our weekend orientation briefing. We had planned to hold it on Saturday afternoon, but because of the charity marathon near the park, we have shifted the briefing to Sunday morning at nine A M. Please gather at the North Gate Pavilion, not the main car park. Gloves and rubbish bags will be handed out on site, so please just bring a reusable water bottle. Also, our volunteer coordinator will text everyone the assigned group map on Saturday evening. Thank you for pitching in!",
            questions = listOf(
                EpaMcqQuestion(16, "When will the orientation briefing now take place?", listOf("Friday evening", "Saturday afternoon", "Sunday morning", "Monday morning"), 2),
                EpaMcqQuestion(17, "What time does the briefing start?", listOf("8:00 AM", "9:00 AM", "10:30 AM", "2:00 PM"), 1),
                EpaMcqQuestion(18, "Where should volunteers meet?", listOf("Main car park", "South Bridge", "North Gate Pavilion", "City Hall"), 2),
                EpaMcqQuestion(19, "What are volunteers asked to bring?", listOf("Gloves", "Rubbish bags", "A reusable water bottle", "A printed map"), 2),
                EpaMcqQuestion(20, "When will the group map be sent?", listOf("Friday morning", "Saturday evening", "Sunday afternoon", "Next Tuesday"), 1)
            )
        ),
        writing = EpaWritingTask(
            topicLead = "Some people achieve their best results working in a team, whereas others prefer working independently.",
            promptQuestion = "Which working style suits you better? Give two reasons and one example to explain your choice.",
            topicKeywords = listOf("team", "independently", "alone", "ideas", "work", "project", "collaborate", "focus")
        ),
        speaking = EpaSpeakingTask(
            topic = "Describe a time you helped someone unexpectedly.",
            bulletPrompts = listOf(
                "Who needed help and what was the situation?",
                "What did you do to assist them?",
                "How did they react?",
                "How did the experience make you feel?"
            ),
            topicKeywords = listOf("helped", "situation", "assisted", "grateful", "feel", "experience", "kind")
        )
    ),

    // ==================== SET 4 ====================
    EpaTestSet(
        id = "epa_set_04",
        setNumber = 4,
        themeTitle = "Lifelong Learning & Travel Logistics",
        grammarQuestions = listOf(
            EpaMcqQuestion(1, "That bookstore ___ open until nine every evening.", listOf("stay", "stays", "staying", "stayed"), 1),
            EpaMcqQuestion(2, "I ___ an email when my laptop battery died.", listOf("write", "wrote", "was writing", "have written"), 2),
            EpaMcqQuestion(3, "She has worked as a nurse ___ 2019.", listOf("for", "since", "from", "by"), 1),
            EpaMcqQuestion(4, "If the flight is delayed, we ___ the hotel immediately.", listOf("called", "call", "will call", "would called"), 2),
            EpaMcqQuestion(5, "He wondered why the package ___ yet.", listOf("doesn't arrive", "hasn't arrived", "hadn't arrived", "won't arrive"), 2),
            EpaMcqQuestion(6, "The scholarship winners ___ next Monday.", listOf("will announce", "will be announced", "are announcing", "announced"), 1),
            EpaMcqQuestion(7, "Before ___ the contract, read every clause carefully.", listOf("sign", "signing", "to sign", "signed"), 1),
            EpaMcqQuestion(8, "Her calm tone helped ___ the tension during the heated debate.", listOf("diffuse", "provoke", "magnify", "duplicate"), 0),
            EpaMcqQuestion(9, "Not only ___ the bridge withstand the flood, but traffic resumed within hours.", listOf("had", "did", "was", "has"), 1),
            EpaMcqQuestion(10, "Because the regulations remain ___, small firms hesitate to invest.", listOf("nebulous", "concise", "unanimous", "durable"), 0)
        ),
        reading = EpaReadingSection(
            title = "Short Courses in a Fast-Changing Economy",
            paragraphs = listOf(
                "For decades, most professionals completed a single university degree in their early twenties and relied on it throughout their careers. Today, rapid shifts in software, healthcare, and green energy have made shorter skill certificates increasingly popular.",
                "These focused courses—sometimes lasting six to twelve weeks—allow working adults to update specific abilities without leaving their jobs. Employers appreciate candidates who demonstrate curiosity and practical project portfolios alongside traditional qualifications.",
                "Still, short courses are not a complete substitute for deeper foundational thinking. Learning a single tool quickly is useful, yet understanding core principles helps workers adapt when that tool is replaced five years later."
            ),
            questions = listOf(
                EpaMcqQuestion(
                    11,
                    "What is the central idea of the passage?",
                    listOf(
                        "University degrees are no longer accepted by employers.",
                        "Short skill courses complement, rather than replace, foundational education.",
                        "Every course should last twelve months.",
                        "Software is the only field that changes rapidly."
                    ),
                    1
                ),
                EpaMcqQuestion(
                    12,
                    "Why are short certificates attractive to working adults?",
                    listOf(
                        "They require quitting a full-time job.",
                        "They let people build targeted skills while continuing to work.",
                        "They guarantee an immediate promotion.",
                        "They have no projects or assessments."
                    ),
                    1
                ),
                EpaMcqQuestion(
                    13,
                    "What do employers value in addition to traditional degrees?",
                    listOf(
                        "Only exam scores from high school.",
                        "Curiosity and practical project portfolios.",
                        "Changing jobs every six weeks.",
                        "Avoiding new technology."
                    ),
                    1
                ),
                EpaMcqQuestion(
                    14,
                    "What does \"substitute\" mean in the third paragraph?",
                    listOf(
                        "A direct replacement.",
                        "A minor delay.",
                        "An expensive fee.",
                        "A helpful mentor."
                    ),
                    0
                ),
                EpaMcqQuestion(
                    15,
                    "Why does the author emphasize core principles?",
                    listOf(
                        "Because specific tools never change.",
                        "Because core understanding helps people adapt as tools evolve.",
                        "Because employers dislike practical skills.",
                        "Because short courses are too long."
                    ),
                    1
                )
            )
        ),
        listening = EpaListeningSection(
            title = "Airport Gate & Shuttle Announcement",
            spokenScript = "Attention passengers travelling on Regional Express Flight four zero eight to Sylhet. Please note a change to your departure arrangements. Boarding was previously scheduled for twelve fifteen, but due to an incoming weather delay, boarding will now begin at one thirty P M. In addition, our departure gate has changed from Gate six to Gate twelve in Terminal B. Passengers who booked the complimentary shuttle transfer should bring their boarding pass to the desk, not their luggage receipt. An updated arrival schedule will be posted on the airline app in thirty minutes. Thank you for your patience.",
            questions = listOf(
                EpaMcqQuestion(16, "What is the new boarding time for Flight 408?", listOf("12:15 PM", "1:00 PM", "1:30 PM", "2:30 PM"), 2),
                EpaMcqQuestion(17, "Which gate will the flight now depart from?", listOf("Gate 4", "Gate 6", "Gate 12", "Gate 18"), 2),
                EpaMcqQuestion(18, "Why was the flight delayed?", listOf("A missing crew member", "Incoming weather", "Runway construction", "Fuel shortage"), 1),
                EpaMcqQuestion(19, "What must shuttle passengers show at the desk?", listOf("Their passport only", "Their luggage receipt", "Their boarding pass", "A printed invoice"), 2),
                EpaMcqQuestion(20, "When will the updated arrival schedule appear on the app?", listOf("In 10 minutes", "In 30 minutes", "Tonight", "Tomorrow morning"), 1)
            )
        ),
        writing = EpaWritingTask(
            topicLead = "Some readers prefer printed paper books, while others prefer digital e-books on phones or tablets.",
            promptQuestion = "Which format do you prefer for reading or studying? Give two reasons and one example.",
            topicKeywords = listOf("book", "printed", "digital", "ebook", "read", "screen", "paper", "eyes", "notes")
        ),
        speaking = EpaSpeakingTask(
            topic = "Describe a time you had to adapt to a new place or environment.",
            bulletPrompts = listOf(
                "Where did you go and why?",
                "What felt unfamiliar at first?",
                "How did you adjust to the new environment?",
                "What did you gain from that experience?"
            ),
            topicKeywords = listOf("new", "adapt", "unfamiliar", "adjust", "comfortable", "experience", "learned")
        )
    ),

    // ==================== SET 5 ====================
    EpaTestSet(
        id = "epa_set_05",
        setNumber = 5,
        themeTitle = "Food Systems, Health & Choices",
        grammarQuestions = listOf(
            EpaMcqQuestion(1, "My aunt ___ fresh vegetables in her rooftop garden.", listOf("grow", "grows", "growing", "grew"), 1),
            EpaMcqQuestion(2, "We ___ along the riverbank when it began to drizzle.", listOf("walk", "walked", "were walking", "are walking"), 2),
            EpaMcqQuestion(3, "He has been learning French ___ eight months.", listOf("since", "for", "from", "during"), 1),
            EpaMcqQuestion(4, "If she practices daily, she ___ her goal before autumn.", listOf("reached", "reach", "will reach", "would reached"), 2),
            EpaMcqQuestion(5, "They asked me where I ___ my first bicycle.", listOf("buy", "have bought", "had bought", "will buy"), 2),
            EpaMcqQuestion(6, "The clinic's renovation ___ by the end of October.", listOf("will complete", "will be completed", "is completing", "completes"), 1),
            EpaMcqQuestion(7, "In spite of ___ tired, he finished checking every figure.", listOf("feel", "feeling", "to feel", "felt"), 1),
            EpaMcqQuestion(8, "The report offered ___ evidence that local markets reduced food waste.", listOf("compelling", "irrelevant", "hesitant", "fragile"), 0),
            EpaMcqQuestion(9, "Little ___ the organizers realize how many residents would attend.", listOf("had", "did", "was", "were"), 1),
            EpaMcqQuestion(10, "The policy aims to ___ unnecessary delays in patient referrals.", listOf("curtail", "inflame", "concede", "fabricate"), 0)
        ),
        reading = EpaReadingSection(
            title = "Neighborhood Farmers' Markets",
            paragraphs = listOf(
                "Over the past decade, weekly farmers' markets have returned to many suburban squares. Buyers often praise the flavor of produce harvested the previous morning rather than shipped thousands of kilometers in refrigerated trucks.",
                "Direct sales also benefit small growers. When farmers sell directly to households instead of through multiple distributors, they keep a fairer share of the final price and can receive immediate feedback on which crops shoppers enjoy most.",
                "However, local markets cannot supply every food item year-round. Climate limits seasonal harvests, and busy families may still rely on supermarkets for convenience. Many food researchers view local markets as a resilient partner to mainstream supply chains, not a total replacement."
            ),
            questions = listOf(
                EpaMcqQuestion(
                    11,
                    "What is the main point of the passage?",
                    listOf(
                        "Supermarkets should be closed in suburban areas.",
                        "Farmers' markets offer fresh produce and grower benefits alongside mainstream stores.",
                        "Refrigerated trucks improve the taste of fruit.",
                        "Farmers should stop growing seasonal crops."
                    ),
                    1
                ),
                EpaMcqQuestion(
                    12,
                    "Why do small growers benefit from direct sales?",
                    listOf(
                        "They pay more distributors.",
                        "They keep a larger share of the price and hear customer feedback directly.",
                        "They never face seasonal weather limits.",
                        "They can sell produce without harvesting it."
                    ),
                    1
                ),
                EpaMcqQuestion(
                    13,
                    "What limitation of farmers' markets is mentioned?",
                    listOf(
                        "Shoppers dislike fresh food.",
                        "Seasonal climate restricts which items are available all year.",
                        "Markets operate twenty-four hours a day.",
                        "Growers refuse to accept cash."
                    ),
                    1
                ),
                EpaMcqQuestion(
                    14,
                    "What does \"resilient\" suggest in the final sentence?",
                    listOf(
                        "Easily broken.",
                        "Strong and able to support the wider system reliably.",
                        "Temporary and unimportant.",
                        "Extremely expensive."
                    ),
                    1
                ),
                EpaMcqQuestion(
                    15,
                    "What can be inferred from the author's conclusion?",
                    listOf(
                        "Combining local markets with supermarkets creates a balanced food system.",
                        "Families should shop only once a month.",
                        "Imported food always tastes better.",
                        "Suburban squares lack space for markets."
                    ),
                    0
                )
            )
        ),
        listening = EpaListeningSection(
            title = "Dental Clinic Appointment Reschedule",
            spokenScript = "Hello Mr. Rahman, this is Farah calling from Riverside Dental Clinic regarding your routine check-up. Dr. Sen has an emergency hospital duty on Wednesday, so we have rescheduled your appointment to Friday at eleven fifteen A M. Please check in at Reception Desk Two on the first floor when you arrive. You do not need to fast beforehand, just remember to bring your insurance card along with any current prescription list. If you need to pick up your digital X-ray copy, our front desk will email the secure link on Friday afternoon right after your visit. Please call back if this time does not suit you.",
            questions = listOf(
                EpaMcqQuestion(16, "On which day is the rescheduled appointment?", listOf("Wednesday", "Thursday", "Friday", "Saturday"), 2),
                EpaMcqQuestion(17, "What time is the new appointment?", listOf("9:15 AM", "11:15 AM", "1:15 PM", "3:15 PM"), 1),
                EpaMcqQuestion(18, "Where should the patient check in?", listOf("Ground-floor pharmacy", "Reception Desk Two on the first floor", "Second-floor lab", "Online portal only"), 1),
                EpaMcqQuestion(19, "What should the patient remember to bring?", listOf("A printed X-ray", "An insurance card", "A referral letter from work", "A blank notebook"), 1),
                EpaMcqQuestion(20, "When will the digital X-ray link be emailed?", listOf("Wednesday morning", "Thursday night", "Friday afternoon", "Next Monday"), 2)
            )
        ),
        writing = EpaWritingTask(
            topicLead = "Some people prefer living in a bustling major city, while others prefer a quiet smaller town or countryside.",
            promptQuestion = "Where would you rather live? Give two reasons and one example to support your preference.",
            topicKeywords = listOf("city", "town", "countryside", "quiet", "opportunities", "transport", "community", "nature")
        ),
        speaking = EpaSpeakingTask(
            topic = "Describe an important personal or study decision you made.",
            bulletPrompts = listOf(
                "What was the decision about?",
                "What options did you consider?",
                "Why did you choose that path?",
                "How did the decision turn out?"
            ),
            topicKeywords = listOf("decision", "options", "chose", "important", "result", "learned", "future")
        )
    )
)
