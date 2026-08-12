package com.ndione.urbasignal.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "signalements")
data class Signalement(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val titre: String,
    val description: String,
    val localisation: String,
    val categorie: String,
    val statut: String, // "Reçu", "En cours", "Résolu", "Clos"
    val criticite: String, // Niveau de priorité
    val dateCreation: String,
    val photoUri: String?
)