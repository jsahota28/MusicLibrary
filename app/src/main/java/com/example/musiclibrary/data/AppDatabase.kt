/**
 * ------------------------------------------------------------
 * Project: Music Library App
 * File: AppDatabase.kt
 * ------------------------------------------------------------
 */
package com.example.musiclibrary.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Music::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun musicDao(): MusicDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun get(context: Context): AppDatabase = INSTANCE ?: synchronized(this) {
            INSTANCE ?: Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "music_db"
            ).build().also { INSTANCE = it }
        }
    }
}
