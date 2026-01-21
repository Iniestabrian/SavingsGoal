package com.coopbank.goal.data.source.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transactions")
data class TransactionEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val goalId: Int,
    val type: String,
    val account: String,
    val amount: Double,
    val date: String,
    val isDeposit: Boolean
)
