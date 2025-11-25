package com.example.app.data.repository

import com.example.app.data.db.SleepDao
import com.example.app.data.models.Sleep
import kotlinx.coroutines.flow.Flow

class SleepRepository(private val sleepDao: SleepDao) {
    
    val allSleep: Flow<List<Sleep>> = sleepDao.getAllSleep()

    suspend fun insertSleep(sleep: Sleep) {
        sleepDao.insert(sleep)
    }

    suspend fun updateSleep(sleep: Sleep) {
        sleepDao.update(sleep)
    }

    suspend fun deleteSleep(sleep: Sleep) {
        sleepDao.delete(sleep)
    }

    suspend fun deleteSleepById(id: Int) {
        sleepDao.deleteSleepById(id)
    }

    suspend fun getSleepById(id: Int): Sleep? {
        return sleepDao.getSleepById(id)
    }
}
