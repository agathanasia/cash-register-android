package com.example.cashregister.data

import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey

object CashRegisterPreferences {
    val DENOMINATION_COUNTS_KEY = stringPreferencesKey("denomination_counts")
    val THEME_MODE_KEY = stringPreferencesKey("theme_mode")
    val DYNAMIC_COLOR_KEY = booleanPreferencesKey("dynamic_color")
    val SEED_COLOR_KEY = intPreferencesKey("seed_color")
    val DENSITY_KEY = stringPreferencesKey("density")
    val CORNER_STYLE_KEY = stringPreferencesKey("corner_style")
    val SHOW_BADGES_KEY = booleanPreferencesKey("show_badges")
}