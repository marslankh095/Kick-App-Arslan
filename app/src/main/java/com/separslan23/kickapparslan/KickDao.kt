package com.separslan23.kickapparslan

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface KickDao {
    @Insert
    suspend fun insertKick(kick: KickEntity)

    @Query("SELECT * FROM kick_table")
    suspend fun getAllKicks(): List<KickEntity>
}
