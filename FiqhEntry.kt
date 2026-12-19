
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

    val entries: List<FiqhEntry> = listOf(
        FiqhEntry(
            1, "Abdest",
            "Abdestin farzları nelerdir?",
            "Hanefî mezhebine göre abdestin dört farzı vardır: Yüzü yıkamak, kolları dirseklerle beraber yıkamak, başın dörtte birini mesh etmek ve ayakları topuklarla beraber yıkamak.",
            listOf("abdest", "farz", "abdestin farzları", "kaç farz", "yüz", "kol", "mesh", "ayak"),
            "Hanefî abdest hükümleri. Eser ve sayfa doğrulaması gereklidir."
        ),
        FiqhEntry(
            2, "Abdest",
            "Uyumak abdesti bozar mı?",
            "Hanefî mezhebinde her uyku abdesti bozmaz. Kişinin oturuş şekline ve bedeninin durumuna göre hüküm değişebilir.",
            listOf("uyku", "uyumak", "abdest bozulur mu", "uyuyunca", "uyuklamak"),
            "Hanefî uyku ve abdest hükümleri. Kaynak doğrulaması gereklidir."
        ),
        FiqhEntry(
            3, "Namaz",
            "Seferî kişi namazlarını nasıl kılar?",
            "Hanefî mezhebine göre seferî kişi dört rekâtlı farz namazları iki rekât olarak kılar. Sabah ve akşam namazları kısaltılmaz.",
            listOf("seferi", "yolcu", "yolculuk", "namaz", "kasr", "iki rekat", "umre"),
            "Hanefî seferîlik hükümleri. Şartlar ayrıca değerlendirilmelidir."
        ),
        FiqhEntry(
            4, "Oruç",
            "Yolculukta oruç tutulabilir mi?",
            "Yolculuk hâlinde oruç tutmak geçerlidir. Yolcu, ruhsattan yararlanıp orucunu daha sonra kaza edebilir.",
            listOf("oruç", "yolculuk", "seferi", "oruç tutulur mu", "kaza", "ramazan"),
            "Hanefî oruç ve seferîlik hükümleri. Kaynak doğrulaması gereklidir."
        ),
        FiqhEntry(
            5, "Gusül",
            "Guslün farzları nelerdir?",
            "Hanefî mezhebine göre guslün üç farzı vardır: Ağzı yıkamak, burna su vermek ve bütün bedeni yıkamak.",
            listOf("gusül", "boy abdesti", "guslün farzları", "ağız", "burun"),
            "Hanefî gusül hükümleri. Eser ve sayfa doğrulaması gereklidir."
        ),
        FiqhEntry(
            6, "Umre",
            "Umrede tavaf kaç şavttır?",
            "Umre tavafı Kâbe'nin etrafında yedi şavttan oluşur.",
            listOf("umre", "tavaf", "şavt", "kaç tur", "yedi tur", "kabe"),
            "Umre tavafı. Ayrıntılı kaynak doğrulaması gereklidir."
        ),
        FiqhEntry(
            7, "Umre",
            "Umrede sa'y kaç defa yapılır?",
            "Umre sa'yi Safa ile Merve arasında toplam yedi şavttır.",
            listOf("sa'y", "say", "safa", "merve", "kaç defa", "umre"),
            "Sa'y uygulaması. Ayrıntılı kaynak doğrulaması gereklidir."
        ),
        FiqhEntry(
            8, "Umre",
            "Umrede ihramdan nasıl çıkılır?",
            "Umre menâsikinin tamamlanmasından sonra erkekler saçlarını tıraş eder veya kısaltır; kadınlar saçlarının ucundan bir miktar keser.",
            listOf("ihramdan çıkmak", "tahallül", "saç kesmek", "tıraş", "umre", "kadın", "erkek"),
            "Hanefî ihram hükümleri. Ayrıntılı kaynak doğrulaması gereklidir."
        )
    )
}

object FiqhSearch {

    fun search(query: String): List<FiqhEntry> {
        val words: List<String> = normalize(query)
            .split(" ")
            .filter { word -> word.length > 1 }
            .distinct()

        if (words.isEmpty()) return emptyList()

        val scoredEntries: List<Pair<FiqhEntry, Int>> =
            FiqhDatabase.entries.map { entry: FiqhEntry ->

                val searchableText = normalize(
                    entry.question + " " +
                    entry.category + " " +
                    entry.keywords.joinToString(" ")
                )

                val score: Int = words.sumOf { word: String ->
                    when {
                        normalize(entry.question).contains(word) -> 5
                        normalize(entry.category).contains(word) -> 3
                        searchableText.contains(word) -> 2
                        else -> 0
                    }
                }

                Pair(entry, score)
            }

        return scoredEntries
            .filter { pair -> pair.second > 0 }
            .sortedByDescending { pair -> pair.second }
            .map { pair -> pair.first }
    }

    private fun normalize(text: String): String {
        return text.lowercase()
            .replace('ı', 'i')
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

object FiqhSearch {

    fun search(query: String): List<FiqhEntry> {
        val result = mutableListOf<FiqhEntry>()
        val normalizedQuery = normalize(query)

        if (normalizedQuery.isBlank()) return result

        for (entry: FiqhEntry in FiqhDatabase.entries) {
            val searchableText = normalize(
                entry.question + " " +
                entry.category + " " +
                entry.keywords.joinToString(" ")
            )

            if (searchableText.contains(normalizedQuery)) {
                result.add(entry)
            } else {
                val queryWords: List<String> = normalizedQuery.split(" ")
                var matched = false

                for (word: String in queryWords) {
                    if (word.length > 1 && searchableText.contains(word)) {
                        matched = true
                        break
                    }
                }

                if (matched) result.add(entry)
            }
        }

        return result
    }

    private fun normalize(text: String): String {
        return text.lowercase()
            .replace('ı', 'i')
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
