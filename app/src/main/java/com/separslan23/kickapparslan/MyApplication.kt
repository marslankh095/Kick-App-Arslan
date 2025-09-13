package com.separslan23.kickapparslan

import android.app.Application
import androidx.room.Room

class MyApplication : Application() {
    val appDatabase: AppDatabase by lazy {
        Room.databaseBuilder(applicationContext, AppDatabase::class.java, "kick_db").build()
    }
}
