package com.separslan23.kickapparslan

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "kick_table")
data class KickEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "kick_date") val kickDate: Long,
    @ColumnInfo(name = "start_time") val startTime: Long,
    @ColumnInfo(name = "end_time") val endTime: Long, // Add end time column
    @ColumnInfo(name = "duration") val duration: Long,
    @ColumnInfo(name = "kick_count") val kickCount: Int
)