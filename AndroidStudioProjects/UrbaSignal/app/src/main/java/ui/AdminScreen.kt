package com.ndione.urbasignal.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.ndione.urbasignal.viewmodel.SignalementViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminScreen(
    viewModel: SignalementViewModel,
    onBackClick: () -> Unit
) {
    val signalements by viewModel.allSignalements.collectAsState(initial = emptyList())

    // Calcul des statistiques globales
    val total = signalements.size
    val enCours = signalements.count { it.statut == "En cours" || it.statut == "En attente" }
    val resolus = signalements.count { it.statut == "Résolu" || it.statut == "Clos" }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Espace Administrateur") },
                navigationIcon = {
                    Button(onClick = onBackClick, modifier = Modifier.padding(8.dp)) {
                        Text("Retour")
                    }
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Bloc Statistiques Globales
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = "Statistiques globales", style = MaterialTheme.typography.titleMedium)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(text = "Total signalements : $total")
                        Text(text = "En cours : $enCours")
                        Text(text = "Résolus / Clos : $resolus")
                    }
                }
            }

            // Titre de la liste
            item {
                Text(
                    text = "Liste des incidents à gérer",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            // Liste des signalements
            items(signalements) { signalement ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {

                        // Affichage de la photo si elle existe
                        if (!signalement.photoUri.isNullOrEmpty()) {
                            AsyncImage(
                                model = signalement.photoUri,
                                contentDescription = "Photo de l'incident",
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(180.dp),
                                contentScale = ContentScale.Crop
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                        }

                        Text(text = "Catégorie : ${signalement.categorie}", style = MaterialTheme.typography.bodyLarge)
                        Text(text = "Description : ${signalement.description}", style = MaterialTheme.typography.bodyMedium)
                        Text(text = "Statut actuel : ${signalement.statut}", color = MaterialTheme.colorScheme.primary)

                        Spacer(modifier = Modifier.height(12.dp))

                        // Boutons pour modifier le statut reliés au ViewModel (parfaitement alignés)
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "Changer le statut :",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Button(
                                    onClick = {
                                        viewModel.modifierStatut(signalement, "En cours")
                                    },
                                    modifier = Modifier.weight(1f),
                                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary),
                                    contentPadding = PaddingValues(4.dp)
                                ) {
                                    Text("En cours", style = MaterialTheme.typography.labelMedium)
                                }

                                Button(
                                    onClick = {
                                        viewModel.modifierStatut(signalement, "Résolu")
                                    },
                                    modifier = Modifier.weight(1f),
                                    contentPadding = PaddingValues(4.dp)
                                ) {
                                    Text("Résolu", style = MaterialTheme.typography.labelMedium)
                                }

                                Button(
                                    onClick = {
                                        viewModel.modifierStatut(signalement, "Clos")
                                    },
                                    modifier = Modifier.weight(1f),
                                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                                    contentPadding = PaddingValues(4.dp)
                                ) {
                                    Text("Clos", style = MaterialTheme.typography.labelMedium)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}