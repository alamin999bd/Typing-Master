package com.typingmaster.app

import kotlin.random.Random

/** Offline practice generator. Templates keep word order meaningful. */
internal object PracticeBank {
    private var englishWords: List<String> = emptyList()
    private var banglaWords: List<String> = emptyList()
    fun initialize(context: android.content.Context) {
        fun load(name: String): List<String> = context.assets.open(name).bufferedReader(Charsets.UTF_8).use { it.readLines() }
        englishWords = load("words_en.txt")
        banglaWords = load("words_bn.txt")
    }
    private fun words(s: String) = s.split(" ").filter { it.isNotBlank() }.distinct()
    private val en = mapOf(
        "Beginner" to words("sun moon tree river bird flower book school friend home garden water rain sky light day night road field house food milk rice apple mango green blue red small big happy calm read write play walk sit stand learn sing draw look listen open close come go eat drink morning evening family mother father brother sister child teacher student table chair paper pen bag door window boat fish hill rain cloud wind cat dog goat cow duck hen frog bee ant butterfly leaf grass seed fruit orange banana lemon coconut potato tomato carrot onion salt sugar bread egg tea cup plate spoon fork knife box ball kite toy doll clock sock shoe shirt hat coat raincoat park pond lake sea sand stone rock bridge bus car train bike truck plane road path town city farm shop market doctor nurse hospital park smile laugh cry jump run swim fly climb carry wash cook bake cut draw paint count read write speak say ask tell give take find make help wait stop start move turn sit stand sleep wake clean share call think know want need love like বিড়াল কুকুর ছাগল গরু হাঁস মুরগি ব্যাঙ মৌমাছি পিঁপড়া প্রজাপতি পাতা ঘাস বীজ ফল কমলা কলা লেবু নারকেল আলু টমেটো গাজর পেঁয়াজ লবণ চিনি রুটি ডিম চা কাপ থালা চামচ বাক্স বল ঘুড়ি পুতুল ঘড়ি জুতা জামা টুপি মাঠ পুকুর হ্রদ সাগর বালু পাথর সেতু বাস গাড়ি ট্রেন সাইকেল শহর বাজার দোকান কৃষক ডাক্তার নার্স হাসপাতাল হাসি কান্না দৌড় সাঁতার খেলা ঘুম জাগা রান্না আঁকা গোনা বলা শোনা দেওয়া নেওয়া খোঁজা সাহায্য অপেক্ষা শুরু শেষ চলা ফেরা বসা দাঁড়ানো"),
        "Intermediate" to words("practice improve careful steady rhythm accuracy journey village library story thoughtful knowledge attention effort patience useful discover explore prepare activity balance garden sunshine community friendly beautiful creative observe describe explain discuss remember complete develop natural helpful confident organize purpose progress familiar challenge skill future adventure journey mountain forest island coast valley waterfall meadow orchard harvest weather climate season autumn winter spring summer thunder lightning breeze shelter sunrise sunset shadow reflection pattern texture shape circle square triangle rectangle balance motion energy gravity magnet planet galaxy orbit universe telescope microscope laboratory experiment evidence result method process system structure function purpose reason cause effect compare contrast explain describe imagine explore discover prepare practice improve progress develop achieve support encourage cooperate cooperate respect kindness courage patience honesty fairness freedom choice decision solution অভিযান পাহাড় বন দ্বীপ উপকূল উপত্যকা ঝরনা প্রান্তর ফলবাগান ফসল আবহাওয়া জলবায়ু ঋতু শরৎ শীত বসন্ত গ্রীষ্ম বজ্র বিদ্যুৎ বাতাস আশ্রয় সূর্যোদয় সূর্যাস্ত ছায়া প্রতিফলন আকৃতি বৃত্ত বর্গ ত্রিভুজ আয়তক্ষেত্র ভারসাম্য গতি শক্তি মাধ্যাকর্ষণ চুম্বক গ্রহ ছায়াপথ মহাবিশ্ব দূরবীক্ষণ অণুবীক্ষণ গবেষণাগার পরীক্ষা প্রমাণ ফলাফল পদ্ধতি প্রক্রিয়া ব্যবস্থা গঠন উদ্দেশ্য কারণ প্রভাব তুলনা ব্যাখ্যা কল্পনা আবিষ্কার প্রস্তুতি উন্নতি অগ্রগতি সহযোগিতা সম্মান সাহস সততা ন্যায় স্বাধীনতা সিদ্ধান্ত সমাধান"),
        "Advanced" to words("communication responsibility determination collaboration environment investigation extraordinary perspective intellectual achievement comprehensive sustainable technology innovation interpretation opportunity concentration perseverance remarkable observation efficient precision independent creativity transformation analytical research development architecture biodiversity civilization communication comprehension conservation constitutional coordination entrepreneurship environmental entrepreneurship globalization humanitarian infrastructure interdisciplinary international jurisdiction methodology multicultural neuroscience organizational philosophical productivity rehabilitation sustainability technological telecommunications transportation accessibility accountability adaptability collaboration complexity confidentiality consistency constructive consultation credibility critical thinking democratization differentiation diplomacy entrepreneurship evaluation facilitation flexibility governance implementation independence infrastructure integration intellectual interpretation justification leadership management negotiation optimization participation perspective prioritization professional proficiency productivity resilience specialization transformation transparency utilization স্থাপত্য জীববৈচিত্র্য সভ্যতা যোগাযোগ অনুধাবন সংরক্ষণ সাংবিধানিক সমন্বয় উদ্যোক্তা বিশ্বায়ন মানবিকতা অবকাঠামো আন্তঃবিষয়ক আন্তর্জাতিক এখতিয়ার পদ্ধতিবিদ্যা বহুসাংস্কৃতিক স্নায়ুবিজ্ঞান সাংগঠনিক দার্শনিক উৎপাদনশীলতা পুনর্বাসন স্থায়িত্ব প্রযুক্তিগত টেলিযোগাযোগ পরিবহন অভিগম্যতা জবাবদিহি অভিযোজন জটিলতা গোপনীয়তা সামঞ্জস্য গঠনমূলক পরামর্শ বিশ্বাসযোগ্যতা সমালোচনামূলক মূল্যায়ন নমনীয়তা সুশাসন বাস্তবায়ন আত্মনির্ভরতা একীভূতকরণ ন্যায্যতা নেতৃত্ব ব্যবস্থাপনা সমঝোতা অংশগ্রহণ পেশাগত দক্ষতা সহনশীলতা স্বচ্ছতা")
    )
    private val bn = mapOf(
        "Beginner" to words("সূর্য চাঁদ গাছ নদী পাখি ফুল বই স্কুল বন্ধু বাড়ি বাগান পানি বৃষ্টি আকাশ আলো দিন রাত রাস্তা মাঠ খাবার দুধ ভাত আম সবুজ নীল লাল ছোট বড় খুশি শান্ত পড়া লেখা খেলা হাঁটা শেখা সকাল বিকেল পরিবার মা বাবা ভাই বোন শিশু শিক্ষক ছাত্র টেবিল চেয়ার কাগজ কলম ব্যাগ দরজা জানালা নৌকা মাছ পাহাড় মেঘ বাতাস"),
        "Intermediate" to words("অনুশীলন উন্নতি মনোযোগ নির্ভুলতা গতি ছন্দ ভ্রমণ গ্রাম পাঠাগার গল্প চিন্তা জ্ঞান ধৈর্য প্রচেষ্টা প্রয়োজন অনুসন্ধান প্রস্তুতি কার্যক্রম ভারসাম্য প্রকৃতি সমাজ সুন্দর সৃজনশীল পর্যবেক্ষণ আলোচনা ব্যাখ্যা স্মৃতি সম্পূর্ণ বিকাশ সহায়তা আত্মবিশ্বাস পরিকল্পনা উদ্দেশ্য অগ্রগতি পরিচিত দক্ষতা ভবিষ্যৎ"),
        "Advanced" to words("যোগাযোগ দায়িত্বশীলতা সহযোগিতা পরিবেশ অনুসন্ধান অসাধারণ দৃষ্টিভঙ্গি বুদ্ধিবৃত্তিক অর্জন ব্যাপকতা টেকসই প্রযুক্তি উদ্ভাবন ব্যাখ্যা সুযোগ একাগ্রতা অধ্যবসায় উল্লেখযোগ্য পর্যবেক্ষণ কার্যকারিতা নির্ভুলতা স্বাধীনতা সৃজনশীলতা রূপান্তর বিশ্লেষণ গবেষণা উন্নয়ন")
    )
    private val extraEn = mapOf(
        "Beginner" to words("apple banana orange mango lemon grape bread rice milk water tea cup plate spoon bowl door window floor wall roof garden flower grass tree leaf root seed cloud rain wind snow sun moon star sky river lake sea fish bird duck cat dog horse cow goat sheep chicken rabbit butterfly ant school class desk chair pencil pen paper ruler eraser book page story song game ball kite bike bus train boat road bridge park shop market town village family mother father sister brother aunt uncle baby child friend teacher student morning evening night today tomorrow yesterday happy kind bright soft small large clean quiet fast slow walk run jump sit stand read write draw sing play swim cook eat drink sleep open close help give take bring find look see hear speak learn teach think smile"),
        "Intermediate" to words("adventure atmosphere balance behavior celebrate challenge character cheerful community confident creative curiosity decision discover distance education effort energetic environment exercise explore familiar festival friendly gather generous healthy helpful improve include journey language library message natural notice ordinary patience peaceful perform pleasant prepare progress protect purpose quality question recycle respect response rhythm routine scenery science season sensible shelter solution special student success support thoughtful travel treasure useful village weather welcome wildlife wonder wonderful"),
        "Advanced" to words("accomplishment acknowledgment adolescence agriculture allocation analytical anticipation architecture assessment autonomous biodiversity capability civilization collaboration comprehension comprehensive concentration conservation considerable contemplation contradiction coordination craftsmanship determination discrimination ecological educational effectiveness equilibrium extraordinary fundamental generalization identification imagination implementation interpretation investigation justification methodology multidisciplinary observation organizational perseverance philosophical precipitation reconciliation rehabilitation representation responsibility sustainability technological transportation")
    )
    private val extraBn = mapOf(
        "Beginner" to words("আপেল কলা কমলা লেবু আঙুর রুটি ভাত দুধ চা কাপ প্লেট চামচ বাটি দরজা জানালা মেঝে দেয়াল ছাদ বাগান ফুল ঘাস গাছ পাতা শিকড় বীজ মেঘ বৃষ্টি বাতাস তুষার সূর্য চাঁদ তারা আকাশ নদী হ্রদ সাগর মাছ পাখি হাঁস বিড়াল কুকুর ঘোড়া গরু ছাগল ভেড়া মুরগি খরগোশ প্রজাপতি পিঁপড়া স্কুল শ্রেণি ডেস্ক চেয়ার পেন পেন্সিল কাগজ স্কেল রাবার বই পৃষ্ঠা গল্প গান খেলা বল ঘুড়ি সাইকেল বাস ট্রেন নৌকা রাস্তা সেতু পার্ক দোকান বাজার শহর গ্রাম পরিবার মা বাবা বোন ভাই খালা চাচা শিশু বন্ধু শিক্ষক ছাত্র সকাল সন্ধ্যা রাত আজ আগামীকাল গতকাল খুশি দয়ালু উজ্জ্বল নরম ছোট বড় পরিষ্কার শান্ত দ্রুত ধীর হাঁটা দৌড় ঝাঁপ বসা দাঁড়ানো পড়া লেখা আঁকা গাওয়া খেলা সাঁতার রান্না খাওয়া পান করা ঘুম খোলা বন্ধ সাহায্য দেখা শোনা বলা শেখা ভাবা হাসি"),
        "Intermediate" to words("অভিযান পরিবেশ ভারসাম্য আচরণ উৎসব চরিত্র আনন্দিত সম্প্রদায় আত্মবিশ্বাস সৃজনশীলতা কৌতূহল সিদ্ধান্ত আবিষ্কার দূরত্ব শিক্ষা প্রচেষ্টা উদ্যম ব্যায়াম অনুসন্ধান পরিচিত ভাষা গ্রন্থাগার বার্তা প্রাকৃতিক সাধারণ ধৈর্য শান্তি প্রস্তুতি অগ্রগতি রক্ষা উদ্দেশ্য গুণমান প্রশ্ন পুনর্ব্যবহার সম্মান উত্তর ছন্দ নিয়ম দৃশ্য বিজ্ঞান ঋতু আশ্রয় সমাধান বিশেষ সাফল্য সহায়তা ভ্রমণ সম্পদ আবহাওয়া বন্যপ্রাণী বিস্ময়"),
        "Advanced" to words("অভিজ্ঞতা স্বীকৃতি কৈশোর কৃষিবিজ্ঞান বরাদ্দ বিশ্লেষণমূলক প্রত্যাশা স্থাপত্য মূল্যায়ন স্বায়ত্তশাসন জীববৈচিত্র্য সক্ষমতা সভ্যতা সহযোগিতা অনুধাবন ব্যাপকতা সংরক্ষণ চিন্তন বৈপরীত্য সমন্বয় কারুশিল্প সংকল্প বৈষম্য পরিবেশগত কার্যকারিতা সাম্যাবস্থা অসাধারণ মৌলিক সাধারণীকরণ শনাক্তকরণ কল্পনাশক্তি বাস্তবায়ন ব্যাখ্যা বিশ্লেষণ তদন্ত যৌক্তিকতা পদ্ধতিবিদ্যা বহুবিষয়ক পর্যবেক্ষণ সাংগঠনিক অধ্যবসায় দার্শনিক বৃষ্টিপাত পুনর্মিলন পুনর্বাসন প্রতিনিধিত্ব দায়িত্বশীলতা টেকসই প্রযুক্তিগত পরিবহন")
    )
    private val englishTemplates = listOf(
        "We learn about %s and %s.", "Today we read about %s and %s.",
        "Our teacher talked about %s and %s.", "I enjoy learning about %s and %s.",
        "Practice helps us understand %s and %s.", "We discussed %s and %s yesterday."
    )
    private val banglaTemplates = listOf(
        "আমরা %s ও %s নিয়ে কথা বলি।", "আজ আমরা %s ও %s সম্পর্কে শিখি।",
        "আমাদের শিক্ষক %s ও %s নিয়ে আলোচনা করেন।", "আমি %s ও %s সম্পর্কে জানতে ভালোবাসি।",
        "নিয়মিত অনুশীলনে %s ও %s সম্পর্কে ধারণা বাড়ে।"
    )
    private val simpleEn = listOf("The %s is near the %s.", "I see a %s near the %s.", "The %s and the %s are here.")
    private val simpleBn = listOf("%s আর %s এখানে আছে।", "আমি %s আর %s দেখি।", "আজ %s আর %s নিয়ে লিখি।")
    fun generate(language: String, level: String, weak: List<String> = emptyList(), previous: String = ""): String {
        val full = if (language == "বাংলা") banglaWords else englishWords
        val pool = when (level) {
            "Beginner" -> full.take(2000)
            "Intermediate" -> full.drop(1500).take(4000)
            else -> full.drop(5000)
        }
        if (pool.size >= 4 && Random.nextInt(4) != 0) {
            val validWeak = weak.filter { it in full }
            var result: String
            do {
                val picked = pool.shuffled().take(8).toMutableList()
                if (validWeak.isNotEmpty()) picked[0] = validWeak.random()
                result = picked.joinToString(" ")
            } while (result == previous)
            return result
        }
        val base = (if (language == "বাংলা") bn else en)[level].orEmpty().ifEmpty { if (language == "বাংলা") bn.getValue("Beginner") else en.getValue("Beginner") }
        val bank = (base + (if (language == "বাংলা") extraBn else extraEn)[level].orEmpty()).distinct()
        val templates = if (language == "বাংলা") (if (level == "Beginner") simpleBn + banglaTemplates else banglaTemplates)
                        else (if (level == "Beginner") simpleEn + englishTemplates else englishTemplates)
        var result: String
        var attempts = 0
        do {
            val candidates = weak.filter { word ->
                word.isNotBlank() && word.all { ch -> ch.isLetter() || Character.getType(ch) == Character.NON_SPACING_MARK.toInt() || Character.getType(ch) == Character.COMBINING_SPACING_MARK.toInt() } &&
                    (if (language == "বাংলা") word.any { it in '\u0980'..'\u09FF' } else word.all { it in 'a'..'z' || it in 'A'..'Z' })
            }
            val a = if (candidates.isNotEmpty() && Random.nextBoolean()) candidates.random() else bank.random()
            val b = bank.filter { it != a }.random()
            val c = bank.filter { it != a && it != b }.random()
            val d = bank.filter { it != a && it != b && it != c }.random()
            val t1 = templates.random()
            val t2 = templates.random()
            result = t1.format(a, b) + " " + t2.format(c, d)
            attempts++
        } while (result == previous && attempts < 10)
        return result
    }
}
