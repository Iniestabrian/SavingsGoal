package com.coopbank.goal.data.source.local.entity

import com.coopbank.goal.R
import com.coopbank.goal.data.SavingsGoal
import com.coopbank.goal.data.Transaction
import com.coopbank.goal.data.state.GoalItem
import com.coopbank.goal.data.state.TransactionItemState
import com.coopbank.goal.data.state.TransactionType

fun SavingsGoalEntity.toDomain(): SavingsGoal {
    return SavingsGoal(
        id = id,
        name = name,
        currentBalance = currentBalance,
        targetAmount = targetAmount,
        progress = progress
    )
}

fun SavingsGoal.toEntity(): SavingsGoalEntity {
    return SavingsGoalEntity(
        id = this.id,
        name = name,
        currentBalance = currentBalance,
        targetAmount = targetAmount,
        progress = progress
    )
}






fun Transaction.toUiState(): TransactionItemState {
    return TransactionItemState(
        // Use a unique combination for the ID
        id = "${this.date}_${this.amount}_${this.source}",
        type = if (this.isDeposit) TransactionType.DEPOSIT else TransactionType.WITHDRAWAL,
        amount = this.amount,
        currency = "KES",
        source = this.source,
        date = this.date
    )
}

fun TransactionEntity.toDomain(): Transaction {
    return Transaction(
        type = type,
        source = account,
        amount = amount.toString(),
        date = date,
        isDeposit = isDeposit
    )
}


fun SavingsGoal.toGoalItem(): GoalItem {
    return GoalItem(
        id = id.toString(),
        title = name,
        balance = String.format("%,.2f", currentBalance),
        targetAmount = String.format("%,.2f", targetAmount),
        progress = progress,
        backgroundImage = R.drawable.green_bg
    )
}

