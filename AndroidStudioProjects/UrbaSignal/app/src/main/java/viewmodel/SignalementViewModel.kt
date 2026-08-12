package com.ndione.urbasignal.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.ndione.urbasignal.data.Signalement
import com.ndione.urbasignal.data.UrbaSignalDatabase
import com.ndione.urbasignal.data.SignalementRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SignalementViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: SignalementRepository

    val allSignalements: StateFlow<List<Signalement>>

    init {
        val signalementDao = UrbaSignalDatabase.getDatabase(application).signalementDao()
        repository = SignalementRepository(signalementDao)
        allSignalements = repository.allSignalements.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    }

    fun ajouterSignalement(
        titre: String,
        description: String,
        localisation: String,
        categorie: String,
        statut: String,
        criticite: String,
        dateCreation: String,
        photoUri: String?
    ) {
        viewModelScope.launch {
            val nouveau = Signalement(
                titre = titre,
                description = description,
                localisation = localisation,
                categorie = categorie,
                statut = statut,
                criticite = criticite,
                dateCreation = dateCreation,
                photoUri = photoUri
            )
            repository.insert(nouveau)
        }
    }

    fun modifierStatut(signalement: Signalement, nouveauStatut: String) {
        viewModelScope.launch {
            val misAJour = signalement.copy(statut = nouveauStatut)
            repository.update(misAJour)
        }
    }

    fun supprimerSignalement(signalement: Signalement) {
        viewModelScope.launch {
            repository.delete(signalement)
        }
    }

    fun supprimerSignalementParId(id: Long) {
        viewModelScope.launch {
            repository.deleteById(id)
        }
    }
}