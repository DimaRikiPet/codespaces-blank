package com.example.app

import android.app.Application
import com.example.app.data.db.SleepDatabase

class SleepTrackerApp : Application() {
    val database: SleepDatabase by lazy {
        SleepDatabase.getDatabase(this)
    }
}
