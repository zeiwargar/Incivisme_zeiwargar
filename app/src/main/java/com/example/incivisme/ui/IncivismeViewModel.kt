package com.example.incivisme.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.incivisme.comunicacion.SupabaseService
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import org.maplibre.spatialk.geojson.Position

class IncivismeViewModel : ViewModel() {
    private val auth = SupabaseService.client.auth

    var email by mutableStateOf("")
    var contrasenya by mutableStateOf("")
    var sessioIniciada by mutableStateOf(false)
        private set
    var autenticant by mutableStateOf(false)
        private set
    var errorAuth by mutableStateOf<String?>(null)
        private set
    var missatgeAuth by mutableStateOf<String?>(null)
        private set

    var pantalla by mutableStateOf("mapa")
        private set

    var coordenades by mutableStateOf<Position?>(null)
        private set

    fun seleccionarPunt(punt: Position) {
        coordenades = punt
    }

    fun canviarPantalla(novaPantalla: String) {
        pantalla = novaPantalla
    }


    fun autenticar(registrar: Boolean) {
        if (autenticant) return

        val correu = email
        val clau = contrasenya
        viewModelScope.launch {
            autenticant = true
            errorAuth = null
            missatgeAuth = null
            try {
                if (registrar) {
                    val usuariCreat = auth.signUpWith(Email) {
                        this.email = correu
                        this.password = clau
                    }
                    if (usuariCreat == null) {
                        sessioIniciada = true
                    } else {
                        missatgeAuth = "Compte creat. Revisa el correu i inicia sessió."
                    }
                } else {
                    auth.signInWith(Email) {
                        this.email = correu
                        this.password = clau
                    }
                    sessioIniciada = true
                }
                if (sessioIniciada) {
                    contrasenya = ""
//                    carregarIncidencies()
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                errorAuth = "No s'ha pogut completar l'operació. Comprova les dades i la connexió."
            } finally {
                autenticant = false
            }
        }
    }
}
