package com.coopbank.goal.data.source.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "savingsgoal")
data class SavingsGoalEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val currentBalance: Double,
    val targetAmount: Double,
    val progress: Float
)
