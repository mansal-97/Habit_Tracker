package com.walmart.labs.habittracker.domain.usecase

import javax.inject.Inject

data class HabitUseCases @Inject constructor(
    val getHabitsUseCase: GetHabitsUseCase,
    val insertHabitUseCase: InsertHabitUseCase,
    val updateHabitUseCase: UpdateHabitUseCase,
    val deleteHabitUseCase: DeleteHabitUseCase
)
