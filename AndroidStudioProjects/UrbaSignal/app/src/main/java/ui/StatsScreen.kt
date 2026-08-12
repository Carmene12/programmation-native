package com.ndione.urbasignal.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ndione.urbasignal.viewmodel.SignalementViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatsScreen(
    viewModel: SignalementViewModel,
    onBackClick: () -> Unit
) {
    // Récupération dynamique de la liste des signalements
    val signalements by viewModel.allSignalements.collectAsState(initial = emptyList())

    // Calculs dynamiques basés sur les données réelles
    val total = signalements.size

    // On compte en vérifiant de manière insensible à la casse et aux variations ("En attente", "En cours", "Résolu", etc.)
    val enAttente = signalements.count {
        it.statut.contains("attente", ignoreCase = true) || it.statut.contains("recu", ignoreCase = true)
    }
    val enCours = signalements.count {
        it.statut.contains("cours", ignoreCase = true)
    }
    val resolu = signalements.count {
        it.statut.contains("resolu", ignoreCase = true) || it.statut.contains("traité", ignoreCase = true)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Statistiques & pilotage") },
                navigationIcon = {
                    Button(onClick = onBackClick, modifier = Modifier.padding(8.dp)) {
                        Text("Retour")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Carte du total général
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "Total des signalements",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "$total",
                        style = MaterialTheme.typography.displayMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Text(
                text = "Répartition par statut",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(top = 8.dp)
            )

            // Indicateur : En attente / Reçu
            StatItem(label = "EN ATTENTE / REÇU", count = enAttente, total = total)

            // Indicateur : En cours
            StatItem(label = "EN_COURS", count = enCours, total = total)

            // Indicateur : Résolu
            StatItem(label = "RÉSOLU", count = resolu, total = total)
        }
    }
}

@Composable
fun StatItem(label: String, count: Int, total: Int) {
    val progress = if (total > 0) count.toFloat() / total.toFloat() else 0f

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = label, style = MaterialTheme.typography.bodyLarge)
                Text(text = "$count", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
            }
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp),
            )
        }
    }
}