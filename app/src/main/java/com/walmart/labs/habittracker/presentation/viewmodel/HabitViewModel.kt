package com.walmart.labs.habittracker.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.walmart.labs.habittracker.commons.HabitUiState
import com.walmart.labs.habittracker.domain.model.HabitModel
import com.walmart.labs.habittracker.domain.usecase.HabitUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HabitViewModel @Inject constructor(private val habitUseCases: HabitUseCases) : ViewModel() {

    private val _uiState = MutableStateFlow<HabitUiState>(HabitUiState.Idle)
    val uiState = _uiState.asStateFlow()

    init {
        getHabits()
    }
    private fun getHabits() {
        viewModelScope.launch {
            habitUseCases.getHabitsUseCase()
                .catch { exception ->
                    _uiState.value = HabitUiState.Error(
                        exception.message ?: "Unable to get data"
                    )
                }
                .collect { habits ->
                    _uiState.value = HabitUiState.Success(habits)
                }
        }
    }

    fun insertHabit(habit: HabitModel) {
        viewModelScope.launch {
            habitUseCases.insertHabitUseCase(habit)
        }
    }

    fun updateHabit(habit: HabitModel) {
        viewModelScope.launch {
            habitUseCases.updateHabitUseCase(habit)
        }
    }

    fun deleteHabit(habit: HabitModel) {
        viewModelScope.launch {
            habitUseCases.deleteHabitUseCase(habit)
        }
    }
}