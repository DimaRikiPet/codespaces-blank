package com.example.app.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDateTime

@Entity(tableName = "sleep")
data class Sleep(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val startTime: LocalDateTime,
    val endTime: LocalDateTime,
    val quality: Int, // 1-5 оценка качества сна
    val notes: String = "",
    val createdAt: LocalDateTime = LocalDateTime.now()
)
