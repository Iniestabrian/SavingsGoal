package com.coopbank.goal.data

data class SavingsGoal(
    val id: Int = 0,
    val name: String,
    val currentBalance: Double,
    val targetAmount: Double,
    val progress: Float
)
