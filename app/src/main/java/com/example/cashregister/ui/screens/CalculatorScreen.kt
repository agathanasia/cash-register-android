package com.example.cashregister.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.cashregister.model.DenominationType
import com.example.cashregister.model.RUB_DENOMINATIONS
import com.example.cashregister.ui.CashRegisterViewModel
import com.example.cashregister.ui.components.DenominationCard
import com.example.cashregister.ui.components.SummaryCard
import com.example.cashregister.util.formatRub
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculatorScreen(viewModel: CashRegisterViewModel, onNavigateToAppearance: () -> Unit, onNavigateToHistory: () -> Unit) {
    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Касса") },
                actions = {
                    TextButton(onClick = onNavigateToHistory) { Text("История") }
                    TextButton(onClick = onNavigateToAppearance) { Text("Оформление") }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding).padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                SummaryCard(
                    totalAmount = uiState.totalAmount,
                    banknotesAmount = uiState.banknotesAmount,
                    coinsAmount = uiState.coinsAmount,
                    totalCount = uiState.totalCount,
                    onCopy = {
                        val text = "Итого: ${uiState.totalAmount.formatRub()}"
                        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                        clipboard.setPrimaryClip(ClipData.newPlainText("Итог", text))
                        scope.launch { snackbarHostState.showSnackbar("Скопировано") }
                    },
                    onReset = {
                        viewModel.saveCurrentToHistory()
                        viewModel.resetAll()
                        scope.launch { snackbarHostState.showSnackbar("Сброшено") }
                    }
                )
            }

            item {
                SectionHeader(
                    title = "Купюры",
                    expanded = uiState.isBanknotesExpanded,
                    onClick = { viewModel.toggleBanknotes() }
                )
            }
            if (uiState.isBanknotesExpanded) {
                items(RUB_DENOMINATIONS.filter { it.type == DenominationType.BANKNOTE }) { denom ->
                    DenominationCard(
                        denomination = denom,
                        count = uiState.counts[denom.value] ?: 0,
                        onCountChange = { viewModel.updateCount(denom.value, it) }
                    )
                }
            }

            item {
                SectionHeader(
                    title = "Монеты",
                    expanded = uiState.isCoinsExpanded,
                    onClick = { viewModel.toggleCoins() }
                )
            }
            if (uiState.isCoinsExpanded) {
                items(RUB_DENOMINATIONS.filter { it.type == DenominationType.COIN }) { denom ->
                    DenominationCard(
                        denomination = denom,
                        count = uiState.counts[denom.value] ?: 0,
                        onCountChange = { viewModel.updateCount(denom.value, it) },
                        compact = true
                    )
                }
            }
        }
    }
}

@Composable
private fun SectionHeader(title: String, expanded: Boolean, onClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(title, style = MaterialTheme.typography.titleLarge, modifier = Modifier.weight(1f))
        IconButton(onClick = onClick) {
            Icon(if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore, contentDescription = null)
        }
    }
}