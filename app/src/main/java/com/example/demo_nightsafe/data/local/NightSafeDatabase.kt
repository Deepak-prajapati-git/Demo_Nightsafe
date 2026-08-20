package com.example.demo_nightsafe.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.demo_nightsafe.domain.model.TrustedContact

@Database(
    entities = [TrustedContact::class],
    version = 1,
    exportSchema = false
)
abstract class NightSafeDatabase : RoomDatabase() {
    abstract val contactDao: ContactDao

    companion object {
        const val DATABASE_NAME = "nightsafe_db"
    }
}
