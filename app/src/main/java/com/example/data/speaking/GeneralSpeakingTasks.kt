package com.example.data.speaking

import com.example.data.model.SpeakingPrompt

val GeneralSpeakingTasks: List<SpeakingPrompt> = listOf(
    // ── PART 1: General Training Everyday Interview Topics (1–10) ─────────────────────
    SpeakingPrompt(
        id = "sp_gt_01",
        part = 1,
        topic = "Hometown & Neighbourhood",
        promptText = "Tell me about the neighbourhood where you currently live. What do you enjoy most about it, and has it changed much in recent years?",
        bulletPoints = listOf(
            "Describe the general feel and facilities of your area",
            "Mention one local spot you visit regularly",
            "Note one recent improvement or change you have noticed"
        ),
        prepSeconds = 0,
        speakSeconds = 45
    ),
    SpeakingPrompt(
        id = "sp_gt_02",
        part = 1,
        topic = "Daily Commute & Local Transport",
        promptText = "How do you usually travel to work or around town each day, and how do you make the best use of your commuting time?",
        bulletPoints = listOf(
            "State your main mode of transport and journey length",
            "Mention what you listen to, read, or think about on the way",
            "Explain one thing that would make local travel smoother"
        ),
        prepSeconds = 0,
        speakSeconds = 45
    ),
    SpeakingPrompt(
        id = "sp_gt_03",
        part = 1,
        topic = "Cooking & Everyday Meals",
        promptText = "Do you prefer cooking meals at home or eating out with friends? Is there a dish you especially enjoy preparing?",
        bulletPoints = listOf(
            "Share how often you cook during a typical week",
            "Describe one favourite dish or simple meal you make",
            "Explain whether cooking feels relaxing or like a chore"
        ),
        prepSeconds = 0,
        speakSeconds = 45
    ),
    SpeakingPrompt(
        id = "sp_gt_04",
        part = 1,
        topic = "Weekends & Personal Recharge",
        promptText = "How do you usually spend your weekends? Do you like planning activities in advance or keeping your schedule spontaneous?",
        bulletPoints = listOf(
            "Contrast a typical Saturday with a quieter Sunday",
            "Explain whether you prefer social outings or quiet rest",
            "Mention one weekend habit that helps you feel refreshed"
        ),
        prepSeconds = 0,
        speakSeconds = 45
    ),
    SpeakingPrompt(
        id = "sp_gt_05",
        part = 1,
        topic = "Shopping & Local Markets",
        promptText = "Do you enjoy shopping in local street markets or large supermarkets, and how often do you buy things online instead?",
        bulletPoints = listOf(
            "Compare in-person browsing with online convenience",
            "Mention what items you prefer to inspect in person",
            "Describe a local shop or market you like visiting"
        ),
        prepSeconds = 0,
        speakSeconds = 45
    ),
    SpeakingPrompt(
        id = "sp_gt_06",
        part = 1,
        topic = "Weather & Favourite Seasons",
        promptText = "What kind of weather puts you in the best mood, and how do seasonal changes affect your outdoor hobbies?",
        bulletPoints = listOf(
            "Name your favourite season and what it feels like where you live",
            "Give an example of an activity you only do in that weather",
            "Mention how you adapt when the weather turns unpleasant"
        ),
        prepSeconds = 0,
        speakSeconds = 45
    ),
    SpeakingPrompt(
        id = "sp_gt_07",
        part = 1,
        topic = "Work Routines & Colleagues",
        promptText = "What do you enjoy most about your job or daily responsibilities, and what makes a workplace feel welcoming?",
        bulletPoints = listOf(
            "Briefly summarise a typical workday or main task",
            "Mention one quality you appreciate in colleagues",
            "Explain how you switch off after finishing work"
        ),
        prepSeconds = 0,
        speakSeconds = 45
    ),
    SpeakingPrompt(
        id = "sp_gt_08",
        part = 1,
        topic = "Fitness & Outdoor Walks",
        promptText = "Do you do any regular exercise or enjoy walking in local parks? What keeps you motivated to stay active?",
        bulletPoints = listOf(
            "Describe an exercise or outdoor routine you follow",
            "State whether you prefer exercising alone or with others",
            "Explain how physical activity affects your mood and energy"
        ),
        prepSeconds = 0,
        speakSeconds = 45
    ),
    SpeakingPrompt(
        id = "sp_gt_09",
        part = 1,
        topic = "Music, Podcasts & Entertainment",
        promptText = "What kind of music or podcasts do you listen to during the day, and have your tastes changed over the past few years?",
        bulletPoints = listOf(
            "Name a genre or podcast topic you genuinely enjoy",
            "Mention when during the day you listen most often",
            "Describe how you usually discover new artists or shows"
        ),
        prepSeconds = 0,
        speakSeconds = 45
    ),
    SpeakingPrompt(
        id = "sp_gt_10",
        part = 1,
        topic = "Friends, Neighbours & Community",
        promptText = "Do you know your neighbours well? What small gestures help build a friendly community on a residential street?",
        bulletPoints = listOf(
            "Describe how often you chat with neighbours",
            "Give one example of neighbours helping each other out",
            "Compare community spirit in apartments versus houses"
        ),
        prepSeconds = 0,
        speakSeconds = 45
    ),

    // ── PART 2: General Training Everyday & Practical Cue Cards (11–20) ───────────────
    SpeakingPrompt(
        id = "sp_gt_11",
        part = 2,
        topic = "A Helpful Stranger or Neighbour",
        promptText = "Describe a time when a neighbour or stranger went out of their way to help you.",
        bulletPoints = listOf(
            "When and where this situation took place",
            "What problem or inconvenience you were facing",
            "Exactly what the person did to assist you",
            "And explain how their kindness made you feel afterwards"
        ),
        prepSeconds = 60,
        speakSeconds = 120
    ),
    SpeakingPrompt(
        id = "sp_gt_12",
        part = 2,
        topic = "A Memorable Family Celebration",
        promptText = "Describe a family gathering, festival, or celebration that you particularly enjoyed.",
        bulletPoints = listOf(
            "What occasion was being celebrated and where it happened",
            "Who attended and how everyone prepared for it",
            "What food, games, or traditions made the event special",
            "And explain why this particular gathering stands out in your memory"
        ),
        prepSeconds = 60,
        speakSeconds = 120
    ),
    SpeakingPrompt(
        id = "sp_gt_13",
        part = 2,
        topic = "A Useful Household Item You Bought",
        promptText = "Describe a practical item you bought for your home or daily routine that turned out to be worth every penny.",
        bulletPoints = listOf(
            "What the item is and where you purchased it",
            "Why you decided you needed it in the first place",
            "How frequently you use it in daily life",
            "And explain why you would recommend it to a friend"
        ),
        prepSeconds = 60,
        speakSeconds = 120
    ),
    SpeakingPrompt(
        id = "sp_gt_14",
        part = 2,
        topic = "A Short Trip or Weekend Getaway",
        promptText = "Describe an enjoyable short trip or day excursion you took near your city or abroad.",
        bulletPoints = listOf(
            "Where you went and how you travelled there",
            "Who you went with and what you planned to see",
            "What the highlight of the day or weekend was",
            "And explain whether you would like to return in the future"
        ),
        prepSeconds = 60,
        speakSeconds = 120
    ),
    SpeakingPrompt(
        id = "sp_gt_15",
        part = 2,
        topic = "A Practical Skill You Learned Outside School",
        promptText = "Describe a practical life skill—such as cooking, driving, budgeting, or repairing something—that you learned outside school.",
        bulletPoints = listOf(
            "What the skill is and who helped you learn it",
            "How long it took before you felt confident doing it",
            "Any amusing or frustrating mistake you made at the start",
            "And explain why this skill is so useful in everyday adult life"
        ),
        prepSeconds = 60,
        speakSeconds = 120
    ),
    SpeakingPrompt(
        id = "sp_gt_16",
        part = 2,
        topic = "A Favourite Café, Restaurant, or Park",
        promptText = "Describe a local café, restaurant, or park where you love spending time to relax.",
        bulletPoints = listOf(
            "Where it is located and how you first discovered it",
            "What the atmosphere, décor, or scenery is like",
            "Who you usually go there with and what you do",
            "And explain why you choose this spot over similar places"
        ),
        prepSeconds = 60,
        speakSeconds = 120
    ),
    SpeakingPrompt(
        id = "sp_gt_17",
        part = 2,
        topic = "A Positive Change in Your Daily Routine",
        promptText = "Describe a healthy habit or change in your daily schedule that noticeably improved your life.",
        bulletPoints = listOf(
            "What the habit or routine change was",
            "What motivated you to start making that change",
            "How difficult it was to stick with it during the first few weeks",
            "And explain what positive differences you have noticed since"
        ),
        prepSeconds = 60,
        speakSeconds = 120
    ),
    SpeakingPrompt(
        id = "sp_gt_18",
        part = 2,
        topic = "An Event You Helped Organise",
        promptText = "Describe a community event, workplace gathering, or party that you helped plan or coordinate.",
        bulletPoints = listOf(
            "What the event was and who it was organised for",
            "What specific tasks you were responsible for handling",
            "Whether anything unexpected happened on the day",
            "And explain how you felt once the event concluded"
        ),
        prepSeconds = 60,
        speakSeconds = 120
    ),
    SpeakingPrompt(
        id = "sp_gt_19",
        part = 2,
        topic = "A Customer Service Experience",
        promptText = "Describe a time when you received either remarkably good or surprisingly poor customer service.",
        bulletPoints = listOf(
            "Where it happened and what service or product you needed",
            "How the staff member responded to your request",
            "What the final outcome of the situation was",
            "And explain what this taught you about good customer care"
        ),
        prepSeconds = 60,
        speakSeconds = 120
    ),
    SpeakingPrompt(
        id = "sp_gt_20",
        part = 2,
        topic = "A Hobby You Would Like to Take Up",
        promptText = "Describe a hobby, sport, or creative pastime you have not tried yet but would love to start in the near future.",
        bulletPoints = listOf(
            "What the hobby is and how you became interested in it",
            "What equipment, time, or training it requires",
            "Whether you would prefer doing it solo or joining a local club",
            "And explain how you think it would enrich your free time"
        ),
        prepSeconds = 60,
        speakSeconds = 120
    ),

    // ── PART 3: General Training Community, Work & Lifestyle Discussions (21–30) ──────
    SpeakingPrompt(
        id = "sp_gt_21",
        part = 3,
        topic = "Work-Life Balance & Flexible Hours",
        promptText = "Why do many workers struggle to switch off from work in the evenings today, and should employers have rules limiting after-hours messages?",
        bulletPoints = listOf(
            "Explain how smartphones and remote work blur home and office boundaries",
            "Consider both employee wellbeing and urgent operational needs",
            "Suggest realistic workplace norms that respect personal time"
        ),
        prepSeconds = 0,
        speakSeconds = 90
    ),
    SpeakingPrompt(
        id = "sp_gt_22",
        part = 3,
        topic = "Neighbourhood Spirit in Modern Cities",
        promptText = "People often say neighbours knew each other much better fifty years ago. Do you agree, and what can towns do to rebuild local connection?",
        bulletPoints = listOf(
            "Identify factors like busy schedules, high rent turnover, and digital habits",
            "Give examples of local initiatives such as street markets or community gardens",
            "Discuss why knowing your neighbours still matters in emergencies"
        ),
        prepSeconds = 0,
        speakSeconds = 90
    ),
    SpeakingPrompt(
        id = "sp_gt_23",
        part = 3,
        topic = "Online Shopping vs Local High Streets",
        promptText = "How has the boom in next-day online delivery affected small neighbourhood shops, and what can independent retailers do to survive?",
        bulletPoints = listOf(
            "Compare convenience and price against personal advice and atmosphere",
            "Mention how cafes, workshops, and specialty stores attract foot traffic",
            "Consider whether shoppers have a responsibility to support local businesses"
        ),
        prepSeconds = 0,
        speakSeconds = 90
    ),
    SpeakingPrompt(
        id = "sp_gt_24",
        part = 3,
        topic = "Teaching Practical Life Skills to Youth",
        promptText = "Should schools spend more time teaching practical life skills such as cooking, basic home repair, and personal budgeting?",
        bulletPoints = listOf(
            "Explain which essential adult skills young people often lack",
            "Discuss whether parents or schools should take primary responsibility",
            "Consider what would need to be adjusted in an already crowded timetable"
        ),
        prepSeconds = 0,
        speakSeconds = 90
    ),
    SpeakingPrompt(
        id = "sp_gt_25",
        part = 3,
        topic = "Volunteering & Community Service",
        promptText = "What motivates people to volunteer their free time, and does volunteering benefit the volunteer as much as the community?",
        bulletPoints = listOf(
            "Mention empathy, social belonging, and career experience",
            "Discuss how employers and local councils can encourage volunteering",
            "Give a concrete example of community work that creates visible impact"
        ),
        prepSeconds = 0,
        speakSeconds = 90
    ),
    SpeakingPrompt(
        id = "sp_gt_26",
        part = 3,
        topic = "Domestic Travel vs International Holidays",
        promptText = "Do you think people can have just as rewarding a holiday exploring their own country as flying overseas?",
        bulletPoints = listOf(
            "Compare cost, travel stress, and carbon footprint against cultural novelty",
            "Explain why many residents overlook attractions in their own region",
            "Discuss how travel preferences change at different stages of life"
        ),
        prepSeconds = 0,
        speakSeconds = 90
    ),
    SpeakingPrompt(
        id = "sp_gt_27",
        part = 3,
        topic = "Healthy Eating in Busy Households",
        promptText = "Why is it increasingly difficult for busy families to cook fresh meals every day, and what realistic steps make healthy eating easier?",
        bulletPoints = listOf(
            "Consider long commutes, supermarket convenience food, and ingredient costs",
            "Mention meal planning, simpler recipes, and clearer food labelling",
            "Evaluate the role of affordable local produce markets"
        ),
        prepSeconds = 0,
        speakSeconds = 90
    ),
    SpeakingPrompt(
        id = "sp_gt_28",
        part = 3,
        topic = "Customer Service & Automation",
        promptText = "As banks, airlines, and shops replace human receptionists with automated kiosks and chatbots, has customer service improved or worsened?",
        bulletPoints = listOf(
            "Highlight where self-service saves time for routine requests",
            "Explain why human empathy matters when something goes wrong",
            "Suggest how businesses can combine automation with easy human support"
        ),
        prepSeconds = 0,
        speakSeconds = 90
    ),
    SpeakingPrompt(
        id = "sp_gt_29",
        part = 3,
        topic = "Housing Choices: City Flat vs Suburban House",
        promptText = "What factors matter most when people decide whether to rent a compact city apartment or live further out in a quieter suburb?",
        bulletPoints = listOf(
            "Weigh commute times and amenities against space, noise, and affordability",
            "Explain how remote or hybrid jobs have shifted housing demand",
            "Discuss how housing priorities evolve from young adulthood to retirement"
        ),
        prepSeconds = 0,
        speakSeconds = 90
    ),
    SpeakingPrompt(
        id = "sp_gt_30",
        part = 3,
        topic = "Staying Active & Hobbies in Later Life",
        promptText = "Why is having hobbies and social clubs so important after retirement, and how can cities make leisure facilities more accessible to older adults?",
        bulletPoints = listOf(
            "Connect active hobbies to mental sharpness and preventing loneliness",
            "Suggest practical measures like discounted transit, community classes, and safe walkways",
            "Mention how intergenerational clubs benefit both young and old"
        ),
        prepSeconds = 0,
        speakSeconds = 90
    )
)
