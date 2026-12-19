
package com.umrerehberim.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class Guide(
    val title: String,
    val category: String,
    val description: String,
    val steps: String,
    val ruling: String,
    val source: String
)

val guideList = listOf(

    Guide(
        "Umre Nedir?",
        "Umreye Hazırlık",
        "Umre, belirli bir zamana bağlı olmadan ihrama girerek Kâbe'yi tavaf etmek, Safa ile Merve arasında sa'y yapmak ve ardından tıraş olarak ihramdan çıkmak suretiyle yerine getirilen ibadettir.",
        "1. Umre için hazırlık yapılır.\n2. Mikat sınırında ihrama girilir.\n3. Kâbe tavaf edilir.\n4. Safa ile Merve arasında sa'y yapılır.\n5. Saç tıraşı veya kısaltılmasıyla ihramdan çıkılır.",
        "Hanefî mezhebinde umre sünnet-i müekkededir. Umrenin tavafı farz, sa'yi vaciptir.",
        "Diyanet İşleri Başkanlığı, İslam İlmihali; Hac ve Umre."
    ),

    Guide(
        "İhram Nedir?",
        "İhramın Esasları",
        "İhram, umre veya hac ibadetine niyet ederek telbiye getirmekle girilen özel ibadet hâlidir. İhram yalnızca giyilen iki parça kumaştan ibaret değildir. Bu hâle giren kişi, ihram yasaklarına uymakla yükümlü olur.",
        "1. Gerekli temizlik yapılır.\n2. İhram kıyafetleri hazırlanır.\n3. Umreye niyet edilir.\n4. Telbiye getirilir.\n5. İhram yasaklarına dikkat edilir.",
        "Hanefî mezhebinde ihrama girişte niyet ve telbiye önemlidir. Sadece ihram kıyafeti giymekle ihrama girilmiş olmaz.",
        "Diyanet İşleri Başkanlığı, İslam İlmihali; Hac ve Umre."
    ),

    Guide(
        "İhrama Nasıl Girilir?",
        "İhramın Esasları",
        "Umre yapmak isteyen kişi mikat sınırını ihramsız geçmemelidir. İhrama girmeden önce temizlik yapılması ve hazırlıkların tamamlanması uygun olur.",
        "1. Gusül veya abdest alınabilir.\n2. Tırnak ve gerekli kişisel temizlik yapılır.\n3. Erkekler izar ve rida giyer.\n4. Kadınlar normal, tesettüre uygun kıyafetlerini giyer.\n5. Umreye niyet edilir.\n6. Telbiye getirilir.",
        "İhrama girmek için özel bir renk veya kadınlara mahsus özel bir ihram kıyafeti şart değildir. Erkeklerin dikişli normal elbise giymemesi gerekir.",
        "Diyanet İşleri Başkanlığı, İslam İlmihali; Hac ve Umre."
    ),

    Guide(
        "Mikat Sınırı Nedir?",
        "İhramın Esasları",
        "Mikat, hac veya umre amacıyla gelenlerin ihramsız geçmemeleri gereken sınırları ifade eder. Mikat sınırlarının hükmü, kişinin nereden geldiğine ve niyetine göre değerlendirilir.",
        "1. Yolculuk güzergâhındaki mikat belirlenir.\n2. İhram hazırlığı mikattan önce tamamlanır.\n3. Mikat sınırına gelmeden ihrama girilir.\n4. Uçakla seyahat edenler mikat hizasını dikkate alır.",
        "Mikat sınırını umre niyetiyle ihramsız geçme meselesinde kişinin durumu ve niyeti önemlidir. Böyle bir hata yapılmışsa ceza hükmü için ayrıntılar değerlendirilmelidir.",
        "Diyanet İşleri Başkanlığı, Hac ve Umre ile İlgili Fetvalar."
    ),

    Guide(
        "Erkeklerin İhram Kıyafeti",
        "İhram Kıyafetleri",
        "Erkeklerin ihram kıyafeti izar ve rida denilen iki parçadan oluşur. İzar belden aşağıyı, rida ise üst kısmı örter.",
        "1. İzar belden aşağı bağlanır.\n2. Rida üst bedene alınır.\n3. Omuzlar uygun şekilde örtülür.\n4. Terlik veya ayakkabının ihram hükümlerine uygun olmasına dikkat edilir.",
        "Erkekler ihramlıyken normal dikişli elbise, pantolon, gömlek ve başı örten kıyafetleri giyemez. Ayakkabı ve örtünme ayrıntılarında Hanefî hükümleri dikkate alınmalıdır.",
        "Diyanet İşleri Başkanlığı, İslam İlmihali; Hac ve Umre."
    ),

    Guide(
        "Kadınların İhram Kıyafeti",
        "İhram Kıyafetleri",
        "Kadınların erkekler gibi iki parçalı özel ihram kıyafeti yoktur. Kadınlar tesettüre uygun normal kıyafetleriyle ihrama girer.",
        "1. Tesettüre uygun kıyafet giyilir.\n2. Niyet edilir.\n3. Telbiye getirilir.\n4. İhram yasaklarına uyulur.",
        "Kadınlar ihramlıyken yüzlerini peçe şeklinde kapatmaz ve ellerine eldiven giymez. Yabancı erkeklerin yanında örtünme hükümlerine ayrıca dikkat edilir.",
        "Diyanet İşleri Başkanlığı, Hac ve Umre ile İlgili Fetvalar."
    ),

    Guide(
        "Telbiye Nedir?",
        "İhramın Esasları",
        "Telbiye, kişinin Allah'ın davetine icabet ettiğini ifade eden duadır. İhrama girişte getirilir ve umre yolculuğunda önemli bir ibadettir.",
        "Telbiye şöyledir:\n\nLebbeyk Allahümme lebbeyk. Lebbeyke lâ şerîke leke lebbeyk. İnnel hamde venni'mete leke vel mülk. Lâ şerîke lek.\n\nAnlamı: Buyur Allah'ım, emrine geldim. Senin ortağın yoktur. Hamd, nimet ve mülk sana aittir. Senin ortağın yoktur.",
        "Telbiye ihrama girişte önemlidir. Umre yapan kişi tavafa başlayıncaya kadar telbiye getirmeye devam eder.",
        "Diyanet İşleri Başkanlığı, İslam İlmihali; Hac ve Umre."
    ),

    Guide(
        "İhram Yasakları",
        "İhram Yasakları",
        "İhrama giren kişi, ihramdan çıkıncaya kadar kendisine yasaklanan davranışlardan uzak durmalıdır. Yasakların ihlali durumunda ihlalin şekline göre farklı hükümler ortaya çıkar.",
        "Başlıca yasaklar:\n\n1. Saç ve tırnak kesmek.\n2. Koku sürünmek.\n3. Erkeklerin normal dikişli elbise giymesi.\n4. Erkeklerin başını örtmesi.\n5. Kara avı yapmak.\n6. Cinsel ilişki ve cinsel yakınlaşma.\n7. Tartışma ve kötü davranışlarda bulunmak.",
        "Her ihlalin cezası aynı değildir. İhlalin miktarı, süresi, bilerek veya unutarak yapılması ve diğer şartlar değerlendirilmeden fidye veya dem hükmü verilmemelidir.",
        "Diyanet İşleri Başkanlığı, Hac ve Umre ile İlgili Fetvalar."
    ),

    Guide(
        "Koku Kullanmak",
        "İhram Yasakları",
        "İhramlı kişinin bedenine veya kıyafetine koku sürmesi ihram yasaklarındandır. Parfüm, esans ve benzeri kokulu ürünlerin kullanımına dikkat edilmelidir.",
        "1. İhrama girmeden önce koku kullanımı tamamlanır.\n2. İhramdan sonra parfüm ve esans sürülmez.\n3. Kokulu ürünlerle ilgili tereddüt varsa ürünün içeriği ve kullanım şekli değerlendirilir.",
        "Koku yasağının ihlalinde ceza, kullanılan kokunun miktarına ve süresine göre değişebilir.",
        "Diyanet İşleri Başkanlığı, Hac ve Umre ile İlgili Fetvalar."
    ),

    Guide(
        "Saç ve Tırnak Kesmek",
        "İhram Yasakları",
        "İhramlı kişi saçını veya tırnağını kesmekten kaçınmalıdır. İhramdan çıkıncaya kadar bu yasağa riayet edilir.",
        "1. İhrama girmeden önce kişisel bakım tamamlanır.\n2. İhram süresince saç ve tırnak kesilmez.\n3. Yanlışlıkla kesilmesi durumunda olayın ayrıntıları belirlenir.",
        "Kesilen saç veya tırnağın miktarı ve kesilme şekli ceza hükmünü etkileyebilir. Her durumda aynı ceza verilmez.",
        "Diyanet İşleri Başkanlığı, Hac ve Umre ile İlgili Fetvalar."
    ),

    Guide(
        "Umre Tavafı Nasıl Yapılır?",
        "Umre İşlemleri",
        "Tavaf, Kâbe'nin etrafında yedi şavt dönülerek yapılan ibadettir. Umrenin farzlarından biridir.",
        "1. Tavafa niyet edilir.\n2. Hacerülesved hizasından başlanır.\n3. Kâbe sol tarafta bırakılır.\n4. Kâbe'nin etrafında yedi şavt tamamlanır.\n5. Tavaf sonrasında uygun bir yerde tavaf namazı kılınır.",
        "Hanefî mezhebinde umre tavafının dört şavtı farz, kalan üç şavtı vaciptir. Tavafın geçerliliği için gerekli şartlara dikkat edilmelidir.",
        "Diyanet İşleri Başkanlığı, Hac ve Umre; İslam İlmihali."
    ),

    Guide(
        "Sa'y Nasıl Yapılır?",
        "Umre İşlemleri",
        "Sa'y, Safa ile Merve arasında yedi şavt gidip gelerek yapılan ibadettir. Umre tavafından sonra yerine getirilir.",
        "1. Safa tepesine çıkılır.\n2. Sa'y için niyet edilir.\n3. Safa'dan Merve'ye gidilir.\n4. Merve'den Safa'ya dönülür.\n5. Yedi şavt tamamlanır.\n6. Erkekler yeşil ışıklar arasında koşar adımlarla yürür; kadınlar normal yürür.",
        "Hanefî mezhebinde sa'y vaciptir. Sa'yin muteber bir tavaftan sonra yapılması gerekir.",
        "Diyanet İşleri Başkanlığı, Hac ve Umre ile İlgili Fetvalar; İslam İlmihali."
    ),

    Guide(
        "İhramdan Nasıl Çıkılır?",
        "Umre İşlemleri",
        "Umre tavafı ve sa'yi tamamlandıktan sonra saç tıraşı veya kısaltılmasıyla ihramdan çıkılır.",
        "1. Umre tavafı tamamlanır.\n2. Sa'y yapılır.\n3. Erkekler saçlarını tıraş eder veya kısaltır.\n4. Kadınlar saçlarının ucundan bir miktar keser.\n5. İhram yasakları sona erer.",
        "Hanefî mezhebinde erkeklerin saçlarını tıraş etmesi veya kısaltması, kadınların ise saçlarından bir miktar kesmesi gerekir. Tıraş için uygun zaman ve miktar önemlidir.",
        "Diyanet İşleri Başkanlığı, İslam İlmihali; Hac ve Umre."
    )
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            UmreRehberim()
        }
    }
}

@Composable
fun UmreRehberim() {
    var search by remember { mutableStateOf("") }
    var selectedGuide by remember { mutableStateOf<Guide?>(null) }
    var showFiqh by remember { mutableStateOf(false) }

    BackHandler(
        enabled = selectedGuide != null || showFiqh
    ) {
        if (showFiqh) {
            showFiqh = false
        } else {
            selectedGuide = null
        }
    }

    MaterialTheme {
        if (showFiqh) {
            FiqhScreen(
                onBack = { showFiqh = false }
            )
        } else {
            Scaffold(
                topBar = {
                    Surface(
                        color = MaterialTheme.colorScheme.primary,
                        shadowElevation = 4.dp
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp)
                        ) {
                            Text(
                                "UMRE REHBERİM",
                                color = MaterialTheme.colorScheme.onPrimary,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                "Hanefî Mezhebine Göre Çevrimdışı Rehber",
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                        }
                    }
                }
            ) { padding ->

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(16.dp)
                ) {

                    if (selectedGuide == null) {

                        Text(
                            "Umre Yolculuğunuz",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            "Umre ibadetinizi adım adım öğrenin."
                        )

                        Spacer(Modifier.height(16.dp))

                        Button(
                            onClick = { showFiqh = true },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Hanefî Fıkıh Danışmanı")
                        }

                        Spacer(Modifier.height(16.dp))

                        OutlinedTextField(
                            value = search,
                            onValueChange = { search = it },
                            modifier = Modifier.fillMaxWidth(),
                            label = { Text("Konu ara...") },
                            singleLine = true
                        )

                        Spacer(Modifier.height(16.dp))

                        Text(
                            "UMRE KONULARI",
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(Modifier.height(8.dp))

                        val filteredGuides = guideList.filter {
                            it.title.contains(search, ignoreCase = true) ||
                            it.category.contains(search, ignoreCase = true) ||
                            it.description.contains(search, ignoreCase = true) ||
                            it.ruling.contains(search, ignoreCase = true)
                        }

                        LazyColumn(
                            verticalArrangement =
                                Arrangement.spacedBy(10.dp)
                        ) {
                            items(filteredGuides) { guide ->

                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            selectedGuide = guide
                                        },
                                    shape = RoundedCornerShape(14.dp),
                                    elevation = CardDefaults.cardElevation(
                                        defaultElevation = 2.dp
                                    )
                                ) {
                                    Column(
                                        Modifier.padding(16.dp)
                                    ) {
                                        Text(
                                            guide.category,
                                            color = MaterialTheme.colorScheme.primary,
                                            style = MaterialTheme.typography.labelMedium
                                        )

                                        Spacer(Modifier.height(5.dp))

                                        Text(
                                            guide.title,
                                            fontWeight = FontWeight.Bold,
                                            style = MaterialTheme.typography.titleMedium
                                        )

                                        Spacer(Modifier.height(5.dp))

                                        Text(
                                            "Ayrıntılı bilgi için dokunun →",
                                            style = MaterialTheme.typography.bodySmall
                                        )
                                    }
                                }
                            }

                            if (filteredGuides.isEmpty()) {
                                item {
                                    Text("Aradığınız konu bulunamadı.")
                                }
                            }
                        }

                    } else {

                        TextButton(
                            onClick = { selectedGuide = null }
                        ) {
                            Text("← Ana sayfaya dön")
                        }

                        Spacer(Modifier.height(12.dp))

                        Text(
                            selectedGuide!!.category,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(Modifier.height(8.dp))

                        Text(
                            selectedGuide!!.title,
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(Modifier.height(16.dp))

                        Text(
                            "AÇIKLAMA",
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(Modifier.height(6.dp))

                        Text(
                            selectedGuide!!.description,
                            style = MaterialTheme.typography.bodyLarge
                        )

                        Spacer(Modifier.height(20.dp))

                        Text(
                            "NASIL YAPILIR?",
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(Modifier.height(6.dp))

                        Text(
                            selectedGuide!!.steps,
                            style = MaterialTheme.typography.bodyLarge
                        )

                        Spacer(Modifier.height(20.dp))

                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor =
                                    MaterialTheme.colorScheme.secondaryContainer
                            )
                        ) {
                            Column(
                                Modifier.padding(16.dp)
                            ) {
                                Text(
                                    "HANEFÎ MEZHEBİNE GÖRE HÜKÜM",
                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(Modifier.height(8.dp))

                                Text(
                                    selectedGuide!!.ruling,
                                    style = MaterialTheme.typography.bodyLarge
                                )
                            }
                        }

                        Spacer(Modifier.height(20.dp))

                        Card {
                            Column(
                                Modifier.padding(16.dp)
                            ) {
                                Text(
                                    "KAYNAK",
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )

                                Spacer(Modifier.height(8.dp))

                                Text(
                                    selectedGuide!!.source,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }

                        Spacer(Modifier.height(20.dp))

                        Text(
                            "Not: Özel durumlar ve ihram ihlallerinin cezaları, olayın ayrıntılarına göre değerlendirilmelidir.",
                            style = MaterialTheme.typography.bodySmall
                        )

                        Spacer(Modifier.height(24.dp))
                    }
                }
            }
        }
    }
}
