package com.coopbank.goal.DI

import com.coopbank.goal.data.source.local.GoalsRepositoryImpl
import com.coopbank.goal.data.source.local.dao.GoalDao
import com.coopbank.goal.data.source.local.dao.TransactionDao
import com.coopbank.goal.domain.repository.GoalsRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton

//
//@Module
//@InstallIn(SingletonComponent::class)
//object GoalsModule {
//
//    @Provides
//    @Singleton
//    fun provideGoalsRepository(
//     ///   mockRepo: MockGoalsRepository,
//        roomRepo: GoalsRepository
//    ): GoalsRepository {
//        return roomRepo // 🔁 switch here
//    }
//}


@Module
@InstallIn(SingletonComponent::class)
object GoalsModule {

    @Provides
    @Singleton
    fun provideGoalsRepository(
        impl: GoalsRepositoryImpl
    ): GoalsRepository = impl

}
