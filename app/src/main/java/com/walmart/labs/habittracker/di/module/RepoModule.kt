package com.walmart.labs.habittracker.di.module

import com.walmart.labs.habittracker.data.repository.HabitRepositoryImpl
import com.walmart.labs.habittracker.domain.repository.HabitRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepoModule {

    @Binds
    @Singleton
    abstract fun bindHabitRepository(repository: HabitRepositoryImpl): HabitRepository
}