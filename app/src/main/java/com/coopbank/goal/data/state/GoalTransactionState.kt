package com.coopbank.goal.data.state

import androidx.annotation.DrawableRes

data class GoalTransactionState(
    val title: String = "",
    val goalName: String = "",
    val availableGoalBalance: String = "",
    val transactionMethod: TransactionMethod = TransactionMethod.COOP_ACCOUNT,

    // Coop Account
    val creditAccountName: String = "Salary Account",
    val creditAccountNumber: String = "011090145246202",
    val creditAccountBalance: String = "87,000.00 KES",

    // M-PESA
    val phoneNumber: String = "",

    val amount: String = "",
    val isLoading: Boolean = false,
    val error: String? = null,
    val isSuccess: Boolean = false,


    val isDeposit: Boolean = true, // Toggle between Deposit and Withdraw
)

enum class TransactionMethod {
    COOP_ACCOUNT, MPESA
}