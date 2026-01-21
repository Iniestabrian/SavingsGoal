package com.coopbank.goal.data.source.local

import com.coopbank.goal.data.SavingsGoal
import com.coopbank.goal.data.Transaction
import com.coopbank.goal.data.source.local.entity.toDomain
import com.coopbank.goal.data.source.local.dao.GoalDao
import com.coopbank.goal.data.source.local.dao.TransactionDao
import com.coopbank.goal.data.source.local.entity.TransactionEntity
import com.coopbank.goal.data.source.local.entity.toEntity
import com.coopbank.goal.domain.repository.GoalsRepository
import com.coopbank.goal.domain.repository.Results
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.collections.map


// data/repository/GoalsRepositoryImpl.kt
class GoalsRepositoryImpl @Inject constructor(
    private val goalDao: GoalDao,
    private val transactionDao: TransactionDao
) : GoalsRepository {

    override fun getGoals(): Flow<List<SavingsGoal>> =
        goalDao.getGoals().map { entities ->
            entities.map { it.toDomain() } // Entity → Domain
        }

    override fun getTransactions(): Flow<List<Transaction>> =
        transactionDao.getTransactions().map { entities ->
            entities.map { it.toDomain() }
        }




    override suspend fun getGoalById(id: Int): SavingsGoal? {
        //  Fetch from DB
        val entity = goalDao.getGoalById(id)

        // Map to Domain
        return entity?.toDomain()
    }


    override suspend fun insertGoal(goal: SavingsGoal): Results<Long> {
        return try {

            val generatedId = goalDao.insertGoal(goal.toEntity())
            Results.Success(generatedId)
        } catch (e: Exception) {
            Results.Error("Failed to save goal", e)
        }
    }




    override suspend fun executeTransaction(
        goalId: Int,
        amount: Double,
        account: String, // Added this
        isDeposit: Boolean
    ): Results<Unit> {
        return try {
            //  Update Goal Balance logic
            val goalEntity = goalDao.getGoalById(goalId) ?: return Results.Error("Goal not found")
            val newBalance = if (isDeposit) goalEntity.currentBalance + amount else goalEntity.currentBalance - amount

            goalDao.insertGoal(goalEntity.copy(
                currentBalance = newBalance,
                progress = (newBalance / goalEntity.targetAmount).toFloat().coerceIn(0f, 1f)
            ))

            // Create the Transaction record with the account info
            val transaction = TransactionEntity(
                goalId = goalId,
                type = if (isDeposit) "Deposit" else "Withdrawal",
                account = account,
                amount = amount,
                date = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date()),
                isDeposit = isDeposit
            )

            transactionDao.insertTransaction(transaction)

            Results.Success(Unit)
        } catch (e: Exception) {
            Results.Error("Failed: ${e.message}")
        }
    }
}

