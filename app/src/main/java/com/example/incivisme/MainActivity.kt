package com.example.incivisme

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.ui.Modifier
import androidx.core.view.WindowCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.incivisme.ui.IncivismeViewModel
import com.example.incivisme.ui.auth.AuthScreen
import com.example.incivisme.ui.theme.IncivismeTheme

@OptIn(ExperimentalMaterial3Api::class)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.getInsetsController(window, window.decorView)
            .isAppearanceLightStatusBars = true
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                val viewModel: IncivismeViewModel = viewModel()
                Scaffold(
                    topBar = { TopAppBar(title = { Text("Incivisme Ciutadà") }) }
                ) { innerPadding ->
                    if (viewModel.sessioIniciada) {
                        Text("Sessió iniciada", modifier = Modifier.padding(innerPadding))
                    } else {
                        AuthScreen(viewModel, modifier = Modifier.padding(innerPadding))
                    }
                }
            }
        }
    }
}



