
package com.umrerehberim.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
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
    val description: String
)

val guideList = listOf(
    Guide("İhram Nedir?", "İhramın Esasları",
        "İhram, hac veya umre niyetiyle bazı helal davranışların belirli süreyle terk edilmesidir."),
    Guide("İhrama Nasıl Girilir?", "İhramın Esasları",
        "Gerekli temizlik ve hazırlıklar yapılır. Erkekler izar ve rida giyer. Kadınlar tesettüre uygun kıyafetleriyle ihrama girer. Umreye niyet edilir ve telbiye getirilir."),
    Guide("İhramın Şartları", "İhramın Esasları",
        "Hanefî mezhebinde niyet ve telbiye ihrama girişte önemlidir."),
    Guide("Erkeklerin İhram Kıyafeti", "İhram Kıyafetleri",
        "Erkekler izar ve rida denilen iki parçalı ihram örtüsü kullanır."),
    Guide("Kadınların İhram Kıyafeti", "İhram Kıyafetleri",
        "Kadınların özel bir ihram kıyafeti yoktur. Tesettüre uygun normal kıyafet giyebilirler."),
    Guide("Koku Kullanmak", "İhram Yasakları",
        "İhramlı kişi bedenine veya elbisesine koku sürmekten kaçınır."),
    Guide("Saç ve Tırnak Kesmek", "İhram Yasakları",
        "İhram süresince saç ve tırnak kesmek yasaktır."),
    Guide("Tıraş Olmak", "İhram Yasakları",
        "İhramlı kişi saçını tıraş etmez veya kısaltmaz."),
    Guide("Cinsel Yakınlaşma", "İhram Yasakları",
        "İhram süresince cinsel ilişki ve cinsel içerikli davranışlardan uzak durulur."),
    Guide("Avlanmak", "İhram Yasakları",
        "İhramlı kişinin kara avı yapması yasaktır."),
    Guide("Kavga ve Kötü Söz", "İhram Yasakları",
        "İhramlı kişi tartışma, kavga ve kötü sözlerden uzak durmalıdır."),
    Guide("Fidye, Dem ve Sadaka", "İhlal ve Kefaret",
        "Her ihram ihlalinin sonucu aynı değildir. İhlalin türü ve şartları değerlendirilmelidir."),
    Guide("İhramdan Çıkış", "Umre İşlemleri",
        "Umre tavafı ve sa'yı tamamlandıktan sonra erkekler saçlarını tıraş eder veya kısaltır. Kadınlar saçlarının ucundan bir miktar keser.")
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
                                "Çevrimdışı Umre Bilgi Rehberi",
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
                            "Hoş geldiniz",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )

                        Text("Umre yolculuğunuzda ihtiyaç duyacağınız bilgiler.")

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
                            "KONU BAŞLIKLARI",
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(Modifier.height(8.dp))

                        val filteredGuides = guideList.filter {
                            it.title.contains(search, ignoreCase = true) ||
                            it.category.contains(search, ignoreCase = true) ||
                            it.description.contains(search, ignoreCase = true)
                        }

                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(10.dp)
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
                                    Column(Modifier.padding(16.dp)) {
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

                        Spacer(Modifier.height(20.dp))

                        Text(
                            selectedGuide!!.description,
                            style = MaterialTheme.typography.bodyLarge
                        )

                        Spacer(Modifier.height(24.dp))

                        Card {
                            Text(
                                "Bu içerik genel bilgilendirme amaçlıdır. " +
                                "Özel durumlarda yetkili din görevlisine danışınız.",
                                modifier = Modifier.padding(16.dp),
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }
        }
    }
}
