package com.walmart.labs.habittracker.domain.repository

import com.walmart.labs.habittracker.domain.model.HabitModel
import kotlinx.coroutines.flow.Flow

interface HabitRepository {

    fun getAllHabits(): Flow<List<HabitModel>>

    suspend fun insertHabit(habit: HabitModel)

    suspend fun updateHabit(habit: HabitModel)

    suspend fun deleteHabit(habit: HabitModel)
}