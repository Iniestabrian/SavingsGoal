package com.coopbank.goal.data

data class Transaction(
    val type: String, // "Deposit" or "Withdrawal"
    val source: String,
    val amount: String,
    val date: String,
    val isDeposit: Boolean
)