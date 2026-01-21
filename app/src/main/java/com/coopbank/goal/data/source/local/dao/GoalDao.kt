package com.coopbank.goal.data.source.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.coopbank.goal.data.source.local.entity.SavingsGoalEntity
import kotlinx.coroutines.flow.Flow

/**

 */
@Dao
interface GoalDao {
    @Query("SELECT * FROM savingsgoal")
    fun getGoals(): Flow<List<SavingsGoalEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertGoal(goal: SavingsGoalEntity): Long


    @Query("SELECT * FROM savingsgoal WHERE id = :id")
    suspend fun getGoalById(id: Int): SavingsGoalEntity?
}
