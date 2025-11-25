package com.example.app.data.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.app.data.models.Sleep
import kotlinx.coroutines.flow.Flow

@Dao
interface SleepDao {
    @Insert
    suspend fun insert(sleep: Sleep)

    @Update
    suspend fun update(sleep: Sleep)

    @Delete
    suspend fun delete(sleep: Sleep)

    @Query("SELECT * FROM sleep ORDER BY startTime DESC")
    fun getAllSleep(): Flow<List<Sleep>>

    @Query("SELECT * FROM sleep WHERE id = :id")
    suspend fun getSleepById(id: Int): Sleep?

    @Query("DELETE FROM sleep WHERE id = :id")
    suspend fun deleteSleepById(id: Int)
}
