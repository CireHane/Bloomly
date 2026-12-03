package com.bloomly.bloomly.data.local

import androidx.room3.Database
import androidx.room3.RoomDatabase

@Database(
    entities = [
        ProfileEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class MainDatabase : RoomDatabase() {
    abstract fun profileDao() : ProfileDao

    companion object{
        const val NAME = "main_database"
    }
}