package com.example.data.ai

/**
 * Self-sufficient built-in IELTS Band 7.0–8.5 vocabulary bank.
 * Every entry includes accurate IPA, academic context, collocations, usage tip,
 * topic category, and real English word forms (word family) when available.
 */
internal object DailyWordBank {
    val words: List<DailyWordEntry> = listOf(
        DailyWordEntry(
            dateKey = "",
            word = "Serendipity",
            ipa = "/ˌser.ənˈdɪp.ə.ti/",
            partOfSpeech = "noun",
            bandLevel = "Band 8.0",
            definition = "The joyful occurrence of discovering something valuable or delightful completely by chance.",
            contextExample = "Stumbling upon a hidden sunlit courtyard café during a rainy afternoon walk felt like pure serendipity.",
            collocationsCsv = "pure serendipity, stroke of serendipity, happy serendipity",
            commonMistake = "Avoid saying 'a serendipity moment' — use 'a moment of serendipity' or 'pure serendipity'.",
            memoryAnchor = "Finding an unexpected treasure when you were not even searching for it.",
            wordForms = listOf(
                WordFormEntry("serendipitous", "adj."),
                WordFormEntry("serendipitously", "adv.")
            ),
            category = "Mindset"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Resilient",
            ipa = "/rɪˈzɪl.jənt/",
            partOfSpeech = "adjective",
            bandLevel = "Band 7.5",
            definition = "Able to withstand or recover quickly from difficult conditions, setbacks, or pressure.",
            contextExample = "Coastal communities are investing in resilient infrastructure designed to endure extreme storms.",
            collocationsCsv = "remarkably resilient, resilient economy, build resilient communities",
            commonMistake = "Follow with 'to' (resilient to change), not 'against' in formal academic writing.",
            memoryAnchor = "Like a flexible sapling that bends in a storm and springs straight back upright.",
            wordForms = listOf(
                WordFormEntry("resilience", "noun"),
                WordFormEntry("resiliency", "noun"),
                WordFormEntry("resiliently", "adv.")
            ),
            category = "Mindset"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Meticulous",
            ipa = "/məˈtɪk.jə.ləs/",
            partOfSpeech = "adjective",
            bandLevel = "Band 8.0",
            definition = "Showing extraordinary care, precision, and attention to every tiny detail.",
            contextExample = "The watchmaker's meticulous craftsmanship ensured every miniature gear aligned to perfection.",
            collocationsCsv = "meticulous attention to detail, meticulous planning, meticulous research",
            commonMistake = "Do not confuse with 'slow' — it emphasizes accuracy and thoroughness, not delay.",
            memoryAnchor = "Inspecting every gear with a magnifying glass before signing off.",
            wordForms = listOf(
                WordFormEntry("meticulously", "adv."),
                WordFormEntry("meticulousness", "noun")
            ),
            category = "Research"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Ephemeral",
            ipa = "/ɪˈfem.ər.əl/",
            partOfSpeech = "adjective",
            bandLevel = "Band 8.5",
            definition = "Lasting for only a very brief, fleeting moment before fading away.",
            contextExample = "Cherry blossoms are celebrated precisely because their breathtaking pink canopy is so ephemeral.",
            collocationsCsv = "ephemeral beauty, ephemeral trend, ephemeral nature",
            commonMistake = "Avoid pairing with 'brief' ('brief and ephemeral' is redundant); use 'ephemeral' alone.",
            memoryAnchor = "Spring petals drifting away on the wind within a single week.",
            wordForms = listOf(
                WordFormEntry("ephemerally", "adv."),
                WordFormEntry("ephemerality", "noun")
            ),
            category = "Culture"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Catalyst",
            ipa = "/ˈkæt.əl.ɪst/",
            partOfSpeech = "noun",
            bandLevel = "Band 7.5",
            definition = "A person, event, or force that sparks rapid, meaningful transformation or progress.",
            contextExample = "High-speed rail served as a powerful catalyst for economic revitalisation across regional towns.",
            collocationsCsv = "act as a catalyst, catalyst for change, economic catalyst",
            commonMistake = "Always pair with 'for' (a catalyst for innovation), not 'of' when describing outcomes.",
            memoryAnchor = "One spark that sets an entire chain reaction of positive change in motion.",
            wordForms = listOf(
                WordFormEntry("catalyse", "verb"),
                WordFormEntry("catalytic", "adj."),
                WordFormEntry("catalysis", "noun")
            ),
            category = "Economy"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Ubiquitous",
            ipa = "/juːˈbɪk.wɪ.təs/",
            partOfSpeech = "adjective",
            bandLevel = "Band 8.0",
            definition = "Present, appearing, or encountered everywhere at the same time.",
            contextExample = "Contactless payments have become virtually ubiquitous in cafés, trains, and markets worldwide.",
            collocationsCsv = "become ubiquitous, ubiquitous presence, virtually ubiquitous",
            commonMistake = "Avoid 'more ubiquitous' in strict formal prose — prefer 'increasingly widespread' or 'virtually ubiquitous'.",
            memoryAnchor = "Smartphones and Wi-Fi signals present in every corner of modern life.",
            wordForms = listOf(
                WordFormEntry("ubiquity", "noun"),
                WordFormEntry("ubiquitously", "adv.")
            ),
            category = "Technology"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Mitigate",
            ipa = "/ˈmɪt.ɪ.ɡeɪt/",
            partOfSpeech = "verb",
            bandLevel = "Band 7.5",
            definition = "To make a harmful problem, risk, or negative impact noticeably less severe or painful.",
            contextExample = "Expanding urban tree canopies helps mitigate extreme summer heat in densely populated neighbourhoods.",
            collocationsCsv = "mitigate climate risk, mitigate the impact of, mitigate adverse effects",
            commonMistake = "Do not say 'mitigate from' — 'mitigate' is transitive (mitigate the damage, not mitigate from damage).",
            memoryAnchor = "Softening the blow of a risk before it causes major harm.",
            wordForms = listOf(
                WordFormEntry("mitigation", "noun"),
                WordFormEntry("mitigating", "adj."),
                WordFormEntry("mitigated", "past / pp")
            ),
            category = "Environment"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Exacerbate",
            ipa = "/ɪɡˈzæs.ə.beɪt/",
            partOfSpeech = "verb",
            bandLevel = "Band 8.0",
            definition = "To make an existing problem, bad situation, or negative feeling noticeably worse.",
            contextExample = "Unregulated urban sprawl can exacerbate traffic congestion and lengthen daily commutes.",
            collocationsCsv = "exacerbate the crisis, exacerbate inequality, further exacerbate",
            commonMistake = "Only use for negative situations — never say 'exacerbate improvements' or 'exacerbate success'.",
            memoryAnchor = "Pouring fuel onto an already burning problem.",
            wordForms = listOf(
                WordFormEntry("exacerbation", "noun"),
                WordFormEntry("exacerbated", "past / pp")
            ),
            category = "Urbanization"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Pragmatic",
            ipa = "/præɡˈmæt.ɪk/",
            partOfSpeech = "adjective",
            bandLevel = "Band 7.5",
            definition = "Dealing with problems sensibly and realistically based on practical results rather than pure theory.",
            contextExample = "City planners adopted a pragmatic approach by upgrading bus corridors before building costly tunnels.",
            collocationsCsv = "pragmatic approach, pragmatic solution, remain pragmatic",
            commonMistake = "Do not confuse with 'dramatic' — pragmatic means calm, grounded, and practical.",
            memoryAnchor = "Choosing the solution that actually works on Monday morning, not just on paper.",
            wordForms = listOf(
                WordFormEntry("pragmatism", "noun"),
                WordFormEntry("pragmatist", "noun"),
                WordFormEntry("pragmatically", "adv.")
            ),
            category = "Policy"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Alleviate",
            ipa = "/əˈliː.vi.eɪt/",
            partOfSpeech = "verb",
            bandLevel = "Band 7.5",
            definition = "To make suffering, poverty, congestion, or a heavy burden less severe.",
            contextExample = "Targeted childcare subsidies can significantly alleviate financial pressure on young working families.",
            collocationsCsv = "alleviate poverty, alleviate pressure, alleviate congestion",
            commonMistake = "Alleviate reduces severity rather than eliminating completely — do not use it as a synonym for 'cure'.",
            memoryAnchor = "Lifting half the weight off someone's shoulders so they can breathe again.",
            wordForms = listOf(
                WordFormEntry("alleviation", "noun"),
                WordFormEntry("alleviated", "past / pp")
            ),
            category = "Society"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Substantiate",
            ipa = "/səbˈstæn.ʃi.eɪt/",
            partOfSpeech = "verb",
            bandLevel = "Band 8.0",
            definition = "To provide solid evidence or verifiable facts to prove the truth of a claim.",
            contextExample = "In IELTS Task 2 essays, every core argument should be substantiated with clear reasoning or examples.",
            collocationsCsv = "substantiate a claim, substantiate with evidence, fully substantiate",
            commonMistake = "Avoid 'substantiate about' — use a direct object (substantiate the argument).",
            memoryAnchor = "Putting real substance and hard proof underneath a bold statement.",
            wordForms = listOf(
                WordFormEntry("substantiation", "noun"),
                WordFormEntry("substantiated", "adj."),
                WordFormEntry("unsubstantiated", "adj.")
            ),
            category = "Research"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Disparity",
            ipa = "/dɪˈspær.ə.ti/",
            partOfSpeech = "noun",
            bandLevel = "Band 7.5",
            definition = "A noticeable, often unfair difference in level, wealth, access, or treatment.",
            contextExample = "Expanding broadband coverage is essential to narrow the digital disparity between rural and urban schools.",
            collocationsCsv = "growing disparity, income disparity, narrow the disparity",
            commonMistake = "Use 'disparity between A and B' or 'disparity in income' — avoid 'disparity of A and B'.",
            memoryAnchor = "Two scales tipped sharply out of balance.",
            wordForms = listOf(
                WordFormEntry("disparate", "adj."),
                WordFormEntry("disparities", "plural")
            ),
            category = "Society"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Proliferate",
            ipa = "/prəˈlɪf.ər.eɪt/",
            partOfSpeech = "verb",
            bandLevel = "Band 8.0",
            definition = "To increase rapidly in numbers or spread widely across many places.",
            contextExample = "Short-form video platforms have proliferated rapidly, reshaping how teenagers consume daily news.",
            collocationsCsv = "rapidly proliferate, proliferate across, continue to proliferate",
            commonMistake = "'Proliferate' is intransitive — write 'apps proliferated', never 'companies proliferated apps'.",
            memoryAnchor = "One branch quickly multiplying into dozens of new shoots.",
            wordForms = listOf(
                WordFormEntry("proliferation", "noun"),
                WordFormEntry("prolific", "adj."),
                WordFormEntry("proliferating", "adj.")
            ),
            category = "Technology"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Viable",
            ipa = "/ˈvaɪ.ə.bəl/",
            partOfSpeech = "adjective",
            bandLevel = "Band 7.5",
            definition = "Capable of working successfully, surviving, or being maintained over the long term.",
            contextExample = "Solar microgrids have become an economically viable alternative to diesel generators in remote villages.",
            collocationsCsv = "economically viable, viable alternative, commercially viable",
            commonMistake = "Use 'viable' for plans, options, or systems — avoid using it to describe a person's skill.",
            memoryAnchor = "A blueprint that can actually stand and function in the real world.",
            wordForms = listOf(
                WordFormEntry("viability", "noun"),
                WordFormEntry("viably", "adv."),
                WordFormEntry("unviable", "adj.")
            ),
            category = "Economy"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Detrimental",
            ipa = "/ˌdet.rɪˈmen.təl/",
            partOfSpeech = "adjective",
            bandLevel = "Band 7.5",
            definition = "Tending to cause noticeable harm, damage, or a decline in quality.",
            contextExample = "Chronic sleep deprivation has a deeply detrimental effect on memory retention and decision-making.",
            collocationsCsv = "detrimental effect, detrimental to health, prove detrimental",
            commonMistake = "Always follow with 'to' (detrimental to wellbeing), never 'for' or 'on'.",
            memoryAnchor = "A silent crack weakening a strong foundation over time.",
            wordForms = listOf(
                WordFormEntry("detriment", "noun"),
                WordFormEntry("detrimentally", "adv.")
            ),
            category = "Health"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Ambiguous",
            ipa = "/æmˈbɪɡ.ju.əs/",
            partOfSpeech = "adjective",
            bandLevel = "Band 7.5",
            definition = "Open to more than one interpretation because the meaning is unclear or imprecise.",
            contextExample = "Ambiguous workplace policies often cause unnecessary confusion around remote-work expectations.",
            collocationsCsv = "ambiguous wording, remain ambiguous, deliberately ambiguous",
            commonMistake = "Do not confuse 'ambiguous' (unclear meaning) with 'ambivalent' (having mixed feelings).",
            memoryAnchor = "A signpost pointing in two different directions at once.",
            wordForms = listOf(
                WordFormEntry("ambiguity", "noun"),
                WordFormEntry("ambiguously", "adv."),
                WordFormEntry("unambiguous", "adj.")
            ),
            category = "Communication"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Cohesive",
            ipa = "/kəʊˈhiː.sɪv/",
            partOfSpeech = "adjective",
            bandLevel = "Band 7.5",
            definition = "Forming a united, well-connected whole where every part fits smoothly together.",
            contextExample = "Shared public parks help build a cohesive neighbourhood where residents of all ages interact.",
            collocationsCsv = "cohesive society, cohesive argument, cohesive team",
            commonMistake = "In IELTS Writing, 'cohesive devices' are linking words — overuse can sound mechanical rather than cohesive.",
            memoryAnchor = "Interlocking puzzle pieces holding together without gaps.",
            wordForms = listOf(
                WordFormEntry("cohesion", "noun"),
                WordFormEntry("cohesively", "adv."),
                WordFormEntry("cohesiveness", "noun")
            ),
            category = "Communication"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Consensus",
            ipa = "/kənˈsen.səs/",
            partOfSpeech = "noun",
            bandLevel = "Band 7.5",
            definition = "General agreement reached among a group of people, experts, or decision-makers.",
            contextExample = "There is a broad scientific consensus that early childhood nutrition shapes lifelong learning outcomes.",
            collocationsCsv = "reach a consensus, broad consensus, growing consensus",
            commonMistake = "Watch the spelling — it is 'con-SEN-sus' (related to 'consent'), never 'concensus'.",
            memoryAnchor = "Every hand around the table nodding in shared agreement.",
            wordForms = emptyList(),
            category = "Policy"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Unprecedented",
            ipa = "/ʌnˈpres.ɪ.den.tɪd/",
            partOfSpeech = "adjective",
            bandLevel = "Band 7.5",
            definition = "Never having happened, existed, or been achieved at this scale before.",
            contextExample = "Remote collaboration tools experienced unprecedented adoption across universities within a single semester.",
            collocationsCsv = "unprecedented scale, unprecedented demand, at an unprecedented pace",
            commonMistake = "Avoid 'very unprecedented' — something is either without precedent or not; use 'truly unprecedented'.",
            memoryAnchor = "Breaking past every previous record line on the chart.",
            wordForms = listOf(
                WordFormEntry("precedent", "noun"),
                WordFormEntry("unprecedentedly", "adv.")
            ),
            category = "Technology"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Eloquent",
            ipa = "/ˈel.ə.kwənt/",
            partOfSpeech = "adjective",
            bandLevel = "Band 8.0",
            definition = "Fluent, persuasive, and graceful in speaking or writing.",
            contextExample = "She delivered an eloquent speech that turned sceptical listeners into enthusiastic supporters.",
            collocationsCsv = "eloquent speaker, eloquent argument, eloquent defence",
            commonMistake = "Do not confuse with 'elegant' — eloquent specifically describes expressive language and persuasion.",
            memoryAnchor = "Words flowing smoothly like clear water and landing with quiet conviction.",
            wordForms = listOf(
                WordFormEntry("eloquence", "noun"),
                WordFormEntry("eloquently", "adv.")
            ),
            category = "Communication"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Tenacious",
            ipa = "/təˈneɪ.ʃəs/",
            partOfSpeech = "adjective",
            bandLevel = "Band 8.0",
            definition = "Holding firmly to a goal, principle, or effort without giving up easily.",
            contextExample = "Her tenacious preparation paid off when she jumped from Band 6.5 to Band 8.0 in Speaking.",
            collocationsCsv = "tenacious pursuit, tenacious spirit, remain tenacious",
            commonMistake = "Usually positive for determination, whereas 'stubborn' implies refusing good advice.",
            memoryAnchor = "Gripping the climbing hold tightly until you reach the top.",
            wordForms = listOf(
                WordFormEntry("tenacity", "noun"),
                WordFormEntry("tenaciously", "adv.")
            ),
            category = "Mindset"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Versatile",
            ipa = "/ˈvɜː.sə.taɪl/",
            partOfSpeech = "adjective",
            bandLevel = "Band 7.0",
            definition = "Able to adapt easily to many different functions, roles, or situations.",
            contextExample = "Community libraries have evolved into versatile spaces offering workshops, study rooms, and digital tools.",
            collocationsCsv = "highly versatile, versatile skill set, versatile design",
            commonMistake = "Pronounce the UK ending as /-taɪl/ (versatile) or US /-təl/; avoid using it for vague ideas.",
            memoryAnchor = "A single Swiss-army tool capable of handling five distinct jobs cleanly.",
            wordForms = listOf(
                WordFormEntry("versatility", "noun"),
                WordFormEntry("versatilely", "adv.")
            ),
            category = "Urbanization"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Equilibrium",
            ipa = "/ˌiː.kwɪˈlɪb.ri.əm/",
            partOfSpeech = "noun",
            bandLevel = "Band 8.0",
            definition = "A calm state of balance where opposing forces, influences, or demands stay steady.",
            contextExample = "Maintaining an ecological equilibrium requires protecting both apex predators and plant habitats.",
            collocationsCsv = "maintain equilibrium, delicate equilibrium, restore equilibrium",
            commonMistake = "Usually uncountable in academic English ('maintain equilibrium' or 'a delicate equilibrium').",
            memoryAnchor = "Two opposing weights resting in perfect stillness on a balance beam.",
            wordForms = listOf(
                WordFormEntry("equilibrate", "verb"),
                WordFormEntry("disequilibrium", "noun")
            ),
            category = "Environment"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Nuance",
            ipa = "/ˈnjuː.ɑːns/",
            partOfSpeech = "noun",
            bandLevel = "Band 8.0",
            definition = "A subtle, important shade of difference in meaning, tone, or expression.",
            contextExample = "Learning natural collocations helps IELTS candidates capture subtle nuances that simple synonyms miss.",
            collocationsCsv = "subtle nuance, cultural nuance, capture the nuance",
            commonMistake = "Do not confuse with 'nuisance' (an annoyance) — nuance means fine subtlety.",
            memoryAnchor = "Noticing the exact shade between teal and turquoise rather than just calling both blue.",
            wordForms = listOf(
                WordFormEntry("nuanced", "adj."),
                WordFormEntry("nuances", "plural")
            ),
            category = "Communication"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Persevere",
            ipa = "/ˌpɜː.sɪˈvɪər/",
            partOfSpeech = "verb",
            bandLevel = "Band 7.5",
            definition = "To keep working steadily toward a difficult aim despite obstacles or slow progress.",
            contextExample = "Language learners who persevere through the intermediate plateau eventually speak with effortless fluency.",
            collocationsCsv = "persevere through, persevere with, persevere in the face of",
            commonMistake = "Pair with 'with' or 'in' (persevere with the plan), not a direct object ('persevere the plan' is wrong).",
            memoryAnchor = "Continuing step by step uphill even when the summit is hidden in mist.",
            wordForms = listOf(
                WordFormEntry("perseverance", "noun"),
                WordFormEntry("persevering", "adj."),
                WordFormEntry("persevered", "past / pp")
            ),
            category = "Mindset"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Conducive",
            ipa = "/kənˈdjuː.sɪv/",
            partOfSpeech = "adjective",
            bandLevel = "Band 8.0",
            definition = "Creating the right conditions that make a positive outcome much more likely.",
            contextExample = "Natural daylight and quiet acoustics create a classroom environment conducive to deep concentration.",
            collocationsCsv = "conducive to learning, conducive to growth, create conditions conducive to",
            commonMistake = "Always follow with 'to' + noun or -ing (conducive to studying), never 'for' or 'to study'.",
            memoryAnchor = "Rich soil and sunlight preparing a garden for healthy growth.",
            wordForms = emptyList(),
            category = "Education"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Scrutinize",
            ipa = "/ˈskruː.tɪ.naɪz/",
            partOfSpeech = "verb",
            bandLevel = "Band 8.0",
            definition = "To examine data, claims, or policies very closely and critically.",
            contextExample = "Independent auditors scrutinize public infrastructure budgets to ensure taxpayers receive fair value.",
            collocationsCsv = "closely scrutinize, scrutinize data, subject to scrutiny",
            commonMistake = "Avoid 'scrutinize about' — it takes a direct object (scrutinize the proposal).",
            memoryAnchor = "Reading every footnote under a bright desk lamp to catch hidden flaws.",
            wordForms = listOf(
                WordFormEntry("scrutiny", "noun"),
                WordFormEntry("scrutinized", "past / pp")
            ),
            category = "Research"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Foster",
            ipa = "/ˈfɒs.tər/",
            partOfSpeech = "verb",
            bandLevel = "Band 7.0",
            definition = "To encourage the steady growth or development of positive ideas, habits, or relationships.",
            contextExample = "Collaborative group projects foster critical thinking and mutual respect among university students.",
            collocationsCsv = "foster innovation, foster a sense of belonging, foster collaboration",
            commonMistake = "Use 'foster' for positive outcomes — avoid saying 'foster crime' or 'foster pollution'.",
            memoryAnchor = "Tending a young plant daily so it develops strong roots.",
            wordForms = listOf(
                WordFormEntry("fostering", "noun / adj."),
                WordFormEntry("fostered", "past / pp")
            ),
            category = "Education"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Incentivize",
            ipa = "/ɪnˈsen.tɪ.vaɪz/",
            partOfSpeech = "verb",
            bandLevel = "Band 7.5",
            definition = "To motivate people or organizations to take a desired action by offering a clear reward or benefit.",
            contextExample = "Lower registration fees can incentivize commuters to switch from petrol cars to electric vehicles.",
            collocationsCsv = "incentivize behaviour, financially incentivize, strong incentive",
            commonMistake = "In IELTS essays, pair with 'to + verb' (incentivize firms to recycle), not 'for recycling'.",
            memoryAnchor = "Placing a clear reward at the finish line to encourage better choices.",
            wordForms = listOf(
                WordFormEntry("incentive", "noun"),
                WordFormEntry("incentivized", "past / pp")
            ),
            category = "Economy"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Prevalent",
            ipa = "/ˈprev.əl.ənt/",
            partOfSpeech = "adjective",
            bandLevel = "Band 7.5",
            definition = "Widespread or very common in a particular place, group, or period of time.",
            contextExample = "Sedentary lifestyles have become increasingly prevalent among office workers in major cities.",
            collocationsCsv = "increasingly prevalent, prevalent attitude, remain prevalent",
            commonMistake = "Use 'prevalent among' (groups of people) or 'prevalent in' (regions/eras), not 'prevalent to'.",
            memoryAnchor = "A pattern showing up on almost every street you walk down.",
            wordForms = listOf(
                WordFormEntry("prevalence", "noun"),
                WordFormEntry("prevalently", "adv.")
            ),
            category = "Health"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Bolster",
            ipa = "/ˈbəʊl.stər/",
            partOfSpeech = "verb",
            bandLevel = "Band 8.0",
            definition = "To strengthen, reinforce, or boost something that needs extra support.",
            contextExample = "Targeted vocational training can bolster youth employment and reduce long-term skill shortages.",
            collocationsCsv = "bolster confidence, bolster the economy, bolster support",
            commonMistake = "Always used positively to strengthen support or evidence — do not confuse with 'boast'.",
            memoryAnchor = "Adding solid support beams beneath a bridge so it handles heavier traffic.",
            wordForms = listOf(
                WordFormEntry("bolstered", "past / pp"),
                WordFormEntry("bolstering", "verb / adj.")
            ),
            category = "Economy"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Lucid",
            ipa = "/ˈluː.sɪd/",
            partOfSpeech = "adjective",
            bandLevel = "Band 8.0",
            definition = "Expressed with crystal clarity so that even complex ideas are easy to understand.",
            contextExample = "Her lucid explanation of monetary policy made the economics lecture effortless to follow.",
            collocationsCsv = "lucid explanation, lucid prose, remarkably lucid",
            commonMistake = "Prefer 'lucid' for writing, explanations, and thought — not for physical transparency like glass.",
            memoryAnchor = "Clear mountain water where every pebble at the bottom is easy to see.",
            wordForms = listOf(
                WordFormEntry("lucidity", "noun"),
                WordFormEntry("lucidly", "adv.")
            ),
            category = "Communication"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Diligent",
            ipa = "/ˈdɪl.ɪ.dʒənt/",
            partOfSpeech = "adjective",
            bandLevel = "Band 7.0",
            definition = "Showing steady, conscientious, and careful effort in work or study.",
            contextExample = "Diligent note-taking and weekly self-review turned his writing weaknesses into dependable strengths.",
            collocationsCsv = "diligent student, diligent effort, diligent research",
            commonMistake = "Pair with 'in' when specifying the task (diligent in her preparation), not 'at'.",
            memoryAnchor = "Showing up every single day with quiet focus and clean execution.",
            wordForms = listOf(
                WordFormEntry("diligence", "noun"),
                WordFormEntry("diligently", "adv.")
            ),
            category = "Education"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Deplete",
            ipa = "/dɪˈpliːt/",
            partOfSpeech = "verb",
            bandLevel = "Band 7.5",
            definition = "To use up a large share of a limited resource, supply, or energy reserve.",
            contextExample = "Over-extraction of groundwater can rapidly deplete aquifers that took centuries to replenish.",
            collocationsCsv = "deplete natural resources, severely deplete, ozone depletion",
            commonMistake = "Deplete means drastically reducing a finite supply, not simply spending money casually.",
            memoryAnchor = "Watching a battery bar drop steadily toward zero without recharging.",
            wordForms = listOf(
                WordFormEntry("depletion", "noun"),
                WordFormEntry("depleted", "adj.")
            ),
            category = "Environment"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Sustainable",
            ipa = "/səˈsteɪ.nə.bəl/",
            partOfSpeech = "adjective",
            bandLevel = "Band 7.0",
            definition = "Able to continue steadily over the long term without exhausting natural or human resources.",
            contextExample = "Cities are redesigning waste systems around sustainable packaging and circular recycling.",
            collocationsCsv = "sustainable development, environmentally sustainable, sustainable growth",
            commonMistake = "Do not limit it only to ecology — it also applies to budgets, study routines, and growth.",
            memoryAnchor = "A cycle that gives back as much as it takes so it can run indefinitely.",
            wordForms = listOf(
                WordFormEntry("sustain", "verb"),
                WordFormEntry("sustainability", "noun"),
                WordFormEntry("sustainably", "adv."),
                WordFormEntry("unsustainable", "adj.")
            ),
            category = "Environment"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Erode",
            ipa = "/ɪˈrəʊd/",
            partOfSpeech = "verb",
            bandLevel = "Band 7.5",
            definition = "To gradually wear away or weaken something over time, such as trust, soil, or savings.",
            contextExample = "Persistent misinformation online can slowly erode public trust in credible journalism.",
            collocationsCsv = "erode public trust, erode purchasing power, soil erosion",
            commonMistake = "Notice it describes gradual wearing down, not a sudden collapse.",
            memoryAnchor = "Ocean waves gently carving away a cliff face grain by grain.",
            wordForms = listOf(
                WordFormEntry("erosion", "noun"),
                WordFormEntry("eroded", "adj."),
                WordFormEntry("erosive", "adj.")
            ),
            category = "Society"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Paradox",
            ipa = "/ˈpær.ə.dɒks/",
            partOfSpeech = "noun",
            bandLevel = "Band 8.0",
            definition = "A situation or statement that appears self-contradictory yet reveals an unexpected truth.",
            contextExample = "It is a modern paradox that hyper-connected digital devices can sometimes leave people feeling lonelier.",
            collocationsCsv = "modern paradox, apparent paradox, ironic paradox",
            commonMistake = "Do not use 'paradox' for a simple disagreement — it requires two seemingly opposite truths coexisting.",
            memoryAnchor = "Two facts that seem to clash at first glance yet are both surprisingly true.",
            wordForms = listOf(
                WordFormEntry("paradoxical", "adj."),
                WordFormEntry("paradoxically", "adv.")
            ),
            category = "Culture"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Empirical",
            ipa = "/ɪmˈpɪr.ɪ.kəl/",
            partOfSpeech = "adjective",
            bandLevel = "Band 8.0",
            definition = "Based on direct observation, measurement, or real-world experiment rather than pure theory.",
            contextExample = "Public health reforms should rely on empirical evidence gathered from long-term clinical trials.",
            collocationsCsv = "empirical evidence, empirical research, empirical study",
            commonMistake = "Do not confuse with 'imperial' (relating to an empire) — empirical means evidence-based.",
            memoryAnchor = "Testing a hypothesis in the real world and recording actual measurements.",
            wordForms = listOf(
                WordFormEntry("empirically", "adv."),
                WordFormEntry("empiricism", "noun")
            ),
            category = "Research"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Allocate",
            ipa = "/ˈæl.ə.keɪt/",
            partOfSpeech = "verb",
            bandLevel = "Band 7.0",
            definition = "To distribute money, time, space, or resources officially for a specific purpose.",
            contextExample = "Municipal governments should allocate more funding to preventative healthcare and youth sports.",
            collocationsCsv = "allocate resources, allocate funding to, allocate time",
            commonMistake = "Follow with 'to' or 'for' (allocate funds to schools), never 'allocate schools with funds'.",
            memoryAnchor = "Dividing a budget neatly into labelled envelopes for each priority.",
            wordForms = listOf(
                WordFormEntry("allocation", "noun"),
                WordFormEntry("reallocate", "verb"),
                WordFormEntry("allocated", "past / pp")
            ),
            category = "Policy"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Pinnacle",
            ipa = "/ˈpɪn.ə.kəl/",
            partOfSpeech = "noun",
            bandLevel = "Band 8.0",
            definition = "The highest point of achievement, excellence, or success.",
            contextExample = "Winning the international architecture prize marked the pinnacle of her twenty-year career.",
            collocationsCsv = "reach the pinnacle, pinnacle of success, at the pinnacle of",
            commonMistake = "Always pair with 'the' and 'of' (the pinnacle of achievement), not 'a pinnacle in'.",
            memoryAnchor = "Standing on the sharpest, highest peak overlooking the entire range.",
            wordForms = emptyList(),
            category = "Culture"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Corroborate",
            ipa = "/kəˈrɒb.ə.reɪt/",
            partOfSpeech = "verb",
            bandLevel = "Band 8.5",
            definition = "To confirm or give independent support to a statement, finding, or theory.",
            contextExample = "Satellite temperature records corroborate the ocean-buoy data collected over the past four decades.",
            collocationsCsv = "corroborate findings, corroborate a claim, corroborating evidence",
            commonMistake = "Do not confuse with 'collaborate' (work together) — corroborate means confirm with proof.",
            memoryAnchor = "A second independent witness confirming the exact same timeline.",
            wordForms = listOf(
                WordFormEntry("corroboration", "noun"),
                WordFormEntry("corroborative", "adj."),
                WordFormEntry("corroborated", "past / pp")
            ),
            category = "Research"
        ),
        DailyWordEntry(
            dateKey = "",
            word = "Revitalize",
            ipa = "/ˌriːˈvaɪ.təl.aɪz/",
            partOfSpeech = "verb",
            bandLevel = "Band 7.5",
            definition = "To bring fresh energy, activity, and economic life back to an area or organization.",
            contextExample = "Pedestrianising the historic waterfront helped revitalize local shops and attract weekend visitors.",
            collocationsCsv = "revitalize the economy, revitalize neighbourhoods, urban revitalization",
            commonMistake = "Use for places, communities, or industries needing renewal — not usually for repairing a single machine.",
            memoryAnchor = "Turning dark, quiet shopfronts back into a lively sunlit promenade.",
            wordForms = listOf(
                WordFormEntry("revitalization", "noun"),
                WordFormEntry("revitalized", "adj.")
            ),
            category = "Urbanization"
        )
    )
}
