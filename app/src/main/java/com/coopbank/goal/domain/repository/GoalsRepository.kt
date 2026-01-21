package com.coopbank.goal.domain.repository

import com.coopbank.goal.data.SavingsGoal
import com.coopbank.goal.data.Transaction
import kotlinx.coroutines.flow.Flow

// domain/repository

/***
 *
 * This repository abstructs the data source
 */
interface GoalsRepository {
    fun getGoals(): Flow<List<SavingsGoal>>
    fun getTransactions(): Flow<List<Transaction>>



    // Add this for CreateGoalScreen
    suspend fun insertGoal(goal: SavingsGoal) : Results<Long>

    suspend fun getGoalById(id: Int): SavingsGoal?
    suspend fun executeTransaction(goalId: Int, amount: Double,  account: String,isDeposit: Boolean): Results<Unit>
}
