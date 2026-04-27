package com.walmart.labs.habittracker.domain.usecase

import com.walmart.labs.habittracker.domain.model.HabitModel
import com.walmart.labs.habittracker.domain.repository.HabitRepository
import javax.inject.Inject

class DeleteHabitUseCase @Inject constructor(private val repo: HabitRepository) {
    suspend operator fun invoke(habit: HabitModel) {
        repo.deleteHabit(habit)
    }
}