package com.example.cashregister.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONObject

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "cash_register_prefs")

class UserPreferencesRepository(private val context: Context) {

    val denominationCounts: Flow<Map<Int, Int>> = context.dataStore.data.map { prefs ->
        val json = prefs[CashRegisterPreferences.DENOMINATION_COUNTS_KEY] ?: "{}"
        val obj = JSONObject(json)
        obj.keys().asSequence().associate { it.toInt() to obj.getInt(it) }
    }

    val themeMode: Flow<String> = context.dataStore.data.map { it[CashRegisterPreferences.THEME_MODE_KEY] ?: "system" }
    val dynamicColor: Flow<Boolean> = context.dataStore.data.map { it[CashRegisterPreferences.DYNAMIC_COLOR_KEY] ?: true }
    val seedColor: Flow<Int> = context.dataStore.data.map { it[CashRegisterPreferences.SEED_COLOR_KEY] ?: 0xFF00695C.toInt() }
    val density: Flow<String> = context.dataStore.data.map { it[CashRegisterPreferences.DENSITY_KEY] ?: "standard" }
    val cornerStyle: Flow<String> = context.dataStore.data.map { it[CashRegisterPreferences.CORNER_STYLE_KEY] ?: "soft" }
    val showBadges: Flow<Boolean> = context.dataStore.data.map { it[CashRegisterPreferences.SHOW_BADGES_KEY] ?: true }

    suspend fun saveDenominationCounts(counts: Map<Int, Int>) {
        val obj = JSONObject()
        counts.forEach { (k, v) -> obj.put(k.toString(), v) }
        context.dataStore.edit { it[CashRegisterPreferences.DENOMINATION_COUNTS_KEY] = obj.toString() }
    }

    suspend fun saveThemeMode(mode: String) {
        context.dataStore.edit { it[CashRegisterPreferences.THEME_MODE_KEY] = mode }
    }

    suspend fun saveDynamicColor(enabled: Boolean) {
        context.dataStore.edit { it[CashRegisterPreferences.DYNAMIC_COLOR_KEY] = enabled }
    }

    suspend fun saveSeedColor(color: Int) {
        context.dataStore.edit { it[CashRegisterPreferences.SEED_COLOR_KEY] = color }
    }

    suspend fun saveDensity(density: String) {
        context.dataStore.edit { it[CashRegisterPreferences.DENSITY_KEY] = density }
    }

    suspend fun saveCornerStyle(style: String) {
        context.dataStore.edit { it[CashRegisterPreferences.CORNER_STYLE_KEY] = style }
    }

    suspend fun saveShowBadges(show: Boolean) {
        context.dataStore.edit { it[CashRegisterPreferences.SHOW_BADGES_KEY] = show }
    }

    suspend fun resetAppearance() {
        context.dataStore.edit { prefs ->
            prefs[CashRegisterPreferences.THEME_MODE_KEY] = "system"
            prefs[CashRegisterPreferences.DYNAMIC_COLOR_KEY] = true
            prefs[CashRegisterPreferences.SEED_COLOR_KEY] = 0xFF00695C.toInt()
            prefs[CashRegisterPreferences.DENSITY_KEY] = "standard"
            prefs[CashRegisterPreferences.CORNER_STYLE_KEY] = "soft"
            prefs[CashRegisterPreferences.SHOW_BADGES_KEY] = true
        }
    }
}