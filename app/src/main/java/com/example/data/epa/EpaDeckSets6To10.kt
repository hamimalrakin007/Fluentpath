package com.example.data.epa

import kotlin.random.Random

/**
 * Sets 6 through 10 of the 10-set English Proficiency Assessment (EPA) deck,
 * plus [EpaTestDeck] which randomly picks a fresh, non-repeating test set on every attempt.
 */
internal val EpaSets6To10: List<EpaTestSet> = listOf(
    // ==================== SET 6 ====================
    EpaTestSet(
        id = "epa_set_06",
        setNumber = 6,
        themeTitle = "Soundscapes, Culture & Focus",
        grammarQuestions = listOf(
            EpaMcqQuestion(1, "That museum ___ free admission on Sundays.", listOf("offer", "offers", "offering", "offered"), 1),
            EpaMcqQuestion(2, "The orchestra ___ its final piece when the curtain slipped.", listOf("plays", "played", "was playing", "has played"), 2),
            EpaMcqQuestion(3, "We have collaborated with that studio ___ 2020.", listOf("for", "since", "during", "from"), 1),
            EpaMcqQuestion(4, "If you silence notifications, you ___ the chapter much faster.", listOf("finished", "finish", "will finish", "would finished"), 2),
            EpaMcqQuestion(5, "She asked him how long he ___ in the quiet wing.", listOf("is", "has been", "had been", "will be"), 2),
            EpaMcqQuestion(6, "The new exhibition catalog ___ before Friday evening.", listOf("will print", "will be printed", "has printing", "prints"), 1),
            EpaMcqQuestion(7, "Besides ___ fluent in Bengali, she speaks Spanish well.", listOf("be", "being", "to be", "been"), 1),
            EpaMcqQuestion(8, "Background café chatter can feel ___ to some writers but distracting to others.", listOf("stimulating", "hazardous", "obsolete", "scarce"), 0),
            EpaMcqQuestion(9, "Rarely ___ a community project attracted volunteers from so many age groups.", listOf("did", "has", "was", "were"), 1),
            EpaMcqQuestion(10, "The curator gave a ___ overview that linked ancient pottery to modern design.", listOf("nuanced", "clumsy", "trivial", "abrupt"), 0)
        ),
        reading = EpaReadingSection(
            title = "How Sound Affects Concentration",
            paragraphs = listOf(
                "Many people assume complete silence is always best for deep reading or writing. Yet acoustic psychology reveals that gentle, predictable ambient sound—such as steady rain or distant café murmur—can actually help some workers maintain creative momentum.",
                "Speech, however, behaves differently. Overhearing a clear conversation nearby forces the brain's language centers to process words automatically, competing directly with the text you are trying to read or draft.",
                "Because sensitivity to noise varies widely from person to person, modern libraries and offices increasingly design acoustic zones: silent rooms for dense analysis, soft-hum areas for routine work, and enclosed booths for calls."
            ),
            questions = listOf(
                EpaMcqQuestion(
                    11,
                    "What is the main idea of the passage?",
                    listOf(
                        "All background noise ruins productivity.",
                        "Different types of sound affect focus differently, so flexible acoustic spaces help.",
                        "Libraries should play loud conversations.",
                        "Rain sounds guarantee higher exam marks."
                    ),
                    1
                ),
                EpaMcqQuestion(
                    12,
                    "Why is overheard speech especially distracting during reading?",
                    listOf(
                        "It is always louder than rain.",
                        "It activates the brain's language centers and competes with reading.",
                        "It only happens in modern libraries.",
                        "It stops people from typing."
                    ),
                    1
                ),
                EpaMcqQuestion(
                    13,
                    "Which sound might help certain people stay creative?",
                    listOf(
                        "Clear nearby phone calls.",
                        "Sudden alarm bells.",
                        "Gentle, predictable ambient sound like steady rain.",
                        "Arguments in an open hallway."
                    ),
                    2
                ),
                EpaMcqQuestion(
                    14,
                    "What does \"predictable\" mean in paragraph one?",
                    listOf(
                        "Steady and easy to expect without sudden surprises.",
                        "Impossible to hear.",
                        "Recorded in a studio.",
                        "Emotionally upsetting."
                    ),
                    0
                ),
                EpaMcqQuestion(
                    15,
                    "Why are modern offices creating separate acoustic zones?",
                    listOf(
                        "Because everyone prefers identical noise levels.",
                        "To match different tasks and individual noise sensitivities.",
                        "To remove all enclosed phone booths.",
                        "To save money on lighting."
                    ),
                    1
                )
            )
        ),
        listening = EpaListeningSection(
            title = "National Heritage Museum Guided Tour",
            spokenScript = "Welcome to the National Heritage Museum visitor update. Please note that today's Textile History guided tour has been rescheduled from eleven A M to one forty-five P M so our guest curator can join the group. Tour guests should meet inside the West Courtyard rather than the ticket foyer. Photography without flash is welcome, and because the audio guide headsets are under maintenance, please bring your own earphones if you want to listen to the mobile commentary. A summary booklet will be emailed to registered visitors on Sunday morning. Enjoy your visit!",
            questions = listOf(
                EpaMcqQuestion(16, "What time will the guided tour now start?", listOf("11:00 AM", "12:30 PM", "1:45 PM", "3:00 PM"), 2),
                EpaMcqQuestion(17, "Why was the tour rescheduled?", listOf("Rain in the courtyard", "So a guest curator can join", "A power outage", "Too few visitors"), 1),
                EpaMcqQuestion(18, "Where should tour guests gather?", listOf("Ticket foyer", "West Courtyard", "East Café", "Bookshop"), 1),
                EpaMcqQuestion(19, "What are visitors advised to bring?", listOf("A flash camera", "Their own earphones", "A printed booklet", "A folding chair"), 1),
                EpaMcqQuestion(20, "When will the summary booklet be emailed?", listOf("This afternoon", "Saturday night", "Sunday morning", "Next Wednesday"), 2)
            )
        ),
        writing = EpaWritingTask(
            topicLead = "Some schools ban smartphones completely during the school day, while others allow supervised classroom use.",
            promptQuestion = "Which policy do you support? Give two reasons and one example to explain your opinion.",
            topicKeywords = listOf("smartphone", "phone", "school", "students", "distraction", "learning", "rules", "focus")
        ),
        speaking = EpaSpeakingTask(
            topic = "Describe a challenging deadline you managed to meet.",
            bulletPrompts = listOf(
                "What was the project or assignment?",
                "Why was the deadline stressful?",
                "How did you organize your time?",
                "What did you learn about handling pressure?"
            ),
            topicKeywords = listOf("deadline", "project", "time", "plan", "pressure", "finished", "learned")
        )
    ),

    // ==================== SET 7 ====================
    EpaTestSet(
        id = "epa_set_07",
        setNumber = 7,
        themeTitle = "Languages, Careers & Global Links",
        grammarQuestions = listOf(
            EpaMcqQuestion(1, "Our university library ___ at eight every weekday.", listOf("open", "opens", "opening", "opened"), 1),
            EpaMcqQuestion(2, "She ___ her presentation notes when the moderator called her name.", listOf("reviews", "reviewed", "was reviewing", "has reviewed"), 2),
            EpaMcqQuestion(3, "I have wanted to visit Kyoto ___ I was a teenager.", listOf("for", "since", "during", "until"), 1),
            EpaMcqQuestion(4, "If we confirm the venue today, invitations ___ out tomorrow.", listOf("went", "go", "will go", "would went"), 2),
            EpaMcqQuestion(5, "The recruiter asked where I ___ my internship.", listOf("complete", "have completed", "had completed", "will complete"), 2),
            EpaMcqQuestion(6, "Interview feedback ___ to all candidates by Thursday.", listOf("will send", "will be sent", "is sending", "sent"), 1),
            EpaMcqQuestion(7, "Without ___ a single note, he delivered a clear five-minute summary.", listOf("read", "reading", "to read", "reads"), 1),
            EpaMcqQuestion(8, "Strong communication skills are ___ for coordinating international teams.", listOf("indispensable", "reversible", "accidental", "modest"), 0),
            EpaMcqQuestion(9, "Scarcely ___ the doors opened when students filled the exhibition hall.", listOf("did", "had", "has", "were"), 1),
            EpaMcqQuestion(10, "Her career mentor offered ___ advice that prevented a costly mistake.", listOf("prudent", "volatile", "superficial", "rigid"), 0)
        ),
        reading = EpaReadingSection(
            title = "Switching Between Languages",
            paragraphs = listOf(
                "More than half of the world's population speaks at least two languages in daily life. Bilingual speakers routinely shift between vocabularies depending on whether they are talking with family, colleagues, or international clients.",
                "Psychologists once worried that managing two languages might confuse young learners. Decades of careful observation have overturned that concern: switching languages actually trains attention control, helping speakers ignore irrelevant details and adapt smoothly when rules change.",
                "At the same time, multilingual speakers sometimes pause briefly to retrieve a specific word in one language. Researchers emphasize that this is a normal feature of storing a much larger mental vocabulary, not a sign of weak language ability."
            ),
            questions = listOf(
                EpaMcqQuestion(
                    11,
                    "What is the passage mainly about?",
                    listOf(
                        "Why people should learn only one language.",
                        "How speaking multiple languages shapes cognitive flexibility and communication.",
                        "How to pass a translation exam quickly.",
                        "Why children forget their native vocabulary."
                    ),
                    1
                ),
                EpaMcqQuestion(
                    12,
                    "What did earlier psychologists mistakenly fear?",
                    listOf(
                        "That bilinguals would stop speaking to family.",
                        "That learning two languages might confuse young learners.",
                        "That international clients prefer written reports.",
                        "That adults cannot learn new words."
                    ),
                    1
                ),
                EpaMcqQuestion(
                    13,
                    "What cognitive skill is strengthened by switching languages?",
                    listOf(
                        "Memorizing phone numbers effortlessly.",
                        "Attention control and adapting to changing rules.",
                        "Speaking faster than everyone else.",
                        "Never pausing during speeches."
                    ),
                    1
                ),
                EpaMcqQuestion(
                    14,
                    "What does \"overturned\" mean in paragraph two?",
                    listOf(
                        "Confirmed permanently.",
                        "Disproved and replaced.",
                        "Ignored silently.",
                        "Repeated frequently."
                    ),
                    1
                ),
                EpaMcqQuestion(
                    15,
                    "How do researchers explain brief word-retrieval pauses in multilinguals?",
                    listOf(
                        "As a natural result of holding a larger vocabulary across languages.",
                        "As proof of poor grammar.",
                        "As a sign that they should avoid conversation.",
                        "As an unusual medical issue."
                    ),
                    0
                )
            )
        ),
        listening = EpaListeningSection(
            title = "University Career Fair Briefing",
            spokenScript = "Good morning students, this is the Career Services office with details for our Spring Career Fair. The main fair opens on Thursday at ten A M, not nine thirty as listed on the early poster. Employer booths have been moved to the Innovation Hall, because the Student Union is hosting graduation photos. You do not need paper CVs for the first table, though we strongly recommend bringing a student ID badge for fast entry. A complete list of participating companies and interview slots will be emailed on Wednesday afternoon. Good luck preparing your introductions!",
            questions = listOf(
                EpaMcqQuestion(16, "On which day does the Career Fair open?", listOf("Tuesday", "Wednesday", "Thursday", "Friday"), 2),
                EpaMcqQuestion(17, "What time does the fair start?", listOf("9:00 AM", "9:30 AM", "10:00 AM", "11:00 AM"), 2),
                EpaMcqQuestion(18, "Where will the employer booths be located?", listOf("Student Union", "Innovation Hall", "Main Library", "Sports Arena"), 1),
                EpaMcqQuestion(19, "What should students bring for fast entry?", listOf("Ten paper CVs", "A student ID badge", "A laptop charger", "A passport copy"), 1),
                EpaMcqQuestion(20, "When will the list of participating companies be emailed?", listOf("Tuesday morning", "Wednesday afternoon", "Thursday morning", "Friday evening"), 1)
            )
        ),
        writing = EpaWritingTask(
            topicLead = "Many graduates choose to work abroad for a few years, while others prefer building their careers in their home country.",
            promptQuestion = "Which path appeals to you more? Give two reasons and one example to support your answer.",
            topicKeywords = listOf("abroad", "home", "career", "experience", "family", "opportunities", "culture", "skills")
        ),
        speaking = EpaSpeakingTask(
            topic = "Describe a time you had to explain a complicated idea clearly to someone.",
            bulletPrompts = listOf(
                "What were you explaining and to whom?",
                "Why was it tricky to understand at first?",
                "How did you make your explanation simpler?",
                "How did you know they understood it?"
            ),
            topicKeywords = listOf("explain", "idea", "simple", "example", "understood", "clear", "patient")
        )
    ),

    // ==================== SET 8 ====================
    EpaTestSet(
        id = "epa_set_08",
        setNumber = 8,
        themeTitle = "Sustainability, Repair & Time",
        grammarQuestions = listOf(
            EpaMcqQuestion(1, "This repair shop ___ bicycles and small appliances.", listOf("fix", "fixes", "fixing", "fixed"), 1),
            EpaMcqQuestion(2, "He ___ the broken hinge when a neighbor offered a spare screw.", listOf("examines", "examined", "was examining", "has examined"), 2),
            EpaMcqQuestion(3, "That neighborhood café has served handmade bread ___ over twenty years.", listOf("since", "for", "from", "during"), 1),
            EpaMcqQuestion(4, "If products are modular, consumers ___ worn parts instead of discarding the whole device.", listOf("replaced", "replace", "will replace", "would replaced"), 2),
            EpaMcqQuestion(5, "She mentioned that she ___ a similar repair workshop earlier that month.", listOf("attends", "has attended", "had attended", "will attend"), 2),
            EpaMcqQuestion(6, "Spare batteries ___ at local service centers from next spring.", listOf("will stock", "will be stocked", "are stocking", "stocked"), 1),
            EpaMcqQuestion(7, "After ___ the manual twice, they assembled the shelf cleanly.", listOf("check", "checking", "to check", "checked"), 1),
            EpaMcqQuestion(8, "Discarding electronics prematurely creates an ___ burden on landfill sites.", listOf("avoidable", "admirable", "invisible", "effortless"), 0),
            EpaMcqQuestion(9, "Only after the audit ___ the factory discover how much water was wasted.", listOf("had", "did", "was", "has"), 1),
            EpaMcqQuestion(10, "The design team sought a ___ balance between durability and affordability.", listOf("pragmatic", "reckless", "trivial", "erratic"), 0)
        ),
        reading = EpaReadingSection(
            title = "The Return of Repair Cafés",
            paragraphs = listOf(
                "For years, fixing a toaster, jacket, or headphone cable often cost nearly as much as buying a replacement. As a result, households threw away millions of items that only had minor faults.",
                "Community 'repair cafés' are quietly reversing that habit. Once a month, volunteer technicians, tailors, and hobbyists gather in town halls to help neighbors mend everyday items for free. Visitors do not simply drop off broken goods; they sit beside the volunteer and learn how the repair works.",
                "Supporters note that repair cafés reduce electronic waste while building neighborhood trust. Even when an old gadget cannot be saved, participants leave with a clearer sense of what makes a product genuinely durable before they shop again."
            ),
            questions = listOf(
                EpaMcqQuestion(
                    11,
                    "What is the main focus of the passage?",
                    listOf(
                        "How factories manufacture new headphones.",
                        "How community repair cafés cut waste and share practical fixing skills.",
                        "Why tailors charge high fees in town halls.",
                        "Why households should buy cheaper appliances."
                    ),
                    1
                ),
                EpaMcqQuestion(
                    12,
                    "Why did many households stop repairing small items in the past?",
                    listOf(
                        "Repairing them often cost almost as much as buying a new one.",
                        "Technicians were prohibited from fixing jackets.",
                        "Town halls were closed on weekends.",
                        "Items never developed minor faults."
                    ),
                    0
                ),
                EpaMcqQuestion(
                    13,
                    "How do repair cafés differ from typical commercial repair shops?",
                    listOf(
                        "Visitors leave items for a whole month.",
                        "Visitors watch and learn alongside volunteers at no cost.",
                        "Only brand-new laptops are accepted.",
                        "Volunteers sell replacement appliances."
                    ),
                    1
                ),
                EpaMcqQuestion(
                    14,
                    "What does \"durable\" mean in the third paragraph?",
                    listOf(
                        "Built to last a long time without breaking easily.",
                        "Light enough to carry in a pocket.",
                        "Designed to be used only once.",
                        "Covered in bright colors."
                    ),
                    0
                ),
                EpaMcqQuestion(
                    15,
                    "What is an extra benefit even if an item cannot be fixed?",
                    listOf(
                        "The visitor receives a free new gadget.",
                        "The visitor learns what features make future purchases more durable.",
                        "The volunteer keeps the item.",
                        "The town hall buys a replacement."
                    ),
                    1
                )
            )
        ),
        listening = EpaListeningSection(
            title = "Sports Complex Pool & Fitness Notice",
            spokenScript = "Hello members, this is the Parkview Sports Complex noticeboard. Due to routine filter cleaning on Monday, the indoor swimming pool will reopen on Wednesday at six thirty A M. During the upgrade, group stretch classes are moving from Studio A to the Rooftop Terrace. Lockers now require a small padlock instead of coins, so please bring your own padlock if you plan to store a gym bag. We will email the autumn swim timetable to all active members on Tuesday afternoon. Thanks for staying active with us!",
            questions = listOf(
                EpaMcqQuestion(16, "On which day will the swimming pool reopen?", listOf("Monday", "Tuesday", "Wednesday", "Thursday"), 2),
                EpaMcqQuestion(17, "What time does the pool reopen?", listOf("6:00 AM", "6:30 AM", "7:30 AM", "8:00 AM"), 1),
                EpaMcqQuestion(18, "Where are group stretch classes temporarily moving?", listOf("Studio A", "Studio B", "Rooftop Terrace", "Main Court"), 2),
                EpaMcqQuestion(19, "What should members bring to use a locker?", listOf("Coins", "Their own padlock", "A towel voucher", "A membership receipt"), 1),
                EpaMcqQuestion(20, "When will the autumn swim timetable be emailed?", listOf("Monday morning", "Tuesday afternoon", "Wednesday night", "Friday morning"), 1)
            )
        ),
        writing = EpaWritingTask(
            topicLead = "Some employees prefer flexible working hours, while others prefer a predictable nine-to-five schedule.",
            promptQuestion = "Which schedule do you prefer? Give two reasons and one example to support your view.",
            topicKeywords = listOf("flexible", "schedule", "hours", "routine", "balance", "productive", "family", "work")
        ),
        speaking = EpaSpeakingTask(
            topic = "Describe a mistake you made that taught you a valuable lesson.",
            bulletPrompts = listOf(
                "What happened?",
                "Why did the mistake occur?",
                "How did you correct or handle it?",
                "How has that lesson influenced you since?"
            ),
            topicKeywords = listOf("mistake", "lesson", "learned", "handled", "improved", "careful", "experience")
        )
    ),

    // ==================== SET 9 ====================
    EpaTestSet(
        id = "epa_set_09",
        setNumber = 9,
        themeTitle = "Citizen Science & Collaboration",
        grammarQuestions = listOf(
            EpaMcqQuestion(1, "Every spring, migrating birds ___ through the coastal wetlands.", listOf("passes", "pass", "passing", "passed"), 1),
            EpaMcqQuestion(2, "We ___ rainfall levels when the gauge suddenly overflowed.", listOf("record", "recorded", "were recording", "are recording"), 2),
            EpaMcqQuestion(3, "Volunteers have tracked local butterflies ___ 2018.", listOf("for", "since", "during", "from"), 1),
            EpaMcqQuestion(4, "If residents upload clear photos, biologists ___ rare species faster.", listOf("identified", "identify", "will identify", "would identified"), 2),
            EpaMcqQuestion(5, "The coordinator asked whether our group ___ the safety guide.", listOf("reads", "has read", "had read", "will read"), 2),
            EpaMcqQuestion(6, "The annual river map ___ online next month.", listOf("will publish", "will be published", "is publishing", "published"), 1),
            EpaMcqQuestion(7, "By ___ simple checklists, volunteers keep observations accurate.", listOf("use", "using", "to use", "used"), 1),
            EpaMcqQuestion(8, "Consistent measurements make long-term environmental trends much more ___.", listOf("reliable", "fragile", "arbitrary", "hostile"), 0),
            EpaMcqQuestion(9, "No sooner ___ the survey launched than three hundred households signed up.", listOf("did", "had", "has", "was"), 1),
            EpaMcqQuestion(10, "The findings provided ___ insights into how heat waves alter urban bird habits.", listOf("salient", "negligible", "redundant", "hollow"), 0)
        ),
        reading = EpaReadingSection(
            title = "Everyday People as Citizen Scientists",
            paragraphs = listOf(
                "Professional researchers cannot observe every river, rooftop, or night sky on their own. To widen their reach, universities increasingly invite ordinary residents to join 'citizen science' projects—recording bird sightings, measuring rainwater, or classifying telescope images from home.",
                "Critics initially questioned whether untrained volunteers would submit reliable data. Experience has shown that clear visual guides, short practice quizzes, and automated cross-checks make volunteer datasets remarkably accurate.",
                "Beyond helping scientists gather large-scale evidence, participation changes how communities view their surroundings. Residents who spend ten minutes a week tracking neighborhood air or trees often become more engaged advocates for local conservation."
            ),
            questions = listOf(
                EpaMcqQuestion(
                    11,
                    "What is the main idea of the passage?",
                    listOf(
                        "Citizen science engages everyday people to gather valuable, accurate research data.",
                        "Universities are closing down professional laboratories.",
                        "Telescope images can only be classified by astronomers.",
                        "Rainwater measurement is too difficult for residents."
                    ),
                    0
                ),
                EpaMcqQuestion(
                    12,
                    "Why do universities invite ordinary residents to participate?",
                    listOf(
                        "Researchers cannot monitor vast areas alone.",
                        "Volunteers pay high tuition fees.",
                        "Equipment is unavailable on campus.",
                        "Students refuse to work outdoors."
                    ),
                    0
                ),
                EpaMcqQuestion(
                    13,
                    "How do projects ensure volunteer observations remain accurate?",
                    listOf(
                        "By requiring a doctoral degree.",
                        "Through visual guides, short quizzes, and automated cross-checks.",
                        "By deleting half of all entries.",
                        "By allowing only one observation per year."
                    ),
                    1
                ),
                EpaMcqQuestion(
                    14,
                    "What does \"advocates\" mean in the final sentence?",
                    listOf(
                        "Active supporters who speak up for a cause.",
                        "People who avoid outdoor activities.",
                        "Paid government inspectors.",
                        "Uninterested observers."
                    ),
                    0
                ),
                EpaMcqQuestion(
                    15,
                    "What wider effect does citizen science have on participants?",
                    listOf(
                        "It discourages them from spending time outside.",
                        "It deepens their awareness and care for their local environment.",
                        "It replaces their regular jobs.",
                        "It makes them stop trusting universities."
                    ),
                    1
                )
            )
        ),
        listening = EpaListeningSection(
            title = "Summit Conference Check-In Brief",
            spokenScript = "Good evening delegates, this is the Education Summit front desk. Registration opens tomorrow—Friday—at eight forty-five A M, fifteen minutes earlier than printed in last week's brochure. Please collect your lanyard in the Maple Ballroom on the mezzanine level instead of the main lobby. Because our check-in system scans QR codes, you only need to bring your confirmation phone screen or a photo ID; there is no need for a printed ticket. Lunch vouchers and workshop room numbers will be emailed at seven A M Friday morning. We wish you an inspiring summit!",
            questions = listOf(
                EpaMcqQuestion(16, "On which day does registration open?", listOf("Thursday", "Friday", "Saturday", "Sunday"), 1),
                EpaMcqQuestion(17, "What time does registration open?", listOf("8:15 AM", "8:45 AM", "9:00 AM", "9:30 AM"), 1),
                EpaMcqQuestion(18, "Where should delegates collect their lanyard?", listOf("Main lobby", "Maple Ballroom on the mezzanine", "Basement auditorium", "Courtyard tent"), 1),
                EpaMcqQuestion(19, "What is NOT necessary to bring?", listOf("A photo ID", "Confirmation screen", "A printed ticket", "A phone"), 2),
                EpaMcqQuestion(20, "When will workshop room numbers be emailed?", listOf("Thursday evening", "7:00 AM Friday morning", "Friday noon", "Saturday morning"), 1)
            )
        ),
        writing = EpaWritingTask(
            topicLead = "Some educators believe university students should specialize in one subject early, while others favor studying a broad range of subjects first.",
            promptQuestion = "Which approach do you prefer? Give two reasons and one example to support your opinion.",
            topicKeywords = listOf("specialize", "broad", "subjects", "university", "career", "skills", "students", "focus")
        ),
        speaking = EpaSpeakingTask(
            topic = "Describe an event or gathering you helped organize.",
            bulletPrompts = listOf(
                "What was the event?",
                "What was your role in planning it?",
                "What went well or unexpectedly?",
                "What did you enjoy most about the experience?"
            ),
            topicKeywords = listOf("event", "organize", "plan", "team", "guests", "enjoyed", "experience")
        )
    ),

    // ==================== SET 10 ====================
    EpaTestSet(
        id = "epa_set_10",
        setNumber = 10,
        themeTitle = "Slow Travel, Tech & Modern Habits",
        grammarQuestions = listOf(
            EpaMcqQuestion(1, "That coastal ferry ___ every two hours during summer.", listOf("run", "runs", "running", "ran"), 1),
            EpaMcqQuestion(2, "We ___ through the spice market when the afternoon rain began.", listOf("stroll", "strolled", "were strolling", "have strolled"), 2),
            EpaMcqQuestion(3, "He has kept a travel journal ___ his very first trip abroad.", listOf("for", "since", "during", "from"), 1),
            EpaMcqQuestion(4, "If you stay a full week in one town, you ___ its rhythm much better.", listOf("understood", "understand", "will understand", "would understood"), 2),
            EpaMcqQuestion(5, "The host asked us which local dishes we ___ so far.", listOf("try", "have tried", "had tried", "will try"), 2),
            EpaMcqQuestion(6, "The digital travel pass ___ across all regional buses next year.", listOf("will accept", "will be accepted", "is accepting", "accepted"), 1),
            EpaMcqQuestion(7, "Rather than ___ five cities in four days, they explored two neighborhoods deeply.", listOf("visit", "visiting", "to visit", "visited"), 1),
            EpaMcqQuestion(8, "A ___ itinerary leaves room for unplanned conversations and rest.", listOf("measured", "frantic", "hostile", "rigid"), 0),
            EpaMcqQuestion(9, "Not until she stayed with a local family ___ she appreciate everyday regional customs.", listOf("had", "did", "was", "has"), 1),
            EpaMcqQuestion(10, "The essay offered a ___ reflection on how speed shapes modern leisure.", listOf("perceptive", "trivial", "erratic", "vague"), 0)
        ),
        reading = EpaReadingSection(
            title = "The Appeal of Slow Travel",
            paragraphs = listOf(
                "For decades, many holidaymakers tried to see as many famous landmarks as possible in a single week. Yet rushing between airports and crowded viewpoints often leaves travelers exhausted rather than refreshed.",
                "Slow travel offers a calmer alternative: spending several days in one neighborhood, taking regional trains instead of short flights, and shopping at local bakeries or bookshops. Supporters say this pace lowers carbon emissions and creates deeper memories than checking items off a rapid list.",
                "Of course, not everyone has long vacation periods. Even on a brief three-day break, however, choosing one district to explore thoughtfully can deliver the same sense of curiosity and genuine connection."
            ),
            questions = listOf(
                EpaMcqQuestion(
                    11,
                    "What is the main idea of the passage?",
                    listOf(
                        "Short vacations are never enjoyable.",
                        "Exploring fewer places at a calmer pace creates richer, less tiring travel.",
                        "Airports should close regional terminals.",
                        "Famous landmarks should never be visited."
                    ),
                    1
                ),
                EpaMcqQuestion(
                    12,
                    "What is a drawback of rushing between many landmarks?",
                    listOf(
                        "It costs nothing.",
                        "It often leaves travelers feeling exhausted instead of refreshed.",
                        "It reduces local train services.",
                        "It requires staying in one bakery."
                    ),
                    1
                ),
                EpaMcqQuestion(
                    13,
                    "What environmental benefit of slow travel is mentioned?",
                    listOf(
                        "Lower carbon emissions from taking regional trains over short flights.",
                        "Building more highways.",
                        "Eliminating all hotels.",
                        "Banning luggage."
                    ),
                    0
                ),
                EpaMcqQuestion(
                    14,
                    "What does \"alternative\" mean in paragraph two?",
                    listOf(
                        "A different choice or approach.",
                        "A strict legal requirement.",
                        "A travel delay.",
                        "A crowded viewpoint."
                    ),
                    0
                ),
                EpaMcqQuestion(
                    15,
                    "How can someone with only three days practice slow travel?",
                    listOf(
                        "By visiting five countries quickly.",
                        "By focusing thoughtfully on a single district or neighborhood.",
                        "By canceling their holiday.",
                        "By avoiding local shops."
                    ),
                    1
                )
            )
        ),
        listening = EpaListeningSection(
            title = "Tech Support Clinic Schedule Update",
            spokenScript = "Hello staff, this is Imran from IT Support regarding this week's Laptop Security Clinic. We have shifted the clinic from Tuesday morning to Thursday afternoon, beginning at four P M. Please drop by Helpdesk Room one zero eight on the ground floor instead of the fourth-floor lounge. There is no need to bring cables or external drives—just bring your work laptop and your staff pass so we can verify updates quickly. A checklist of recommended password tools will be emailed on Friday morning. See you Thursday!",
            questions = listOf(
                EpaMcqQuestion(16, "On which day will the security clinic take place?", listOf("Tuesday", "Wednesday", "Thursday", "Friday"), 2),
                EpaMcqQuestion(17, "What time does the clinic begin?", listOf("10:00 AM", "2:00 PM", "4:00 PM", "5:30 PM"), 2),
                EpaMcqQuestion(18, "Where will the clinic be held?", listOf("Fourth-floor lounge", "Helpdesk Room 108", "Room 204", "Online only"), 1),
                EpaMcqQuestion(19, "What should staff bring to the clinic?", listOf("External hard drives", "Spare power cables", "Their work laptop and staff pass", "A printed manual"), 2),
                EpaMcqQuestion(20, "When will the password checklist be emailed?", listOf("Thursday afternoon", "Thursday night", "Friday morning", "Next Monday"), 2)
            )
        ),
        writing = EpaWritingTask(
            topicLead = "Cashless digital payments are rapidly replacing physical cash in shops and transport.",
            promptQuestion = "Do you think a mostly cashless society is a positive change? Give two reasons and one example.",
            topicKeywords = listOf("cashless", "digital", "payment", "cash", "convenient", "security", "phone", "bank")
        ),
        speaking = EpaSpeakingTask(
            topic = "Describe a long-term goal you worked steadily to achieve.",
            bulletPrompts = listOf(
                "What was the goal?",
                "How did you stay motivated over time?",
                "What obstacle did you overcome?",
                "What did achieving it mean to you?"
            ),
            topicKeywords = listOf("goal", "motivated", "consistent", "obstacle", "achieved", "proud", "progress")
        )
    )
)

object EpaTestDeck {
    val allSets: List<EpaTestSet> = EpaSets1To5 + EpaSets6To10

    /**
     * Randomly selects a test set from the 10-set deck, avoiding recently taken sets
     * so every retake presents a genuinely fresh set of questions.
     */
    fun pickRandomSet(
        excludeIds: Set<String> = emptySet(),
        lastSetId: String? = null,
        random: Random = Random.Default
    ): EpaTestSet {
        val unseen = allSets.filterNot { it.id in excludeIds || it.id == lastSetId }
        val pool = when {
            unseen.isNotEmpty() -> unseen
            lastSetId != null -> allSets.filterNot { it.id == lastSetId }.ifEmpty { allSets }
            else -> allSets
        }
        return pool[random.nextInt(pool.size)]
    }
}
