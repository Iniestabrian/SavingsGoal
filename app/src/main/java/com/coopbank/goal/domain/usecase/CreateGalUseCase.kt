package com.coopbank.goal.domain.usecase

import com.coopbank.goal.data.SavingsGoal
import com.coopbank.goal.domain.repository.GoalsRepository
import com.coopbank.goal.domain.repository.Results
import jakarta.inject.Inject


class CreateGoalUseCase @Inject constructor(
    private val repository: GoalsRepository
) {
    suspend operator fun invoke(
        name: String,
        targetAmount: Double
    ): Results<Long> {



        val goal = SavingsGoal(
            id = 0, // 0 tells Room to generate a new ID
            name = name,
            currentBalance = 0.0,
            targetAmount = targetAmount,
            progress = 0f
        )


        return repository.insertGoal(goal)
    }
}


