package com.separslan23.kickapparslan

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [KickEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun kickDao(): KickDao
}
