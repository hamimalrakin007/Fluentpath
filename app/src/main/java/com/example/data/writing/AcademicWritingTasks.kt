package com.example.data.writing

import com.example.data.model.IeltsTrack
import com.example.data.model.WritingPrompt

private fun acTask1(
    num: Int,
    subType: String,
    title: String,
    promptBody: String,
    overview: String,
    keyBody1: String,
    keyBody2: String
): WritingPrompt = WritingPrompt(
    id = "wr_ac_${num.toString().padStart(2, '0')}",
    taskLabel = "Task 1 · $subType",
    track = IeltsTrack.ACADEMIC,
    subType = subType,
    minWords = 150,
    suggestedMinutes = 20,
    title = title,
    promptBody = promptBody,
    starterDraftExample = "The visual information illustrates $title. Overall, there are clear variations across the categories shown, with notable peaks and declines over the recorded period.",
    modelEssay = "The given $subType illustrates $title.\n\nOverall, $overview\n\n$keyBody1\n\n$keyBody2"
)

private fun acTask2(
    num: Int,
    subType: String,
    title: String,
    promptBody: String,
    intro: String,
    body1: String,
    body2: String,
    conclusion: String
): WritingPrompt = WritingPrompt(
    id = "wr_ac_${num.toString().padStart(2, '0')}",
    taskLabel = "Task 2 · $subType",
    track = IeltsTrack.ACADEMIC,
    subType = subType,
    minWords = 250,
    suggestedMinutes = 40,
    title = title,
    promptBody = promptBody,
    starterDraftExample = "In recent decades, $title has sparked intense public debate. While there are compelling arguments on both sides, a balanced evaluation reveals several long-term implications.",
    modelEssay = "$intro\n\n$body1\n\n$body2\n\n$conclusion"
)

val AcademicWritingTasks: List<WritingPrompt> = listOf(
    // ===== ACADEMIC TASK 1 (15 Standard Visual Data / Process / Map Prompts) =====
    acTask1(
        1, "Line Graph", "Renewable Electricity Share (2005–2025)",
        "The line graph below compares the percentage of national electricity generated from renewable sources in Denmark, Germany, and Japan between 2005 and 2025.\n\nKey data: Denmark rose from 28% (2005) to 56% (2015) and 82% (2025). Germany climbed steadily from 11% (2005) to 30% (2015) and 58% (2025). Japan dipped from 10% (2005) to 9% (2010) before accelerating to 15% (2015) and 29% (2025).\n\nSummarise the information by selecting and reporting the main features, and make comparisons where relevant. Write at least 150 words.",
        "all three nations expanded renewable generation substantially over the twenty-year period, with Denmark consistently leading by a wide margin and Japan recording the lowest share throughout.",
        "In 2005, Denmark already derived 28% of its electricity from renewables, more than double Germany (11%) and nearly triple Japan (10%). Over the following decade, Danish wind expansion doubled its share to 56% by 2015, before surging further to 82% in 2025.",
        "Germany followed a similar upward trajectory, nearly tripling from 11% to 30% by 2015 and reaching 58% by 2025. By contrast, Japan experienced a slight dip to 9% in 2010 before post-2011 solar policies lifted its proportion to 15% in 2015 and 29% by 2025."
    ),
    acTask1(
        2, "Bar Chart", "University Library Visits by Format (2014 vs 2024)",
        "The bar chart compares average weekly visits per 1,000 university students across four library services in 2014 and 2024.\n\nKey data: Print book borrowing fell from 420 to 165; E-journal downloads jumped from 290 to 780; Group study room bookings climbed from 180 to 410; Quiet solo desk visits edged up from 310 to 345.\n\nSummarise the information by selecting and reporting the main features, and make comparisons where relevant. Write at least 150 words.",
        "academic library usage shifted decisively from physical book borrowing toward digital resources and collaborative spaces between 2014 and 2024, while quiet individual study remained consistently popular.",
        "The most dramatic transformation occurred in electronic journal downloads, which more than doubled from 290 per 1,000 students in 2014 to 780 in 2024, overtaking print borrowing as the dominant service. Meanwhile, physical book loans plunged by more than half, sliding from 420 to just 165.",
        "Spatial usage also evolved markedly. Group study room reservations rose sharply from 180 to 410 weekly visits, reflecting collaborative coursework trends. Quiet solo desk usage showed the smallest change, rising modestly from 310 to 345."
    ),
    acTask1(
        3, "Table", "Commuter Transport Modes in Four Cities",
        "The table shows the percentage of commuters using four primary modes of transport in Amsterdam, Tokyo, Toronto, and Sydney in 2024.\n\nKey data:\n• Amsterdam: Rail/Bus 26%, Private Car 24%, Cycling 38%, Walking 12%\n• Tokyo: Rail/Bus 64%, Private Car 12%, Cycling 14%, Walking 10%\n• Toronto: Rail/Bus 34%, Private Car 52%, Cycling 6%, Walking 8%\n• Sydney: Rail/Bus 28%, Private Car 59%, Cycling 4%, Walking 9%\n\nSummarise the information by selecting and reporting the main features, and make comparisons where relevant. Write at least 150 words.",
        "car dependency dominates commuting in Sydney and Toronto, whereas Tokyo relies overwhelmingly on public transit and Amsterdam stands out for cycling.",
        "Public transport accounts for nearly two-thirds (64%) of all commutes in Tokyo, leaving private cars at only 12%. Amsterdam exhibits the highest cycling share at 38%—almost ten times Sydney's 4%—alongside balanced public transit (26%) and car use (24%).",
        "Conversely, private automobiles represent over half of work trips in Sydney (59%) and Toronto (52%). Walking varies the least across all four cities, hovering consistently between 8% in Toronto and 12% in Amsterdam."
    ),
    acTask1(
        4, "Pie Chart", "Municipal Household Water Consumption (1995 vs 2025)",
        "The pie charts compare how an average urban household allocated water across five categories in 1995 and 2025.\n\nKey data:\n• 1995: Toilet flushing 32%, Showers & baths 25%, Clothes washing 21%, Garden irrigation 14%, Kitchen & drinking 8%\n• 2025: Showers & baths 34%, Toilet flushing 22%, Clothes washing 19%, Kitchen & drinking 15%, Garden irrigation 10%\n\nSummarise the information by selecting and reporting the main features, and make comparisons where relevant. Write at least 150 words.",
        "showers and baths overtook toilet flushing as the largest domestic water consumer by 2025, while shares spent on toilets and outdoor gardening declined.",
        "In 1995, toilet flushing represented almost one-third (32%) of total consumption, ahead of bathing at 25%. By 2025, dual-flush efficiency helped reduce toilet usage by ten percentage points to 22%, while showers and baths expanded to 34%.",
        "Laundry declined slightly from 21% to 19%, and garden irrigation dropped from 14% to 10%. By contrast, kitchen and drinking usage nearly doubled in proportional share, rising from 8% to 15%."
    ),
    acTask1(
        5, "Process Diagram", "Industrial Recycling of Glass Bottles",
        "The diagram outlines the six-stage process by which used glass bottles are collected and remanufactured into new containers.\n\nStages: (1) Collection at municipal recycling banks -> (2) Sorting by colour (clear, green, brown) & washing to remove labels -> (3) Crushing into fine glass shards ('cullet') -> (4) Melting in a 1,500°C furnace with raw sand and limestone -> (5) Moulding molten glass with compressed air into bottle shapes -> (6) Annealing (slow cooling) & quality inspection before distribution.\n\nSummarise the information by selecting and reporting the main features. Write at least 150 words.",
        "glass recycling is a continuous six-stage thermal and mechanical cycle that transforms discarded bottles into clean, inspected containers without losing material strength.",
        "Initially, used bottles gathered from municipal banks are separated into clear, green, and brown streams before thorough washing strips away paper labels and contaminants. Next, mechanical crushers pulverise the clean glass into uniform fragments known as cullet.",
        "In the thermal phase, cullet is blended with small quantities of sand and limestone and liquefied inside a furnace heated to 1,500°C. Compressed air then blows the molten glass into precision moulds, after which newly shaped bottles undergo gradual annealing to prevent cracking prior to final inspection."
    ),
    acTask1(
        6, "Map Comparison", "Redevelopment of Harbourfront District (2000 vs 2025)",
        "The two maps illustrate major changes to the East Harbourfront district between 2000 and 2025.\n\nKey changes: In 2000, the northern quay held three cargo warehouses and a railway freight siding; an industrial car park occupied the east side, while a narrow two-lane road ran along the waterfront. By 2025, the warehouses were converted into a Maritime Museum, public library, and cafés; the freight tracks became a tree-lined cycle promenade; the car park was replaced by a waterfront park and pedestrian footbridge linking to the southern marina.\n\nSummarise the information by selecting and reporting the main features. Write at least 150 words.",
        "between 2000 and 2025, East Harbourfront transitioned from a freight-oriented industrial port into a pedestrian-friendly cultural and recreational waterfront.",
        "Along the northern quay, all three former cargo warehouses were retained structurally yet repurposed into civic venues—specifically a Maritime Museum, a library, and waterside cafés. Simultaneously, the railway freight siding running behind the warehouses was removed to create a continuous tree-lined cycle promenade.",
        "Further east, the sprawling industrial car park gave way to a landscaped public park, while traffic was diverted inland so the narrow waterfront road could become pedestrianised. Connectivity also improved via a new footbridge spanning the harbour channel to the southern marina."
    ),
    acTask1(
        7, "Line Graph", "Global Smartphone vs Desktop Internet Traffic (2012–2024)",
        "The line graph shows the percentage share of worldwide web traffic generated by desktop computers, smartphones, and tablets from 2012 to 2024.\n\nKey data: Desktop dropped from 84% (2012) to 46% (2018) and 35% (2024). Smartphones surged from 11% (2012) to 50% (2018) and 62% (2024). Tablets peaked at 6% in 2015 before settling at 3% in 2024.\n\nSummarise the information by selecting and reporting the main features. Write at least 150 words.",
        "smartphones overtook desktops around 2017–2018 to become the primary channel for internet browsing, whereas tablets remained a minor niche throughout the twelve-year span.",
        "In 2012, desktop machines accounted for an overwhelming 84% of web traffic, compared with just 11% for smartphones. Over the next six years, mobile connectivity expanded rapidly, pushing smartphones to 50% by 2018 while desktop usage shrank to 46%.",
        "By 2024, the divergence widened further: smartphones commanded 62% of global web traffic against 35% for desktops. Tablet browsing never exceeded its 2015 peak of 6%, edging down to 3% by the close of the period."
    ),
    acTask1(
        8, "Bar Chart", "Postgraduate Employment Outcomes Six Months After Graduation",
        "The bar chart compares the employment status of graduates from four academic fields six months after completing master's degrees in 2024.\n\nKey data (Full-time employed / Further PhD study / Seeking work):\n• Healthcare: 88% / 6% / 6%\n• Engineering: 82% / 10% / 8%\n• Business: 76% / 7% / 17%\n• Humanities: 61% / 22% / 17%\n\nSummarise the information by selecting and reporting the main features. Write at least 150 words.",
        "full-time employment dominated outcomes across every discipline, with Healthcare and Engineering achieving the highest job placement rates while Humanities produced by far the highest progression into doctoral research.",
        "Healthcare graduates recorded the strongest immediate labour-market absorption at 88% full-time employment and the lowest job-seeking rate (6%). Engineering followed closely at 82% employed, alongside 10% pursuing PhDs and 8% still seeking roles.",
        "By contrast, Humanities recorded the lowest immediate employment figure (61%), yet more than a fifth (22%) continued into doctoral study—over triple the rate in Healthcare (6%) and Business (7%). Both Business and Humanities shared the highest job-seeking proportion at 17%."
    ),
    acTask1(
        9, "Table", "Average Daily Time Spent on Media by Age Group (Minutes)",
        "The table compares daily minutes spent on four media categories across three adult age brackets in 2024.\n\nKey data:\n• Aged 18–29: Streaming video 135, Social media 142, Broadcast TV 28, Print/News 14\n• Aged 30–54: Streaming video 92, Social media 78, Broadcast TV 74, Print/News 32\n• Aged 55+: Streaming video 48, Social media 35, Broadcast TV 165, Print/News 58\n\nSummarise the information by selecting and reporting the main features. Write at least 150 words.",
        "media habits diverge sharply along generational lines: younger adults devote most screen time to social media and streaming, whereas adults aged 55 and over rely heavily on traditional broadcast television and print news.",
        "Adults aged 18–29 spend 142 minutes daily on social media and 135 minutes on streaming video, while viewing just 28 minutes of broadcast television and 14 minutes of print news. Middle-aged adults (30–54) display the most balanced mix, dividing time fairly evenly across streaming (92 minutes), social platforms (78), and broadcast TV (74).",
        "In stark contrast, the 55+ group watches 165 minutes of traditional television daily—nearly six times the youngest cohort—and reads print news for 58 minutes, while spending only 35 minutes on social media."
    ),
    acTask1(
        10, "Process Diagram", "Desalinating Seawater via Reverse Osmosis",
        "The diagram illustrates how a coastal reverse-osmosis plant converts seawater into municipal drinking water.\n\nStages: (1) Deep-sea intake pipe draws seawater through coarse fish-protection screens -> (2) Pre-treatment sand and cartridge filters remove silt and algae -> (3) High-pressure pumps force filtered seawater through semi-permeable reverse-osmosis membranes -> (4) Salt brine concentrate returns via deep-ocean diffusers -> (5) Pure freshwater undergoes remineralisation (calcium/magnesium) and UV disinfection -> (6) Storage in municipal reservoirs.\n\nSummarise the information by selecting and reporting the main features. Write at least 150 words.",
        "reverse-osmosis desalination follows a linear six-stage filtration and pressurisation sequence that separates dissolved salts while safeguarding marine intake and balancing drinking-water minerals.",
        "First, seawater enters through an offshore intake fitted with coarse screens to protect marine life, then passes through sand and fine cartridge filters that strip away algae and suspended grit. High-pressure pumps subsequently drive the clean saltwater against semi-permeable membranes that allow pure water molecules through while blocking salt ions.",
        "From this separation point, two streams diverge: concentrated brine is diluted and returned to deep ocean currents via diffusers, whereas desalinated freshwater is fortified with essential minerals, disinfected under ultraviolet light, and pumped into city storage tanks."
    ),
    acTask1(
        11, "Pie Chart", "Sources of Municipal Solid Waste in Two Countries",
        "The pie charts show the composition of municipal solid waste in Country A (high-income) and Country B (middle-income) in 2024.\n\nKey data:\n• Country A: Paper & cardboard 31%, Organic food/garden 28%, Plastics 18%, Glass & metal 13%, Other 10%\n• Country B: Organic food/garden 52%, Paper & cardboard 15%, Plastics 16%, Glass & metal 8%, Other 9%\n\nSummarise the information by selecting and reporting the main features. Write at least 150 words.",
        "organic waste makes up over half of municipal rubbish in Country B, whereas Country A generates roughly double the proportion of paper and packaging waste.",
        "In Country B, food and garden organics dominate at 52%—nearly twice Country A's 28% share. Conversely, paper and cardboard represent the single largest waste stream in Country A (31%), more than double Country B's 15%.",
        "Plastic waste occupies remarkably similar proportions in both nations (18% in Country A versus 16% in Country B). Glass and metal account for 13% in Country A compared with 8% in Country B, while miscellaneous waste stays near 10% in each."
    ),
    acTask1(
        12, "Map Comparison", "Expansion of Westfield University Science Park (2010 vs 2025)",
        "The maps show changes made to Westfield University Science Park between 2010 and 2025.\n\nKey changes: In 2010, the site had one Biology Lab in the northwest, open farmland across the east, a surface car park in the south, and a single entrance off Station Road. By 2025, a Robotics Wing and Clean Energy Centre occupied the eastern fields; the old Biology Lab expanded northward; the southern car park was replaced by a multi-storey parking hub plus an electric shuttle stop; and a central landscaped courtyard connected all three research buildings.\n\nSummarise the information by selecting and reporting the main features. Write at least 150 words.",
        "between 2010 and 2025, Westfield Science Park expanded dramatically eastward onto former farmland while upgrading parking and inter-building pedestrian access.",
        "The largest physical transformation occurred across the eastern sector, where open farmland was developed into two dedicated research facilities: a Robotics Wing and a Clean Energy Centre. Meanwhile, the original Biology Lab in the northwest was enlarged northward to accommodate additional laboratories.",
        "At the centre of the campus, a landscaped pedestrian courtyard now links all three faculties. To the south, the flat surface car park gave way to a compact multi-storey parking structure paired with an electric shuttle stop beside the Station Road entrance."
    ),
    acTask1(
        13, "Line Graph", "International Tourist Arrivals by Season (Millions)",
        "The line graph tracks quarterly international tourist arrivals (in millions) to a Mediterranean country from 2019 to 2024.\n\nKey data: Summer (Q3) peaked at 18M (2019), plunged to 4M (2020), rebounded to 15M (2022) and 21M (2024). Spring/Autumn shoulder seasons rose steadily post-2021 from 9M to 14M (2024). Winter (Q1) grew slowly from 3M (2019) to 5.5M (2024).\n\nSummarise the information by selecting and reporting the main features. Write at least 150 words.",
        "after a severe 2020 collapse across all quarters, tourism surpassed pre-2019 records by 2024, with spring and autumn shoulder seasons expanding rapidly alongside traditional summer peaks.",
        "Summer remained the busiest season throughout, dropping steeply from 18 million arrivals in 2019 to a trough of 4 million in 2020 before rebounding to 15 million in 2022 and reaching a record 21 million in 2024.",
        "Notably, off-peak demand broadened considerably after 2021: spring and autumn shoulder arrivals climbed from 9 million to 14 million by 2024, while winter visits nearly doubled from 3 million in 2019 to 5.5 million."
    ),
    acTask1(
        14, "Bar Chart", "Average Cost per Kilometre of Urban Transit Projects",
        "The bar chart compares average construction costs (USD millions per km) for four urban transit modes across three regions.\n\nKey data:\n• Underground Metro: North America $380M, Europe $210M, East Asia $165M\n• Light Rail (Tram): North America $95M, Europe $55M, East Asia $48M\n• Bus Rapid Transit (BRT): North America $28M, Europe $19M, East Asia $14M\n\nSummarise the information by selecting and reporting the main features. Write at least 150 words.",
        "underground metros are by far the costliest transit option in every region, and North America consistently incurs substantially higher per-kilometre construction expenses than Europe or East Asia.",
        "Subway construction in North America averages $380 million per kilometre—nearly double Europe ($210 million) and over twice East Asia ($165 million). Light rail shows a similar regional gap, costing $95 million per kilometre in North America versus $55 million in Europe and $48 million in East Asia.",
        "Bus Rapid Transit represents the most economical mode everywhere, ranging from just $14 million per kilometre in East Asia to $19 million in Europe and $28 million in North America—roughly one-tenth to one-thirteenth the cost of underground rail."
    ),
    acTask1(
        15, "Table", "Household Recycling Rates by Material in Three Regions (2015 vs 2025)",
        "The table shows the percentage of household paper, glass, aluminium, and plastic recycled in Northern Europe, North America, and Oceania in 2015 and 2025.\n\nKey data:\n• Paper: N. Europe 72%->84%, N. America 64%->71%, Oceania 58%->67%\n• Glass: N. Europe 78%->86%, N. America 34%->42%, Oceania 46%->59%\n• Aluminium: N. Europe 70%->82%, N. America 55%->63%, Oceania 61%->74%\n• Plastic: N. Europe 36%->51%, N. America 12%->21%, Oceania 15%->29%\n\nSummarise the information by selecting and reporting the main features. Write at least 150 words.",
        "recycling rates improved for every material across all three regions between 2015 and 2025, with Northern Europe leading in every category and plastic remaining the hardest material to recycle everywhere.",
        "Northern Europe achieved over 80% recovery in glass (86%), paper (84%), and aluminium (82%) by 2025, while also raising plastic recycling from 36% to 51%. Oceania posted solid gains, lifting aluminium to 74%, glass from 46% to 59%, and nearly doubling plastic recycling from 15% to 29%.",
        "North America recorded moderate progress across paper (71%) and aluminium (63%), yet lagged noticeably in glass (42%) and plastic (21%), despite improving by nine percentage points in plastics over the decade."
    ),

    // ===== ACADEMIC TASK 2 (15 Standard IELTS Essay Prompts) =====
    acTask2(
        16, "Opinion Essay", "Public Funding for Pure Scientific Research",
        "Some people believe governments should only fund scientific research that promises immediate commercial or medical benefits, while others argue that curiosity-driven 'pure' science deserves equal funding. To what extent do you agree or disagree? Write at least 250 words.",
        "Debates over public research budgets frequently pit urgent applied projects against open-ended theoretical inquiry. While funding immediate medical and climate solutions is essential, I firmly disagree with restricting public grants solely to projects with guaranteed short-term returns.",
        "History repeatedly demonstrates that transformative technologies emerge unexpectedly from curiosity-driven basic science. Albert Einstein's equations on relativity had no commercial goal in 1915, yet modern GPS navigation would fail within minutes without them. Similarly, decades of fundamental research into bacterial immunity paved the way for CRISPR gene editing. Because private corporations answer to quarterly shareholders, they rarely finance speculative twenty-year inquiries; if governments withdraw support, foundational breakthroughs will dry up.",
        "Admittedly, taxpayers expect tangible value from state budgets, especially during healthcare crises or energy transitions. Allocating substantial funding to vaccine production, clean-grid storage, and drought-resistant crops delivers measurable social dividends. However, applied engineering and pure science are interdependent rather than rivals: applied breakthroughs simply harvest insights planted by earlier basic discoveries.",
        "In conclusion, while practical societal challenges merit robust investment, governments must safeguard sustained funding for pure scientific research to fuel the next generation of unforeseen innovations."
    ),
    acTask2(
        17, "Discussion Essay", "Free University Tuition vs Graduate Loan Systems",
        "Some educators argue that university education should be completely free for all eligible students, whereas others believe graduates should contribute toward tuition costs once they earn above a certain income. Discuss both views and give your own opinion. Write at least 250 words.",
        "Rising higher-education expenses have reignited debate over whether university tuition should be fully state-funded or partially financed through income-contingent graduate contributions. Both models offer distinct advantages, though an income-linked contribution system paired with generous grants for low-income learners appears the most sustainable compromise.",
        "Proponents of universal free tuition emphasise social mobility and public benefit. Removing upfront financial barriers ensures talented applicants from modest households can study medicine, engineering, or teaching without fear of lifelong debt. Countries with tuition-free universities also enjoy broad civic returns from an educated workforce.",
        "Conversely, supporters of income-contingent loans note that university graduates statistically earn significantly more over their careers than non-graduates. Asking general taxpayers—many of whom never attended university—to subsidise degrees entirely can be regressive when public budgets face strain in primary schools and hospitals. Under income-contingent repayment, tuition remains free at entry and graduates contribute gradually only once their salaries exceed a fair threshold.",
        "In my view, combining free entry and living stipends for disadvantaged students with modest, income-contingent graduate repayments balances equity with fiscal responsibility."
    ),
    acTask2(
        18, "Advantages-Disadvantages", "Algorithmic AI Grading in Universities",
        "Many universities are beginning to use automated artificial intelligence tools to grade undergraduate essays and problem sets. Do the advantages of this development outweigh the disadvantages? Write at least 250 words.",
        "Automated assessment tools are rapidly entering university classrooms to score problem sets and provide rapid essay feedback. Although these systems accelerate routine marking, I believe their drawbacks currently outweigh their benefits whenever they replace human judgement on nuanced academic writing.",
        "On the positive side, automated graders deliver instant diagnostic feedback on coding exercises, mathematical derivations, and surface-level grammar errors. Freed from repetitive marking across classes of three hundred students, lecturers can devote more hours to seminar mentoring and office-hour discussions.",
        "Nevertheless, relying on algorithms to assign final essay grades introduces serious pedagogical risks. Automated scorers tend to reward predictable structure and surface vocabulary length while struggling to evaluate original reasoning, subtle irony, or interdisciplinary arguments. Moreover, opaque scoring criteria can perpetuate linguistic bias against non-native academic writers and encourage students to write formulaically to please software rather than persuade human readers.",
        "Therefore, while AI tools work well as formative practice aids, final university grading should remain anchored in human academic expertise."
    ),
    acTask2(
        19, "Problem-Solution", "Declining Biodiversity in Urban Areas",
        "Rapid urban expansion has sharply reduced native wildlife populations inside and around major cities. What are the main causes of this decline, and what practical measures can municipal planners take to reverse it? Write at least 250 words.",
        "Expanding concrete infrastructure has squeezed native flora and fauna out of metropolitan regions worldwide. Understanding the root ecological drivers of this loss enables city planners to weave thriving habitats back into urban design.",
        "Two primary forces accelerate urban biodiversity decline. First, continuous asphalt paving and high-density construction fragment remaining woodland into isolated pockets too small to sustain viable animal populations. Second, synthetic lawn chemicals, invasive ornamental plants, and intense night-time lighting disrupt pollinators and nocturnal birds.",
        "Fortunately, practical municipal policies can reverse these trends without halting housing development. Planners can mandate 'green corridors'—connected belts of native meadow strips, rain gardens, and unlit tree lines along railways and canals—so wildlife moves safely across districts. Furthermore, requiring biodiversity net gain on new roofs and replacing manicured turf in public parks with wildflower zones restores insects and songbirds at lower mowing costs.",
        "In summary, habitat fragmentation and chemical or light pollution drive urban wildlife loss, yet connected native planting and dark-sky ordinances can transform cities into living refuges."
    ),
    acTask2(
        20, "Two-Part Question", "Declining Print Newspaper Readership",
        "Fewer young adults read printed newspapers today, turning instead to short-form social media clips for daily news. Why is this shift happening, and is it a positive or negative development for society? Write at least 250 words.",
        "Across much of the world, physical newspapers have steadily yielded to brief social-media video feeds among younger demographics. While technological convenience explains this shift, its net impact on civic understanding is predominantly negative unless paired with strong media literacy.",
        "The transition stems chiefly from accessibility and habit. Smartphones deliver real-time updates for free during commutes, whereas printed newspapers require subscription fees and lag behind breaking events by hours. Short algorithmic clips also match fast-paced digital routines more effortlessly than dense broadsheet columns.",
        "Although instant digital reporting broadens global awareness and amplifies eyewitness voices during emergencies, substituting short clips for investigative journalism carries major civic costs. Engagement-driven feeds frequently prioritise emotional outrage over verified context, accelerating misinformation and eroding the advertising revenue that funds local investigative reporters.",
        "Ultimately, convenience and speed explain young readers' migration online, yet societies must invest in quality digital journalism and critical media literacy to prevent an erosion of informed public debate."
    ),
    acTask2(
        21, "Opinion Essay", "Congestion Charges in Historic City Centres",
        "Some urban economists argue that charging private cars a daily fee to enter congested city centres is the most effective way to cut air pollution and gridlock. To what extent do you agree or disagree? Write at least 250 words.",
        "Chronic urban traffic wastes billions of hours annually and fills city streets with harmful particulate emissions. I strongly agree that well-designed congestion pricing is among the most effective tools available, provided revenues directly strengthen affordable public transit.",
        "Evidence from London, Stockholm, and Singapore demonstrates that modest daily entry charges immediately reduce peak car volumes by 15 to 25 percent. Fewer idling vehicles mean cleaner air near schools, faster ambulance response times, and markedly more reliable urban buses.",
        "Critics rightly warn that flat road fees can burden lower-income tradespeople or shift workers living beyond rail lines. However, smart policy design addresses this fairness concern through targeted exemptions for disabled drivers, off-peak discounts, and ring-fencing toll revenue exclusively to fund frequent electric buses and safe cycling lanes.",
        "In conclusion, congestion pricing proves uniquely effective at curbing urban gridlock and pollution when paired transparently with high-quality public transport alternatives."
    ),
    acTask2(
        22, "Discussion Essay", "Specialising Early vs Broad Secondary Curriculum",
        "Some education systems require sixteen-year-olds to narrow their studies to three or four subjects, whereas others mandate a broad curriculum including sciences, humanities, and languages until age eighteen. Discuss both views and give your own opinion. Write at least 250 words.",
        "Secondary school systems differ sharply on when teenagers should specialise academically. While early specialisation accelerates subject mastery, I believe maintaining a balanced curriculum until eighteen better prepares young adults for rapidly shifting modern careers.",
        "Advocates of early specialisation argue that concentrating on three or four chosen subjects allows motivated students to explore complex topics—such as calculus or organic chemistry—in university-level depth while avoiding exam fatigue across subjects they dislike.",
        "Conversely, proponents of breadth point out that few sixteen-year-olds possess a settled career path. Dropping mathematics, writing, or foreign languages prematurely closes university doors and weakens interdisciplinary adaptability—precisely the blend of quantitative reasoning and clear communication demanded in modern workplaces.",
        "Overall, requiring core literacy, numeracy, and one elective cluster until eighteen preserves both intellectual flexibility and solid preparation for higher study."
    ),
    acTask2(
        23, "Problem-Solution", "Global Shortage of Healthcare Professionals",
        "Many countries are experiencing acute shortages of nurses and primary-care doctors, particularly in rural areas. What are the main causes of this crisis, and how can governments address it effectively? Write at least 250 words.",
        "Healthcare systems worldwide confront mounting staffing deficits, leaving rural clinics overstretched and patients facing prolonged waits. Tackling both demographic pressures and workplace burnout is essential to rebuild a resilient medical workforce.",
        "Several factors fuel this shortfall. Ageing populations require significantly more chronic-care management at the exact moment large cohorts of veteran clinicians are retiring. Meanwhile, high tuition costs, rigid shift schedules, and intense administrative paperwork drive experienced nurses and general practitioners out of public hospitals prematurely.",
        "Governments can counter these pressures through targeted training and retention reforms. Expanding subsidised medical placements tied to three-year rural service commitments helps staff underserved regions, while modernising hospital software to cut clerical paperwork and offering predictable rosters reduces burnout. Investing in telemedicine hubs also connects remote patients with metropolitan specialists seamlessly.",
        "In short, pairing expanded training incentives with humane working conditions offers the clearest path toward resolving global clinician shortages."
    ),
    acTask2(
        24, "Advantages-Disadvantages", "Museums Returning Artefacts to Countries of Origin",
        "There is growing pressure on major international museums to return historic artefacts acquired during earlier centuries to their countries of origin. Do the advantages of repatriation outweigh the disadvantages? Write at least 250 words.",
        "Debates over cultural repatriation touch deeply on historical justice and global heritage stewardship. In my judgement, returning contested cultural treasures to their nations of origin delivers ethical and educational advantages that outweigh logistical concerns.",
        "Repatriation corrects historical inequities and restores vital cultural artefacts to communities whose identity and living traditions remain intertwined with them. Modern national museums across Africa, Asia, and the Mediterranean now boast state-of-the-art conservation labs, ensuring objects are studied within their original geographic and linguistic context.",
        "Opponents contend that universal encyclopaedic museums in London, Paris, or New York allow millions of international visitors to view diverse civilisations side by side. Yet digital high-resolution scanning, shared long-term travelling exhibitions, and binational curatorial loans can preserve global access without denying source nations rightful ownership.",
        "Consequently, collaborative repatriation represents a fair and forward-looking evolution for international heritage institutions."
    ),
    acTask2(
        25, "Two-Part Question", "Longer Human Lifespans and Society",
        "Advances in medicine and living standards mean people are living significantly longer than previous generations. What economic and social challenges does this create, and how should societies adapt? Write at least 250 words.",
        "Rising life expectancy stands as one of humanity's finest public-health triumphs, yet rapid demographic ageing places unprecedented strain on pensions, healthcare, and intergenerational cohesion. Proactive institutional reform is vital to turn longevity into a shared dividend.",
        "Economically, shrinking ratios of working-age taxpayers to retirees threaten traditional pay-as-you-go pension funds while increasing demand for long-term elder care. Socially, older adults retiring abruptly at sixty-five often face isolation and loss of purpose despite enjoying twenty more healthy years.",
        "Societies should adapt by replacing rigid retirement cliffs with phased, flexible part-time work and lifelong mid-career retraining. Simultaneously, investing in preventive community healthcare keeps older citizens independent longer, while mixed-age neighbourhood housing counters social loneliness.",
        "Ultimately, rethinking work, healthcare, and community design allows ageing societies to harness the experience of older generations sustainably."
    ),
    acTask2(
        26, "Opinion Essay", "Carbon Taxes on Short-Haul Flights",
        "Some environmental policymakers propose imposing steep carbon taxes on short-haul domestic flights where high-speed rail alternatives exist. To what extent do you agree or disagree? Write at least 250 words.",
        "Aviation accounts for a rapidly rising share of greenhouse gas emissions, with short domestic flights generating the highest carbon footprint per passenger kilometre. I strongly agree with levying steeper carbon taxes on short-haul flights whenever fast, reliable rail corridors serve the same cities.",
        "Take-off and climb burn a disproportionate fraction of jet fuel, making journeys under 500 kilometres environmentally wasteful compared with electrified rail. Pricing carbon accurately nudges business and leisure travellers onto city-centre trains, which often match door-to-door air travel times once airport security delays are factored in.",
        "Of course, blanket aviation taxes would unfairly penalise remote islands or mountainous regions lacking rail links. Exempting geographically isolated routes while channelling aviation tax receipts into upgrading rail capacity and lowering train fares ensures the policy remains both equitable and effective.",
        "In conclusion, targeted carbon pricing on rail-served flight routes is a fair, pragmatic step toward decarbonising domestic transport."
    ),
    acTask2(
        27, "Discussion Essay", "Preserving Endangered Indigenous Languages",
        "Some linguists insist governments must spend substantial public funds to preserve endangered minority languages, while others argue that sharing a few global languages makes communication and trade more efficient. Discuss both views and give your own opinion. Write at least 250 words.",
        "Linguists estimate that hundreds of indigenous languages could vanish within a single century. While global lingua francas undeniably facilitate international science and commerce, I believe investing in endangered language preservation protects irreplaceable cultural and ecological knowledge.",
        "Advocates of linguistic consolidation point out that common languages lower translation costs, accelerate scientific collaboration, and help minority youth access global university and employment networks without barriers.",
        "Yet bilingualism proves communities need never choose between global mobility and ancestral tongues. Every endangered language encodes unique oral histories, medicinal plant taxonomies, and worldviews that disappear permanently when its last speakers pass away. Modest public funding for community immersion schools and digital voice archives yields profound social dignity and cognitive benefits.",
        "Therefore, societies should champion multilingual education that pairs international languages with vibrant local heritage tongues."
    ),
    acTask2(
        28, "Problem-Solution", "Over-Tourism in Historic World Heritage Cities",
        "Iconic historic cities such as Venice, Kyoto, and Dubrovnik suffer severe overcrowding from mass tourism. What problems does over-tourism cause for local residents, and what strategies can authorities use to manage visitor numbers sustainably? Write at least 250 words.",
        "Budget airfare and social-media travel trends have concentrated millions of visitors into tiny historic cores, threatening both delicate architecture and everyday community life. Sustainable destination management requires curbing peak congestion while spreading economic benefits more evenly.",
        "Unchecked visitor surges drive up residential rents as landlords convert long-term flats into short-term holiday rentals, pushing teachers, artisans, and young families out of historic districts. Simultaneously, crowded alleyways, strained water infrastructure, and souvenir-shop monocultures erode the authentic character tourists came to experience.",
        "Authorities can respond with timed online entry reservations for peak sites, strict annual caps on short-term rental permits, and tourist occupancy levies reinvested directly into heritage restoration and local transit. Promoting lesser-known regional towns during spring and autumn off-peak months also eases pressure on flagship squares.",
        "Through firm housing regulations and smart seasonal dispersal, historic cities can welcome guests without hollowing out local communities."
    ),
    acTask2(
        29, "Advantages-Disadvantages", "Open-Access Scientific Publishing Models",
        "More academic journals are moving to open-access models where anyone can read research articles free of charge, funded instead by publication fees paid by authors or universities. Do the advantages outweigh the disadvantages? Write at least 250 words.",
        "Open-access publishing has transformed how scholarly discoveries circulate worldwide, dismantling paywalls that once restricted journals to wealthy institutions. Despite genuine funding inequities in author-pays models, I believe the broader scientific and societal advantages clearly outweigh the drawbacks.",
        "Making taxpayer-funded studies freely readable accelerates medical breakthroughs, empowers clinicians and educators in developing nations, and allows journalists and citizens to verify evidence directly rather than relying on distorted headlines.",
        "The main vulnerability lies in steep article-processing charges, which can exclude independent scholars or universities with modest budgets and occasionally encourage low-quality predatory journals. However, national research consortia and fee waivers for lower-income countries can resolve financial barriers while maintaining rigorous peer review.",
        "Overall, open scientific knowledge serves humanity far better than closed paywalls, provided equitable institutional funding models accompany the shift."
    ),
    acTask2(
        30, "Two-Part Question", "The Decline of Physical Cash in Modern Economies",
        "Many countries are rapidly becoming cashless societies as consumers rely on smartphones and contactless cards for daily payments. Why is physical cash declining so fast, and what risks might a completely cashless economy bring? Write at least 250 words.",
        "Tap-to-pay cards and mobile wallets have dramatically reduced banknote usage across retail counters worldwide. Although speed and accounting transparency propel this shift, eliminating physical cash completely would expose vulnerable citizens and infrastructure to serious risks.",
        "Cashless payments have surged primarily due to frictionless convenience and post-2020 hygiene habits. Shoppers complete transactions in seconds without carrying loose change, while merchants save hours previously spent counting tills and banking cash securely.",
        "Nevertheless, a totally cashless society carries real dangers. Older residents, unbanked citizens, and low-income earners who budget tightly with physical banknotes risk financial exclusion. Furthermore, power outages, telecom failures, or cyberattacks can paralyse digital payment networks overnight, while constant transaction tracking raises legitimate privacy concerns.",
        "In conclusion, while digital payments offer undeniable efficiency, central banks should safeguard cash acceptance alongside electronic systems to preserve resilience and inclusion."
    )
)
