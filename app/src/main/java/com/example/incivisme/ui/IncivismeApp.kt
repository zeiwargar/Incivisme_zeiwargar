package com.example.incivisme.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.incivisme.ui.auth.AuthScreen


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IncivismeApp() {
    val viewModel: IncivismeViewModel = viewModel()

    if (!viewModel.sessioIniciada) {
        Scaffold(
            topBar = { TopAppBar(title = { Text("Incivisme Ciutadà") }) }
        ) { innerPadding ->
            AuthScreen(viewModel, modifier = Modifier.padding(innerPadding))
        }
    } else {
        Scaffold(
            topBar = { TopAppBar(title = { Text("Incivisme Ciutadà") }) },
            bottomBar = {
                NavigationBar {
                    NavigationBarItem(
                        selected = viewModel.pantalla == "mapa",
                        onClick = { viewModel.canviarPantalla("mapa") },
                        icon = { Text("⌖") },
                        label = { Text("Mapa") }
                    )
                    NavigationBarItem(
                        selected = viewModel.pantalla == "incidencies",
                        onClick = { viewModel.canviarPantalla("incidencies") },
                        icon = { Text("☰") },
                        label = { Text("Incidències") }
                    )
                    NavigationBarItem(
                        selected = viewModel.pantalla == "foto",
                        onClick = { viewModel.canviarPantalla("foto") },
                        icon = { Text("▣") },
                        label = { Text("Foto") }
                    )
                }
            }
        ) { innerPadding ->
            when (viewModel.pantalla) {
                "mapa" -> IncivismeMapScreen(
                    viewModel = viewModel,
                    Modifier.padding(innerPadding))
                "incidencies" -> Text("En 4.5 construirem la llista d'incidències.")
                else -> Text("En 4.4 provarem la càmera.")
            }
        }
    }
}
