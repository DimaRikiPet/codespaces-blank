package com.example.app.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.app.data.models.Sleep
import com.example.app.data.models.User

@Database(entities = [Sleep::class, User::class], version = 2, exportSchema = false)
@TypeConverters(LocalDateTimeConverter::class)
abstract class SleepDatabase : RoomDatabase() {
    abstract fun sleepDao(): SleepDao
    abstract fun userDao(): UserDao

    companion object {
        @Volatile
        private var INSTANCE: SleepDatabase? = null

        fun getDatabase(context: Context): SleepDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    SleepDatabase::class.java,
                    "sleep_database"
                )
                .fallbackToDestructiveMigration() // For simplicity in this example
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
