package com.example.educatemultiplataforma.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.educatemultiplataforma.domain.model.Usuario
import com.example.educatemultiplataforma.domain.usecase.ActualizarPerfilUseCase
import com.example.educatemultiplataforma.domain.usecase.ObtenerUsuarioUseCase
import com.example.educatemultiplataforma.util.SessionManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class PerfilState(
    val username: String = "",
    val nombre: String = "",
    val correo: String = "",
    val universidad: String = "",
    val programa: String = "",
    val error: String? = null,
    val success: String? = null,
    val isLoading: Boolean = false,
    val isLoaded: Boolean = false
)

class PerfilViewModel(
    private val obtenerUsuario: ObtenerUsuarioUseCase,
    private val actualizarPerfil: ActualizarPerfilUseCase,
    private val sessionManager: SessionManager
) : ViewModel() {

    private val _state = MutableStateFlow(PerfilState())
    val state: StateFlow<PerfilState> = _state.asStateFlow()

    private var usuarioId: String? = null

    init {
        cargarPerfil()
    }

    private fun cargarPerfil() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)
            try {
                val userId = sessionManager.getUserId()
                if (userId != null) {
                    val usuario = obtenerUsuario(userId)
                    if (usuario != null) {
                        usuarioId = usuario.id
                        _state.value = _state.value.copy(
                            username = usuario.username,
                            nombre = usuario.nombre,
                            correo = usuario.correo,
                            universidad = usuario.universidad,
                            programa = usuario.programa,
                            isLoaded = true,
                            isLoading = false
                        )
                        return@launch
                    }
                }
                _state.value = _state.value.copy(
                    isLoading = false,
                    isLoaded = true
                )
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    isLoaded = true
                )
            }
        }
    }

    fun onNombreChange(nombre: String) {
        _state.value = _state.value.copy(nombre = nombre, error = null, success = null)
    }

    fun onCorreoChange(correo: String) {
        _state.value = _state.value.copy(correo = correo, error = null, success = null)
    }

    fun onUniversidadChange(universidad: String) {
        _state.value = _state.value.copy(universidad = universidad, error = null, success = null)
    }

    fun onProgramaChange(programa: String) {
        _state.value = _state.value.copy(programa = programa, error = null, success = null)
    }

    fun actualizar() {
        val current = _state.value
        if (current.nombre.isBlank()) {
            _state.value = current.copy(error = "Nombre es requerido")
            return
        }

        val id = usuarioId ?: return

        _state.value = current.copy(isLoading = true, error = null, success = null)

        viewModelScope.launch {
            try {
                val existing = obtenerUsuario(id)
                val usuario = Usuario(
                    id = id,
                    username = current.username,
                    nombre = current.nombre,
                    password = existing?.password ?: "",
                    correo = current.correo,
                    universidad = current.universidad,
                    programa = current.programa
                )
                actualizarPerfil(usuario)
                _state.value = _state.value.copy(
                    isLoading = false,
                    success = "Perfil actualizado correctamente"
                )
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = "Error al actualizar: ${e.message}"
                )
            }
        }
    }
}
