package com.example.data.reading

val ReadingTests01To05: List<AcademicReadingTest> = listOf(
    // TEST 1 — Adapted from "The Coconut Palm"
    AcademicReadingTest(
        number = 1,
        id = "rd_test_01_coconut_palm",
        title = "The Coastal Voyager: Anatomy of the Coconut Palm",
        subtitle = "Botany, maritime dispersal, and contested Pacific origins",
        category = ReadingCategory.NATURE_ECOLOGY,
        strategyFocus = "Paragraph Matching · Summary · Short Answer",
        recommendedMinutes = 18,
        questionTypesPreview = "Paragraph Match · Summary · Short Answer",
        paragraphs = listOf(
            "A. For millennia, the coconut palm has stood at the centre of daily subsistence across Polynesian and Asian coastal societies. In Western Europe, by contrast, the fruit long retained an aura of rarity and distant wonder. During the late thirteenth century, the Venetian merchant Marco Polo appears to have encountered coconuts in South Asia, while mid-fourteenth-century travel accounts attributed to Sir John Mandeville referred to them as the 'great nuts of India'. Today, silhouettes of curved palms framing white shorelines have become shorthand in Western advertising for holidays, confectionery, and tropical escapism.",
            "B. Most urban consumers recognise only the husked brown nut rather than the towering tree that bears it. A mature coconut palm rises on a slender, unbranched grey trunk reaching heights of up to 30 metres. Its dense timber serves for rural house framing and increasingly replaces threatened hardwoods in furniture workshops. At the crown sits a rosette of arching fronds, some spanning nearly six metres; once the green blade is stripped away, the rigid central midribs are bundled into household brooms. Nestled among the upper leaves, unopened flower clusters are tapped for sweet sap that can be fermented into a beverage or boiled down into culinary palm sugar.",
            "C. A healthy palm yields up to 70 fruits annually, each weighing close to a kilogram. Botanically, the fruit wall comprises three distinct zones: a smooth waterproof outer skin, a thick fibrous middle husk, and an inner woody shell marked by three characteristic germination pores or 'eyes'. The fibrous layer supplies coir, prized for maritime ropes and woven matting, while the hard inner shell is charred into industrial-grade charcoal and domestic cooking fuel—or split neatly in half to serve as everyday bowls across South and Southeast Asia.",
            "D. Enclosed within the shell lies the endosperm that sustains the developing embryo. Initially, this nutrient reserve takes the form of mildly sweet coconut water containing growth-promoting plant hormones prized in horticulture as well as a refreshing drink. As the fruit ripens, the liquid gradually solidifies into crisp white, lipid-rich meat. Dried flesh, known commercially as copra, is pressed into cooking oil and coconut milk and refined for soaps and cosmetics. In the nineteenth century, glycerine extracted from coconut oil even acquired military significance after Alfred Nobel incorporated nitroglycerine into dynamite.",
            "E. Few land plants rival the coconut's capacity for oceanic dispersal. Buoyant and salt-tolerant, the energy-packed fruit can drift across open seas, although marine trials suggest its viability declines sharply after roughly 110 days afloat. Washed onto little more than bare coral sand under an intense equatorial sun, the seed can still sprout. An internal air cavity formed as the endosperm hardens shields the delicate embryo from heat, while the surrounding fibrous husk retains fresh moisture that emerging seedling roots readily absorb.",
            "F. Exactly where the coconut first evolved has sparked centuries of scholarly debate. Prior to the late-fifteenth- and early-sixteenth-century voyages of Vasco da Gama and Christopher Columbus, coconut palms were absent from West Africa, the Caribbean, and the Atlantic seaboard of the Americas; Arab mariners and European crews likely carried them westward across the Indian and Atlantic oceans. Conversely, sixteenth-century explorers found thriving groves along the Pacific coast of Central America, prompting rival theories of Asian versus American origin. Yet Asia exhibits deep genetic variety and ancient human cultivation, whereas the Americas hold close botanical cousins without firm proof of native coconuts—leading many botanists to favour an origin on Pacific coral atolls followed by sea and human dispersal."
        ),
        questions = listOf(
            ReadingQuestionItem(
                id = "t1_q1", number = 1,
                groupTitle = "Questions 1–5 · Matching Paragraph Information",
                groupInstruction = "This passage has six paragraphs, A–F. Which paragraph contains the following information?",
                typeLabel = "Paragraph Matching", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "The coconut has been central to Polynesian and Asian coastal communities for thousands of years.",
                options = listOf("Paragraph A", "Paragraph B", "Paragraph C", "Paragraph D", "Paragraph E", "Paragraph F"),
                correctIndex = 0,
                evidenceQuote = "For millennia, the coconut palm has stood at the centre of daily subsistence across Polynesian and Asian coastal societies.",
                explanation = "Paragraph A opens by contrasting the coconut's ancient daily role in Polynesia and Asia with its exotic image in the West."
            ),
            ReadingQuestionItem(
                id = "t1_q2", number = 2,
                groupTitle = "Questions 1–5 · Matching Paragraph Information",
                groupInstruction = "Which paragraph contains the following information?",
                typeLabel = "Paragraph Matching", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "A single mature tree can generate as many as seventy fruits in one year.",
                options = listOf("Paragraph A", "Paragraph B", "Paragraph C", "Paragraph D", "Paragraph E", "Paragraph F"),
                correctIndex = 2,
                evidenceQuote = "A healthy palm yields up to 70 fruits annually, each weighing close to a kilogram.",
                explanation = "Paragraph C specifies the annual yield of up to 70 fruits per tree."
            ),
            ReadingQuestionItem(
                id = "t1_q3", number = 3,
                groupTitle = "Questions 1–5 · Matching Paragraph Information",
                groupInstruction = "Which paragraph contains the following information?",
                typeLabel = "Paragraph Matching", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Ocean-drifting coconuts lose their ability to sprout after spending roughly 110 days at sea.",
                options = listOf("Paragraph A", "Paragraph B", "Paragraph C", "Paragraph D", "Paragraph E", "Paragraph F"),
                correctIndex = 4,
                evidenceQuote = "marine trials suggest its viability declines sharply after roughly 110 days afloat.",
                explanation = "Paragraph E discusses maritime dispersal and the 110-day germination limit at sea."
            ),
            ReadingQuestionItem(
                id = "t1_q4", number = 4,
                groupTitle = "Questions 1–5 · Matching Paragraph Information",
                groupInstruction = "Which paragraph contains the following information?",
                typeLabel = "Paragraph Matching", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "The smooth grey stem of the palm can reach a height of 30 metres.",
                options = listOf("Paragraph A", "Paragraph B", "Paragraph C", "Paragraph D", "Paragraph E", "Paragraph F"),
                correctIndex = 1,
                evidenceQuote = "A mature coconut palm rises on a slender, unbranched grey trunk reaching heights of up to 30 metres.",
                explanation = "Paragraph B describes the 30-metre trunk and its timber applications."
            ),
            ReadingQuestionItem(
                id = "t1_q5", number = 5,
                groupTitle = "Questions 1–5 · Matching Paragraph Information",
                groupInstruction = "Which paragraph contains the following information?",
                typeLabel = "Paragraph Matching", strategyTag = "Paraphrasing",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Despite having botanical relatives there, there is no firm evidence that coconuts are indigenous to the Americas.",
                options = listOf("Paragraph A", "Paragraph B", "Paragraph C", "Paragraph D", "Paragraph E", "Paragraph F"),
                correctIndex = 5,
                evidenceQuote = "the Americas hold close botanical cousins without firm proof of native coconuts",
                explanation = "Paragraph F evaluates the Asian, American, and Pacific atoll origin hypotheses."
            ),
            ReadingQuestionItem(
                id = "t1_q6", number = 6,
                groupTitle = "Questions 6–9 · Summary Completion",
                groupInstruction = "Complete the summary using NO MORE THAN TWO WORDS from the passage.",
                contextLead = "Historical & Structural Summary",
                typeLabel = "Summary Completion", strategyTag = "Detail Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "During the late ______, Venetian merchant Marco Polo appears to have seen coconuts in South Asia.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("thirteenth century", "13th century"),
                evidenceQuote = "During the late thirteenth century, the Venetian merchant Marco Polo appears to have encountered coconuts in South Asia",
                explanation = "Paragraph A places Marco Polo's encounter in the late thirteenth century."
            ),
            ReadingQuestionItem(
                id = "t1_q7", number = 7,
                groupTitle = "Questions 6–9 · Summary Completion",
                groupInstruction = "Complete the summary using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Summary Completion", strategyTag = "Detail Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Dried coconut flesh, traded commercially as ______, is processed into cooking oil and coconut milk.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("copra"),
                evidenceQuote = "Dried flesh, known commercially as copra, is pressed into cooking oil and coconut milk",
                explanation = "Paragraph D identifies dried coconut meat by its commercial name, 'copra'."
            ),
            ReadingQuestionItem(
                id = "t1_q8", number = 8,
                groupTitle = "Questions 6–9 · Summary Completion",
                groupInstruction = "Complete the summary using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Summary Completion", strategyTag = "Detail Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "The fruit wall contains three zones: a smooth ______ outer skin, a fibrous husk, and a woody inner shell.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("waterproof"),
                evidenceQuote = "the fruit wall comprises three distinct zones: a smooth waterproof outer skin, a thick fibrous middle husk, and an inner woody shell",
                explanation = "Paragraph C describes the outer skin as waterproof."
            ),
            ReadingQuestionItem(
                id = "t1_q9", number = 9,
                groupTitle = "Questions 6–9 · Summary Completion",
                groupInstruction = "Complete the summary using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Summary Completion", strategyTag = "Detail Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Before the voyages of Vasco da Gama and ______, coconut palms did not grow in West Africa or the Caribbean.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("Christopher Columbus", "Columbus"),
                evidenceQuote = "Prior to the late-fifteenth- and early-sixteenth-century voyages of Vasco da Gama and Christopher Columbus, coconut palms were absent from West Africa, the Caribbean",
                explanation = "Paragraph F names Vasco da Gama and Christopher Columbus."
            ),
            ReadingQuestionItem(
                id = "t1_q10", number = 10,
                groupTitle = "Questions 10–12 · Short Answer Questions",
                groupInstruction = "Answer the questions below using NO MORE THAN THREE WORDS from the passage.",
                typeLabel = "Short Answer", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Whose mid-fourteenth-century travel writings mentioned the 'great nuts of India'?",
                wordLimitHint = "NO MORE THAN THREE WORDS",
                acceptedAnswers = listOf("Sir John Mandeville", "John Mandeville", "Mandeville"),
                evidenceQuote = "mid-fourteenth-century travel accounts attributed to Sir John Mandeville referred to them as the 'great nuts of India'.",
                explanation = "Paragraph A credits Sir John Mandeville with the phrase 'great nuts of India'."
            ),
            ReadingQuestionItem(
                id = "t1_q11", number = 11,
                groupTitle = "Questions 10–12 · Short Answer Questions",
                groupInstruction = "Answer the questions below using NO MORE THAN THREE WORDS from the passage.",
                typeLabel = "Short Answer", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "What is the fibrous middle layer used to produce for making maritime ropes?",
                wordLimitHint = "NO MORE THAN THREE WORDS",
                acceptedAnswers = listOf("coir"),
                evidenceQuote = "The fibrous layer supplies coir, prized for maritime ropes and woven matting",
                explanation = "Paragraph C explains that the fibrous middle husk yields coir."
            ),
            ReadingQuestionItem(
                id = "t1_q12", number = 12,
                groupTitle = "Questions 10–12 · Short Answer Questions",
                groupInstruction = "Answer the questions below using NO MORE THAN THREE WORDS from the passage.",
                typeLabel = "Short Answer", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "What internal structure protects the embryo from tropical heat as the endosperm solidifies?",
                wordLimitHint = "NO MORE THAN THREE WORDS",
                acceptedAnswers = listOf("an air cavity", "air cavity", "internal air cavity"),
                evidenceQuote = "An internal air cavity formed as the endosperm hardens shields the delicate embryo from heat",
                explanation = "Paragraph E notes that an internal air cavity shields the developing embryo."
            )
        )
    ),

    // TEST 2 — Adapted from "Population Movements and Genetics"
    AcademicReadingTest(
        number = 2,
        id = "rd_test_02_population_genetics",
        title = "Tracing Ancient Footsteps Through Human Genetics",
        subtitle = "Blood proteins, dental morphology, and linguistics in the peopling of the Americas",
        category = ReadingCategory.SCIENCE_TECH,
        strategyFocus = "Short Answer · Summary Completion",
        recommendedMinutes = 18,
        questionTypesPreview = "Short Answer · Summary · Multiple Choice",
        paragraphs = listOf(
            "A. Historically, scholars reconstructed the origins and spread of human populations almost entirely from excavated tools and fossilised bones. Beginning in the 1950s, however, researchers adopted far more objective biological methods. Historians of migration now speak of an 'archaeology of the living body', drawing historical clues directly from inherited genetic material.",
            "B. The power of these biological methods is strikingly illustrated by research into when humans first populated the Americas. Anthropologists broadly agree that Northeast Asia and Siberia served as the staging ground for early settlers who crossed the Bering Strait into the New World. Modern genetic markers sampled from contemporary Native American communities have added decisive evidence to this migration timeline.",
            "C. Biological anthropologist Robert Williams focused on a blood-fluid protein called immunoglobulin G, whose variants—known as Gm allotypes—are shared among interbreeding groups. By measuring how closely the Gm allotypes of two populations resemble one another, scientists can estimate their genetic distance and infer how long ago the groups diverged.",
            "D. Over a twenty-year investigation, Williams and his team sampled more than 5,000 Indigenous people across western North America. Their data revealed that Gm allotypes divide into two principal clusters, one aligning with populations in Central and South America, while further testing showed that Aleut and Inuit peoples constitute a distinct third lineage. Combined with archaeological context, this pointed to three separate migration waves across the Bering Strait, the last occurring roughly 9,000 to 10,000 years ago as ancestors of modern Inuit and Aleut groups moved east from Northeast Asia.",
            "E. Independent genetic studies soon corroborated Williams's model. Geneticist Douglas Wallace examined mitochondrial DNA from blood samples collected across three geographically distant communities: the Pima-Papago of Arizona, the Maya of Mexico's Yucatan Peninsula, and the Ticuna of Brazil's upper Amazon. Just as Williams's protein analysis predicted, all three populations trace back to a single founding Paleo-Indian ancestral wave.",
            "F. Two complementary disciplines—dental anthropology and comparative linguistics—reinforce this three-wave picture. Dental specialist Christy Turner, an authority on inherited physical traits in human teeth, observed that crown and root structures are tightly controlled by genetics and barely altered by diet or climate. Examining thousands of ancient and modern specimens across both hemispheres, Turner linked most prehistoric Americans to northern Asian populations through traits such as shovel-shaped incisors, three-rooted lower first molars, and single-rooted upper first premolars. Calibrating rates of dental micro-evolution, he dated the initial Paleo-Indian movement to before 14,000 years ago, followed by two later arrivals of Na-Dene and Eskimo-Aleut groups.",
            "G. In linguistics, Joseph Greenberg argued from the 1950s onward that nearly all Native American tongues—apart from Na-Dene and Eskimo-Aleut—belong to a single vast 'Amerind' family, mirroring the three-migration framework. Although many fellow linguists initially favoured numerous smaller waves to explain the existence of over 1,000 Indigenous languages, genetic and dental evidence has lent substantial weight to Greenberg's thesis—even though scholars still advise treating proposed migration dates cautiously unless anchored by solid archaeological remains."
        ),
        questions = listOf(
            ReadingQuestionItem(
                id = "t2_q1", number = 1,
                groupTitle = "Questions 1–6 · Short Answer Questions",
                groupInstruction = "Answer the questions below using NO MORE THAN THREE WORDS from the passage.",
                typeLabel = "Short Answer", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Where does the 'archaeology of the living body' draw its historical clues from?",
                wordLimitHint = "NO MORE THAN THREE WORDS",
                acceptedAnswers = listOf("inherited genetic material", "genetic material"),
                evidenceQuote = "Historians of migration now speak of an 'archaeology of the living body', drawing historical clues directly from inherited genetic material.",
                explanation = "Paragraph A states that clues are drawn directly from inherited genetic material."
            ),
            ReadingQuestionItem(
                id = "t2_q2", number = 2,
                groupTitle = "Questions 1–6 · Short Answer Questions",
                groupInstruction = "Answer the questions below using NO MORE THAN THREE WORDS from the passage.",
                typeLabel = "Short Answer", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Which blood-fluid protein did Robert Williams investigate?",
                wordLimitHint = "NO MORE THAN THREE WORDS",
                acceptedAnswers = listOf("immunoglobulin G"),
                evidenceQuote = "Biological anthropologist Robert Williams focused on a blood-fluid protein called immunoglobulin G",
                explanation = "Paragraph C identifies the blood protein as immunoglobulin G."
            ),
            ReadingQuestionItem(
                id = "t2_q3", number = 3,
                groupTitle = "Questions 1–6 · Short Answer Questions",
                groupInstruction = "Answer the questions below using NO MORE THAN THREE WORDS from the passage.",
                typeLabel = "Short Answer", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "What can scientists estimate by comparing the Gm allotypes of two populations?",
                wordLimitHint = "NO MORE THAN THREE WORDS",
                acceptedAnswers = listOf("genetic distance", "their genetic distance"),
                evidenceQuote = "By measuring how closely the Gm allotypes of two populations resemble one another, scientists can estimate their genetic distance",
                explanation = "Paragraph C notes that comparing Gm allotypes allows scientists to estimate genetic distance."
            ),
            ReadingQuestionItem(
                id = "t2_q4", number = 4,
                groupTitle = "Questions 1–6 · Short Answer Questions",
                groupInstruction = "Answer the questions below using NO MORE THAN THREE WORDS from the passage.",
                typeLabel = "Short Answer", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Which geneticist analysed mitochondrial DNA from three geographically distant Indigenous groups?",
                wordLimitHint = "NO MORE THAN THREE WORDS",
                acceptedAnswers = listOf("Douglas Wallace"),
                evidenceQuote = "Geneticist Douglas Wallace examined mitochondrial DNA from blood samples collected across three geographically distant communities",
                explanation = "Paragraph E names Douglas Wallace as the geneticist who studied mitochondrial DNA."
            ),
            ReadingQuestionItem(
                id = "t2_q5", number = 5,
                groupTitle = "Questions 1–6 · Short Answer Questions",
                groupInstruction = "Answer the questions below using NO MORE THAN THREE WORDS from the passage.",
                typeLabel = "Short Answer", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Alongside comparative linguistics, which other discipline reinforced the three-wave migration model?",
                wordLimitHint = "NO MORE THAN THREE WORDS",
                acceptedAnswers = listOf("dental anthropology", "study of teeth", "human teeth"),
                evidenceQuote = "Two complementary disciplines—dental anthropology and comparative linguistics—reinforce this three-wave picture.",
                explanation = "Paragraph F identifies dental anthropology as the second complementary field."
            ),
            ReadingQuestionItem(
                id = "t2_q6", number = 6,
                groupTitle = "Questions 1–6 · Short Answer Questions",
                groupInstruction = "Answer the questions below using NO MORE THAN THREE WORDS from the passage.",
                typeLabel = "Short Answer", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Who is described as an authority on inherited physical traits in human teeth?",
                wordLimitHint = "NO MORE THAN THREE WORDS",
                acceptedAnswers = listOf("Christy Turner"),
                evidenceQuote = "Dental specialist Christy Turner, an authority on inherited physical traits in human teeth",
                explanation = "Paragraph F introduces Christy Turner as the dental anthropology specialist."
            ),
            ReadingQuestionItem(
                id = "t2_q7", number = 7,
                groupTitle = "Questions 7–10 · Summary Completion",
                groupInstruction = "Complete the summary using NO MORE THAN TWO WORDS AND/OR A NUMBER from the passage.",
                contextLead = "Origins of Biological Migration Studies",
                typeLabel = "Summary Completion", strategyTag = "Detail Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Beginning in the ______, researchers adopted more objective biological techniques alongside archaeological excavation.",
                wordLimitHint = "NO MORE THAN TWO WORDS / A NUMBER",
                acceptedAnswers = listOf("1950s"),
                evidenceQuote = "Beginning in the 1950s, however, researchers adopted far more objective biological methods.",
                explanation = "Paragraph A identifies the 1950s as the shift toward objective biological methods."
            ),
            ReadingQuestionItem(
                id = "t2_q8", number = 8,
                groupTitle = "Questions 7–10 · Summary Completion",
                groupInstruction = "Complete the summary using NO MORE THAN TWO WORDS AND/OR A NUMBER from the passage.",
                typeLabel = "Summary Completion", strategyTag = "Detail Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Early human settlers moved out of Northeast Asia and Siberia across the ______ into the Americas.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("Bering Strait"),
                evidenceQuote = "early settlers who crossed the Bering Strait into the New World.",
                explanation = "Paragraph B names the Bering Strait as the crossing route."
            ),
            ReadingQuestionItem(
                id = "t2_q9", number = 9,
                groupTitle = "Questions 7–10 · Summary Completion",
                groupInstruction = "Complete the summary using NO MORE THAN TWO WORDS AND/OR A NUMBER from the passage.",
                typeLabel = "Summary Completion", strategyTag = "Detail Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Joseph Greenberg proposed that most Native American tongues belong to one large ______ family.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("Amerind"),
                evidenceQuote = "nearly all Native American tongues—apart from Na-Dene and Eskimo-Aleut—belong to a single vast 'Amerind' family",
                explanation = "Paragraph G gives the name 'Amerind' for Greenberg's proposed language family."
            ),
            ReadingQuestionItem(
                id = "t2_q10", number = 10,
                groupTitle = "Questions 7–10 · Summary Completion",
                groupInstruction = "Choose the best answer based on Paragraph G.",
                typeLabel = "Multiple Choice", strategyTag = "Inference",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "What caution does the writer express about the migration dates proposed by genetic, dental, and linguistic models?",
                options = listOf(
                    "They should be treated carefully unless backed by solid archaeological evidence.",
                    "They prove that more than twenty separate migration waves occurred.",
                    "They completely contradict mitochondrial DNA evidence from South America.",
                    "They show that dental traits change rapidly in cold climates."
                ),
                correctIndex = 0,
                evidenceQuote = "scholars still advise treating proposed migration dates cautiously unless anchored by solid archaeological remains.",
                explanation = "Paragraph G closes by reminding readers that migration dates require caution without hard archaeological backing."
            )
        )
    ),

    // TEST 3 — Adapted from "The True Cost of Food"
    AcademicReadingTest(
        number = 3,
        id = "rd_test_03_true_cost_food",
        title = "Hidden Accounting: The Ecological Price of Modern Food",
        subtitle = "Agricultural externalities, public subsidies, and greener farming standards",
        category = ReadingCategory.SOCIETY_ECONOMY,
        strategyFocus = "Paragraph Matching · One-Word Fill · Y/N/NG",
        recommendedMinutes = 18,
        questionTypesPreview = "Paragraph Match · Sentence Fill · Yes/No/NG",
        paragraphs = listOf(
            "A. Over the past four decades, retail grocery prices across Western economies have fallen steadily in real terms compared with 1960. Yet the apparent bargain at the checkout masks an escalating bill that is rarely settled in cash. Intensive food production has lowered sticker prices while inflicting severe collateral harm: polluted waterways, degraded topsoil, dwindling farmland wildlife, compromised livestock welfare, and growing risks to human health.",
            "B. The shift unfolded in rapid stages—first mechanical tractors, then synthetic fertilisers and chemical pesticides, followed by vast monocultures, industrial feedlots, and modern genetic crop engineering. Fifty years of relentless intensification multiplied harvests dramatically, but the ecological toll has been immense. Across rural Britain, once-familiar farmland birds such as skylarks, lapwings, grey partridges, and corn buntings have vanished alongside wildflowers and pollinating insects. Thousands of kilometres of hedgerows and countless ponds have disappeared, while commercial salmon cages have damaged wild salmon runs in rivers and coastal lochs across both Scotland and Ireland. Equally troubling is the loss of natural soil fertility and rapid algal blooms choking freshwater lakes fed by fertiliser runoff.",
            "C. Seen collectively, these changes resemble an ecological battleground, yet diners seldom connect supermarket aisles with rural decline. Economists classify such unpriced harms as externalities—consequences generated outside the market transaction between grower and shopper. Some communities regard the loss of hedgerows and birdsong as aesthetic rather than financial, yet society inevitably pays to repair the damage, meaning shoppers do not truly pay the full price of their meals.",
            "D. Those hidden social costs can nonetheless be measured. Professor Jules Pretty, Director of the Centre for Environment and Society at the University of Essex, led colleagues in tallying the annual external costs of British farming. Their calculations reached roughly 2,456 million euros in a single year—about 220 euros per hectare of arable and pasture land—nearly matching the total public financial assistance provided to UK farms by national authorities and the European Union combined, a figure Pretty regards as conservative.",
            "E. The itemised ledger is striking: 16.5 million euros to strip nitrates from water supplies, 57 million to clear phosphates and eroded soil, 126 million to restore wildlife habitats, 24 million for water companies to remove the parasite Cryptosporidium from drinking water, 122 million to eliminate pesticide residues, 1,115 million linked to greenhouse gas emissions driving climate change, 108 million for soil erosion and carbon loss, 176 million to combat food-borne illness, and 609 million to manage cattle disease. Pretty concludes that citizens effectively pay for supposedly cheap food three times over: once at the till, again through taxes funding farm subsidies, and a third time through taxes and utility bills cleaning up agricultural damage.",
            "F. Could the true cost of food decline in coming decades? Moving rapidly away from industrial farming is extraordinarily difficult in regions battling acute food insecurity. In wealthy nations such as Britain, however, where basic caloric supply is secure and the drawbacks of intensification are well documented, systemic reform is practical if carefully planned. Policymakers increasingly envision competitive agricultural sectors that sustain rural economies while meeting ambitious environmental, public-health, and animal-welfare goals.",
            "G. Replacing industrial agriculture overnight with certified organic farming may still prove too abrupt a leap for millions of growers and could push retail prices beyond the reach of lower-income households. As a realistic bridge, Pretty advocates a 'Greener Good Standard'—an intermediate benchmark that nudges the mainstream market toward lower agrochemical use, healthier soils, efficient water and energy management, stronger food security, and higher livestock welfare without demanding full organic conversion immediately. Though transformation will take years, it could gradually align farmers and shoppers around genuinely sustainable food."
        ),
        questions = listOf(
            ReadingQuestionItem(
                id = "t3_q1", number = 1,
                groupTitle = "Questions 1–6 · Matching Paragraph Information",
                groupInstruction = "Which paragraph (A–G) contains the following information? You may use any letter more than once.",
                typeLabel = "Paragraph Matching", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Converting entirely to organic farming might be too drastic a transition for many growers.",
                options = listOf("A", "B", "C", "D", "E", "F", "G"),
                correctIndex = 6,
                evidenceQuote = "Replacing industrial agriculture overnight with certified organic farming may still prove too abrupt a leap for millions of growers",
                explanation = "Paragraph G discusses why an immediate jump to organic farming may be impractical and proposes a 'Greener Good Standard'."
            ),
            ReadingQuestionItem(
                id = "t3_q2", number = 2,
                groupTitle = "Questions 1–6 · Matching Paragraph Information",
                groupInstruction = "Which paragraph (A–G) contains the following information?",
                typeLabel = "Paragraph Matching", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Policymakers want competitive farming systems that also satisfy environmental and welfare goals.",
                options = listOf("A", "B", "C", "D", "E", "F", "G"),
                correctIndex = 5,
                evidenceQuote = "Policymakers increasingly envision competitive agricultural sectors that sustain rural economies while meeting ambitious environmental, public-health, and animal-welfare goals.",
                explanation = "Paragraph F outlines government ambitions for competitive yet sustainable agriculture."
            ),
            ReadingQuestionItem(
                id = "t3_q3", number = 3,
                groupTitle = "Questions 1–6 · Matching Paragraph Information",
                groupInstruction = "Which paragraph (A–G) contains the following information?",
                typeLabel = "Paragraph Matching", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "An estimate comparing the hidden annual cost of UK farming to public and EU farm subsidies.",
                options = listOf("A", "B", "C", "D", "E", "F", "G"),
                correctIndex = 3,
                evidenceQuote = "nearly matching the total public financial assistance provided to UK farms by national authorities and the European Union combined",
                explanation = "Paragraph D presents Professor Pretty's 2,456-million-euro calculation alongside UK and EU assistance."
            ),
            ReadingQuestionItem(
                id = "t3_q4", number = 4,
                groupTitle = "Questions 1–6 · Matching Paragraph Information",
                groupInstruction = "Which paragraph (A–G) contains the following information?",
                typeLabel = "Paragraph Matching", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Retail grocery items cost less in real terms today in the West than they did in 1960.",
                options = listOf("A", "B", "C", "D", "E", "F", "G"),
                correctIndex = 0,
                evidenceQuote = "retail grocery prices across Western economies have fallen steadily in real terms compared with 1960.",
                explanation = "Paragraph A introduces the fall in Western retail food prices since 1960."
            ),
            ReadingQuestionItem(
                id = "t3_q5", number = 5,
                groupTitle = "Questions 1–6 · Matching Paragraph Information",
                groupInstruction = "Which paragraph (A–G) contains the following information?",
                typeLabel = "Paragraph Matching", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Why shoppers pay for their food three separate times through checkouts, subsidies, and cleanup costs.",
                options = listOf("A", "B", "C", "D", "E", "F", "G"),
                correctIndex = 4,
                evidenceQuote = "Pretty concludes that citizens effectively pay for supposedly cheap food three times over",
                explanation = "Paragraph E breaks down the itemised cleanup figures and concludes that citizens pay three times."
            ),
            ReadingQuestionItem(
                id = "t3_q6", number = 6,
                groupTitle = "Questions 1–6 · Matching Paragraph Information",
                groupInstruction = "Which paragraph (A–G) contains the following information?",
                typeLabel = "Paragraph Matching", strategyTag = "Scanning",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Nutrient runoff from fields is causing rapid algal growth in freshwater lakes.",
                options = listOf("A", "B", "C", "D", "E", "F", "G"),
                correctIndex = 1,
                evidenceQuote = "rapid algal blooms choking freshwater lakes fed by fertiliser runoff.",
                explanation = "Paragraph B details algal blooms caused by agricultural fertiliser runoff."
            ),
            ReadingQuestionItem(
                id = "t3_q7", number = 7,
                groupTitle = "Questions 7–10 · Sentence Completion",
                groupInstruction = "Complete each sentence with ONE WORD ONLY from the passage.",
                typeLabel = "Sentence Completion", strategyTag = "Detail Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Thousands of kilometres of ______ and many rural ponds have been lost over recent decades.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("hedgerows"),
                evidenceQuote = "Thousands of kilometres of hedgerows and countless ponds have disappeared",
                explanation = "Paragraph B notes the disappearance of thousands of kilometres of hedgerows."
            ),
            ReadingQuestionItem(
                id = "t3_q8", number = 8,
                groupTitle = "Questions 7–10 · Sentence Completion",
                groupInstruction = "Complete each sentence with ONE WORD ONLY from the passage.",
                typeLabel = "Sentence Completion", strategyTag = "Detail Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Economists refer to environmental harms excluded from the checkout price as ______.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("externalities"),
                evidenceQuote = "Economists classify such unpriced harms as externalities",
                explanation = "Paragraph C defines unpriced ecological costs as externalities."
            ),
            ReadingQuestionItem(
                id = "t3_q9", number = 9,
                groupTitle = "Questions 7–10 · Sentence Completion",
                groupInstruction = "Complete each sentence with ONE WORD ONLY from the passage.",
                typeLabel = "Sentence Completion", strategyTag = "Detail Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Water utilities spend 24 million euros annually removing the parasite ______ from drinking supplies.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("Cryptosporidium"),
                evidenceQuote = "24 million for water companies to remove the parasite Cryptosporidium from drinking water",
                explanation = "Paragraph E lists Cryptosporidium as the waterborne parasite removed by water utilities."
            ),
            ReadingQuestionItem(
                id = "t3_q10", number = 10,
                groupTitle = "Questions 7–10 · Sentence Completion",
                groupInstruction = "Complete each sentence with ONE WORD ONLY from the passage.",
                typeLabel = "Sentence Completion", strategyTag = "Detail Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Higher prices under purely ______ production could place food beyond the budget of poorer families.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("organic"),
                evidenceQuote = "certified organic farming may still prove too abrupt a leap... and could push retail prices beyond the reach of lower-income households.",
                explanation = "Paragraph G warns that purely organic farming could make groceries unaffordable for lower-income households."
            ),
            ReadingQuestionItem(
                id = "t3_q11", number = 11,
                groupTitle = "Questions 11–12 · Yes / No / Not Given",
                groupInstruction = "Do the following statements agree with the claims of the writer?",
                typeLabel = "Yes / No / Not Given", strategyTag = "Claim Verification",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "A 'Greener Good Standard' could steer mainstream farming toward more sustainable practices without requiring full organic conversion.",
                options = listOf("Yes", "No", "Not Given"),
                correctIndex = 0,
                evidenceQuote = "Pretty advocates a 'Greener Good Standard'—an intermediate benchmark that nudges the mainstream market toward lower agrochemical use... without demanding full organic conversion immediately.",
                explanation = "Paragraph G explicitly supports this claim (Yes)."
            ),
            ReadingQuestionItem(
                id = "t3_q12", number = 12,
                groupTitle = "Questions 11–12 · Yes / No / Not Given",
                groupInstruction = "Do the following statements agree with the claims of the writer?",
                typeLabel = "Yes / No / Not Given", strategyTag = "Trap Detection",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Commercial salmon farming has harmed wild salmon runs exclusively in Scotland.",
                options = listOf("Yes", "No", "Not Given"),
                correctIndex = 1,
                evidenceQuote = "commercial salmon cages have damaged wild salmon runs in rivers and coastal lochs across both Scotland and Ireland.",
                explanation = "Paragraph B states both Scotland and Ireland are affected, contradicting 'exclusively in Scotland' (No)."
            )
        )
    ),

    // TEST 4 — Adapted from "Educating Psyche"
    AcademicReadingTest(
        number = 4,
        id = "rd_test_04_educating_psyche",
        title = "Peripheral Memory and the Suggestopedic Classroom",
        subtitle = "Unconscious retention, baroque music sessions, and the authority of ritual",
        category = ReadingCategory.MIND_LANGUAGE,
        strategyFocus = "Multiple Choice · True/False/NG · Summary",
        recommendedMinutes = 18,
        questionTypesPreview = "Multiple Choice · True/False/NG · Summary",
        paragraphs = listOf(
            "A. In his book Educating Psyche, educator Bernie Neville examines an unconventional vision of learning centred on emotion, imagination, and unconscious mental absorption. One of the most intriguing frameworks explored in the book is the theory of suggestion developed by Bulgarian psychiatrist Georgi Lozanov.",
            "B. Lozanov's work investigates how conscious focus and unconscious absorption interact inside the brain. He cites both laboratory findings and everyday experience showing that incidental impressions frequently outlast deliberately studied material. Months after reading a textbook, learners often forget the arguments while vividly recalling the cover colour, the typeface, or the desk where they sat. Similarly, students who strain to absorb a dense lecture later remember the speaker's gestures and the room layout far better than the syllabus—details that may resurface effortlessly during imagination exercises or psychodrama even when the lecture content seems lost.",
            "C. According to Lozanov, strenuous memorisation triggers physical tension and mental fatigue that actually hinder retention. Rather than fighting the brain's natural bias toward peripheral cues, his teaching system—known as suggestopedia—reverses conventional focus: students direct conscious attention to peripheral elements such as music and atmosphere, allowing the syllabus itself to enter long-term 'reserve' memory effortlessly.",
            "D. Foreign-language classes illustrate how the revised 1980s variant operates. An initial concert session unfolds in two phases. First, while classical works by Mozart, Beethoven, or Brahms play, the instructor reads a vocabulary dialogue slowly in rhythm with the music as learners follow silently in their printed texts. In the second phase, set to steady baroque pieces by Bach, Corelli, or Handel, the teacher reads in a calm conversational voice while students close their books and listen purely to the music rather than trying to study.",
            "E. Preparation begins before the first lesson. Through orientation talks and conversations with enthusiastic former students, newcomers build high expectations that acquiring hundreds of new foreign words will feel natural and enjoyable. During an introductory overview, the teacher previews the material without drilling it and explicitly instructs learners not to attempt conscious memorisation.",
            "F. Several hours after the musical concert, a follow-up class activates recall indirectly. Rather than testing flashcards or reciting word lists, learners communicate immediately through lively games, sketches, and roleplay—activities rarely paired with such rapid vocabulary loads in traditional classrooms. Proponents report that students can absorb up to a thousand foreign words alongside grammar and idioms with remarkably little strain.",
            "G. Early in his career, Lozanov experimented with direct suggestion during sleep, hypnosis, and meditative trances, yet he concluded that altered states were unnecessary. Practices such as yoga, meditation, and healing rituals work largely as psychological placebos—and Lozanov openly admits that the formal choreography of suggestopedia functions as a placebo as well. To unlock the brain's reserve capacity, however, any placebo requires institutional authority, much like a physician prescribing a capsule with strict timing instructions. Consequently, Lozanov insists that sessions follow precise protocols led by accredited instructors.",
            "H. Although suggestopedia attracted international attention in modern language education, many teachers attempting to imitate it have achieved disappointing results. Observers often attribute these mediocre outcomes to an unconvincing placebo effect: when students lack trust in the method—especially because it lacks the arduous study routines they equate with genuine schooling—they remain sceptical and unmotivated."
        ),
        questions = listOf(
            ReadingQuestionItem(
                id = "t4_q1", number = 1,
                groupTitle = "Questions 1–4 · Multiple Choice",
                groupInstruction = "Choose the correct letter, A, B, C, or D.",
                typeLabel = "Multiple Choice", strategyTag = "Main Idea",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "What is the central focus of Bernie Neville's book Educating Psyche?",
                options = listOf(
                    "An unconventional approach to learning involving emotion, imagination, and unconscious processes",
                    "A clinical manual for administering medical hypnosis in hospitals",
                    "A historical biography of baroque and classical European composers",
                    "A statistical review of traditional vocabulary flashcards"
                ),
                correctIndex = 0,
                evidenceQuote = "examines an unconventional vision of learning centred on emotion, imagination, and unconscious mental absorption.",
                explanation = "Paragraph A states that Neville's book explores an unconventional approach to learning rooted in emotion, imagination, and unconscious absorption."
            ),
            ReadingQuestionItem(
                id = "t4_q2", number = 2,
                groupTitle = "Questions 1–4 · Multiple Choice",
                groupInstruction = "Choose the correct letter, A, B, C, or D.",
                typeLabel = "Multiple Choice", strategyTag = "Paraphrasing",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Why does the writer mention recalling a textbook's typeface or a lecturer's gestures?",
                options = listOf(
                    "To prove that reading textbooks is less effective than attending lectures",
                    "To illustrate Lozanov's claim that peripheral details often outlast deliberately studied content",
                    "To argue that students should sit near the front of lecture halls",
                    "To recommend hypnosis as a routine exam revision tool"
                ),
                correctIndex = 1,
                evidenceQuote = "incidental impressions frequently outlast deliberately studied material. Months after reading a textbook, learners often forget the arguments while vividly recalling the cover colour, the typeface",
                explanation = "Paragraph B uses everyday book and lecture memories to support Lozanov's observation about durable peripheral memory."
            ),
            ReadingQuestionItem(
                id = "t4_q3", number = 3,
                groupTitle = "Questions 1–4 · Multiple Choice",
                groupInstruction = "Choose the correct letter, A, B, C, or D.",
                typeLabel = "Multiple Choice", strategyTag = "Detail Comprehension",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "In suggestopedia, how do teachers help learners store curriculum content?",
                options = listOf(
                    "By requiring silent nightly memorisation of 1,000 flashcards",
                    "By shifting conscious focus toward peripheral cues such as music and atmosphere",
                    "By testing grammar rules immediately during the introductory talk",
                    "By conducting lessons while students are asleep"
                ),
                correctIndex = 1,
                evidenceQuote = "students direct conscious attention to peripheral elements such as music and atmosphere, allowing the syllabus itself to enter long-term 'reserve' memory effortlessly.",
                explanation = "Paragraph C explains that suggestopedia directs conscious attention to peripheral elements so the syllabus enters reserve memory."
            ),
            ReadingQuestionItem(
                id = "t4_q4", number = 4,
                groupTitle = "Questions 1–4 · Multiple Choice",
                groupInstruction = "Choose the correct letter, A, B, C, or D.",
                typeLabel = "Multiple Choice", strategyTag = "Inference",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "According to Paragraph H, why do some teachers obtain mediocre results when copying suggestopedia?",
                options = listOf(
                    "Classical music recordings are too expensive for public schools",
                    "Learners do not trust a relaxed method that lacks the hard effort they expect from study",
                    "Follow-up roleplay classes take too many weeks to schedule",
                    "Lozanov never published guidelines for language instruction"
                ),
                correctIndex = 1,
                evidenceQuote = "when students lack trust in the method—especially because it lacks the arduous study routines they equate with genuine schooling—they remain sceptical",
                explanation = "Paragraph H links weak outcomes to an inadequate placebo effect when learners doubt a method without traditional hard toil."
            ),
            ReadingQuestionItem(
                id = "t4_q5", number = 5,
                groupTitle = "Questions 5–8 · True / False / Not Given",
                groupInstruction = "Do the following statements agree with the information in the passage?",
                typeLabel = "True / False / Not Given", strategyTag = "Detail Verification",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "During the second part of the musical concert, students keep their books closed and focus on the baroque music.",
                options = listOf("True", "False", "Not Given"),
                correctIndex = 0,
                evidenceQuote = "In the second phase, set to steady baroque pieces... students close their books and listen purely to the music",
                explanation = "Paragraph D confirms that books are closed during the baroque phase (True)."
            ),
            ReadingQuestionItem(
                id = "t4_q6", number = 6,
                groupTitle = "Questions 5–8 · True / False / Not Given",
                groupInstruction = "Do the following statements agree with the information in the passage?",
                typeLabel = "True / False / Not Given", strategyTag = "Detail Verification",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "The games and roleplays used in suggestopedic follow-up classes are typical of conventional classrooms.",
                options = listOf("True", "False", "Not Given"),
                correctIndex = 1,
                evidenceQuote = "lively games, sketches, and roleplay—activities rarely paired with such rapid vocabulary loads in traditional classrooms.",
                explanation = "Paragraph F contrasts these indirect communicative activities with traditional classrooms (False)."
            ),
            ReadingQuestionItem(
                id = "t4_q7", number = 7,
                groupTitle = "Questions 5–8 · True / False / Not Given",
                groupInstruction = "Do the following statements agree with the information in the passage?",
                typeLabel = "True / False / Not Given", strategyTag = "Evidence Check",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Most university professors polled in Europe prefer suggestopedia over conventional language teaching.",
                options = listOf("True", "False", "Not Given"),
                correctIndex = 2,
                evidenceQuote = "Although suggestopedia attracted international attention in modern language education, many teachers attempting to imitate it have achieved disappointing results.",
                explanation = "The passage never mentions any survey of European university professors' preferences (Not Given)."
            ),
            ReadingQuestionItem(
                id = "t4_q8", number = 8,
                groupTitle = "Questions 5–8 · True / False / Not Given",
                groupInstruction = "Do the following statements agree with the information in the passage?",
                typeLabel = "True / False / Not Given", strategyTag = "Detail Verification",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Lozanov eventually decided that hypnosis and sleep-learning were essential to his teaching method.",
                options = listOf("True", "False", "Not Given"),
                correctIndex = 1,
                evidenceQuote = "Lozanov experimented with direct suggestion during sleep, hypnosis, and meditative trances, yet he concluded that altered states were unnecessary.",
                explanation = "Paragraph G explicitly says Lozanov concluded these altered states were unnecessary (False)."
            ),
            ReadingQuestionItem(
                id = "t4_q9", number = 9,
                groupTitle = "Questions 9–12 · Summary Completion",
                groupInstruction = "Complete the summary using NO MORE THAN TWO WORDS from the passage.",
                contextLead = "Authority & Results in Suggestopedia",
                typeLabel = "Summary Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Lozanov acknowledges that the formal choreography surrounding suggestopedia acts as a psychological ______.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("placebo"),
                evidenceQuote = "Lozanov openly admits that the formal choreography of suggestopedia functions as a placebo as well.",
                explanation = "Paragraph G states the choreography functions as a placebo."
            ),
            ReadingQuestionItem(
                id = "t4_q10", number = 10,
                groupTitle = "Questions 9–12 · Summary Completion",
                groupInstruction = "Complete the summary using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Summary Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "To unlock the brain's reserve capacity, a placebo must be delivered with institutional ______.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("authority"),
                evidenceQuote = "To unlock the brain's reserve capacity, however, any placebo requires institutional authority",
                explanation = "Paragraph G notes that effectiveness depends on institutional authority."
            ),
            ReadingQuestionItem(
                id = "t4_q11", number = 11,
                groupTitle = "Questions 9–12 · Summary Completion",
                groupInstruction = "Complete the summary using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Summary Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Lozanov insists that classes follow strict protocols taught by ______ instructors.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("accredited"),
                evidenceQuote = "Lozanov insists that sessions follow precise protocols led by accredited instructors.",
                explanation = "Paragraph G specifies accredited instructors."
            ),
            ReadingQuestionItem(
                id = "t4_q12", number = 12,
                groupTitle = "Questions 9–12 · Summary Completion",
                groupInstruction = "Complete the summary using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Summary Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Imitators who fail to inspire learner faith frequently report ______ outcomes.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("mediocre", "disappointing"),
                evidenceQuote = "Observers often attribute these mediocre outcomes to an unconvincing placebo effect",
                explanation = "Paragraph H describes these results as mediocre (or disappointing)."
            )
        )
    ),

    // TEST 5 — Adapted from "Lost for Words"
    AcademicReadingTest(
        number = 5,
        id = "rd_test_05_lost_for_words",
        title = "Vanishing Voices: The Global Erosion of Linguistic Diversity",
        subtitle = "Endangered languages, economic pressures, and bilingual revitalisation",
        category = ReadingCategory.MIND_LANGUAGE,
        strategyFocus = "Summary · Matching Researchers · Y/N/NG",
        recommendedMinutes = 18,
        questionTypesPreview = "Summary · Matching Features · Yes/No/NG",
        paragraphs = listOf(
            "A. Across the Navajo Nation spanning four states in the American Southwest, the ancestral tongue is quietly receding. Fluent speakers are increasingly middle-aged or elderly; although some schools offer Navajo classes, core instruction runs in English, as do road signs, grocery labels, and local newspapers. Many linguists doubt that native Navajo speakers will remain a century from now. Globally, half of roughly 6,800 living languages could vanish within two generations—averaging one lost tongue every ten days. Evolutionary biologist Mark Pagel at the University of Reading describes this contraction as a linguistic mass extinction heading toward a world dominated by three or four global languages.",
            "B. Historically, geographical isolation nurtured extraordinary linguistic variety: only about 250 languages boast over a million speakers, whereas at least 3,000 have fewer than 2,500. Yet raw population size alone does not determine survival. Navajo counts roughly 150,000 speakers and is still classified as endangered. According to Michael Krauss, director of the Alaska Native Language Center in Fairbanks, the decisive metric is speaker age: a tongue spoken daily by children remains resilient, whereas one spoken exclusively by elders faces imminent extinction.",
            "C. Why do families stop passing on their mother tongue? Nicholas Ostler of Britain's Foundation for Endangered Languages traces the shift to a crisis of confidence whenever a small community sits beside a wealthier dominant society. As pride falters, teenagers often turn away from inherited customs and language. At other times, suppression has been deliberate: governments seeking national uniformity have restricted minority languages in civic life or run boarding schools strictly in the majority tongue.",
            "D. Yet Salikoko Mufwene, chair of linguistics at the University of Chicago, contends that economic globalisation poses an even sharper threat than state decrees. Minority speakers rarely abandon cultural pride willingly, he argues; rather, they respond to commercial reality when jobs and trade operate in a dominant language. Still, losing a language carries steep costs. Linguists lose irreplaceable data on human evolution when unrecorded tongues disappear, and because language is woven tightly into worldview, shifting away from Navajo or any ancestral tongue diminishes cultural heritage. Pagel adds that learning different languages shapes neural pathways and conceptual connections, meaning linguistic extinction narrows humanity's cognitive perspectives.",
            "E. Even so, renewed pride in cultural identity is slowing the darkest forecasts. Doug Whalen, founder of the Endangered Language Fund in Connecticut, emphasises that widespread bilingualism—mastering both an ancestral tongue and a global language—is essential if endangered languages are to endure. Immersion preschools in New Zealand have revitalised Maori among children, while comparable initiatives in Hawaii have cultivated roughly 8,000 new Polynesian speakers. In California, 'master-apprentice' schemes pair volunteers with elder fluent speakers to learn a traditional craft such as basket weaving entirely in the endangered language, achieving conversational fluency after about 300 hours.",
            "F. Still, Mufwene cautions that keeping a language alive solely in classrooms or archives differs from thriving everyday usage—likening passive preservation to sealing fruit inside a jar. Nevertheless, written documentation has historically enabled dormant languages to be revived generations later, inspiring many indigenous communities to design written scripts where none previously existed."
        ),
        questions = listOf(
            ReadingQuestionItem(
                id = "t5_q1", number = 1,
                groupTitle = "Questions 1–4 · Summary Completion",
                groupInstruction = "Complete the summary using NO MORE THAN TWO WORDS from the passage.",
                contextLead = "Global Language Diversity & Revival",
                typeLabel = "Summary Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "The planet's roughly 6,800 languages developed largely because of geographical ______.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("isolation"),
                evidenceQuote = "Historically, geographical isolation nurtured extraordinary linguistic variety",
                explanation = "Paragraph B states that geographical isolation nurtured linguistic diversity."
            ),
            ReadingQuestionItem(
                id = "t5_q2", number = 2,
                groupTitle = "Questions 1–4 · Summary Completion",
                groupInstruction = "Complete the summary using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Summary Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Today, state policies and ______ are driving a rapid drop in linguistic diversity.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("economic globalisation", "economic globalization", "globalisation", "globalization"),
                evidenceQuote = "economic globalisation poses an even sharper threat than state decrees.",
                explanation = "Paragraph D identifies economic globalisation alongside government policies."
            ),
            ReadingQuestionItem(
                id = "t5_q3", number = 3,
                groupTitle = "Questions 1–4 · Summary Completion",
                groupInstruction = "Complete the summary using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Summary Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "Growing appreciation of ______ is helping counter the bleakest extinction forecasts.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("cultural identity"),
                evidenceQuote = "Even so, renewed pride in cultural identity is slowing the darkest forecasts.",
                explanation = "Paragraph E highlights renewed pride in cultural identity."
            ),
            ReadingQuestionItem(
                id = "t5_q4", number = 4,
                groupTitle = "Questions 1–4 · Summary Completion",
                groupInstruction = "Complete the summary using NO MORE THAN TWO WORDS from the passage.",
                typeLabel = "Summary Completion", strategyTag = "Scanning",
                kind = ReadingQuestionKind.TEXT_INPUT,
                prompt = "In California's master-apprentice schemes, volunteers learn a ______ such as basket weaving strictly in the endangered tongue.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("traditional craft", "craft"),
                evidenceQuote = "pair volunteers with elder fluent speakers to learn a traditional craft such as basket weaving entirely in the endangered language",
                explanation = "Paragraph E specifies learning a traditional craft like basket weaving."
            ),
            ReadingQuestionItem(
                id = "t5_q5", number = 5,
                groupTitle = "Questions 5–9 · Matching Researchers",
                groupInstruction = "Match each statement with the correct specialist (A–E). You may use any letter more than once.",
                referenceBox = listOf(
                    "A. Michael Krauss",
                    "B. Salikoko Mufwene",
                    "C. Nicholas Ostler",
                    "D. Mark Pagel",
                    "E. Doug Whalen"
                ),
                typeLabel = "Matching Features", strategyTag = "Attribution",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Endangered tongues will only survive if communities embrace widespread bilingualism.",
                options = listOf("A · Michael Krauss", "B · Salikoko Mufwene", "C · Nicholas Ostler", "D · Mark Pagel", "E · Doug Whalen"),
                correctIndex = 4,
                evidenceQuote = "Doug Whalen... emphasises that widespread bilingualism—mastering both an ancestral tongue and a global language—is essential",
                explanation = "Paragraph E attributes this point directly to Doug Whalen."
            ),
            ReadingQuestionItem(
                id = "t5_q6", number = 6,
                groupTitle = "Questions 5–9 · Matching Researchers",
                groupInstruction = "Match each statement with the correct specialist (A–E).",
                typeLabel = "Matching Features", strategyTag = "Attribution",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Merely archiving a language without everyday use is like preserving fruit in a jar.",
                options = listOf("A · Michael Krauss", "B · Salikoko Mufwene", "C · Nicholas Ostler", "D · Mark Pagel", "E · Doug Whalen"),
                correctIndex = 1,
                evidenceQuote = "Mufwene cautions that keeping a language alive solely in classrooms or archives differs from thriving everyday usage—likening passive preservation to sealing fruit inside a jar.",
                explanation = "Paragraph F quotes Salikoko Mufwene on the jar analogy."
            ),
            ReadingQuestionItem(
                id = "t5_q7", number = 7,
                groupTitle = "Questions 5–9 · Matching Researchers",
                groupInstruction = "Match each statement with the correct specialist (A–E).",
                typeLabel = "Matching Features", strategyTag = "Attribution",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "The language we speak can physically shape our neural pathways and how we connect ideas.",
                options = listOf("A · Michael Krauss", "B · Salikoko Mufwene", "C · Nicholas Ostler", "D · Mark Pagel", "E · Doug Whalen"),
                correctIndex = 3,
                evidenceQuote = "Pagel adds that learning different languages shapes neural pathways and conceptual connections",
                explanation = "Paragraph D attributes the cognitive/neural perspective to Mark Pagel."
            ),
            ReadingQuestionItem(
                id = "t5_q8", number = 8,
                groupTitle = "Questions 5–9 · Matching Researchers",
                groupInstruction = "Match each statement with the correct specialist (A–E).",
                typeLabel = "Matching Features", strategyTag = "Attribution",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Adolescents often distance themselves from traditional culture when surrounded by a wealthier society.",
                options = listOf("A · Michael Krauss", "B · Salikoko Mufwene", "C · Nicholas Ostler", "D · Mark Pagel", "E · Doug Whalen"),
                correctIndex = 2,
                evidenceQuote = "Nicholas Ostler... traces the shift to a crisis of confidence... teenagers often turn away from inherited customs and language.",
                explanation = "Paragraph C credits Nicholas Ostler with this observation."
            ),
            ReadingQuestionItem(
                id = "t5_q9", number = 9,
                groupTitle = "Questions 5–9 · Matching Researchers",
                groupInstruction = "Match each statement with the correct specialist (A–E).",
                typeLabel = "Matching Features", strategyTag = "Attribution",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "A language's true vulnerability depends primarily on whether young children still speak it.",
                options = listOf("A · Michael Krauss", "B · Salikoko Mufwene", "C · Nicholas Ostler", "D · Mark Pagel", "E · Doug Whalen"),
                correctIndex = 0,
                evidenceQuote = "According to Michael Krauss... the decisive metric is speaker age: a tongue spoken daily by children remains resilient",
                explanation = "Paragraph B cites Michael Krauss on speaker age as the critical factor."
            ),
            ReadingQuestionItem(
                id = "t5_q10", number = 10,
                groupTitle = "Questions 10–12 · Yes / No / Not Given",
                groupInstruction = "Do the following statements agree with the views of the writer?",
                typeLabel = "Yes / No / Not Given", strategyTag = "Claim Verification",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Navajo is endangered primarily because it currently has fewer than 2,500 speakers.",
                options = listOf("Yes", "No", "Not Given"),
                correctIndex = 1,
                evidenceQuote = "Navajo counts roughly 150,000 speakers and is still classified as endangered... the decisive metric is speaker age",
                explanation = "Navajo has about 150,000 speakers—it is endangered because most speakers are older, not because it has under 2,500 speakers (No)."
            ),
            ReadingQuestionItem(
                id = "t5_q11", number = 11,
                groupTitle = "Questions 10–12 · Yes / No / Not Given",
                groupInstruction = "Do the following statements agree with the views of the writer?",
                typeLabel = "Yes / No / Not Given", strategyTag = "Inference",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "Possessing a substantial number of native speakers does not automatically guarantee a language's future.",
                options = listOf("Yes", "No", "Not Given"),
                correctIndex = 0,
                evidenceQuote = "Yet raw population size alone does not determine survival. Navajo counts roughly 150,000 speakers and is still classified as endangered.",
                explanation = "Paragraph B directly affirms this point (Yes)."
            ),
            ReadingQuestionItem(
                id = "t5_q12", number = 12,
                groupTitle = "Questions 10–12 · Yes / No / Not Given",
                groupInstruction = "Do the following statements agree with the views of the writer?",
                typeLabel = "Yes / No / Not Given", strategyTag = "Evidence Check",
                kind = ReadingQuestionKind.CHOICE,
                prompt = "National parliaments should impose financial penalties on media companies that ignore minority languages.",
                options = listOf("Yes", "No", "Not Given"),
                correctIndex = 2,
                evidenceQuote = "governments seeking national uniformity have restricted minority languages in civic life",
                explanation = "The passage mentions historical restrictions by governments, not financial penalties on media companies (Not Given)."
            )
        )
    )
)
