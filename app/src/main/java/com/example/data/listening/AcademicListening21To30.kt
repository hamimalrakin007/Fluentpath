package com.example.data.listening

import com.example.data.model.IeltsTrack
import com.example.util.ExaminerAccent

val AcademicListening21To30: List<ListeningDrillTest> = listOf(
    // AC-21 — Inspired by CAM IELTS Test 13 Part 4
    ListeningDrillTest(
        number = 21,
        id = "ac_listen_21_coastal_dunes",
        track = IeltsTrack.ACADEMIC,
        partLabel = "Part 4 · Geography Lecture",
        title = "Restoring Eroded Coastal Sand Dunes",
        subtitle = "Marram grass root webs, slatted wind fences, and why concrete seawalls backfire",
        topicTag = "Geography",
        recommendedAccent = ExaminerAccent.BRITISH,
        distractorFocus = "Soft vs hard coastal engineering",
        script = "Coastal sand dunes act as dynamic shock absorbers during winter storm surges, sacrificing sand from the upper beach to flatten incoming wave energy and rebuilding naturally during calm summer months. Yet mid-twentieth-century coastal towns frequently flattened dunes for parking lots or walled them off behind rigid concrete seawalls. Geomorphologists now realise rigid concrete walls often accelerate beach loss because storm waves slam straight into vertical stone and scour sand downward from the base. Modern 'soft engineering' restores living dunes instead. First, crews erect permeable wooden chestnut-paling fences perpendicular to prevailing winds; slowing wind velocity by half causes blowing dry sand to drop immediately into fresh ridges. Next, volunteers plant native marram grass, whose underground rhizomes stitch loose grains together and actually grow faster whenever buried by fresh sand. Finally, elevated timber boardwalks guide beachgoers over fragile crests so bare footprints don't carve wind-erosion 'blowouts'.",
        questions = listOf(
            ListeningQuestionItem(
                id = "ac21_q1", number = 1, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Why can rigid concrete seawalls worsen beach erosion during storms?",
                options = listOf(
                    "They block marram grass seeds from reaching the sea.",
                    "Waves striking vertical walls scour sand away from the base.",
                    "Concrete melts slowly in warm summer tides."
                ),
                correctIndex = 1,
                audioCue = "storm waves slam straight into vertical stone and scour sand downward from the base.",
                distractorNote = "Listen for the hydrodynamic drawback of hard engineering."
            ),
            ListeningQuestionItem(
                id = "ac21_q2", number = 2, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Permeable wooden fences trap windborne sand by cutting wind ________ roughly in half.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("velocity", "speed"),
                audioCue = "slowing wind velocity by half causes blowing dry sand to drop immediately",
                distractorNote = "Exact noun from the sand-trapping step."
            ),
            ListeningQuestionItem(
                id = "ac21_q3", number = 3, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Volunteers stabilise new sand ridges by planting native ________ grass.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("marram"),
                audioCue = "volunteers plant native marram grass, whose underground rhizomes stitch loose grains together",
                distractorNote = "Listen carefully for the plant species name."
            ),
            ListeningQuestionItem(
                id = "ac21_q4", number = 4, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "What unusual survival trait makes marram grass ideal for shifting dunes?",
                options = listOf(
                    "It grows more vigorously when buried by fresh drifting sand.",
                    "It floats intact across the ocean during hurricanes.",
                    "It needs no sunlight during winter months."
                ),
                correctIndex = 0,
                audioCue = "actually grow faster whenever buried by fresh sand.",
                distractorNote = "'Grows more vigorously' paraphrases 'grow faster'."
            ),
            ListeningQuestionItem(
                id = "ac21_q5", number = 5, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Elevated timber ________ protect fragile dune crests from pedestrian footprints.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("boardwalks"),
                audioCue = "elevated timber boardwalks guide beachgoers over fragile crests",
                distractorNote = "Focus on the visitor-management structure."
            )
        )
    ),

    // AC-22 — Inspired by CAM IELTS Test 14 Part 4
    ListeningDrillTest(
        number = 22,
        id = "ac_listen_22_weather_balloons",
        track = IeltsTrack.ACADEMIC,
        partLabel = "Part 4 · Meteorology Lecture",
        title = "Weather Balloons and Atmospheric Forecasting",
        subtitle = "Synchronised global launches, radiosonde sensors, and stratosphere burst heights",
        topicTag = "Meteorology",
        recommendedAccent = ExaminerAccent.AMERICAN,
        distractorFocus = "Satellite comparison & flight altitudes",
        script = "Despite orbiting constellations of weather satellites, meteorologists still rely on a century-old workhorse twice every single day: the weather balloon. Synchronised globally at midnight and noon Coordinated Universal Time, roughly nine hundred stations release latex balloons filled with hydrogen or helium. Suspended beneath each balloon hangs a lightweight radiosonde—a shoebox-sized sensor pack weighing under three hundred grams that continuously transmits temperature, barometric pressure, humidity, and GPS wind velocity back to ground receivers. Why haven't satellites replaced them? Satellites excel at broad cloud imagery, yet they struggle to pinpoint razor-thin temperature inversions inside storm layers the way a physical probe climbing directly through the air can. As the balloon rises to thirty-five kilometres—more than three times passenger-jet cruising altitude—thin upper air lets the latex expand to the size of a city bus until it bursts, gently floating the radiosonde earthward on a tiny paper parachute.",
        questions = listOf(
            ListeningQuestionItem(
                id = "ac22_q1", number = 1, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Around ________ meteorological stations launch synchronised weather balloons twice daily.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("900", "nine hundred"),
                audioCue = "roughly nine hundred stations release latex balloons",
                distractorNote = "Do not confuse station count (900) with radiosonde mass (300g)."
            ),
            ListeningQuestionItem(
                id = "ac22_q2", number = 2, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "The compact sensor package hanging below each balloon is called a ________.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("radiosonde"),
                audioCue = "hangs a lightweight radiosonde—a shoebox-sized sensor pack",
                distractorNote = "Exact technical instrument name."
            ),
            ListeningQuestionItem(
                id = "ac22_q3", number = 3, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "What key advantage do weather balloons retain over orbiting weather satellites?",
                options = listOf(
                    "Balloons remain aloft for six months continuously.",
                    "Direct physical probes measure sharp temperature layers more precisely.",
                    "Balloons are unaffected by strong jet-stream winds."
                ),
                correctIndex = 1,
                audioCue = "they struggle to pinpoint razor-thin temperature inversions inside storm layers the way a physical probe climbing directly through the air can.",
                distractorNote = "Contrast satellite wide imagery with direct vertical profiling."
            ),
            ListeningQuestionItem(
                id = "ac22_q4", number = 4, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Weather balloons climb to roughly ________ kilometres before expanding and bursting.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("35", "thirty-five", "thirty five"),
                audioCue = "rises to thirty-five kilometres—more than three times passenger-jet cruising altitude",
                distractorNote = "Listen for the burst altitude in kilometres."
            ),
            ListeningQuestionItem(
                id = "ac22_q5", number = 5, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "After the balloon bursts, the sensor drifts safely downward on a small ________ parachute.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("paper"),
                audioCue = "gently floating the radiosonde earthward on a tiny paper parachute.",
                distractorNote = "Catch the exact parachute material."
            )
        )
    ),

    // AC-23 — Inspired by CAM IELTS Test 15 & 23 Part 4
    ListeningDrillTest(
        number = 23,
        id = "ac_listen_23_tree_rings",
        track = IeltsTrack.ACADEMIC,
        partLabel = "Part 4 · Climate Science Lecture",
        title = "What Tree Rings Reveal About Ancient Climates",
        subtitle = "Dendrochronology, non-destructive core borers, and cross-dating medieval beams",
        topicTag = "Climate Science",
        recommendedAccent = ExaminerAccent.BRITISH,
        distractorFocus = "Sampling technique & cross-dating logic",
        script = "Long before thermometers or written weather diaries existed, temperate trees quietly archived Earth's rainfall and summer warmth inside their trunks. The discipline of dendrochronology decodes these annual growth rings. In a warm, moist spring, trees form wide bands of pale, thin-walled cells, shifting to narrow dark wood as growth slows toward autumn; during prolonged droughts or volcanic cooling, rings shrink to hair-thin lines. Importantly, scientists no longer fell ancient trees to inspect them. Instead, researchers twist a hollow stainless-steel tool called an increment borer into the bark, extracting a pencil-thin wooden core that heals naturally without harming the living tree. By matching overlapping wide-and-narrow ring barcodes—a method termed cross-dating—between living bristlecone pines, dead fallen logs, and oak rafters from medieval cathedrals, climatologists have built unbroken year-by-year climate records spanning more than ten thousand years.",
        questions = listOf(
            ListeningQuestionItem(
                id = "ac23_q1", number = 1, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "The scientific study of annual tree-ring archives is known as ________.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("dendrochronology"),
                audioCue = "The discipline of dendrochronology decodes these annual growth rings.",
                distractorNote = "Exact scientific discipline name."
            ),
            ListeningQuestionItem(
                id = "ac23_q2", number = 2, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "What climatic conditions typically produce extremely narrow, hair-thin tree rings?",
                options = listOf(
                    "Mild, rainy springs",
                    "Extended droughts or volcanic cooling",
                    "High atmospheric humidity in autumn"
                ),
                correctIndex = 1,
                audioCue = "during prolonged droughts or volcanic cooling, rings shrink to hair-thin lines.",
                distractorNote = "Contrast wide spring bands with narrow stress bands."
            ),
            ListeningQuestionItem(
                id = "ac23_q3", number = 3, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "To sample a living tree safely, scientists extract a pencil-thin core using an ________.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("increment borer", "borer"),
                audioCue = "twist a hollow stainless-steel tool called an increment borer into the bark",
                distractorNote = "Listen for the exact hollow steel tool name."
            ),
            ListeningQuestionItem(
                id = "ac23_q4", number = 4, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Matching overlapping ring patterns across living pines and historic beams is called ________.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("cross-dating", "cross dating"),
                audioCue = "matching overlapping wide-and-narrow ring barcodes—a method termed cross-dating",
                distractorNote = "Hyphenated and spaced answers are both accepted."
            ),
            ListeningQuestionItem(
                id = "ac23_q5", number = 5, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Researchers have extended continuous annual tree-ring timelines back over ________ years.",
                wordLimitHint = "NO MORE THAN TWO WORDS / NUMBER",
                acceptedAnswers = listOf("10000", "10,000", "ten thousand"),
                audioCue = "unbroken year-by-year climate records spanning more than ten thousand years.",
                distractorNote = "Listen for the closing timeframe."
            )
        )
    ),

    // AC-24 — Inspired by CAM IELTS Test 17 Part 4
    ListeningDrillTest(
        number = 24,
        id = "ac_listen_24_urban_heat",
        track = IeltsTrack.ACADEMIC,
        partLabel = "Part 4 · Urban Geography",
        title = "Urban Heat Islands and Cooling Materials",
        subtitle = "Night-time thermal release, reflective cool roofs, and shaded street canyons",
        topicTag = "Urban Planning",
        recommendedAccent = ExaminerAccent.AUSTRALIAN,
        distractorFocus = "Daytime vs night-time peak disparity",
        script = "Walk from a leafy rural meadow into a dense metropolitan centre on a July evening and you will immediately feel the Urban Heat Island effect. Students often assume the temperature gap peaks at midday. In fact, the sharpest contrast strikes three to five hours after sunset, when city centres can remain up to seven degrees Celsius warmer than surrounding countryside. Dark asphalt highways and concrete facades act like giant thermal batteries, absorbing solar radiation all afternoon and releasing stored heat slowly overnight—preventing human bodies from cooling during sleep. Adding waste heat from air-conditioning compressors intensifies street-level warmth further. Planners are fighting back with layered interventions: painting flat commercial rooftops with high-albedo white coatings drops roof surface temperatures by over twenty degrees, while mature street trees deliver a double punch—blocking direct sunlight and cooling surrounding air naturally through leaf evapotranspiration.",
        questions = listOf(
            ListeningQuestionItem(
                id = "ac24_q1", number = 1, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "When does the temperature gap between cities and rural surroundings reach its widest point?",
                options = listOf(
                    "Around midday when sunlight is strongest",
                    "Three to five hours after sunset",
                    "Just before midday rainstorms"
                ),
                correctIndex = 1,
                audioCue = "Students often assume the temperature gap peaks at midday. In fact, the sharpest contrast strikes three to five hours after sunset",
                distractorNote = "'Midday' is explicitly introduced as a common misconception."
            ),
            ListeningQuestionItem(
                id = "ac24_q2", number = 2, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "After sunset, dense urban centres can stay up to ________ degrees Celsius warmer than rural areas.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("7", "seven"),
                audioCue = "city centres can remain up to seven degrees Celsius warmer than surrounding countryside.",
                distractorNote = "Do not confuse air gap (7°C) with roof cooling (20°C)."
            ),
            ListeningQuestionItem(
                id = "ac24_q3", number = 3, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Exhaust heat from building ________ compressors further warms city streets.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("air-conditioning", "air conditioning"),
                audioCue = "waste heat from air-conditioning compressors intensifies street-level warmth",
                distractorNote = "Listen for the mechanical heat source."
            ),
            ListeningQuestionItem(
                id = "ac24_q4", number = 4, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Reflective white coatings with high ________ can lower commercial roof surface heat by over 20 degrees.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("albedo"),
                audioCue = "painting flat commercial rooftops with high-albedo white coatings",
                distractorNote = "Exact scientific reflectivity term."
            ),
            ListeningQuestionItem(
                id = "ac24_q5", number = 5, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Beyond casting shade, mature street trees cool surrounding air through leaf ________.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("evapotranspiration"),
                audioCue = "cooling surrounding air naturally through leaf evapotranspiration.",
                distractorNote = "Listen carefully to the closing botanical term."
            )
        )
    ),

    // AC-25 — Inspired by CAM IELTS Test 18 Part 4
    ListeningDrillTest(
        number = 25,
        id = "ac_listen_25_historic_photos",
        track = IeltsTrack.ACADEMIC,
        partLabel = "Part 4 · Conservation Lecture",
        title = "Preserving Historic Silver-Gelatin Photographs",
        subtitle = "Acidic album glue, cotton gloves, and cold-vault humidity thresholds",
        topicTag = "History & Media",
        recommendedAccent = ExaminerAccent.BRITISH,
        distractorFocus = "Hidden deterioration sources & glove debate",
        script = "Conserving nineteenth- and twentieth-century photographs poses unique chemical headaches because every print is a layered sandwich of paper base, gelatin binder, and microscopic silver image grains. Surprisingly, one of the fastest enemies of vintage prints isn't sunlight alone—it is the magnetic 'peel-and-stick' photo albums popular in the 1970s, whose acidic adhesives leach yellowing sulphur compounds straight into the emulsion. Fluctuating relative humidity is equally destructive: above sixty percent humidity, gelatin swells and attracts fungal mould, while overly dry vaults make paper brittle. Conservators therefore target a steady thirty to forty percent humidity paired with cool temperatures. Interestingly, many modern museums have moved away from fuzzy white cotton gloves when handling fragile glass negatives because cotton threads snag flaking edges and dull fingertip sensitivity—opting instead for clean, powder-free nitrile gloves alongside acid-free polyester sleeves.",
        questions = listOf(
            ListeningQuestionItem(
                id = "ac25_q1", number = 1, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Why are 1970s 'peel-and-stick' photo albums particularly damaging to vintage prints?",
                options = listOf(
                    "Their metal rings rust inside museum vaults.",
                    "Their acidic adhesives release sulphur compounds that stain prints.",
                    "Their covers trap bright ultraviolet sunlight."
                ),
                correctIndex = 1,
                audioCue = "whose acidic adhesives leach yellowing sulphur compounds straight into the emulsion.",
                distractorNote = "Listen for the chemical mechanism inside the album glue."
            ),
            ListeningQuestionItem(
                id = "ac25_q2", number = 2, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "When relative humidity rises above ________ percent, photo gelatin swells and grows mould.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("60", "sixty"),
                audioCue = "above sixty percent humidity, gelatin swells and attracts fungal mould",
                distractorNote = "Do not enter 30–40%—that is the ideal safe range."
            ),
            ListeningQuestionItem(
                id = "ac25_q3", number = 3, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Why have many museums stopped using cotton gloves when handling fragile glass negatives?",
                options = listOf(
                    "Cotton leaves invisible oil smears across silver grains.",
                    "Cotton fibres can catch flaking edges and reduce touch control.",
                    "Cotton gloves are too expensive to wash regularly."
                ),
                correctIndex = 1,
                audioCue = "cotton threads snag flaking edges and dull fingertip sensitivity",
                distractorNote = "Notice the modern shift away from traditional cotton gloves."
            ),
            ListeningQuestionItem(
                id = "ac25_q4", number = 4, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Conservators now prefer powder-free ________ gloves for delicate photographic handling.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("nitrile"),
                audioCue = "opting instead for clean, powder-free nitrile gloves",
                distractorNote = "Contrast nitrile with rejected cotton."
            ),
            ListeningQuestionItem(
                id = "ac25_q5", number = 5, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Archival prints are housed individually inside acid-free ________ sleeves.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("polyester"),
                audioCue = "alongside acid-free polyester sleeves.",
                distractorNote = "Exact protective enclosure material."
            )
        )
    ),

    // AC-26 — Inspired by CAM IELTS Test 19 Part 4
    ListeningDrillTest(
        number = 26,
        id = "ac_listen_26_roman_concrete",
        track = IeltsTrack.ACADEMIC,
        partLabel = "Part 4 · Materials History",
        title = "Ancient Roman Concrete and Marine Durability",
        subtitle = "Volcanic pozzolana ash, quicklime self-healing clasts, and seawater crystallisation",
        topicTag = "Materials Science",
        recommendedAccent = ExaminerAccent.AMERICAN,
        distractorFocus = "Why ancient piers outlast modern steel-reinforced concrete",
        script = "Modern Portland-cement harbour walls rarely survive more than fifty to eighty years in pounding saltwater before steel reinforcing bars corrode and split the concrete apart. Yet ancient Roman breakwaters along the Italian coast have endured Mediterranean surf for over two thousand years—and remarkably, they grow harder over time. Recent synchrotron X-ray studies revealed two secrets behind Roman marine concrete. First, Roman builders blended slaked lime with volcanic ash called pozzolana mined near Mount Vesuvius; when seawater percolates through tiny pores, it triggers a slow chemical reaction that grows interlocking ribbon-like crystals of aluminium tobermorite, reinforcing the rock from within. Second, researchers discovered white millimetre-scale lime 'clasts' once dismissed as sloppy mixing. Through 'hot mixing' with dry quicklime, those pockets stay reactive: whenever rainwater enters a hairline crack, the lime dissolves and recrystallises, automatically sealing fissures before they widen.",
        questions = listOf(
            ListeningQuestionItem(
                id = "ac26_q1", number = 1, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "What primarily limits the lifespan of modern marine concrete structures to under eighty years?",
                options = listOf(
                    "Saltwater corrodes internal steel bars, cracking the concrete.",
                    "Mediterranean waves dissolve Portland cement instantly.",
                    "Modern builders omit limestone from cement mixes."
                ),
                correctIndex = 0,
                audioCue = "before steel reinforcing bars corrode and split the concrete apart.",
                distractorNote = "Catch the exact failure mechanism in modern concrete."
            ),
            ListeningQuestionItem(
                id = "ac26_q2", number = 2, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Roman marine engineers mixed slaked lime with volcanic ash known as ________.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("pozzolana"),
                audioCue = "volcanic ash called pozzolana mined near Mount Vesuvius",
                distractorNote = "Exact historical material term."
            ),
            ListeningQuestionItem(
                id = "ac26_q3", number = 3, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Seawater seeping into Roman breakwaters grows reinforcing crystals of aluminium ________.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("tobermorite"),
                audioCue = "interlocking ribbon-like crystals of aluminium tobermorite",
                distractorNote = "Listen carefully for the mineral name."
            ),
            ListeningQuestionItem(
                id = "ac26_q4", number = 4, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "How did scholars previously misinterpret the tiny white lime clasts found in Roman walls?",
                options = listOf(
                    "As decorative mosaic fragments",
                    "As evidence of poor, sloppy mixing",
                    "As fossilised marine shells"
                ),
                correctIndex = 1,
                audioCue = "white millimetre-scale lime 'clasts' once dismissed as sloppy mixing.",
                distractorNote = "Past misconception vs modern self-healing explanation."
            ),
            ListeningQuestionItem(
                id = "ac26_q5", number = 5, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Through 'hot mixing' with dry ________, Roman concrete can automatically seal hairline cracks.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("quicklime"),
                audioCue = "Through 'hot mixing' with dry quicklime, those pockets stay reactive",
                distractorNote = "Exact chemical ingredient in hot mixing."
            )
        )
    ),

    // AC-27 — Inspired by CAM IELTS Test 21 Part 4
    ListeningDrillTest(
        number = 27,
        id = "ac_listen_27_reusing_buildings",
        track = IeltsTrack.ACADEMIC,
        partLabel = "Part 4 · Architecture Lecture",
        title = "Adaptive Reuse of Historic Industrial Buildings",
        subtitle = "Embodied carbon savings, Victorian warehouse spans, and thermal retrofit hurdles",
        topicTag = "Architecture",
        recommendedAccent = ExaminerAccent.BRITISH,
        distractorFocus = "Carbon arithmetic & heritage retrofit constraints",
        script = "Architects increasingly quote an old maxim with fresh urgency: the greenest building is the one already standing. Demolishing a solid nineteenth-century brick textile mill to erect an ultra-efficient glass office block can take forty to sixty years of energy savings just to pay back the massive 'embodied carbon' burned during demolition, steel smelting, and concrete pouring. Adaptive reuse—repurposing disused factories, power stations, and granaries into apartments, libraries, or studios—preserves up to seventy percent of a structure's embodied emissions while anchoring neighbourhood identity. Industrial shells suit conversion surprisingly well thanks to generous ceiling heights, oversized windows, and wide cast-iron column grids that adapt smoothly to modern open layouts. The thorniest engineering challenge is thermal insulation: heritage laws usually prohibit cladding ornate historic brick facades on the outside, forcing architects to install breathable lime-hemp interior linings so trapped moisture won't rot embedded timber floor joists.",
        questions = listOf(
            ListeningQuestionItem(
                id = "ac27_q1", number = 1, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Replacing an old brick mill with a new glass tower can take up to 60 years to offset its ________ carbon.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("embodied"),
                audioCue = "pay back the massive 'embodied carbon' burned during demolition, steel smelting, and concrete pouring.",
                distractorNote = "Key sustainability term repeated twice."
            ),
            ListeningQuestionItem(
                id = "ac27_q2", number = 2, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Repurposing an existing structure can preserve up to ________ percent of its structural carbon footprint.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("70", "seventy"),
                audioCue = "preserves up to seventy percent of a structure's embodied emissions",
                distractorNote = "Avoid 40 or 60 (payback years)."
            ),
            ListeningQuestionItem(
                id = "ac27_q3", number = 3, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Why do old factories adapt easily to contemporary libraries or studios?",
                options = listOf(
                    "Their roofs already contain solar panels.",
                    "They feature high ceilings, large windows, and wide column spacing.",
                    "Heritage authorities waive all fire-safety regulations."
                ),
                correctIndex = 1,
                audioCue = "generous ceiling heights, oversized windows, and wide cast-iron column grids that adapt smoothly to modern open layouts.",
                distractorNote = "Listen for the three spatial qualities."
            ),
            ListeningQuestionItem(
                id = "ac27_q4", number = 4, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Why can architects rarely insulate listed brick warehouses from the exterior?",
                options = listOf(
                    "Heritage regulations forbid covering ornate historical facades.",
                    "External cladding cracks cast-iron columns.",
                    "Exterior insulation blocks wireless internet signals."
                ),
                correctIndex = 0,
                audioCue = "heritage laws usually prohibit cladding ornate historic brick facades on the outside",
                distractorNote = "Legal preservation constraint."
            ),
            ListeningQuestionItem(
                id = "ac27_q5", number = 5, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Breathable interior linings prevent trapped moisture from rotting embedded timber ________.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("floor joists", "joists"),
                audioCue = "so trapped moisture won't rot embedded timber floor joists.",
                distractorNote = "Listen for the structural wood component at the end."
            )
        )
    ),

    // AC-28 — Inspired by CAM IELTS Test 24 Part 4
    ListeningDrillTest(
        number = 28,
        id = "ac_listen_28_urban_bats",
        track = IeltsTrack.ACADEMIC,
        partLabel = "Part 4 · Zoology Lecture",
        title = "Urban Bats and Acoustic Navigation",
        subtitle = "Ultrasonic echolocation, motorway noise masking, and commuting tree-line corridors",
        topicTag = "Zoology",
        recommendedAccent = ExaminerAccent.AUSTRALIAN,
        distractorFocus = "Hearing frequency & urban barriers",
        script = "Despite the old cliché 'blind as a bat', microbats actually possess perfectly functional vision—yet when hunting moths in pitch darkness at thirty kilometres per hour, eyesight alone is too slow. Instead, bats navigate via biological sonar called echolocation, emitting ultrasonic chirps far above human hearing and timing returning echoes to map twigs narrower than a human hair. Urbanisation tests that precision dramatically. Acoustic tracking around European cities shows that low-frequency roar from six-lane motorways overlaps the frequency range bats use to listen for rustling beetles on grass, cutting foraging efficiency by more than forty percent. Furthermore, bright security floodlights fragment 'dark corridors'—continuous lines of hedgerows and canal-side trees that bats follow like highways between daytime roosts and feeding ponds. Installing simple wooden bat boxes on brick bridges and leaving unlit tree belts along urban streams can double local bat diversity within two summers.",
        questions = listOf(
            ListeningQuestionItem(
                id = "ac28_q1", number = 1, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "What misconception does the lecturer dispel right at the start?",
                options = listOf(
                    "That bats only live in tropical caves",
                    "That bats are literally blind and cannot see",
                    "That bats feed exclusively on fruit"
                ),
                correctIndex = 1,
                audioCue = "Despite the old cliché 'blind as a bat', microbats actually possess perfectly functional vision",
                distractorNote = "Opening myth correction."
            ),
            ListeningQuestionItem(
                id = "ac28_q2", number = 2, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Motorway traffic noise reduces bats' hunting efficiency for ground beetles by over ________ percent.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("40", "forty"),
                audioCue = "cutting foraging efficiency by more than forty percent.",
                distractorNote = "Avoid 30 (flight speed in km/h)."
            ),
            ListeningQuestionItem(
                id = "ac28_q3", number = 3, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Bright floodlights break up continuous tree-line routes called ________ corridors.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("dark"),
                audioCue = "bright security floodlights fragment 'dark corridors'—continuous lines of hedgerows and canal-side trees",
                distractorNote = "Exact quoted ecological phrase."
            ),
            ListeningQuestionItem(
                id = "ac28_q4", number = 4, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Adding wooden bat boxes to brick ________ and keeping stream trees unlit helps colonies rebound.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("bridges"),
                audioCue = "Installing simple wooden bat boxes on brick bridges",
                distractorNote = "Listen for the exact urban structure."
            ),
            ListeningQuestionItem(
                id = "ac28_q5", number = 5, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Combined habitat measures can double local bat diversity within just ________ summers.",
                wordLimitHint = "ONE NUMBER ONLY",
                acceptedAnswers = listOf("2", "two"),
                audioCue = "can double local bat diversity within two summers.",
                distractorNote = "Listen for the recovery timeframe."
            )
        )
    ),

    // AC-29 — Inspired by CAM IELTS Test 27 Part 4
    ListeningDrillTest(
        number = 29,
        id = "ac_listen_29_active_volcanoes",
        track = IeltsTrack.ACADEMIC,
        partLabel = "Part 4 · Geology Lecture",
        title = "Monitoring Active Volcanoes with Seismic Sensors",
        subtitle = "Harmonic tremors, sulphur dioxide plumes, and satellite ground-swell radar",
        topicTag = "Geology",
        recommendedAccent = ExaminerAccent.AMERICAN,
        distractorFocus = "Distinguishing tectonic vs volcanic tremors",
        script = "Predicting volcanic eruptions with pin-point precision remains impossible, yet modern observatories rarely get caught completely off guard because rising magma leaves unmistakable clues across three independent instrument networks. First, seismometers buried around a cone's flanks detect subtle 'harmonic tremors'—continuous rhythmic vibrations created as pressurised magma forces fractures open, markedly different from the sharp, abrupt snap of ordinary tectonic earthquakes. Second, orbital radar satellites measure ground deformation down to a few millimetres: as molten rock inflates underground chambers, the mountain's slopes bulge outward like a slowly expanding balloon. Third, drones equipped with portable spectrometers fly straight through summit steam vents to sample volcanic gases. A sudden jump in the ratio of sulphur dioxide to carbon dioxide often signals fresh magma nearing the surface. Because any single indicator can trigger a false alarm, volcanologists only recommend evacuation when seismic, deformation, and gas anomalies converge simultaneously.",
        questions = listOf(
            ListeningQuestionItem(
                id = "ac29_q1", number = 1, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Pressurised rising magma produces continuous rhythmic vibrations called ________ tremors.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("harmonic"),
                audioCue = "detect subtle 'harmonic tremors'—continuous rhythmic vibrations",
                distractorNote = "Contrast 'harmonic' tremors with 'tectonic' earthquakes."
            ),
            ListeningQuestionItem(
                id = "ac29_q2", number = 2, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "What physical change on a volcano's slopes do radar satellites track down to millimetres?",
                options = listOf(
                    "Melting snowpack thickness",
                    "Outward ground swelling caused by inflating magma chambers",
                    "Ash deposits accumulating in river valleys"
                ),
                correctIndex = 1,
                audioCue = "as molten rock inflates underground chambers, the mountain's slopes bulge outward",
                distractorNote = "'Bulge outward' paraphrases 'ground swelling'."
            ),
            ListeningQuestionItem(
                id = "ac29_q3", number = 3, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Gas-sampling ________ fly through summit vents carrying portable spectrometers.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("drones"),
                audioCue = "drones equipped with portable spectrometers fly straight through summit steam vents",
                distractorNote = "Exact unmanned sampling craft."
            ),
            ListeningQuestionItem(
                id = "ac29_q4", number = 4, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "A spike in ________ dioxide relative to carbon dioxide suggests fresh magma is rising.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("sulphur", "sulfur"),
                audioCue = "A sudden jump in the ratio of sulphur dioxide to carbon dioxide",
                distractorNote = "Both UK 'sulphur' and US 'sulfur' spellings are accepted."
            ),
            ListeningQuestionItem(
                id = "ac29_q5", number = 5, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "When do volcanologists typically advise authorities to evacuate nearby towns?",
                options = listOf(
                    "Immediately after the very first mild earthquake",
                    "When seismic, ground-swelling, and gas signals all intensify together",
                    "Only after glowing lava becomes visible from the valley"
                ),
                correctIndex = 1,
                audioCue = "only recommend evacuation when seismic, deformation, and gas anomalies converge simultaneously.",
                distractorNote = "Avoid single-indicator false alarms."
            )
        )
    ),

    // AC-30 — Inspired by CAM IELTS Test 29 Part 4
    ListeningDrillTest(
        number = 30,
        id = "ac_listen_30_urban_wildlife",
        track = IeltsTrack.ACADEMIC,
        partLabel = "Part 4 · Evolutionary Biology",
        title = "How Wildlife Adapts to Modern Cities",
        subtitle = "Higher-pitched birdsong, bolder urban foxes, and rapid micro-evolution in weeds",
        topicTag = "Ecology",
        recommendedAccent = ExaminerAccent.BRITISH,
        distractorFocus = "Behavioural vs genetic adaptations",
        script = "We often picture cities as ecological deserts, yet evolutionary biologists now treat metropolises as fast-forward laboratories of natural selection. To survive amid concrete, traffic roar, and fragmented parks, urban animals and plants exhibit striking adaptations within just a few generations. Take European blackbirds and great tits: because low-frequency engine rumble masks traditional mating melodies, urban songbirds sing at significantly higher pitches—and start their dawn chorus nearly an hour earlier—than rural cousins. Mammals adjust cognitively too: experiments in London and Berlin reveal that urban red foxes and raccoons solve novel food-puzzle latches far more boldly than timid woodland relatives. Even city pavement weeds evolve genetically. Researchers studying hawksbeard plants growing inside tiny tree-pit squares in Paris discovered they evolved heavier, stubbier seeds that drop straight back into the fertile pit rather than blowing away to perish on barren asphalt.",
        questions = listOf(
            ListeningQuestionItem(
                id = "ac30_q1", number = 1, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "How do city songbirds overcome low-frequency traffic noise during mating season?",
                options = listOf(
                    "They sing at higher pitches and begin singing earlier before dawn.",
                    "They stop singing entirely and rely on bright wing feathers.",
                    "They nest exclusively inside underground subway vents."
                ),
                correctIndex = 0,
                audioCue = "urban songbirds sing at significantly higher pitches—and start their dawn chorus nearly an hour earlier",
                distractorNote = "Listen for both acoustic and timing adjustments."
            ),
            ListeningQuestionItem(
                id = "ac30_q2", number = 2, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Compared with woodland relatives, city foxes and raccoons solve unfamiliar food ________ more boldly.",
                wordLimitHint = "NO MORE THAN TWO WORDS",
                acceptedAnswers = listOf("puzzle latches", "puzzles", "latches"),
                audioCue = "solve novel food-puzzle latches far more boldly than timid woodland relatives.",
                distractorNote = "Listen for the cognitive test apparatus."
            ),
            ListeningQuestionItem(
                id = "ac30_q3", number = 3, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Scientists in ________ discovered urban hawksbeard weeds evolving heavier seeds.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("Paris"),
                audioCue = "hawksbeard plants growing inside tiny tree-pit squares in Paris",
                distractorNote = "London and Berlin were the mammal studies; Paris was the plant study."
            ),
            ListeningQuestionItem(
                id = "ac30_q4", number = 4, typeLabel = "Multiple Choice",
                kind = ListeningQuestionKind.CHOICE,
                prompt = "Why are heavier, stubbier seeds advantageous for weeds living in city tree-pits?",
                options = listOf(
                    "Pigeons refuse to eat heavier seeds.",
                    "They fall directly into the same soil patch instead of landing on dry asphalt.",
                    "They float better during heavy street cleaning."
                ),
                correctIndex = 1,
                audioCue = "drop straight back into the fertile pit rather than blowing away to perish on barren asphalt.",
                distractorNote = "Look for the evolutionary survival trade-off."
            ),
            ListeningQuestionItem(
                id = "ac30_q5", number = 5, typeLabel = "Note Completion",
                kind = ListeningQuestionKind.TEXT_INPUT,
                prompt = "Biologists now view major cities as fast-forward laboratories for ________ selection.",
                wordLimitHint = "ONE WORD ONLY",
                acceptedAnswers = listOf("natural"),
                audioCue = "fast-forward laboratories of natural selection.",
                distractorNote = "Listen right at the opening thesis."
            )
        )
    )
)
