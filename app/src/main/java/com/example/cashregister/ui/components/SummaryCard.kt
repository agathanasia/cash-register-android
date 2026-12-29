package com.example.cashregister.ui.components

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.cashregister.util.formatRub

@Composable
fun SummaryCard(
    totalAmount: Long,
    banknotesAmount: Long,
    coinsAmount: Long,
    totalCount: Int,
    onCopy: () -> Unit,
    onReset: () -> Unit
) {
    val animatedTotal by animateIntAsState(
        targetValue = totalAmount.toInt(),
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMediumLow),
        label = "total"
    )

    Card(
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text("Итого", style = MaterialTheme.typography.labelLarge)
            Text(
                text = animatedTotal.toLong().formatRub(),
                style = MaterialTheme.typography.displayMedium,
                fontWeight = FontWeight.Black,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Text("Купюры: ${banknotesAmount.formatRub()}", style = MaterialTheme.typography.bodyMedium)
                Text("Монеты: ${coinsAmount.formatRub()}", style = MaterialTheme.typography.bodyMedium)
                Text("Штук: $totalCount", style = MaterialTheme.typography.bodyMedium)
            }
            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = onCopy, shape = RoundedCornerShape(50)) { Text("Копировать итог") }
                OutlinedButton(onClick = onReset, shape = RoundedCornerShape(50)) { Text("Сбросить") }
            }
        }
    }
}
