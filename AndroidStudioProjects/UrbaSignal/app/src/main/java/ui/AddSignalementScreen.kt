package com.ndione.urbasignal.ui

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddSignalementScreen(
    onSaveClick: (String, String, String, String?, String) -> Unit, // Ajout du lieu exact
    onBackClick: () -> Unit
) {
    var description by remember { mutableStateOf("") }
    var categorie by remember { mutableStateOf("Voirie") }
    var priorite by remember { mutableStateOf("Moyenne") }
    var lieuExact by remember { mutableStateOf("Dakar") } // Lieu exact de l'incident
    var photoUri by remember { mutableStateOf<String?>(null) }

    // États pour les menus déroulants
    var expandedCategorie by remember { mutableStateOf(false) }
    val optionsCategories = listOf("Voirie", "Éclairage public", "Inondation", "Déchets / ORDURES", "Réseaux", "Insécurité")

    var expandedPriorite by remember { mutableStateOf(false) }
    val optionsPriorite = listOf("Basse", "Moyenne", "Haute", "Critique")

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let { photoUri = it.toString() }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Signaler un incident") },
                navigationIcon = {
                    Button(onClick = onBackClick, modifier = Modifier.padding(8.dp)) {
                        Text("Retour")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Description de l'incident
            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Description de l'incident") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp),
                maxLines = 4
            )

            // Liste déroulante pour le Domaine / Catégorie
            ExposedDropdownMenuBox(
                expanded = expandedCategorie,
                onExpandedChange = { expandedCategorie = !expandedCategorie },
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = categorie,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Domaine / Catégorie") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedCategorie) },
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth()
                )

                ExposedDropdownMenu(
                    expanded = expandedCategorie,
                    onDismissRequest = { expandedCategorie = false }
                ) {
                    optionsCategories.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option) },
                            onClick = {
                                categorie = option
                                expandedCategorie = false
                            }
                        )
                    }
                }
            }

            // Liste déroulante pour le Niveau de priorité
            ExposedDropdownMenuBox(
                expanded = expandedPriorite,
                onExpandedChange = { expandedPriorite = !expandedPriorite },
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = priorite,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Niveau de priorité") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedPriorite) },
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth()
                )

                ExposedDropdownMenu(
                    expanded = expandedPriorite,
                    onDismissRequest = { expandedPriorite = false }
                ) {
                    optionsPriorite.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option) },
                            onClick = {
                                priorite = option
                                expandedPriorite = false
                            }
                        )
                    }
                }
            }

            // Champ pour le lieu exact de l'incident
            OutlinedTextField(
                value = lieuExact,
                onValueChange = { lieuExact = it },
                label = { Text("Lieu exact (ex: Liberté 6, Rue 10, Dakar)") },
                modifier = Modifier.fillMaxWidth()
            )

            // Bouton photo
            Button(
                onClick = { launcher.launch("image/*") },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (photoUri == null) "Ajouter une photo" else "Photo ajoutée ✓")
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Bouton de soumission
            Button(
                onClick = {
                    if (description.isNotBlank()) {
                        onSaveClick(description, categorie, priorite, photoUri, lieuExact)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Text("Soumettre le signalement", style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}