package com.example.cashregister.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.cashregister.model.HistoryEntry
import com.example.cashregister.util.formatRub
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun HistoryScreen(history: List<HistoryEntry>, onClear: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("История", style = MaterialTheme.typography.headlineLarge)
            TextButton(onClick = onClear) { Text("Очистить") }
        }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(history.reversed()) { entry ->
                Card(
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault()).format(Date(entry.timestamp)))
                        Text(entry.totalAmount.formatRub(), style = MaterialTheme.typography.titleLarge)
                        Text("Купюры: ${entry.banknotesAmount.formatRub()} · Монеты: ${entry.coinsAmount.formatRub()} · Штук: ${entry.totalCount}")
                    }
                }
            }
        }
    }
}