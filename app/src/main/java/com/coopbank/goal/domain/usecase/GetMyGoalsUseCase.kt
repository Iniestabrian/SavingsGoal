package com.coopbank.goal.domain.usecase

import com.coopbank.goal.data.SavingsGoal
import com.coopbank.goal.domain.repository.GoalsRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow


class GetMyGoalsUseCase @Inject constructor(
    private val repository: GoalsRepository
) {
    operator fun invoke(): Flow<List<SavingsGoal>> {
        return repository.getGoals()
    }
}