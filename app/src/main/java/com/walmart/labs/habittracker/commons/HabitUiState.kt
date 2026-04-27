package com.walmart.labs.habittracker.commons

import com.walmart.labs.habittracker.domain.model.HabitModel

sealed class HabitUiState {

    object Idle : HabitUiState()

    data class Success(val habits: List<HabitModel>) : HabitUiState()

    data class Error(val message: String) : HabitUiState()
}