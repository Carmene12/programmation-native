package com.ndione.urbasignal.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*
import com.ndione.urbasignal.viewmodel.SignalementViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MapScreen(
    viewModel: SignalementViewModel,
    onBackClick: () -> Unit
) {
    // Récupération de la liste des signalements depuis la base de données
    val signalements by viewModel.allSignalements.collectAsState(initial = emptyList())

    // Position par défaut centrée sur Dakar, Sénégal
    val dakar = LatLng(14.6928, -17.4467)
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(dakar, 12f)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Carte des signalements") },
                navigationIcon = {
                    Button(onClick = onBackClick, modifier = Modifier.padding(8.dp)) {
                        Text("Retour")
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Affichage de la carte Google Maps
            GoogleMap(
                modifier = Modifier.fillMaxSize(),
                cameraPositionState = cameraPositionState
            ) {
                // Utilisation de la position de Dakar pour les marqueurs (ou géolocalisation par défaut)
                signalements.forEach { signalement ->
                    Marker(
                        state = MarkerState(position = dakar),
                        title = signalement.titre,
                        snippet = "Lieu : ${signalement.localisation} - ${signalement.description}"
                    )
                }
            }
        }
    }
}