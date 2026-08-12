package com.ndione.urbasignal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import com.ndione.urbasignal.ui.LoginScreen
import com.ndione.urbasignal.ui.MapScreen
import com.ndione.urbasignal.ui.MainScreen
import com.ndione.urbasignal.ui.CategoriesScreen
import com.ndione.urbasignal.ui.StatsScreen
import com.ndione.urbasignal.ui.AddSignalementScreen
import com.ndione.urbasignal.ui.DetailSignalementScreen
import com.ndione.urbasignal.ui.AdminScreen
import com.ndione.urbasignal.data.Signalement
import com.ndione.urbasignal.viewmodel.SignalementViewModel
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : ComponentActivity() {

    private val viewModel: SignalementViewModel by viewModels {
        ViewModelProvider.AndroidViewModelFactory.getInstance(application)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                var isLoggedIn by remember { mutableStateOf(false) }
                var userName by remember { mutableStateOf("") }
                var currentScreen by remember { mutableStateOf("list") }
                var selectedSignalementId by remember { mutableStateOf<Long?>(null) }

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    if (!isLoggedIn) {
                        LoginScreen(onLoginSuccess = { name ->
                            userName = name
                            isLoggedIn = true
                            if (name.trim().lowercase() == "admin") {
                                currentScreen = "admin"
                            } else {
                                currentScreen = "list"
                            }
                        })
                    } else {
                        when (currentScreen) {
                            "admin" -> AdminScreen(
                                viewModel = viewModel,
                                onBackClick = {
                                    isLoggedIn = false
                                }
                            )
                            "list" -> MainScreen(
                                viewModel = viewModel,
                                userName = userName,
                                onNavigate = { screen: String -> currentScreen = screen },
                                onLogout = { isLoggedIn = false },
                                onSignalementClick = { id: Long ->
                                    selectedSignalementId = id
                                    currentScreen = "detail"
                                }
                            )
                            "map" -> MapScreen(
                                viewModel = viewModel,
                                onBackClick = { currentScreen = "list" }
                            )
                            "categories" -> CategoriesScreen(onBackClick = { currentScreen = "list" })
                            "stats" -> StatsScreen(viewModel = viewModel, onBackClick = { currentScreen = "list" })
                            "add" -> AddSignalementScreen(
                                onSaveClick = { description: String, categorie: String, priorite: String, photoUri: String?, lieuExact: String ->
                                    val currentDate = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())

                                    viewModel.ajouterSignalement(
                                        titre = categorie,
                                        description = description,
                                        localisation = lieuExact,
                                        categorie = categorie,
                                        statut = "En attente",
                                        criticite = priorite,
                                        dateCreation = currentDate,
                                        photoUri = photoUri
                                    )

                                    currentScreen = "list"
                                },
                                onBackClick = { currentScreen = "list" }
                            )
                            "detail" -> {
                                val signalementList: List<Signalement> by viewModel.allSignalements.collectAsState(initial = emptyList())
                                val sig = signalementList.find { it.id == selectedSignalementId }

                                if (sig != null) {
                                    DetailSignalementScreen(
                                        signalement = sig,
                                        viewModel = viewModel,
                                        onBackClick = { currentScreen = "list" }
                                    )
                                } else {
                                    // CORRECTION : Si la liste se charge encore, on affiche un indicateur de chargement
                                    // au lieu de renvoyer brutalement l'utilisateur vers la liste
                                    Box(
                                        modifier = Modifier.fillMaxSize(),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        CircularProgressIndicator()
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}