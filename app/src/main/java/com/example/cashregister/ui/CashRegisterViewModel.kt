package com.example.cashregister.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.cashregister.data.UserPreferencesRepository
import com.example.cashregister.model.DenominationType
import com.example.cashregister.model.HistoryEntry
import com.example.cashregister.model.RUB_DENOMINATIONS
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class CalculatorUiState(
    val counts: Map<Int, Int> = emptyMap(),
    val isBanknotesExpanded: Boolean = true,
    val isCoinsExpanded: Boolean = true
) {
    val totalAmount: Long get() = counts.entries.sumOf { (denom, count) -> denom.toLong() * count }
    val banknotesAmount: Long get() = counts.entries
        .filter { RUB_DENOMINATIONS.first { d -> d.value == it.key }.type == DenominationType.BANKNOTE }
        .sumOf { it.key.toLong() * it.value }
    val coinsAmount: Long get() = totalAmount - banknotesAmount
    val totalCount: Int get() = counts.values.sum()
}

class CashRegisterViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = UserPreferencesRepository(application)
    private val _uiState = MutableStateFlow(CalculatorUiState())
    val uiState: StateFlow<CalculatorUiState> = _uiState.asStateFlow()

    private val _history = MutableStateFlow<List<HistoryEntry>>(emptyList())
    val history: StateFlow<List<HistoryEntry>> = _history.asStateFlow()

    init {
        viewModelScope.launch {
            repository.denominationCounts.collect { saved ->
                _uiState.value = _uiState.value.copy(counts = saved)
            }
        }
    }

    fun updateCount(denomination: Int, newCount: Int) {
        val updated = _uiState.value.counts.toMutableMap()
        if (newCount <= 0) updated.remove(denomination) else updated[denomination] = newCount
        _uiState.value = _uiState.value.copy(counts = updated)
        viewModelScope.launch { repository.saveDenominationCounts(updated) }
    }

    fun toggleBanknotes() {
        _uiState.value = _uiState.value.copy(isBanknotesExpanded = !_uiState.value.isBanknotesExpanded)
    }

    fun toggleCoins() {
        _uiState.value = _uiState.value.copy(isCoinsExpanded = !_uiState.value.isCoinsExpanded)
    }

    fun resetAll() {
        _uiState.value = _uiState.value.copy(counts = emptyMap())
        viewModelScope.launch { repository.saveDenominationCounts(emptyMap()) }
    }

    fun saveCurrentToHistory() {
        val state = _uiState.value
        val entry = HistoryEntry(
            timestamp = System.currentTimeMillis(),
            totalAmount = state.totalAmount,
            banknotesAmount = state.banknotesAmount,
            coinsAmount = state.coinsAmount,
            totalCount = state.totalCount
        )
        _history.value = (_history.value + entry).takeLast(20)
    }

    fun clearHistory() { _history.value = emptyList() }
}