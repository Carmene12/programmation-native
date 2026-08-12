package com.ndione.urbasignal.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.ndione.urbasignal.viewmodel.SignalementViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    viewModel: SignalementViewModel,
    userName: String,
    onNavigate: (String) -> Unit,
    onLogout: () -> Unit,
    onSignalementClick: (Long) -> Unit
) {
    val signalements by viewModel.allSignalements.collectAsState(initial = emptyList())

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("UrbaSignal - Bienvenue $userName") },
                actions = {
                    IconButton(onClick = onLogout) {
                        Icon(Icons.AutoMirrored.Filled.ExitToApp, contentDescription = "Déconnexion")
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = true,
                    onClick = { onNavigate("list") },
                    icon = { Text("📋") },
                    label = { Text("Accueil") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { onNavigate("map") }, // Correction : appelle bien la carte
                    icon = { Text("🗺️") },
                    label = { Text("Carte") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { onNavigate("categories") }, // Correction : appelle les catégories
                    icon = { Text("🏷️") },
                    label = { Text("Catégories") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { onNavigate("stats") }, // Correction : appelle les stats
                    icon = { Text("📊") },
                    label = { Text("Stats") }
                )
            }
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { onNavigate("add") }) {
                Text("+", style = MaterialTheme.typography.titleLarge)
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            Text(
                text = "Liste des signalements (${signalements.size})",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(signalements) { signalement ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                signalement.id?.let { id -> onSignalementClick(id) }
                            },
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            if (!signalement.photoUri.isNullOrEmpty()) {
                                AsyncImage(
                                    model = signalement.photoUri,
                                    contentDescription = "Photo",
                                    modifier = Modifier
                                        .size(70.dp),
                                    contentScale = ContentScale.Crop
                                )
                            }

                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = signalement.titre, style = MaterialTheme.typography.titleMedium)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = signalement.description,
                                    style = MaterialTheme.typography.bodyMedium,
                                    maxLines = 2
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Lieu : ${signalement.localisation}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}