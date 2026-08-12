package com.ndione.urbasignal.ui

import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoriesScreen(onBackClick: () -> Unit) {
    var categoryName by remember { mutableStateOf("") }
    var keywords by remember { mutableStateOf("") }

    var categoriesList = remember {
        mutableStateListOf(
            Pair("Déchets", "ordure, poubelle, déchet, détritus"),
            Pair("Inondation", "eau, pluie, canalisation, égout, drain"),
            Pair("Réseaux", "électricité, coupure, câble, panne, réseau"),
            Pair("Sécurité", "insécurité, vol, agression, vandalisme"),
            Pair("Voirie", "route, nid de poule, brume, trottoir")
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Gestion des catégories") },
                navigationIcon = {
                    TextButton(onClick = onBackClick) { Text("Retour") }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = categoryName,
                onValueChange = { categoryName = it },
                label = { Text("Nom de la catégorie") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = keywords,
                onValueChange = { keywords = it },
                label = { Text("Mots-clés (séparés par des virgules)") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(12.dp))
            Button(
                onClick = {
                    if (categoryName.isNotBlank()) {
                        categoriesList.add(Pair(categoryName, keywords))
                        categoryName = ""
                        keywords = ""
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32))
            ) {
                Text("Ajouter la catégorie")
            }

            Spacer(modifier = Modifier.height(24.dp))
            Text("Catégories existantes (${categoriesList.size})", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(categoriesList) { cat ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier.padding(16.dp).fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(cat.first, style = MaterialTheme.typography.titleSmall)
                                Text("Mots-clés : ${cat.second}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary)
                            }
                            IconButton(onClick = { categoriesList.remove(cat) }) {
                                Icon(Icons.Default.Delete, contentDescription = "Supprimer", tint = Color.Red)
                            }
                        }
                    }
                }
            }
        }
    }
}