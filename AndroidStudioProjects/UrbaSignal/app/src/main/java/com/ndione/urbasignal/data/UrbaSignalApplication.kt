package com.ndione.urbasignal.data

import android.app.Application

class UrbaSignalApplication : Application() {
    val database by lazy { UrbaSignalDatabase.getDatabase(this) }
    val repository by lazy { SignalementRepository(database.signalementDao()) }
}