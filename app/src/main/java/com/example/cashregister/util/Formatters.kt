package com.example.cashregister.util

import java.text.NumberFormat
import java.util.Locale

fun Long.formatRub(): String {
    val formatter = NumberFormat.getIntegerInstance(Locale.forLanguageTag("ru-RU"))
    return "${formatter.format(this)} ₽"
}

fun Int.formatRub(): String = this.toLong().formatRub()
