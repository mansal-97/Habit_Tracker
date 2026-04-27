package com.walmart.labs.habittracker.domain.usecase

import com.walmart.labs.habittracker.domain.repository.HabitRepository
import javax.inject.Inject

class GetHabitsUseCase @Inject constructor(private val repo: HabitRepository) {
    operator fun invoke() = repo.getAllHabits()
}