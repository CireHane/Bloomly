package com.bloomly.bloomly.di

import android.content.Context
import androidx.room3.Room
import com.bloomly.bloomly.data.local.MainDatabase
import com.bloomly.bloomly.data.local.ProfileDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context) : MainDatabase =
        Room.databaseBuilder<MainDatabase>(
            context = context.applicationContext,
            name = "main_database"
        ).build()

    @Provides
    fun provideProfileDao(database: MainDatabase) : ProfileDao = database.profileDao()
}
