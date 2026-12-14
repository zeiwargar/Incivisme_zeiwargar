package com.example.incivisme.ui.auth

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.incivisme.ui.IncivismeViewModel

@Composable
fun AuthScreen(
    viewModel: IncivismeViewModel,
    modifier: Modifier = Modifier) {

    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Inicia sessió o registra't",
            style = MaterialTheme.typography.headlineSmall
        )
        Spacer(
            Modifier.height(32.dp)
        )
        OutlinedTextField(
            value = viewModel.email,
            onValueChange = { viewModel.email = it },
            label = { Text("Correu electrònic") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(16.dp))
        OutlinedTextField(
            value = viewModel.contrasenya,
            onValueChange = { viewModel.contrasenya = it },
            label = { Text("Contrasenya") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(24.dp))
        if (viewModel.autenticant) {
            CircularProgressIndicator()
        } else {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Button(onClick = { viewModel.autenticar(registrar = false) }, modifier = Modifier.weight(1f)) {
                    Text("Entrar")
                }
                OutlinedButton(onClick = { viewModel.autenticar(registrar = true) }, modifier = Modifier.weight(1f)) {
                    Text("Registrar-se")
                }
            }
        }
        viewModel.errorAuth?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        viewModel.missatgeAuth?.let { Text(it, style = MaterialTheme.typography.bodySmall) }
    }
}
