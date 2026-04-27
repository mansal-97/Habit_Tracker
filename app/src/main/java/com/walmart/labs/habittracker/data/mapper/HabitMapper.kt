package com.walmart.labs.habittracker.data.mapper

import com.walmart.labs.habittracker.data.local.HabitEntity
import com.walmart.labs.habittracker.domain.model.HabitModel
fun HabitEntity.toDomain(): HabitModel {
    return HabitModel(
        id = id,
        title = title,
        description = description,
        monday = monday,
        tuesday = tuesday,
        wednesday = wednesday,
        thursday = thursday,
        friday = friday,
        saturday = saturday,
        sunday = sunday
    )
}

fun HabitModel.toEntity(): HabitEntity {
    return HabitEntity(
        id = id,
        title = title,
        description = description,
        monday = monday,
        tuesday = tuesday,
        wednesday = wednesday,
        thursday = thursday,
        friday = friday,
        saturday = saturday,
        sunday = sunday
    )
}