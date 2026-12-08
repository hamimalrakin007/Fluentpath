package com.example.data.speaking

import com.example.data.model.SpeakingPrompt

val AcademicSpeakingTasks: List<SpeakingPrompt> = listOf(
    // ── PART 1: Academic Interview & Familiar Study / Science Themes (1–10) ───────────
    SpeakingPrompt(
        id = "sp_ac_01",
        part = 1,
        topic = "Academic Study Habits",
        promptText = "What subject or field are you currently studying or most interested in learning more about, and how do you usually organise your study schedule?",
        bulletPoints = listOf(
            "Name your main discipline or academic interest clearly",
            "Describe a specific routine you follow for reading or revision",
            "Explain whether you prefer solo study or seminar discussions"
        ),
        prepSeconds = 0,
        speakSeconds = 45
    ),
    SpeakingPrompt(
        id = "sp_ac_02",
        part = 1,
        topic = "University Libraries & Quiet Spaces",
        promptText = "Do you enjoy studying in libraries or quiet public spaces? How have digital archives changed the way you look up information?",
        bulletPoints = listOf(
            "Compare physical study spaces with working at home",
            "Mention one tool or resource you rely on for research",
            "Explain what atmosphere helps you concentrate best"
        ),
        prepSeconds = 0,
        speakSeconds = 45
    ),
    SpeakingPrompt(
        id = "sp_ac_03",
        part = 1,
        topic = "Science & Everyday Curiosity",
        promptText = "Did you enjoy science lessons at school, and do you still follow scientific discoveries or documentaries today?",
        bulletPoints = listOf(
            "Share a brief memory from a school science class",
            "Mention a scientific topic that fascinates you now",
            "Explain how you stay informed about new breakthroughs"
        ),
        prepSeconds = 0,
        speakSeconds = 45
    ),
    SpeakingPrompt(
        id = "sp_ac_04",
        part = 1,
        topic = "Reading Non-Fiction & Journals",
        promptText = "Do you prefer reading printed academic books or digital articles on a screen, and what kind of non-fiction interests you most?",
        bulletPoints = listOf(
            "State your preferred reading format and why",
            "Name a non-fiction subject you read regularly",
            "Mention how you take notes or remember key ideas"
        ),
        prepSeconds = 0,
        speakSeconds = 45
    ),
    SpeakingPrompt(
        id = "sp_ac_05",
        part = 1,
        topic = "Museums & Historical Sites",
        promptText = "How often do you visit museums or art galleries, and what kind of exhibitions tend to hold your attention longest?",
        bulletPoints = listOf(
            "Describe a museum or gallery you visited recently",
            "Explain what makes an exhibit engaging rather than dull",
            "Mention whether audio guides or plaques help you learn"
        ),
        prepSeconds = 0,
        speakSeconds = 45
    ),
    SpeakingPrompt(
        id = "sp_ac_06",
        part = 1,
        topic = "Time Management & Deadlines",
        promptText = "Are you the kind of person who finishes assignments well ahead of deadlines, or do you work better under time pressure?",
        bulletPoints = listOf(
            "Give an honest summary of how you handle deadlines",
            "Share one practical planning method you use",
            "Describe a situation where managing time mattered"
        ),
        prepSeconds = 0,
        speakSeconds = 45
    ),
    SpeakingPrompt(
        id = "sp_ac_07",
        part = 1,
        topic = "Foreign Languages & Communication",
        promptText = "What do you find most rewarding—and most challenging—about learning English or another foreign language?",
        bulletPoints = listOf(
            "Identify one skill (speaking, reading, listening, writing) you enjoy most",
            "Describe a real challenge such as idioms or academic vocabulary",
            "Explain one daily habit that improves your fluency"
        ),
        prepSeconds = 0,
        speakSeconds = 45
    ),
    SpeakingPrompt(
        id = "sp_ac_08",
        part = 1,
        topic = "Technology in Learning",
        promptText = "What digital apps or online tools do you find most useful for learning, and do they ever distract you?",
        bulletPoints = listOf(
            "Name one educational app, video channel, or tool you use",
            "Explain how it supports your learning goals",
            "Mention how you avoid screen distractions while studying"
        ),
        prepSeconds = 0,
        speakSeconds = 45
    ),
    SpeakingPrompt(
        id = "sp_ac_09",
        part = 1,
        topic = "Architecture & Urban Spaces",
        promptText = "Do you pay attention to the architecture of buildings in your city, and do you prefer historic structures or modern glass designs?",
        bulletPoints = listOf(
            "State your architectural preference with a clear reason",
            "Mention a notable building or landmark you admire",
            "Explain how building design affects how people feel in a city"
        ),
        prepSeconds = 0,
        speakSeconds = 45
    ),
    SpeakingPrompt(
        id = "sp_ac_10",
        part = 1,
        topic = "News Media & Current Affairs",
        promptText = "How do you usually keep up with national and international news, and do you check multiple sources before forming an opinion?",
        bulletPoints = listOf(
            "Name your primary news format (podcasts, newspapers, briefings)",
            "Mention a topic in global affairs you follow closely",
            "Explain how you distinguish reliable reporting from rumours"
        ),
        prepSeconds = 0,
        speakSeconds = 45
    ),

    // ── PART 2: Academic Cue Cards — 1 min prep, 2 min long turn (11–20) ──────────────
    SpeakingPrompt(
        id = "sp_ac_11",
        part = 2,
        topic = "Influential Lecture or Seminar",
        promptText = "Describe a lecture, talk, or seminar that significantly changed the way you think about a topic.",
        bulletPoints = listOf(
            "When and where you attended or watched the talk",
            "Who the speaker was and what subject they addressed",
            "What main argument or evidence stood out to you",
            "And explain why it left such a lasting impression on your thinking"
        ),
        prepSeconds = 60,
        speakSeconds = 120
    ),
    SpeakingPrompt(
        id = "sp_ac_12",
        part = 2,
        topic = "Challenging Research Project",
        promptText = "Describe a difficult academic project, essay, or research task that you completed successfully.",
        bulletPoints = listOf(
            "What the topic and objective of the project were",
            "What obstacles or research difficulties you encountered",
            "How you gathered information and structured your final work",
            "And explain what skills you gained from completing it"
        ),
        prepSeconds = 60,
        speakSeconds = 120
    ),
    SpeakingPrompt(
        id = "sp_ac_13",
        part = 2,
        topic = "Scientific Invention That Shaped Society",
        promptText = "Describe a modern scientific discovery or technological invention that you think has transformed daily life.",
        bulletPoints = listOf(
            "What the invention or discovery is and roughly when it emerged",
            "What problem it originally aimed to solve",
            "How people in different fields rely on it today",
            "And explain whether it has also created any unintended drawbacks"
        ),
        prepSeconds = 60,
        speakSeconds = 120
    ),
    SpeakingPrompt(
        id = "sp_ac_14",
        part = 2,
        topic = "Memorable Museum or Heritage Site",
        promptText = "Describe an important historical building, museum, or archaeological site you have visited or would like to study.",
        bulletPoints = listOf(
            "Where it is located and what historical era it represents",
            "What distinctive architectural or cultural features it has",
            "What you learned about the people who built or used it",
            "And explain why preserving places like this matters for future generations"
        ),
        prepSeconds = 60,
        speakSeconds = 120
    ),
    SpeakingPrompt(
        id = "sp_ac_15",
        part = 2,
        topic = "An Inspiring Teacher or Mentor",
        promptText = "Describe a teacher, professor, or academic mentor who strongly encouraged your intellectual curiosity.",
        bulletPoints = listOf(
            "Who this person is and what subject they taught you",
            "What made their teaching style different from others",
            "A specific piece of feedback or advice they gave you",
            "And explain how their guidance still influences your approach to learning"
        ),
        prepSeconds = 60,
        speakSeconds = 120
    ),
    SpeakingPrompt(
        id = "sp_ac_16",
        part = 2,
        topic = "Environmental Initiative",
        promptText = "Describe an environmental conservation project or sustainable urban policy that you admire.",
        bulletPoints = listOf(
            "What environmental issue the initiative addresses",
            "Where it is implemented and who organises it",
            "What measurable results or community benefits it has achieved",
            "And explain whether a similar model could work in your own region"
        ),
        prepSeconds = 60,
        speakSeconds = 120
    ),
    SpeakingPrompt(
        id = "sp_ac_17",
        part = 2,
        topic = "A Thought-Provoking Book or Article",
        promptText = "Describe a non-fiction book, documentary, or academic article that gave you a fresh perspective on society.",
        bulletPoints = listOf(
            "What the title and central theme of the work were",
            "Why you decided to read or watch it",
            "Which chapter, case study, or example surprised you most",
            "And explain how it shaped your opinions or conversations afterwards"
        ),
        prepSeconds = 60,
        speakSeconds = 120
    ),
    SpeakingPrompt(
        id = "sp_ac_18",
        part = 2,
        topic = "Collaborative Team Presentation",
        promptText = "Describe a time when you worked in a diverse team to prepare a presentation or solve a complex problem.",
        bulletPoints = listOf(
            "Who was in the group and what goal you shared",
            "What specific role or responsibility you took on",
            "How you handled any disagreements or time constraints",
            "And explain what you learned about effective collaboration"
        ),
        prepSeconds = 60,
        speakSeconds = 120
    ),
    SpeakingPrompt(
        id = "sp_ac_19",
        part = 2,
        topic = "A Well-Designed Public Space",
        promptText = "Describe a public library, university campus, park, or civic space that you consider especially well designed.",
        bulletPoints = listOf(
            "Where this place is and how often people use it",
            "What design details make it comfortable and functional",
            "What activities you have seen different groups doing there",
            "And explain why thoughtful public architecture improves community life"
        ),
        prepSeconds = 60,
        speakSeconds = 120
    ),
    SpeakingPrompt(
        id = "sp_ac_20",
        part = 2,
        topic = "A Complex Skill You Mastered",
        promptText = "Describe an analytical, technical, or creative skill that took you considerable effort to develop.",
        bulletPoints = listOf(
            "What the skill is and why you decided to learn it",
            "How you practised and what resources you used",
            "What moment made you realise you were making genuine progress",
            "And explain how this skill helps you in your studies or career"
        ),
        prepSeconds = 60,
        speakSeconds = 120
    ),

    // ── PART 3: Academic Two-Way Analytical Discussion (21–30) ────────────────────────
    SpeakingPrompt(
        id = "sp_ac_21",
        part = 3,
        topic = "Higher Education & Online Degrees",
        promptText = "Do you think fully online university degrees will eventually replace traditional campus education, or do in-person campuses offer irreplaceable benefits?",
        bulletPoints = listOf(
            "Compare accessibility and cost against lab work and peer networking",
            "Discuss how employers currently perceive online credentials",
            "Evaluate whether hybrid learning is the most realistic future"
        ),
        prepSeconds = 0,
        speakSeconds = 90
    ),
    SpeakingPrompt(
        id = "sp_ac_22",
        part = 3,
        topic = "Public Funding for Scientific Research",
        promptText = "Should governments prioritise funding for applied research with immediate economic returns, or continue investing heavily in pure theoretical science?",
        bulletPoints = listOf(
            "Give an example where curiosity-driven research produced unexpected breakthroughs",
            "Acknowledge taxpayer expectations around healthcare and climate urgency",
            "Propose how nations can balance short-term and long-term funding"
        ),
        prepSeconds = 0,
        speakSeconds = 90
    ),
    SpeakingPrompt(
        id = "sp_ac_23",
        part = 3,
        topic = "Artificial Intelligence & Academic Integrity",
        promptText = "How should universities redesign assessment and teaching methods now that AI tools can draft essays and summarise literature in seconds?",
        bulletPoints = listOf(
            "Distinguish between using AI as a tutor versus outsourcing thinking",
            "Suggest alternative assessments such as oral defences or live labs",
            "Consider which human cognitive skills will become more valuable"
        ),
        prepSeconds = 0,
        speakSeconds = 90
    ),
    SpeakingPrompt(
        id = "sp_ac_24",
        part = 3,
        topic = "Urban Density & Sustainable Transit",
        promptText = "As metropolitan populations expand, should city planners restrict private cars in city centres in favour of rail and cycling networks?",
        bulletPoints = listOf(
            "Weigh air quality and congestion gains against mobility for outer suburbs",
            "Mention what infrastructure must exist before car restrictions work",
            "Compare attitudes across different age groups or economic sectors"
        ),
        prepSeconds = 0,
        speakSeconds = 90
    ),
    SpeakingPrompt(
        id = "sp_ac_25",
        part = 3,
        topic = "Preserving Minority Languages",
        promptText = "With global commerce dominated by a handful of major languages, is it worth investing public money to preserve endangered regional languages?",
        bulletPoints = listOf(
            "Connect language to cultural heritage, ecological knowledge, and identity",
            "Consider the practical cost of multilingual schooling and media",
            "Discuss how digital archives and bilingual education can help"
        ),
        prepSeconds = 0,
        speakSeconds = 90
    ),
    SpeakingPrompt(
        id = "sp_ac_26",
        part = 3,
        topic = "Media Literacy & Misinformation",
        promptText = "Who bears greater responsibility for combating misinformation online: technology platforms, national regulators, or individual readers?",
        bulletPoints = listOf(
            "Explain how algorithmic feeds amplify sensational content",
            "Discuss the tension between content moderation and free expression",
            "Argue for the role of critical media literacy in secondary schools"
        ),
        prepSeconds = 0,
        speakSeconds = 90
    ),
    SpeakingPrompt(
        id = "sp_ac_27",
        part = 3,
        topic = "Museums, Heritage & Repatriation",
        promptText = "Should major museums remain free to the public, and how should institutions balance preserving fragile artefacts with widening access?",
        bulletPoints = listOf(
            "Compare state-subsidised free entry with ticket-funded conservation",
            "Mention how 3D scanning and virtual tours expand global reach",
            "Reflect on why physical artefacts still inspire curiosity differently"
        ),
        prepSeconds = 0,
        speakSeconds = 90
    ),
    SpeakingPrompt(
        id = "sp_ac_28",
        part = 3,
        topic = "Climate Policy: Individual vs Corporate Action",
        promptText = "To what extent can individual lifestyle choices reduce carbon emissions compared with strict regulation of heavy industry and energy grids?",
        bulletPoints = listOf(
            "Contrast consumer habits with systemic industrial emissions",
            "Explain how public demand can still push companies and policymakers",
            "Give a balanced conclusion on coordinated climate action"
        ),
        prepSeconds = 0,
        speakSeconds = 90
    ),
    SpeakingPrompt(
        id = "sp_ac_29",
        part = 3,
        topic = "Interdisciplinary Skills in Modern Careers",
        promptText = "In a rapidly shifting labour market, is deep specialisation in one academic discipline still better than developing broad interdisciplinary skills?",
        bulletPoints = listOf(
            "Identify professions where deep technical mastery remains essential",
            "Explain why cross-disciplinary thinkers thrive in emerging fields",
            "Discuss how lifelong reskilling bridges the two approaches"
        ),
        prepSeconds = 0,
        speakSeconds = 90
    ),
    SpeakingPrompt(
        id = "sp_ac_30",
        part = 3,
        topic = "Public Health & Preventive Medicine",
        promptText = "Why do healthcare systems often spend far more on treating chronic illness than on preventive public health programmes, and how could this change?",
        bulletPoints = listOf(
            "Highlight political and financial incentives favouring immediate treatment",
            "Give examples of effective prevention (urban parks, nutrition, screening)",
            "Evaluate the long-term economic payoff of healthier populations"
        ),
        prepSeconds = 0,
        speakSeconds = 90
    )
)
