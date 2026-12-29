package com.example.cashregister.model

data class HistoryEntry(
    val timestamp: Long,
    val totalAmount: Long,
    val banknotesAmount: Long,
    val coinsAmount: Long,
    val totalCount: Int
)