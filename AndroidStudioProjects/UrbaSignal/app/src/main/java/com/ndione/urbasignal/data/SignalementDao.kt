package com.ndione.urbasignal.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface SignalementDao {

    @Query("SELECT * FROM signalements ORDER BY id DESC")
    fun getAllSignalements(): Flow<List<Signalement>>

    @Insert
    suspend fun insertSignalement(signalement: Signalement)

    @Update
    suspend fun updateSignalement(signalement: Signalement)

    @Delete
    suspend fun deleteSignalement(signalement: Signalement)

    @Query("DELETE FROM signalements WHERE id = :id")
    suspend fun deleteSignalementById(id: Long)
}