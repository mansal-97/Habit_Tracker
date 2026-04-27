package com.walmart.labs.habittracker.data.repository

import com.walmart.labs.habittracker.data.local.HabitDao
import com.walmart.labs.habittracker.data.mapper.toDomain
import com.walmart.labs.habittracker.data.mapper.toEntity
import com.walmart.labs.habittracker.domain.model.HabitModel
import com.walmart.labs.habittracker.domain.repository.HabitRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class HabitRepositoryImpl @Inject constructor(private val dao: HabitDao) : HabitRepository {

    override fun getAllHabits(): Flow<List<HabitModel>> {
        return dao.getAllHabits().map { list ->
            list.map { it.toDomain() }
        }
    }

    override suspend fun insertHabit(habit: HabitModel) {
        dao.insertHabit(habit.toEntity())
    }

    override suspend fun updateHabit(habit: HabitModel) {
        dao.updateHabit(habit.toEntity())
    }

    override suspend fun deleteHabit(habit: HabitModel) {
        dao.deleteHabit(habit.toEntity())
    }
}