package com.ndione.urbasignal.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Signalement::class], version = 2, exportSchema = false)
abstract class UrbaSignalDatabase : RoomDatabase() {

    abstract fun signalementDao(): SignalementDao
    

    companion object {
        @Volatile
        private var INSTANCE: UrbaSignalDatabase? = null

        fun getDatabase(context: Context): UrbaSignalDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    UrbaSignalDatabase::class.java,
                    "urbasignal_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}