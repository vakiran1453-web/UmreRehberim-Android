
package com.umrerehberim.app

data class FiqhEntry(
    val id: Int,
    val category: String,
    val question: String,
    val answer: String,
    val keywords: List<String>,
    val source: String
)

object FiqhDatabase {

    val entries = listOf(

        FiqhEntry(
            id = 1,
            category = "Abdest",
            question = "Abdestin farzları nelerdir?",
            answer = "Hanefî mezhebine göre abdestin dört farzı vardır: Yüzü yıkamak, kolları dirseklerle beraber yıkamak, başın dörtte birini mesh etmek ve ayakları topuklarla beraber yıkamak.",
            keywords = listOf(
                "abdest", "farz", "abdestin farzları",
                "kaç farz", "yüz", "kol", "mesh", "ayak"
            ),
            source = "Mezhebin temel abdest hükümleri. Kesin eser ve sayfa doğrulaması bekleniyor."
        ),

        FiqhEntry(
            id = 2,
            category = "Abdest",
            question = "Uyumak abdesti bozar mı?",
            answer = "Hanefî mezhebinde her uyku abdesti bozmaz. Kişinin oturuş şekli ve bedeninin durumuna göre hüküm değişebilir. Özellikle oturduğu yerde sağlam şekilde otururken uyumak ile uzanarak uyumak aynı hükümde değildir.",
            keywords = listOf(
                "uyku", "uyumak", "abdest bozulur mu",
                "uyuyunca", "uyuklamak"
            ),
            source = "Hanefî fıkhındaki uyku ve abdest hükümleri. Ayrıntılı kaynak doğrulaması bekleniyor."
        ),

        FiqhEntry(
            id = 3,
            category = "Namaz",
            question = "Seferî kişi namazlarını nasıl kılar?",
            answer = "Hanefî mezhebine göre seferî olan kişi dört rekâtlı farz namazları iki rekât olarak kılar. Sabah namazının iki rekât farzı ve akşam namazının üç rekât farzı kısaltılmaz.",
            keywords = listOf(
                "seferi", "yolcu", "yolculuk",
                "namaz", "kasr", "iki rekat",
                "dört rekat", "umre yolculuğu"
            ),
            source = "Hanefî seferîlik hükümleri. Seferîliğin şartları ayrıca değerlendirilmelidir."
        ),

        FiqhEntry(
            id = 4,
            category = "Oruç",
            question = "Yolculukta oruç tutulabilir mi?",
            answer = "Yolculuk hâlinde oruç tutmak geçerlidir. Hanefî mezhebine göre yolcu, kendisine tanınan ruhsattan yararlanıp orucunu daha sonra kaza edebilir. Oruç tutmanın zorluk ve zarar durumuna göre değerlendirme değişebilir.",
            keywords = listOf(
                "oruç", "yolculuk", "seferi",
                "oruç tutulur mu", "kaza",
                "ramazan", "yolcu"
            ),
            source = "Hanefî oruç ve seferîlik hükümleri. Somut durum ayrıca değerlendirilmelidir."
        ),

        FiqhEntry(
            id = 5,
            category = "Gusül",
            question = "Guslün farzları nelerdir?",
            answer = "Hanefî mezhebine göre guslün üç farzı vardır: Ağzı yıkamak, burna su vermek ve bütün bedeni kuru yer kalmayacak şekilde yıkamak.",
            keywords = listOf(
                "gusül", "boy abdesti", "guslün farzları",
                "ağız", "burun", "bütün beden"
            ),
            source = "Hanefî gusül hükümleri. Kesin eser ve sayfa doğrulaması bekleniyor."
        ),

        FiqhEntry(
            id = 6,
            category = "Umre",
            question = "Umrede tavaf kaç şavttır?",
            answer = "Umre tavafı Kâbe'nin etrafında yedi şavttan oluşur. Her bir şavt, Hacerülesved hizasından başlayıp tekrar aynı hizaya ulaşılmasıyla tamamlanır.",
            keywords = listOf(
                "umre", "tavaf", "şavt",
                "kaç tur", "yedi tur", "kabe",
                "hacerülesved"
            ),
            source = "Umre tavafının temel uygulaması. Ayrıntılı fıkhî kaynak doğrulaması bekleniyor."
        ),

        FiqhEntry(
            id = 7,
            category = "Umre",
            question = "Umrede sa'y kaç defa yapılır?",
            answer = "Umre sa'yi Safa ile Merve arasında toplam yedi şavttır. Safa'dan Merve'ye gidiş bir, Merve'den Safa'ya dönüş bir şavt sayılır.",
            keywords = listOf(
                "sa'y", "say", "safa", "merve",
                "kaç defa", "yedi şavt", "umre"
            ),
            source = "Sa'y uygulamasının temel tarifi. Ayrıntılı fıkhî kaynak doğrulaması bekleniyor."
        ),

        FiqhEntry(
            id = 8,
            category = "Umre",
            question = "Umrede ihramdan nasıl çıkılır?",
            answer = "Umre menâsikinin tamamlanmasından sonra erkekler saçlarını tıraş eder veya kısaltır; kadınlar saçlarının ucundan bir miktar keser. Tıraş veya kısaltmanın miktarı ve şartları Hanefî hükümlerine göre ayrıca değerlendirilmelidir.",
            keywords = listOf(
                "ihramdan çıkmak", "tahallül",
                "saç kesmek", "tıraş", "umre",
                "kadın", "erkek"
            ),
            source = "Hanefî umre ve ihramdan çıkış hükümleri. Ayrıntılı kaynak doğrulaması bekleniyor."
        )
    )
}

object FiqhSearch {

    fun search(query: String): List<FiqhEntry> {

        val words = normalize(query)
            .split(" ")
            .filter { it.length > 1 }
            .distinct()

        if (words.isEmpty()) return emptyList()

        return FiqhDatabase.entries
            .map { entry ->

                val searchableText = normalize(
                    entry.question + " " +
                    entry.category + " " +
                    entry.keywords.joinToString(" ")
                )

                val score = words.sumOf { word ->
                    when {
                        normalize(entry.question).contains(word) -> 5
                        normalize(entry.category).contains(word) -> 3
                        searchableText.contains(word) -> 2
                        else -> 0
                    }
                }

                entry to score
            }
            .filter { it.second > 0 }
            .sortedByDescending { it.second }
            .map { it.first }
    }

    private fun normalize(text: String): String {
        return text.lowercase()
            .replace('ı', 'i')
            .replace('İ', 'i')
            .replace('ş', 's')
            .replace('ğ', 'g')
            .replace('ü', 'u')
            .replace('ö', 'o')
            .replace('ç', 'c')
            .replace(Regex("[^a-z0-9 ]"), " ")
            .replace(Regex("\\s+"), " ")
            .trim()
    }
}
