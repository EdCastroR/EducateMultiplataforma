package com.example.educatemultiplataforma.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.educatemultiplataforma.domain.model.Rol
import com.example.educatemultiplataforma.domain.model.Usuario
import com.example.educatemultiplataforma.domain.usecase.GuardarUsuarioUseCase
import com.example.educatemultiplataforma.domain.usecase.ObtenerUsuarioUseCase
import com.example.educatemultiplataforma.util.SessionManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

data class LoginState(
    val usuario: String = "",
    val contrasena: String = "",
    val passwordVisible: Boolean = false,
    val error: String? = null,
    val isLoading: Boolean = false,
    val loginSuccess: Boolean = false
)

class LoginViewModel(
    private val guardarUsuario: GuardarUsuarioUseCase,
    private val obtenerUsuario: ObtenerUsuarioUseCase,
    private val sessionManager: SessionManager
) : ViewModel() {

    private val _state = MutableStateFlow(LoginState())
    val state: StateFlow<LoginState> = _state.asStateFlow()

    var rolGuardado: Rol = Rol.ESTUDIANTE
        private set

    fun onUsuarioChange(usuario: String) {
        println("LoginVM: onUsuarioChange=$usuario")
        _state.value = _state.value.copy(usuario = usuario, error = null)
    }

    fun onContrasenaChange(contrasena: String) {
        println("LoginVM: onContrasenaChange=$contrasena")
        _state.value = _state.value.copy(contrasena = contrasena, error = null)
    }

    fun togglePasswordVisibility() {
        _state.value = _state.value.copy(passwordVisible = !_state.value.passwordVisible)
    }

    companion object {
        private const val ADMIN_USERNAME = "admin"
        private const val ADMIN_PASSWORD = "admin123"
    }

    @OptIn(ExperimentalUuidApi::class)
    fun onLogin() {
        val current = _state.value
        if (current.usuario.isBlank() || current.contrasena.isBlank()) {
            _state.value = current.copy(error = "Usuario y contraseña son requeridos")
            return
        }
        if (current.contrasena.length < 4) {
            _state.value = current.copy(error = "La contraseña debe tener al menos 4 caracteres")
            return
        }

        _state.value = current.copy(isLoading = true, error = null)

        viewModelScope.launch {
            try {
                asegurarAdminCreado()

                val usuario = obtenerUsuario.invokePorUsername(current.usuario)
                if (usuario == null) {
                    _state.value = _state.value.copy(
                        isLoading = false,
                        error = "Usuario no encontrado"
                    )
                    return@launch
                }

                if (usuario.password != current.contrasena) {
                    _state.value = _state.value.copy(
                        isLoading = false,
                        error = "Contraseña incorrecta"
                    )
                    return@launch
                }

                rolGuardado = usuario.rol
                sessionManager.saveSession(usuario.id, usuario.username, usuario.rol)
                _state.value = _state.value.copy(
                    isLoading = false,
                    loginSuccess = true
                )
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = "Error al iniciar sesión: ${e.message}"
                )
            }
        }
    }

    @OptIn(ExperimentalUuidApi::class)
    private suspend fun asegurarAdminCreado() {
        val adminExistente = obtenerUsuario.invokePorUsername(ADMIN_USERNAME)
        if (adminExistente == null) {
            val admin = Usuario(
                id = Uuid.random().toString(),
                username = ADMIN_USERNAME,
                nombre = "Administrador",
                password = ADMIN_PASSWORD,
                rol = Rol.ADMIN
            )
            guardarUsuario(admin)
        }
    }
}
