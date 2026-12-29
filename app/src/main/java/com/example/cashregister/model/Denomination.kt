package com.example.cashregister.model

data class Denomination(
    val value: Int,
    val type: DenominationType
)

enum class DenominationType { BANKNOTE, COIN }

val RUB_DENOMINATIONS = listOf(
    Denomination(5000, DenominationType.BANKNOTE),
    Denomination(2000, DenominationType.BANKNOTE),
    Denomination(1000, DenominationType.BANKNOTE),
    Denomination(500, DenominationType.BANKNOTE),
    Denomination(200, DenominationType.BANKNOTE),
    Denomination(100, DenominationType.BANKNOTE),
    Denomination(50, DenominationType.BANKNOTE),
    Denomination(10, DenominationType.COIN),
    Denomination(5, DenominationType.COIN),
    Denomination(2, DenominationType.COIN),
    Denomination(1, DenominationType.COIN)
)