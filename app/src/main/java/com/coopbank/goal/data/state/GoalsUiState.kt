package com.coopbank.goal.data.state

import androidx.annotation.DrawableRes

data class GoalsUiState(
    val userName: String = "There!",
    val goals: List<GoalItem> = emptyList(),
    val transactions: List<TransactionItemState> = emptyList(),
    val selectedFilter: TransactionFilter = TransactionFilter.ALL,
    val isLoading: Boolean = false,
    val error: String? = null,
    val isAmountVisible: Boolean = true
)

data class GoalItem(
    val id: String,
    val title: String,
    val balance: String,
    val currency: String = "KES",
    val targetAmount: String,
    val progress: Float, // 0.0f to 1.0f
    @DrawableRes val backgroundImage: Int
)

data class TransactionItemState(
    val id: String,
    val type: TransactionType,
    val amount: String,
    val currency: String = "KES",
    val source: String,
    val date: String
)

enum class TransactionType { DEPOSIT, WITHDRAWAL }
enum class TransactionFilter { ALL, DEPOSITS, WITHDRAWALS }