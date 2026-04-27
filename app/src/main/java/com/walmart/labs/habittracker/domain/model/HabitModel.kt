package com.walmart.labs.habittracker.domain.model

data class HabitModel(
    val id: Int = 0,
    val title: String,
    val description: String,
    val monday: Boolean = false,
    val tuesday: Boolean = false,
    val wednesday: Boolean = false,
    val thursday: Boolean = false,
    val friday: Boolean = false,
    val saturday: Boolean = false,
    val sunday: Boolean = false
)
