package com.ndione.urbasignal.data

import kotlinx.coroutines.flow.Flow

class SignalementRepository(private val signalementDao: SignalementDao) {

    val allSignalements: Flow<List<Signalement>> = signalementDao.getAllSignalements()

    suspend fun insert(signalement: Signalement) {
        signalementDao.insertSignalement(signalement)
    }

    suspend fun update(signalement: Signalement) {
        signalementDao.updateSignalement(signalement)
    }

    suspend fun delete(signalement: Signalement) {
        signalementDao.deleteSignalement(signalement)
    }

    suspend fun deleteById(id: Long) {
        signalementDao.deleteSignalementById(id)
    }
}