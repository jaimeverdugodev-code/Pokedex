package com.example.pokedex.ui.login

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokedex.data.repository.PokemonRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val repository: PokemonRepository
) : ViewModel() {

    var email by mutableStateOf("")
    var password by mutableStateOf("")
    var errorMessage by mutableStateOf<String?>(null)
    var isLoading by mutableStateOf(false)

    init {
        // Al iniciar la app, verificamos si hay que insertar los 20 Pokémon y los usuarios
        viewModelScope.launch {
            repository.checkAndPopulateDatabase()
        }
    }

    /**
     * Gestiona el evento de click en el botón de acceso.
     * Realiza validaciones y determina el rol para la navegación condicional.
     */
    fun onLoginSelected(onNavigate: (String) -> Unit) {
        // 1. Validación de campos (Requisito mínimo)
        if (email.isBlank() || password.isBlank()) {
            errorMessage = "Los campos no pueden estar vacíos"
            return
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            errorMessage = "El formato del email no es válido"
            return
        }

        if (password.length < 4) {
            errorMessage = "La contraseña debe tener al menos 4 caracteres"
            return
        }

        // 2. Intento de Login contra Room
        viewModelScope.launch {
            isLoading = true
            errorMessage = null

            val user = repository.login(email, password)

            if (user != null) {
                onNavigate(user.role)
            } else {
                errorMessage = "Email o contraseña incorrectos"
            }
            isLoading = false
        }
    }

    // Función para limpiar errores cuando el usuario vuelve a escribir
    fun onFieldsChanged() {
        if (errorMessage != null) errorMessage = null
    }
}