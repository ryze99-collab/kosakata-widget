package com.example.kosakata

data class Word(
    val kanji: String,
    val kana: String,
    val romaji: String,
    val arti: String
)

// Tambah / ubah kata di sini, lalu build ulang APK-nya.
val WORDS = listOf(
    Word("私", "わたし", "watashi", "saya"),
    Word("先生", "せんせい", "sensei", "guru"),
    Word("学生", "がくせい", "gakusei", "pelajar / mahasiswa"),
    Word("会社員", "かいしゃいん", "kaishain", "karyawan perusahaan"),
    Word("友達", "ともだち", "tomodachi", "teman"),
    Word("本", "ほん", "hon", "buku"),
    Word("水", "みず", "mizu", "air"),
    Word("食べる", "たべる", "taberu", "makan"),
    Word("飲む", "のむ", "nomu", "minum"),
    Word("見る", "みる", "miru", "melihat"),
    Word("行く", "いく", "iku", "pergi"),
    Word("来る", "くる", "kuru", "datang"),
    Word("帰る", "かえる", "kaeru", "pulang"),
    Word("買う", "かう", "kau", "membeli"),
    Word("書く", "かく", "kaku", "menulis"),
    Word("読む", "よむ", "yomu", "membaca"),
    Word("聞く", "きく", "kiku", "mendengar / bertanya"),
    Word("話す", "はなす", "hanasu", "berbicara"),
    Word("勉強", "べんきょう", "benkyou", "belajar"),
    Word("仕事", "しごと", "shigoto", "pekerjaan"),
    Word("学校", "がっこう", "gakkou", "sekolah"),
    Word("家", "いえ", "ie", "rumah"),
    Word("電車", "でんしゃ", "densha", "kereta listrik"),
    Word("車", "くるま", "kuruma", "mobil"),
    Word("今日", "きょう", "kyou", "hari ini"),
    Word("明日", "あした", "ashita", "besok"),
    Word("昨日", "きのう", "kinou", "kemarin"),
    Word("大きい", "おおきい", "ookii", "besar"),
    Word("小さい", "ちいさい", "chiisai", "kecil"),
    Word("新しい", "あたらしい", "atarashii", "baru"),
    Word("古い", "ふるい", "furui", "lama (bukan untuk orang)"),
    Word("高い", "たかい", "takai", "tinggi / mahal"),
    Word("安い", "やすい", "yasui", "murah"),
    Word("美味しい", "おいしい", "oishii", "enak"),
    Word("忙しい", "いそがしい", "isogashii", "sibuk"),
    Word("好き", "すき", "suki", "suka"),
    Word("天気", "てんき", "tenki", "cuaca"),
    Word("朝ご飯", "あさごはん", "asagohan", "sarapan"),
    Word("犬", "いぬ", "inu", "anjing"),
    Word("猫", "ねこ", "neko", "kucing")
)
