package com.typingmaster.app

import kotlin.random.Random

/** Offline practice generator. Templates keep word order meaningful. */
internal object PracticeBank {
    private fun words(s: String) = s.split(" ").filter { it.isNotBlank() }
    private val en = mapOf(
        "Beginner" to words("sun moon tree river bird flower book school friend home garden water rain sky light day night road field house food milk rice apple mango green blue red small big happy calm read write play walk sit stand learn sing draw look listen open close come go eat drink morning evening family mother father brother sister child teacher student table chair paper pen bag door window boat fish hill rain cloud wind"),
        "Intermediate" to words("practice improve careful steady rhythm accuracy journey village library story thoughtful knowledge attention effort patience useful discover explore prepare activity balance garden sunshine community friendly beautiful creative observe describe explain discuss remember complete develop natural helpful confident organize purpose progress familiar challenge skill future"),
        "Advanced" to words("communication responsibility determination collaboration environment investigation extraordinary perspective intellectual achievement comprehensive sustainable technology innovation interpretation opportunity concentration perseverance remarkable observation efficient precision independent creativity transformation analytical research development")
    )
    private val bn = mapOf(
        "Beginner" to words("সূর্য চাঁদ গাছ নদী পাখি ফুল বই স্কুল বন্ধু বাড়ি বাগান পানি বৃষ্টি আকাশ আলো দিন রাত রাস্তা মাঠ খাবার দুধ ভাত আম সবুজ নীল লাল ছোট বড় খুশি শান্ত পড়া লেখা খেলা হাঁটা শেখা সকাল বিকেল পরিবার মা বাবা ভাই বোন শিশু শিক্ষক ছাত্র টেবিল চেয়ার কাগজ কলম ব্যাগ দরজা জানালা নৌকা মাছ পাহাড় মেঘ বাতাস"),
        "Intermediate" to words("অনুশীলন উন্নতি মনোযোগ নির্ভুলতা গতি ছন্দ ভ্রমণ গ্রাম পাঠাগার গল্প চিন্তা জ্ঞান ধৈর্য প্রচেষ্টা প্রয়োজন অনুসন্ধান প্রস্তুতি কার্যক্রম ভারসাম্য প্রকৃতি সমাজ সুন্দর সৃজনশীল পর্যবেক্ষণ আলোচনা ব্যাখ্যা স্মৃতি সম্পূর্ণ বিকাশ সহায়তা আত্মবিশ্বাস পরিকল্পনা উদ্দেশ্য অগ্রগতি পরিচিত দক্ষতা ভবিষ্যৎ"),
        "Advanced" to words("যোগাযোগ দায়িত্বশীলতা সহযোগিতা পরিবেশ অনুসন্ধান অসাধারণ দৃষ্টিভঙ্গি বুদ্ধিবৃত্তিক অর্জন ব্যাপকতা টেকসই প্রযুক্তি উদ্ভাবন ব্যাখ্যা সুযোগ একাগ্রতা অধ্যবসায় উল্লেখযোগ্য পর্যবেক্ষণ কার্যকারিতা নির্ভুলতা স্বাধীনতা সৃজনশীলতা রূপান্তর বিশ্লেষণ গবেষণা উন্নয়ন")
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
        val bank = (if (language == "বাংলা") bn else en)[level].orEmpty().ifEmpty { if (language == "বাংলা") bn.getValue("Beginner") else en.getValue("Beginner") }
        val templates = if (language == "বাংলা") (if (level == "Beginner") simpleBn + banglaTemplates else banglaTemplates)
                        else (if (level == "Beginner") simpleEn + englishTemplates else englishTemplates)
        var result: String
        var attempts = 0
        do {
            val candidates = weak.filter { it in bank }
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
