package com.example.data.writing

import com.example.data.model.IeltsTrack
import com.example.data.model.WritingPrompt

private fun gtLetter(
    num: Int,
    tone: String,
    title: String,
    promptBody: String,
    salutation: String,
    body1: String,
    body2: String,
    signOff: String
): WritingPrompt = WritingPrompt(
    id = "wr_gt_${num.toString().padStart(2, '0')}",
    taskLabel = "Task 1 · $tone",
    track = IeltsTrack.GENERAL_TRAINING,
    subType = tone,
    minWords = 150,
    suggestedMinutes = 20,
    title = title,
    promptBody = promptBody,
    starterDraftExample = "$salutation\n\nI am writing to contact you regarding $title. I would appreciate your help with the details outlined below.",
    modelEssay = "$salutation\n\n$body1\n\n$body2\n\n$signOff"
)

private fun gtEssay(
    num: Int,
    subType: String,
    title: String,
    promptBody: String,
    intro: String,
    body1: String,
    body2: String,
    conclusion: String
): WritingPrompt = WritingPrompt(
    id = "wr_gt_${num.toString().padStart(2, '0')}",
    taskLabel = "Task 2 · $subType",
    track = IeltsTrack.GENERAL_TRAINING,
    subType = subType,
    minWords = 250,
    suggestedMinutes = 40,
    title = title,
    promptBody = promptBody,
    starterDraftExample = "Nowadays, $title affects everyday families and working people in many ways. In this essay, I will examine the key points and share my perspective.",
    modelEssay = "$intro\n\n$body1\n\n$body2\n\n$conclusion"
)

val GeneralWritingTasks: List<WritingPrompt> = listOf(
    // ===== GENERAL TASK 1: 15 LETTERS (5 Formal, 5 Semi-Formal, 5 Informal) =====
    gtLetter(
        1, "Formal Letter", "Complaint About Delayed Online Furniture Order",
        "You recently ordered a study desk online, but it arrived two weeks late and was damaged on delivery. Write a letter to the company's customer service manager. In your letter:\n• give details of your order and the delivery delay\n• explain the exact damage you discovered\n• state what action you expect the company to take.\n\nWrite at least 150 words. Begin your letter as follows: Dear Sir or Madam,",
        "Dear Sir or Madam,",
        "I am writing to lodge a formal complaint regarding order #FD-8492 for a solid-oak study desk placed on 4 October. Although your website guaranteed five-day delivery, the parcel did not reach my address until 23 October—nearly two weeks overdue—without any proactive status update.",
        "Upon unpacking the carton in the courier's presence, I discovered a deep ten-centimetre crack across the tabletop and a bent steel support bracket, rendering the desk unsafe to assemble. As I rely on this workspace daily for remote employment, the disruption has been considerable. I request that you arrange free collection of the damaged unit within five working days and either dispatch an undamaged replacement immediately or issue a full refund of £240 to my original card.",
        "Yours faithfully,\nAlex Rahman"
    ),
    gtLetter(
        2, "Formal Letter", "Requesting Extended Evening Library Hours",
        "Your local public library currently closes at 5:30 p.m. on weekdays, making it difficult for full-time workers and evening learners to use its facilities. Write a letter to the Head Librarian. In your letter:\n• explain why you regularly use the library\n• describe the difficulties caused by the current closing time\n• suggest practical ways the library could stay open later on certain days.\n\nWrite at least 150 words.",
        "Dear Head Librarian,",
        "I am a long-standing resident of Oakbridge and an active member of our central library, where I regularly borrow technical books and use the quiet study desks to prepare for professional qualifications. While I greatly appreciate the helpful staff and welcoming spaces, the current 5:30 p.m. weekday closing time prevents most full-time employees from visiting after work.",
        "Because my office shift finishes at 5:00 p.m., I have barely fifteen minutes to collect reserved books before the doors lock, leaving weekends overcrowded and noisy. Rather than increasing staffing costs every evening, perhaps the library could pilot extended opening until 8:30 p.m. on Tuesdays and Thursdays using automated self-checkout kiosks and a small volunteer desk team.",
        "Yours faithfully,\nMaya Chowdhury"
    ),
    gtLetter(
        3, "Formal Letter", "Applying for a Part-Time Museum Weekend Guide Role",
        "You saw an advertisement for a part-time weekend visitor guide at your city's local history museum. Write a letter of application to the Museum Director. In your letter:\n• explain why this role appeals to you\n• outline your relevant experience and language skills\n• state your weekend availability and when you could start.\n\nWrite at least 150 words.",
        "Dear Museum Director,",
        "I am writing to apply for the part-time Weekend Visitor Guide position recently advertised on the Ashworth Heritage Museum website. Having visited your maritime and local-industry exhibitions many times, I would be thrilled to help welcome families and international guests into the galleries.",
        "Over the past three years, I have worked in customer-facing hospitality and volunteered at our community festival information desk, which strengthened my ability to speak clearly to large groups and answer varied enquiries patiently. In addition to fluent English, I speak Bengali and conversational Spanish, allowing me to assist diverse visitors warmly. I am fully available every Saturday and Sunday from 9:00 a.m. to 5:00 p.m. and could begin immediately following a short induction.",
        "Yours faithfully,\nRafiul Islam"
    ),
    gtLetter(
        4, "Formal Letter", "Reporting Broken Streetlights to the City Council",
        "Several streetlights along the footpath connecting your neighbourhood to the train station have been out of order for three weeks. Write a letter to your local council transport officer. In your letter:\n• specify the exact location of the broken lights\n• explain the safety problems this creates for residents\n• request prompt repair and temporary safety signage.\n\nWrite at least 150 words.",
        "Dear Transport Officer,",
        "I am writing to draw your urgent attention to four consecutive streetlights that have remained completely unlit for the past three weeks along the Willow Lane pedestrian path between Elm Court and North Station.",
        "Now that autumn evenings grow dark before 5:30 p.m., commuters, schoolchildren, and elderly residents are forced to walk along uneven paving stones in near-total darkness. Two neighbours nearly tripped over tree roots near the footbridge last Thursday, and several parents have stopped allowing teenagers to walk home from evening clubs. I kindly request that your maintenance crew inspect and replace the faulty lamps within the next week, and place reflective warning cones beside the uneven kerb until lighting is restored.",
        "Yours faithfully,\nDaniel Brooks"
    ),
    gtLetter(
        5, "Formal Letter", "Enquiring About an Evening Business Communication Course",
        "You would like to enrol in a short evening course in business communication at a local college. Write a letter to the Course Coordinator. In your letter:\n• explain your current work background and why you want to join\n• ask about course schedule, class size, and fees\n• enquire whether a certificate is awarded on completion.\n\nWrite at least 150 words.",
        "Dear Course Coordinator,",
        "I recently read about your ten-week Evening Business Communication programme on the college website and am keen to enrol for the upcoming autumn intake. I currently work as a junior project analyst and regularly present quarterly updates to international clients, so sharpening my concise report writing and presentation delivery would greatly support my career growth.",
        "Before submitting my registration form, could you please confirm which weekday evenings classes meet, the maximum number of participants per group, and whether printed course materials are included in the tuition fee? Additionally, my employer offers partial training reimbursement if a formal attendance or completion certificate is issued, so I would be grateful to know whether graduates receive accredited documentation.",
        "Yours faithfully,\nNadia Karim"
    ),
    gtLetter(
        6, "Semi-Formal Letter", "Reporting a Heating Problem to Your Landlord",
        "The central heating in your rented apartment has stopped working properly just as cold weather has arrived. Write a letter to your landlord. In your letter:\n• describe the exact issue with the heating system\n• explain how it is affecting your daily comfort\n• suggest convenient times for a technician to visit.\n\nWrite at least 150 words.",
        "Dear Mr Henderson,",
        "I hope you are well. I am writing to let you know about a problem that developed with the central heating in Flat 4B earlier this week. Although the boiler switches on, the living-room and bedroom radiators stay stone cold while the hallway radiator bangs loudly for several minutes.",
        "With overnight temperatures dropping close to freezing, the apartment has become very uncomfortable in the evenings, and I have had to rely on a small electric fan heater while working from home. Could you please arrange for a qualified heating engineer to inspect the system soon? I work remotely on Tuesdays and Thursdays, so any morning slot between 9:00 a.m. and 1:00 p.m. on those days would suit me perfectly.",
        "Kind regards,\nSamira Patel"
    ),
    gtLetter(
        7, "Semi-Formal Letter", "Requesting Two Weeks of Leave From Your Manager",
        "You would like to take two weeks of leave next month to attend your sister's wedding abroad. Write a letter to your line manager. In your letter:\n• specify the exact dates you wish to be away\n• explain the reason for the trip\n• describe how your ongoing tasks will be covered during your absence.\n\nWrite at least 150 words.",
        "Dear Claire,",
        "I am writing to formally request ten working days of annual leave from Monday 12 November through Friday 23 November, returning to the office on Monday 26 November. My younger sister is getting married overseas on 17 November, and as I am helping my parents host visiting relatives, my family would deeply appreciate my being there for both weeks.",
        "To ensure our team's November deliverables stay smoothly on schedule, I will finish drafting the Q4 client audit before I depart. I have already spoken with Ben in our unit, who kindly agreed to monitor urgent supplier emails and handle our weekly inventory upload while I am away. I will also prepare a clear handover checklist by 8 November.",
        "Best regards,\nTariq Hasan"
    ),
    gtLetter(
        8, "Semi-Formal Letter", "Asking a Neighbour About Late-Night Music Noise",
        "Your upstairs neighbour has recently started playing loud music late on weeknights, making it hard for you to sleep. Write a polite letter to your neighbour. In your letter:\n• introduce yourself warmly\n• explain how the late-night noise is affecting you\n• propose a friendly solution that works for both of you.\n\nWrite at least 150 words.",
        "Dear Neighbour,",
        "I hope you are settling smoothly into Flat 6! I am Liam from Flat 4 directly below you—we chatted briefly by the postboxes last month. I am dropping you a quick note regarding music playing through the ceiling after 11:00 p.m. on several weeknights recently.",
        "Because the wooden floorboards carry bass vibrations straight down into my bedroom, it has been quite tough to fall asleep before my 6:30 a.m. hospital shift. I completely understand wanting to unwind with great music after a long day, so I wondered if you might be willing to lower the bass or switch to headphones after 10:30 p.m. on Sunday through Thursday nights? Weekend evenings are no trouble at all. Thanks so much for understanding, and do knock anytime if you ever need a parcel signed for!",
        "Warm regards,\nLiam O'Connor"
    ),
    gtLetter(
        9, "Semi-Formal Letter", "Enquiring About a Forgotten Jacket at a Hotel",
        "You stayed at a seaside hotel last weekend and accidentally left your favourite jacket in your room's wardrobe. Write a letter to the Hotel Manager. In your letter:\n• give details of your stay and room number\n• describe the jacket clearly so staff can identify it\n• explain how you would like it returned and offer to cover postage.\n\nWrite at least 150 words.",
        "Dear Hotel Manager,",
        "Thank you and your team for such a relaxing weekend at the Harbour View Hotel from Friday 18 October to Sunday 20 October. I stayed in Room 214 under my surname, Sen, and unfortunately realised after unpacking at home that I had left my waterproof jacket hanging inside the wardrobe.",
        "It is a dark olive-green medium raincoat with brass snap buttons, a tartan inner lining, and a small zippered pocket on the left sleeve containing a spare pair of reading glasses. If your housekeeping staff have located it in lost property, could you kindly post it via tracked courier to 28 Maple Grove, Bristol BS6 4PQ? Please email me a payment link or invoice beforehand, as I am very happy to cover all packaging and courier charges immediately.",
        "Kind regards,\nAnanya Sen"
    ),
    gtLetter(
        10, "Semi-Formal Letter", "Suggesting Improvements to Your Local Sports Club",
        "You have been a member of a community sports club for two years and want to suggest a few improvements to the club manager. Write a letter to the manager. In your letter:\n• mention what you particularly enjoy about the club\n• describe two areas that need improvement\n• explain how these upgrades would benefit all members.\n\nWrite at least 150 words.",
        "Dear David,",
        "As a regular member of Cedarbank Sports Club for the past two years, I wanted to thank you and your coaches for keeping the swimming pool and morning fitness classes so welcoming and well organised.",
        "I am writing with two practical suggestions that could make busy weekday evenings even smoother. First, several changing-room lockers have broken latches, forcing members to carry gym bags onto the studio floor. Second, adding one extra 7:30 p.m. beginners' stretching class on Wednesdays would ease overcrowding in the popular Tuesday session. Fixing the lockers and expanding midweek recovery classes would noticeably improve safety and help newer members stay consistent through winter.",
        "Best regards,\nHannah Cole"
    ),
    gtLetter(
        11, "Informal Letter", "Inviting a Close Friend to Visit Your New City",
        "You recently moved to a new city for work and want to invite a close friend to visit you for a long weekend. Write a letter to your friend. In your letter:\n• describe your new apartment and neighbourhood\n• suggest places and activities you could enjoy together\n• ask which dates next month suit them best.\n\nWrite at least 150 words.",
        "Dear Sam,",
        "I hope life is treating you well! I have finally finished unpacking the last mountain of cardboard boxes in my new flat here in Bristol, and I would love for you to come up for a long weekend soon. My apartment is cosy and sunny, with a spare sofa bed and a brilliant corner bakery right downstairs that smells like cinnamon every morning.",
        "If you visit, we can walk along the harbourside markets, rent bikes along the riverside trail, and check out the vintage cinema two streets away. There is also a fantastic street-food night market on Fridays that you would adore. Let me know which weekend next month works best for your train tickets—I will meet you right at the station!",
        "Warmly,\nZara"
    ),
    gtLetter(
        12, "Informal Letter", "Thanking a Friend for Hosting You",
        "You recently stayed at your friend's house for a few days while attending a training workshop in their city. Write a letter to thank them. In your letter:\n• express appreciation for their hospitality\n• mention a favourite moment from your stay\n• invite them to stay at your place next time they travel.\n\nWrite at least 150 words.",
        "Dear Priya,",
        "I arrived home safely last night and wanted to write straight away to say a huge thank you for letting me stay at your house during my design workshop. Coming back to a warm home-cooked meal instead of an impersonal hotel room made the whole week feel like a genuine break.",
        "My absolute highlight was our Sunday morning walk around the botanical gardens followed by those cardamom pancakes you made—you really have to send me that recipe! Next time your work brings you anywhere near Manchester, my guest room is officially yours, and dinner at my favourite ramen place is on me.",
        "Lots of love,\nChloe"
    ),
    gtLetter(
        13, "Informal Letter", "Apologising for Missing a Friend's Birthday Dinner",
        "You were unable to attend a close friend's birthday dinner last weekend because of an unexpected work emergency. Write a letter to your friend. In your letter:\n• apologise sincerely for missing the celebration\n• explain what happened at short notice\n• suggest a special way to celebrate together soon.\n\nWrite at least 150 words.",
        "Dear Marcus,",
        "I am so terribly sorry for missing your birthday dinner on Saturday night! I had been looking forward to catching up with everyone all month and felt awful having to text you at the last minute.",
        "Unfortunately, our hospital's main scheduling server crashed late Saturday afternoon, and as the on-call analyst I had to stay in the office until nearly midnight helping restore Monday's clinic lists. I hope you still had an unforgettable night—and I have your gift wrapped and waiting on my shelf! Are you free this Friday evening so I can treat you to dinner at that Italian bistro you've been wanting to try?",
        "Best,\nOwen"
    ),
    gtLetter(
        14, "Informal Letter", "Advising a Friend Moving Abroad for the First Time",
        "A close friend has accepted a one-year job contract in another country and feels nervous about settling in. Write a letter to your friend. In your letter:\n• congratulate them warmly on the opportunity\n• share practical tips for settling into a new city\n• explain how you will stay in touch regularly.\n\nWrite at least 150 words.",
        "Dear Elena,",
        "Huge congratulations on landing the Melbourne placement—you worked so hard for this and totally deserve it! It is completely natural to feel butterflies before packing up your whole life for a year, though I promise the first few weeks fly by once you build small routines.",
        "When I moved abroad, joining a casual local running group and visiting the same neighbourhood café each morning helped me make genuine friends within a month. Also, pack a few comforting photos and your favourite spice jar so your flat feels like home on day one. Let's lock in a Sunday morning video coffee every fortnight so you can tell me every detail!",
        "Big hugs,\nNoah"
    ),
    gtLetter(
        15, "Informal Letter", "Asking a Friend to Borrow Camping Gear",
        "You are planning a weekend hiking trip with colleagues next month and want to ask a friend if you can borrow their tent and camping stove. Write a letter to your friend. In your letter:\n• explain where you are going and who is joining\n• specify which camping items you would like to borrow\n• reassure them how carefully you will look after and return the gear.\n\nWrite at least 150 words.",
        "Dear Ben,",
        "Hope you're having a great week! Three of my teammates from work are organising a two-night hiking trip in the Peak District from 8 to 10 November, and since I only camp once a year I thought I'd ask before buying brand-new kit.",
        "Would you happen to be using your two-person tent and compact gas stove that weekend? If they're sitting free in your cupboard, I would be hugely grateful to borrow them for the trip. I promise to brush off every speck of mud, dry the tent thoroughly indoors before packing it away, and drop everything back on Monday evening with a fresh bag of your favourite coffee beans!",
        "Cheers,\nKai"
    ),

    // ===== GENERAL TASK 2: 15 STANDARD ESSAYS =====
    gtEssay(
        16, "Opinion Essay", "Four-Day Working Week for Full-Time Employees",
        "Some companies now offer full-time staff a four-day working week with no reduction in pay. Do you think the benefits of this policy outweigh the drawbacks for workers and employers? Write at least 250 words.",
        "Trials of the four-day working week across Britain, Iceland, and New Zealand have sparked lively debate among workers and business owners. In my opinion, adopting a shorter workweek delivers substantial gains in wellbeing and focused productivity that outweigh operational hurdles.",
        "For employees, an extra weekday off transforms everyday life: errands, medical appointments, and childcare logistics can be handled calmly without eating into weekend rest. Lower burnout leads to fewer sick days and stronger staff loyalty, saving employers thousands in recruitment costs. Notably, many participating firms report steady or even higher output after cutting unfocused meetings.",
        "Admittedly, a four-day schedule is not seamless in every industry. Hospitals, emergency services, and seven-day retail stores cannot simply shut down on Fridays; they require staggered team rotas to maintain coverage. Yet intelligent shift scheduling solves continuity without forcing individuals into exhausting forty-hour weeks.",
        "Overall, when tailored thoughtfully by sector, the four-day workweek creates healthier families and more sustainable workplaces."
    ),
    gtEssay(
        17, "Discussion Essay", "Living in Apartments vs Detached Houses",
        "Some people prefer living in city-centre apartments, while others would rather live in detached houses in quiet suburbs. Discuss both views and give your own opinion. Write at least 250 words.",
        "Choosing between an urban flat and a suburban house is one of the biggest lifestyle decisions adults make. Both options suit different priorities, though well-designed apartments near public transit often offer superior day-to-day convenience.",
        "Apartment living appeals strongly to commuters and young professionals because offices, cafés, parks, and train stations sit within walking distance. Smaller floor plans also require far less heating energy and weekend maintenance than detached homes, freeing up hours for hobbies and social life.",
        "By contrast, families with young children or pets frequently favour suburban houses for their private gardens, extra storage space, and quieter streets. Having an outdoor yard where kids can play safely without sharing walls with neighbours offers genuine peace of mind.",
        "In my view, while suburban houses excel for large families, modern soundproofed apartments with shared green courtyards provide a greener, less stressful lifestyle for most working adults."
    ),
    gtEssay(
        18, "Problem-Solution", "Sedentary Office Lifestyles and Everyday Health",
        "Many office workers spend over eight hours a day sitting in front of screens, leading to rising back pain and health issues. What are the main causes of this habit, and what practical steps can individuals and employers take to encourage daily movement? Write at least 250 words.",
        "Desk-bound work has become the default routine for millions of adults, silently driving back strain, stiff joints, and cardiovascular risk. Reversing prolonged sitting demands small structural habits from both employers and staff.",
        "The problem stems largely from modern digital workflows and car-centric commuting. Workers drive to an office, attend back-to-back video calls without standing, and spend evenings unwinding on sofas because mental fatigue makes gym visits feel daunting.",
        "Fortunately, realistic interventions require minimal expense. Employers can install sit-stand desk converters, encourage ten-minute walking meetings for one-on-one catch-ups, and provide secure bicycle racks with shower lockers. Individually, setting hourly stretch reminders, taking stairs instead of lifts, and getting off the bus one stop early effortlessly accumulate thirty minutes of daily activity.",
        "By weaving movement gently into workdays rather than relying solely on intense evening workouts, societies can protect desk workers' long-term health."
    ),
    gtEssay(
        19, "Advantages-Disadvantages", "Shopping Online vs Supporting Local High-Street Shops",
        "More people now buy groceries, clothing, and household goods online rather than visiting local high-street shops. Do the advantages of online shopping outweigh the disadvantages for local communities? Write at least 250 words.",
        "E-commerce has reshaped household shopping habits with unmatched speed and variety. Although online ordering brings undeniable convenience to busy families, I believe losing vibrant local high streets carries social disadvantages that outweigh sheer shopping efficiency.",
        "Online platforms shine in price comparison, home delivery for elderly or mobility-impaired shoppers, and access to niche items unavailable in small towns. Parents juggling shifts save valuable weekend hours by ordering staples in minutes.",
        "However, when independent bookshops, bakeries, and hardware stores shut down, town centres lose gathering places where neighbours naturally interact and young people find their first part-time jobs. Furthermore, frequent individual parcel vans increase suburban traffic and cardboard packaging waste.",
        "Consequently, communities thrive best when consumers use e-commerce selectively while deliberately supporting local neighbourhood shops."
    ),
    gtEssay(
        20, "Two-Part Question", "Adults Learning Practical Skills Later in Life",
        "An increasing number of adults are enrolling in evening classes to learn practical hobbies such as cooking, pottery, or woodworking. Why are these classes becoming so popular, and what benefits do they bring? Write at least 250 words.",
        "Community workshops in carpentry, baking, and ceramics are experiencing waiting lists across many cities. This revival reflects a deep hunger for screen-free creativity and delivers rich psychological and social rewards.",
        "Two factors drive this surge. First, knowledge workers who spend forty hours weekly manipulating intangible spreadsheets crave the satisfaction of shaping real physical objects with their hands. Second, adults relocating to big cities often struggle to form friendships outside work; weekly classes offer relaxed, shared-purpose companionship.",
        "The benefits extend far beyond handmade mugs or sourdough loaves. Tactile hobbies lower stress hormones by anchoring attention in the present moment, build practical self-reliance around the home, and sustain local craft tutors and community halls.",
        "In short, adult craft classes counter digital exhaustion while weaving stronger, happier neighbourhood ties."
    ),
    gtEssay(
        21, "Opinion Essay", "Teaching Financial Literacy in High Schools",
        "Many young adults struggle with credit-card debt, budgeting, and tenancy contracts after leaving school. Should practical personal finance be a mandatory subject in secondary schools? Write at least 250 words.",
        "Countless school leavers can solve quadratic equations yet feel bewildered by tax deductions, compound interest, or apartment leases. I completely agree that practical financial literacy should be a compulsory part of every secondary curriculum.",
        "Teaching eighteen-year-olds how emergency savings, student loan interest, and credit scores operate prevents costly mistakes during their very first years of independence. Even one hour per week across final high-school years equips teenagers to compare phone contracts, spot online scams, and live within a monthly budget.",
        "Some educators argue that parents should teach money habits at home. Yet many parents themselves lack formal financial guidance, meaning leaving money skills solely to households widens inequality between privileged and lower-income youths.",
        "Making practical finance mandatory in schools is a modest investment that safeguards young citizens' lifelong stability."
    ),
    gtEssay(
        22, "Discussion Essay", "Staying in One Career vs Changing Professions",
        "Some people believe it is best to build a lifelong career within a single profession, while others think changing careers several times leads to greater fulfilment. Discuss both views and give your own opinion. Write at least 250 words.",
        "Whereas previous generations often worked for one employer until retirement, today's professionals frequently pivot across industries. Both paths hold real merit, though embracing thoughtful career pivots generally creates greater resilience in a fast-changing economy.",
        "Staying within a single craft—such as civil engineering or nursing—rewards deep technical mastery, trusted professional reputations, and predictable salary progression. Specialists accumulate tacit intuition that newcomers cannot replicate quickly.",
        "On the other hand, switching fields prevents mid-career stagnation and transfers fresh perspectives across sectors; a former teacher moving into educational software design, for instance, understands classroom realities intuitively. Moreover, technological disruption makes adaptability essential.",
        "In my judgement, building deep foundational skills in one field early on while staying open to strategic pivots later offers the strongest balance of mastery and fulfilment."
    ),
    gtEssay(
        23, "Problem-Solution", "Reducing Household Food Waste",
        "A large proportion of edible food purchased by households ends up in rubbish bins every week. Why do families waste so much food, and how can this habit be reduced? Write at least 250 words.",
        "Throwing away perfectly edible groceries drains household budgets and generates needless landfill methane. Understanding everyday kitchen habits points to simple, zero-cost ways families can cut waste dramatically.",
        "Most domestic waste arises from impulse bulk shopping and confusion over date labels. Supermarket multi-buy promotions tempt shoppers into buying oversized bags of salad or fruit that spoil midweek, while many consumers discard safe yoghurt or bread immediately on a 'best before' quality date rather than a 'use by' safety date.",
        "Practical routines can halve kitchen waste quickly. Writing a five-minute weekly meal list before shopping, storing perishable produce visibly at eye level in the fridge, and freezing surplus bread or herbs preserve both flavour and money. Supermarkets can also help by selling loose vegetables and clarifying date labels clearly.",
        "Small changes in meal planning and date awareness allow families to save money while protecting the environment."
    ),
    gtEssay(
        24, "Advantages-Disadvantages", "Working Remotely From Home Full-Time",
        "Many companies now allow employees to work from home five days a week. Do the advantages of full-time remote work outweigh the disadvantages? Write at least 250 words.",
        "Full-time remote work shifted rapidly from rare perk to mainstream practice. While eliminating daily commutes offers huge personal freedom, I believe working remotely five days a week introduces social and mentoring drawbacks that slightly outweigh its benefits compared with a hybrid balance.",
        "Skipping crowded trains saves employees up to ten hours weekly, reduces transport expenses, and enables parents or carers to manage school runs calmly. Workers can also relocate to more affordable towns without sacrificing career opportunities.",
        "Yet working entirely alone day after day quietly erodes informal mentorship and team trust. Junior recruits often struggle to ask quick questions over formal video calls, and blurring bedroom and office spaces makes switching off after 6:00 p.m. difficult.",
        "For these reasons, a hybrid model—pairing two collaborative office days with three focused home days—captures the best of both worlds."
    ),
    gtEssay(
        25, "Two-Part Question", "Volunteering in Local Communities",
        "Community volunteering rates among working-age adults have declined in several countries. Why are fewer people volunteering regularly, and how can local charities encourage greater participation? Write at least 250 words.",
        "Local sports clubs, food pantries, and repair cafés depend heavily on everyday volunteers, yet recruiting consistent helpers has grown harder in recent years. Addressing time poverty through flexible micro-volunteering can revive community spirit.",
        "The primary barrier is sheer schedule pressure. Dual-income households juggling long commutes, rising living costs, and caregiving responsibilities rarely feel able to commit to rigid weekly six-hour shifts every Saturday morning.",
        "Charities can widen participation dramatically by redesigning roles into short, flexible blocks—such as one two-hour shift per month or remote skills-based help with websites and bookkeeping. Employers can also partner with local groups by granting staff two paid volunteer days annually.",
        "When community organisations adapt to modern work schedules, busy residents remain eager to contribute."
    ),
    gtEssay(
        26, "Opinion Essay", "Public Parks vs Commercial Shopping Centres",
        "When cities redevelop unused land, some argue priority should go to free public parks and sports fields rather than new shopping malls. To what extent do you agree or disagree? Write at least 250 words.",
        "Scarce urban land always sparks fierce competition between commercial developers and community advocates. I strongly agree that municipalities should prioritise accessible public green spaces over additional shopping centres.",
        "Free parks welcome every resident regardless of income—offering children safe playgrounds, joggers shaded paths, and isolated seniors peaceful benches where nobody is pressured to spend money. Green spaces also cool hot summer streets and absorb stormwater runoff far better than concrete car parks.",
        "While retail hubs generate sales tax and retail jobs, e-commerce has left many existing malls half empty already. Revitalising vacant high-street units meets shopping demand without paving over rare urban greenery.",
        "In short, investing public land in parks pays lasting dividends in physical health, social equality, and urban climate resilience."
    ),
    gtEssay(
        27, "Discussion Essay", "Travelling Abroad vs Exploring Your Own Country",
        "Some people think holidays are most rewarding when travelling abroad to experience foreign cultures, whereas others believe exploring one's own country is just as valuable. Discuss both views and give your own opinion. Write at least 250 words.",
        "Holidaymakers often debate whether international flights or domestic getaways offer richer memories. Both styles of travel bring distinct joys, and balancing occasional overseas trips with deeper local exploration makes the most sense.",
        "Visiting foreign countries stretches perspectives by immersing travellers in unfamiliar languages, architecture, and cuisines—fostering empathy and adaptability that stay with people long after unpacking.",
        "Equally, domestic travel is frequently underestimated. National parks, coastal towns, and historic villages just a train ride away cost a fraction of long-haul flights, generate far lower carbon emissions, and inject vital tourism income into local communities without jet lag.",
        "Personally, I enjoy exploring regional landscapes several times a year while saving international trips for longer, slower stays."
    ),
    gtEssay(
        28, "Problem-Solution", "Children Spending Less Time Playing Outdoors",
        "Children today spend far less time playing outdoors than previous generations did. What are the main reasons for this decline, and how can parents and neighbourhoods encourage more outdoor play? Write at least 250 words.",
        "Unstructured outdoor play—once the hallmark of childhood afternoons—has steadily given way to indoor screens and tightly scheduled clubs. Reversing this trend requires safer neighbourhood design alongside calmer family routines.",
        "Two realities keep children indoors. Busy residential streets packed with parked SUVs and fast commuter traffic leave parents understandably anxious about letting youngsters cycle or roam unsupervised. Meanwhile, algorithm-driven video games and streaming apps provide effortless indoor entertainment.",
        "Communities can restore safe play by creating traffic-calmed 'school streets', maintaining well-lit neighbourhood playgrounds, and organising weekend park playgroups. At home, parents can set simple device-free afternoon windows and join children for casual evening walks or backyard games.",
        "Combining safer streets with intentional family habits helps children rediscover the joy and resilience of outdoor play."
    ),
    gtEssay(
        29, "Advantages-Disadvantages", "Keeping Pets in Urban Apartments",
        "More city apartment dwellers are adopting dogs and cats for companionship. Do the advantages of owning pets in apartments outweigh the disadvantages? Write at least 250 words.",
        "Pet adoption has blossomed in high-rise apartment buildings worldwide, transforming how urban residents experience home life. Provided owners select suitable breeds and plan daily exercise, I believe the emotional and health benefits of apartment pets outweigh the practical challenges.",
        "Companionship from a cat or dog substantially eases urban loneliness, lowers daily blood pressure, and nudges dog owners outdoors for brisk morning and evening walks—often sparking warm friendships with fellow park regulars.",
        "Admittedly, cramped flats without nearby green spaces can stress energetic working dog breeds, while barking or pet allergies occasionally create friction with neighbours. Responsible owners overcome these issues through pet-friendly lease rules, daily walks, and matching animals' energy levels to apartment living.",
        "Overall, thoughtful pet ownership enriches urban life deeply for both residents and rescued animals."
    ),
    gtEssay(
        30, "Two-Part Question", "Making Public Transport Free for All Residents",
        "A few cities around the world have made local buses and trams completely free for all passengers. Why are cities experimenting with fare-free transit, and is this a realistic policy for most urban areas? Write at least 250 words.",
        "Fare-free public transport—pioneered in Luxembourg and Tallinn—has captured the imagination of commuters tired of rising ticket prices. While the environmental and social goals are admirable, completely free transit is only realistic where municipalities can first fund frequent, reliable service.",
        "Cities experiment with eliminating fares primarily to relieve household cost-of-living pressures, simplify boarding without ticket machines, and coax private drivers out of congested commuter traffic.",
        "However, transit surveys show most car drivers refuse buses not because of two-pound fares, but because routes are infrequent, crowded, or unreliable. Eliminating ticket revenue in cash-strapped cities can starve budgets needed for new electric buses and wider routes. Offering free travel specifically to students, seniors, and low-income commuters while keeping modest, capped fares for standard riders often delivers stronger network quality.",
        "Ultimately, fare-free transit shines in wealthy compact cities, whereas most municipalities achieve greener results by prioritising frequent service alongside targeted fare discounts."
    )
)
