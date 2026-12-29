package com.example.cashregister.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.cashregister.ui.theme.SeedColors

@Composable
fun AppearanceScreen(
    themeMode: String,
    dynamicColor: Boolean,
    seedColor: Int,
    density: String,
    cornerStyle: String,
    showBadges: Boolean,
    onThemeModeChange: (String) -> Unit,
    onDynamicColorChange: (Boolean) -> Unit,
    onSeedColorChange: (Int) -> Unit,
    onDensityChange: (String) -> Unit,
    onCornerStyleChange: (String) -> Unit,
    onShowBadgesChange: (Boolean) -> Unit,
    onReset: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text("Оформление", style = MaterialTheme.typography.headlineLarge)
        }

        item {
            SettingsGroup("Режим темы") {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("system" to "Системная", "light" to "Светлая", "dark" to "Тёмная").forEach { (value, label) ->
                        FilterChip(
                            selected = themeMode == value,
                            onClick = { onThemeModeChange(value) },
                            label = { Text(label) }
                        )
                    }
                }
            }
        }

        item {
            SettingsGroup("Dynamic Color") {
                Switch(checked = dynamicColor, onCheckedChange = onDynamicColorChange)
            }
        }

        item {
            SettingsGroup("Акцентный цвет") {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SeedColors.chunked(4).forEach { rowColors ->
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            rowColors.forEach { (name, color) ->
                                FilterChip(
                                    selected = seedColor == color.value.toInt(),
                                    onClick = { onSeedColorChange(color.value.toInt()) },
                                    label = { Text(name) },
                                    leadingIcon = {
                                        Surface(shape = RoundedCornerShape(50), color = color, modifier = Modifier.size(16.dp)) {}
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }

        item {
            SettingsGroup("Плотность карточек") {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("compact" to "Компактный", "standard" to "Стандартный", "spacious" to "Просторный").forEach { (value, label) ->
                        FilterChip(
                            selected = density == value,
                            onClick = { onDensityChange(value) },
                            label = { Text(label) }
                        )
                    }
                }
            }
        }

        item {
            SettingsGroup("Скругление карточек") {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("soft" to "Мягкий", "expressive" to "Выразительный").forEach { (value, label) ->
                        FilterChip(
                            selected = cornerStyle == value,
                            onClick = { onCornerStyleChange(value) },
                            label = { Text(label) }
                        )
                    }
                }
            }
        }

        item {
            SettingsGroup("Показывать бейджи") {
                Switch(checked = showBadges, onCheckedChange = onShowBadgesChange)
            }
        }

        item {
            Button(
                onClick = onReset,
                shape = RoundedCornerShape(50),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Сбросить оформление по умолчанию")
            }
        }
    }
}

@Composable
private fun SettingsGroup(title: String, content: @Composable () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(title, style = MaterialTheme.typography.titleMedium)
        content()
    }
}