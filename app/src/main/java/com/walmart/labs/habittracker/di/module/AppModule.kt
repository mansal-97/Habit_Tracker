package com.walmart.labs.habittracker.di.module

import android.content.Context
import androidx.room.Room
import com.walmart.labs.habittracker.data.local.HabitDao
import com.walmart.labs.habittracker.data.local.HabitDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): HabitDatabase {
        return Room.databaseBuilder(
            context,
            HabitDatabase::class.java,
            "habit_db"
        ).build()
    }

    @Provides
    fun provideDao(db: HabitDatabase): HabitDao {
        return db.habitDao()
    }

}