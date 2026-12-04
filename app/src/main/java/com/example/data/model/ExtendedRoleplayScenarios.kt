package com.example.data.model

val ExtendedRoleplayScenarios = listOf(
    RoleplayScenario(
        id = "rp_bank",
        environment = "Bank",
        title = "Open a Student Bank Account",
        aiRoleName = "Banking Advisor",
        difficultyTag = "Practical · B1–B2",
        openingLine = "Good morning! Welcome to Sterling Bank. I understand you'd like to open a current account today—do you have your proof of address and university enrolment letter?",
        userGoal = "Confirm required ID documents, ask about international transfer fees, and clarify debit card delivery.",
        usefulPhrases = listOf("Are there any monthly maintenance fees?", "How long will the debit card take to arrive?", "Can I receive international transfers?")
    ),
    RoleplayScenario(
        id = "rp_hotel",
        environment = "Hotel",
        title = "Late Check-In & Quiet Room Request",
        aiRoleName = "Front Desk Receptionist",
        difficultyTag = "Travel · B1",
        openingLine = "Welcome to the Harbourview Hotel! I see your reservation under your name. Would you like a high-floor room, and do you need breakfast included?",
        userGoal = "Request a quieter room away from the elevator and ask about late check-out options.",
        usefulPhrases = listOf("Would it be possible to have a room away from the street?", "What time is breakfast served until?", "Could we arrange a late check-out?")
    ),
    RoleplayScenario(
        id = "rp_pharmacy",
        environment = "Pharmacy",
        title = "Ask for Non-Drowsy Medication",
        aiRoleName = "Pharmacist",
        difficultyTag = "Practical · B1",
        openingLine = "Hi there, how can I help you today? Are you picking up a prescription or looking for something over the counter?",
        userGoal = "Explain mild seasonal allergy symptoms, ask for non-drowsy options, and confirm dosage instructions.",
        usefulPhrases = listOf("I need something non-drowsy because I have classes...", "How many tablets should I take per day?", "Does this interact with painkillers?")
    ),
    RoleplayScenario(
        id = "rp_cafe",
        environment = "Coffee Shop",
        title = "Custom Order & Local Recommendation",
        aiRoleName = "Barista",
        difficultyTag = "Everyday · A2–B1",
        openingLine = "Hey! Welcome in—what can I get started for you today? We've just pulled a fresh single-origin espresso if you'd like to try it.",
        userGoal = "Order a customized drink with dietary preferences and ask about Wi-Fi or quiet seating.",
        usefulPhrases = listOf("Could I get an iced oat flat white, please?", "Is there a quiet corner with power outlets?", "What pastry would you recommend?")
    ),
    RoleplayScenario(
        id = "rp_tech_support",
        environment = "Tech Support",
        title = "Urgent Laptop Repair Before Exams",
        aiRoleName = "IT Specialist",
        difficultyTag = "Practical · B2",
        openingLine = "Hello! Welcome to the Campus Tech Bar. What seems to be happening with your laptop today?",
        userGoal = "Explain the technical issue clearly, ask about turnaround time, and request a loaner laptop if needed.",
        usefulPhrases = listOf("It keeps freezing whenever I open...", "Will my files remain intact during the repair?", "Do you offer temporary loaner devices?")
    ),
    RoleplayScenario(
        id = "rp_supermarket",
        environment = "Supermarket",
        title = "Find Ingredients & Billing Query",
        aiRoleName = "Store Supervisor",
        difficultyTag = "Everyday · A2–B1",
        openingLine = "Good afternoon! You look like you might be searching for something—or did you need help at the checkout?",
        userGoal = "Ask where specialty items are located and politely point out a double-scanned item on your receipt.",
        usefulPhrases = listOf("Could you point me toward the...", "I think this item was scanned twice by mistake.", "Do you carry a gluten-free alternative?")
    ),
    RoleplayScenario(
        id = "rp_library",
        environment = "University Library",
        title = "Book Study Pod & Inter-Library Loan",
        aiRoleName = "Research Librarian",
        difficultyTag = "Academic · B1–B2",
        openingLine = "Hi! Welcome to the Research Desk. Are you looking for a specific journal or trying to reserve a group study room?",
        userGoal = "Request an out-of-stock reference book from another campus and book a study pod for tomorrow.",
        usefulPhrases = listOf("Is this edition available via inter-library loan?", "How far in advance can we reserve a pod?", "Could you show me how to access the archive?")
    ),
    RoleplayScenario(
        id = "rp_embassy",
        environment = "Embassy Visa Office",
        title = "Study & Work Visa Interview",
        aiRoleName = "Consular Officer",
        difficultyTag = "Travel · B2–C1",
        openingLine = "Good morning. Please step up to window four. Can you explain why you chose this specific programme and how you plan to fund your stay?",
        userGoal = "Deliver concise, confident, factual answers about academic plans, funding, and post-study goals.",
        usefulPhrases = listOf("This programme aligns directly with my career goal of...", "My tuition and living costs are fully covered by...", "Upon graduation, I plan to...")
    ),
    RoleplayScenario(
        id = "rp_gym",
        environment = "Fitness Centre",
        title = "Membership Plans & Trainer Intake",
        aiRoleName = "Fitness Coach",
        difficultyTag = "Everyday · B1",
        openingLine = "Hey, welcome to Apex Fitness! Are you thinking about joining as a monthly member or booking an introductory training session?",
        userGoal = "Compare flexible membership tiers, explain your fitness goals, and ask about cancellation notice.",
        usefulPhrases = listOf("Is there a student discount or off-peak plan?", "I'm mainly looking to build stamina and mobility.", "What's the notice period if I pause my membership?")
    ),
    RoleplayScenario(
        id = "rp_car_rental",
        environment = "Car Rental Desk",
        title = "Vehicle Pickup & Insurance Terms",
        aiRoleName = "Rental Agent",
        difficultyTag = "Travel · B2",
        openingLine = "Hello! I have your compact hybrid ready in bay seven. Before I hand over the keys, would you like to add full collision waiver coverage?",
        userGoal = "Clarify excess/deductible amounts, fuel policy, and note an existing scratch before driving off.",
        usefulPhrases = listOf("What is the excess amount with standard coverage?", "Could you note this small scratch on the inspection sheet?", "Is this a full-to-full fuel policy?")
    ),
    RoleplayScenario(
        id = "rp_networking",
        environment = "Networking Event",
        title = "60-Second Career Elevator Pitch",
        aiRoleName = "Industry Director",
        difficultyTag = "Professional · B2–C1",
        openingLine = "Great keynote, wasn't it? I'm Alex from the product innovation team. What kind of work are you focused on at the moment?",
        userGoal = "Introduce your skills naturally, ask an insightful question about their industry, and suggest connecting.",
        usefulPhrases = listOf("I specialize in bridging...", "What drew you into that sector?", "I'd love to stay in touch on LinkedIn if you're open to it.")
    ),
    RoleplayScenario(
        id = "rp_standup",
        environment = "Tech Stand-Up",
        title = "Report Progress & Escalate a Blocker",
        aiRoleName = "Engineering Lead",
        difficultyTag = "Professional · B2–C1",
        openingLine = "Morning everyone! You're up next—how did yesterday's milestone go, and is anything blocking your release today?",
        userGoal = "Give a crisp update, explain a dependency bottleneck diplomatically, and propose a concrete solution.",
        usefulPhrases = listOf("I wrapped up the first phase, however...", "We're currently blocked on...", "To keep us on schedule, I propose we...")
    ),
    RoleplayScenario(
        id = "rp_client_pitch",
        environment = "Client Boardroom",
        title = "Handle a Tough Stakeholder Question",
        aiRoleName = "Client VP",
        difficultyTag = "Professional · C1",
        openingLine = "Your proposal looks promising, but honestly the timeline feels optimistic and the budget is 15% above what we expected. Why should we move forward now?",
        userGoal = "Stay poised under pressure, validate their concern, and defend the ROI with structured reasoning.",
        usefulPhrases = listOf("That's a completely fair concern...", "The upfront investment directly reduces risk by...", "We could also phase the rollout into two milestones.")
    ),
    RoleplayScenario(
        id = "rp_salary",
        environment = "HR Review",
        title = "Annual Performance & Raise Discussion",
        aiRoleName = "Department Manager",
        difficultyTag = "Professional · C1",
        openingLine = "Thanks for sitting down for your annual review. Overall we've been impressed with your consistency—how do you feel this past year went for you?",
        userGoal = "Highlight measurable impact professionally and advocate for a salary adjustment or promotion path.",
        usefulPhrases = listOf("Over the past year, I took ownership of...", "Based on market benchmarks and my expanded scope...", "What milestones would put me on track for senior level?")
    ),
    RoleplayScenario(
        id = "rp_dorm_office",
        environment = "Student Housing",
        title = "Resolve a Roommate Noise Conflict",
        aiRoleName = "Residence Coordinator",
        difficultyTag = "Academic · B2",
        openingLine = "Hi, thanks for dropping by the Residence Office. You mentioned in your request that you've been having trouble studying in your shared flat?",
        userGoal = "Explain the situation objectively without blaming harshly, and ask about mediation or room transfer.",
        usefulPhrases = listOf("I've already tried bringing it up politely, but...", "It's starting to affect my sleep before morning lectures.", "Would mediation or a quiet-floor transfer be possible?")
    ),
    RoleplayScenario(
        id = "rp_group_project",
        environment = "Study Group",
        title = "Rebalance an Unequal Team Workload",
        aiRoleName = "Classmate (Jordan)",
        difficultyTag = "Academic · B2",
        openingLine = "Hey! Sorry I couldn't finish the literature review last night—this week has been crazy. Can we just combine what you have and submit on Friday?",
        userGoal = "Be collaborative yet firm, redistribute clear deliverables, and set a realistic mini-deadline.",
        usefulPhrases = listOf("I understand it's been a busy week, though...", "To make sure our analysis is balanced, could you handle...", "Let's sync tomorrow evening so we have time to proofread.")
    ),
    RoleplayScenario(
        id = "rp_post_office",
        environment = "Post Office",
        title = "Ship an Urgent International Parcel",
        aiRoleName = "Postal Clerk",
        difficultyTag = "Practical · A2–B1",
        openingLine = "Next in line, please! Good morning—where is this parcel heading, and are there any fragile items or batteries inside?",
        userGoal = "Compare tracked express vs. standard shipping, declare contents accurately, and confirm delivery estimate.",
        usefulPhrases = listOf("It needs to arrive by next Thursday...", "Does tracked delivery include insurance?", "Here is the customs declaration form.")
    ),
    RoleplayScenario(
        id = "rp_retail_return",
        environment = "Department Store",
        title = "Exchange a Faulty Coat Without Receipt",
        aiRoleName = "Customer Service Rep",
        difficultyTag = "Everyday · B1",
        openingLine = "Hello! Welcome to Customer Returns. How can I help you with your purchase today?",
        userGoal = "Explain the zipper defect calmly, offer bank statement proof, and negotiate a replacement or store credit.",
        usefulPhrases = listOf("I bought this last week and the zipper came loose.", "I misplaced the paper receipt, but I have my bank transaction.", "Would an even exchange for the same size work?")
    ),
    RoleplayScenario(
        id = "rp_dentist",
        environment = "Dental Clinic",
        title = "Book an Urgent Dental Checkup",
        aiRoleName = "Clinic Receptionist",
        difficultyTag = "Practical · B1–B2",
        openingLine = "BrightSmile Dental Clinic, good morning. Are you an existing patient, and is this a routine checkup or something urgent?",
        userGoal = "Describe tooth sensitivity clearly, ask for the earliest opening, and check insurance or fee estimate.",
        usefulPhrases = listOf("I've had a sharp sensitivity to cold drinks since yesterday.", "Do you have any same-day cancellation slots?", "Roughly how much is an initial consultation?")
    ),
    RoleplayScenario(
        id = "rp_lost_found",
        environment = "Lost & Found",
        title = "Report a Missing Backpack & ID",
        aiRoleName = "Transit Security Officer",
        difficultyTag = "Travel · B1–B2",
        openingLine = "Good evening. Take a breath—we'll log a report right away. Where and approximately when did you last have your bag?",
        userGoal = "Provide exact chronological details, describe distinctive features of the bag, and ask for a reference number.",
        usefulPhrases = listOf("I left it on the overhead rack around 6:15 PM.", "It's a dark navy backpack with a silver keychain.", "Could I get an official report number for my records?")
    ),
    RoleplayScenario(
        id = "rp_volunteer",
        environment = "Community Centre",
        title = "Coordinate a Weekend Park Cleanup",
        aiRoleName = "Event Organizer",
        difficultyTag = "Everyday · B1–B2",
        openingLine = "Thanks so much for volunteering this Saturday! We have 25 newcomers joining us—would you be comfortable leading one of the trail teams?",
        userGoal = "Accept responsibility enthusiastically, clarify supplies and safety briefings, and suggest a welcoming icebreaker.",
        usefulPhrases = listOf("I'd be glad to help coordinate a group.", "Where should volunteers meet for gloves and bags?", "Should we split the route into two shorter shifts?")
    )
)
