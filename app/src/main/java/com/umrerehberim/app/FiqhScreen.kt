
package com.umrerehberim.app

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun FiqhScreen(
    onBack: () -> Unit = {}
) {
    var question by remember { mutableStateOf("") }
    var searched by remember { mutableStateOf(false) }
    var selectedEntry by remember { mutableStateOf<FiqhEntry?>(null) }

    val results = remember(question, searched) {
        if (searched) FiqhSearch.search(question)
        else emptyList()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            TextButton(onClick = onBack) {
                Text("← Geri")
            }

            Text(
                text = "Hanefî Fıkıh Danışmanı",
                style = MaterialTheme.typography.titleLarge
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Merak ettiğin fıkhî soruyu yaz.",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = question,
            onValueChange = {
                question = it
                searched = false
                selectedEntry = null
            },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Örnek: Abdestin farzları nelerdir?") },
            minLines = 2
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                searched = true
                selectedEntry = null
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = question.isNotBlank()
        ) {
            Text("Cevap Ara")
        }

        Spacer(modifier = Modifier.height(16.dp))

        selectedEntry?.let { entry ->
            Text(
                text = entry.question,
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(entry.answer)

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Kaynak bilgisi",
                style = MaterialTheme.typography.titleMedium
            )

            Text(entry.source)

            TextButton(
                onClick = { selectedEntry = null }
            ) {
                Text("Sonuçlara dön")
            }
        } ?: run {
            if (searched) {
                if (results.isEmpty()) {
                    Text(
                        "Bu soruya uygun bir cevap bulunamadı. " +
                        "Lütfen sorunuzu farklı şekilde yazın veya " +
                        "güvenilir bir din görevlisine danışın."
                    )
                } else {
                    Text(
                        "Bulunan cevaplar: ${results.size}",
                        style = MaterialTheme.typography.titleMedium
                    )

                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(results) { entry ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        selectedEntry = entry
                                    }
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp)
                                ) {
                                    Text(
                                        entry.category,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.primary
                                    )

                                    Spacer(
                                        modifier = Modifier.height(4.dp)
                                    )

                                    Text(
                                        entry.question,
                                        style = MaterialTheme.typography.titleMedium
                                    )

                                    Spacer(
                                        modifier = Modifier.height(4.dp)
                                    )

                                    Text("Cevabı görüntüle →")
                                }
                            }
                        }
                    }
                }
            } else {
                Text(
                    "Örnek sorular",
                    style = MaterialTheme.typography.titleMedium
                )

                FiqhDatabase.entries.take(5).forEach { entry ->
                    TextButton(
                        onClick = {
                            question = entry.question
                            searched = true
                        }
                    ) {
                        Text(entry.question)
                    }
                }
            }
        }
    }
}
