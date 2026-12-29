package com.example.cashregister.ui.components

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.cashregister.model.Denomination
import com.example.cashregister.util.formatRub

@Composable
fun DenominationCard(
    denomination: Denomination,
    count: Int,
    onCountChange: (Int) -> Unit,
    compact: Boolean = false
) {
    val animatedCount by animateIntAsState(
        targetValue = count,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMediumLow),
        label = "count"
    )

    Card(
        shape = RoundedCornerShape(if (compact) 12.dp else 20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = if (compact) 8.dp else 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "${denomination.value} ₽",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.width(90.dp)
            )

            Spacer(Modifier.weight(1f))

            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = { onCountChange(count - 1) },
                    enabled = count > 0
                ) { Icon(Icons.Default.Remove, contentDescription = "Уменьшить") }

                OutlinedTextField(
                    value = if (animatedCount == 0) "" else animatedCount.toString(),
                    onValueChange = { input ->
                        val filtered = input.filter { it.isDigit() }
                        val newCount = filtered.toIntOrNull() ?: 0
                        onCountChange(newCount)
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    textStyle = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.width(64.dp)
                )

                IconButton(onClick = { onCountChange(count + 1) }) {
                    Icon(Icons.Default.Add, contentDescription = "Увеличить")
                }
            }
        }
        if (count > 0) {
            Text(
                text = "Сумма: ${(denomination.value * count).formatRub()}",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(start = 16.dp, bottom = 8.dp)
            )
        }
    }
}