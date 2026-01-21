package com.coopbank.goal.data.source.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.coopbank.goal.data.source.local.entity.SavingsGoalEntity
import com.coopbank.goal.data.source.local.entity.TransactionEntity
import com.coopbank.goal.data.source.local.dao.GoalDao
import com.coopbank.goal.data.source.local.dao.TransactionDao

@Database(
    entities = [
        SavingsGoalEntity::class,
        TransactionEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun goalDao(): GoalDao
    abstract fun transactionDao(): TransactionDao
}
