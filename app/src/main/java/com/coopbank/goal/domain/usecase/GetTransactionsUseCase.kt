package com.coopbank.goal.domain.usecase

import com.coopbank.goal.data.Transaction
import com.coopbank.goal.domain.repository.GoalsRepository
import kotlinx.coroutines.flow.Flow

class GetTransactionsUseCase(
    private val repository: GoalsRepository
) {
    operator fun invoke(): Flow<List<Transaction>> {
        return repository.getTransactions()
    }
}