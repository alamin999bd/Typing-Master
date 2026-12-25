package com.typingmaster.app

/** Original short passages; each pair is one coherent practice text. */
internal object ReadingPassages {
    val categories = listOf("Stories", "History", "World", "Science")
    private val bn = mapOf(
        "Stories" to listOf(
            "ভোরে রিমা জানালা খুলে দেখল বাগানে একটি ছোট পাখি বসে আছে। সে পাখিটির জন্য এক বাটি পানি রেখে দিল।",
            "নদীর ধারে একটি পুরোনো বাড়ি ছিল। একদিন সেখানে একটি শিশু নীল রঙের ঘুড়ি খুঁজে পেল।",
            "বৃষ্টির দিনে দুই বন্ধু বইয়ের দোকানে গেল। তারা একটি গল্পের বই কিনে বারান্দায় বসে পড়তে লাগল।"),
        "History" to listOf(
            "১৯৫২ সালের ২১ ফেব্রুয়ারি বাংলা ভাষার দাবিতে আন্দোলনরত মানুষের ওপর পুলিশ গুলি চালায়। ভাষা আন্দোলন আমাদের ইতিহাসের গুরুত্বপূর্ণ অধ্যায়।",
            "প্রাচীন মিশরে নীল নদকে ঘিরে বহু জনপদ গড়ে উঠেছিল। মানুষ সেখানে কৃষিকাজ করত এবং নানা পণ্য বিনিময় করত।",
            "মুদ্রণযন্ত্রের বিস্তারের ফলে ইউরোপে বই উৎপাদন সহজ হয়। জ্ঞান ছড়িয়ে দেওয়ার ক্ষেত্রে এটি বড় পরিবর্তন আনে।"),
        "World" to listOf(
            "পৃথিবীর পৃষ্ঠের বড় অংশ পানি দিয়ে ঢাকা। মহাসাগরগুলো জলবায়ু ও মানুষের জীবনে গুরুত্বপূর্ণ ভূমিকা রাখে।",
            "বাংলাদেশের দক্ষিণে বঙ্গোপসাগর অবস্থিত। দেশের বহু নদী মানুষের যাতায়াত ও কৃষিকাজে সহায়তা করে।",
            "আফ্রিকা ও এশিয়ায় নানা ধরনের জলবায়ু দেখা যায়। কোথাও মরুভূমি, কোথাও ঘন বন ও উঁচু পাহাড় রয়েছে।"),
        "Science" to listOf(
            "সূর্যের আলো থেকে উদ্ভিদ শক্তি পায়। সালোকসংশ্লেষণ প্রক্রিয়ায় উদ্ভিদ নিজের খাদ্য তৈরি করে।",
            "পৃথিবী নিজের অক্ষের ওপর ঘোরে। এই ঘূর্ণনের ফলে দিন ও রাতের পরিবর্তন ঘটে।",
            "পানি উত্তপ্ত হলে বাষ্পে পরিণত হয়। বাষ্প ঠান্ডা হয়ে জলকণায় পরিণত হতে পারে।")
    )
    private val en = mapOf(
        "Stories" to listOf(
            "Maya opened the window at dawn and saw a small bird in the garden. She left a bowl of water beside the tree.",
            "Two friends walked into a bookshop on a rainy afternoon. They found a story about a sailor and a distant island.",
            "A child found a blue kite near an old house by the river. The wind carried it high above the trees."),
        "History" to listOf(
            "The Bengali Language Movement is an important part of the history of Bangladesh. On 21 February 1952, police fired on demonstrators demanding recognition of Bangla.",
            "Ancient Egyptian communities developed along the Nile. The river supported farming and transport.",
            "The spread of printing in Europe made it easier to produce books. It helped knowledge reach more readers."),
        "World" to listOf(
            "Oceans cover much of the surface of Earth. They influence climate and support many forms of life.",
            "The Bay of Bengal lies to the south of Bangladesh. Rivers are important for transport and farming in the country.",
            "Africa and Asia contain many different landscapes. Deserts, forests and mountains can be found across these continents."),
        "Science" to listOf(
            "Plants use energy from sunlight to make food. This process is called photosynthesis.",
            "Earth rotates on its axis. This rotation causes the cycle of day and night.",
            "When water is heated, it can turn into vapor. As the vapor cools, it can form tiny drops of water.")
    )
    private val moreBn = mapOf(
        "Stories" to listOf(
            "সকালে নাবিল মাঠে গেল। সেখানে সে বন্ধুদের সঙ্গে ফুটবল খেলল এবং বাড়ি ফেরার পথে একটি আমগাছ দেখল।",
            "একটি ছোট নৌকা নদীর ঘাটে বাঁধা ছিল। মাঝি আকাশের মেঘ দেখে যাত্রা কিছুক্ষণ পিছিয়ে দিল।"),
        "History" to listOf(
            "১৯৭১ সালে বাংলাদেশের মুক্তিযুদ্ধ সংঘটিত হয়। ১৬ ডিসেম্বর বিজয় দিবস হিসেবে পালিত হয়।",
            "সিল্ক রোড নামে পরিচিত বাণিজ্যপথের নেটওয়ার্ক দিয়ে এশিয়া ও ইউরোপের মধ্যে পণ্য এবং ধারণা ছড়িয়ে পড়েছিল।"),
        "World" to listOf(
            "হিমালয় পর্বতমালা এশিয়ায় অবস্থিত। এই পর্বতমালার বহু হিমবাহ থেকে নদীর পানি আসে।",
            "পৃথিবীর বিভিন্ন অঞ্চলে মানুষের ভাষা ও সংস্কৃতি ভিন্ন। ভ্রমণের মাধ্যমে এসব বৈচিত্র্য সম্পর্কে জানা যায়।"),
        "Science" to listOf(
            "চাঁদ পৃথিবীর প্রাকৃতিক উপগ্রহ। সূর্যের আলো প্রতিফলিত হওয়ার কারণে আমরা চাঁদকে দেখতে পাই।",
            "মানবদেহে হৃদপিণ্ড রক্ত পাম্প করে। রক্তের মাধ্যমে শরীরের বিভিন্ন অংশে অক্সিজেন পৌঁছায়।")
    )
    private val moreEn = mapOf(
        "Stories" to listOf(
            "Nabil went to the field in the morning. He played football with his friends and saw a mango tree on the way home.",
            "A small boat was tied to the riverbank. Seeing dark clouds, the boatman decided to wait before leaving."),
        "History" to listOf(
            "The Liberation War of Bangladesh took place in 1971. Victory Day is observed on 16 December.",
            "The Silk Road was a network of trade routes. Goods and ideas travelled along these routes between Asia and Europe."),
        "World" to listOf(
            "The Himalayas are a mountain range in Asia. Many glaciers in the region feed rivers.",
            "People around the world speak many languages and follow different cultural traditions. Travel can help us learn about this diversity."),
        "Science" to listOf(
            "The Moon is Earth's natural satellite. We see it because it reflects sunlight.",
            "The human heart pumps blood. Blood carries oxygen to different parts of the body.")
    )
    fun next(language: String, category: String, previous: String = ""): String {
        val base = if (language == "বাংলা") bn else en
        val extra = if (language == "বাংলা") moreBn else moreEn
        val bank = base.mapValues { (key, values) -> values + extra[key].orEmpty() }
        val choices = if (category == "Mixed") bank.values.flatten() else bank[category].orEmpty()
        return choices.filter { it != previous }.ifEmpty { choices }.random()
    }
}
