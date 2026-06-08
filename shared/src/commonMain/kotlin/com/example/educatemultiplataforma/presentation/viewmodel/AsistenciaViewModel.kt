package com.example.educatemultiplataforma.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.educatemultiplataforma.domain.model.Asistencia
import com.example.educatemultiplataforma.domain.usecase.GuardarAsistenciaUseCase
import com.example.educatemultiplataforma.domain.usecase.ObtenerAsistenciasUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

data class AsistenciaState(
    val fecha: String = "",
    val materia: String = "",
    val estado: String = "Presente",
    val asistencias: List<Asistencia> = emptyList(),
    val error: String? = null,
    val success: String? = null,
    val isLoading: Boolean = false
)

class AsistenciaViewModel(
    private val guardarAsistencia: GuardarAsistenciaUseCase,
    private val obtenerAsistencias: ObtenerAsistenciasUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(AsistenciaState())
    val state: StateFlow<AsistenciaState> = _state.asStateFlow()

    init {
        cargarAsistencias()
    }

    fun onFechaChange(fecha: String) {
        _state.value = _state.value.copy(fecha = fecha, error = null, success = null)
    }

    fun onMateriaChange(materia: String) {
        _state.value = _state.value.copy(materia = materia, error = null, success = null)
    }

    fun onEstadoChange(estado: String) {
        _state.value = _state.value.copy(estado = estado, error = null, success = null)
    }

    @OptIn(ExperimentalUuidApi::class)
    fun guardar() {
        val current = _state.value
        if (current.fecha.isBlank() || current.materia.isBlank()) {
            _state.value = current.copy(error = "Todos los campos son requeridos")
            return
        }

        _state.value = current.copy(isLoading = true, error = null, success = null)

        viewModelScope.launch {
            try {
                val asistencia = Asistencia(
                    id = Uuid.random().toString(),
                    fecha = current.fecha,
                    materia = current.materia,
                    estado = current.estado
                )
                guardarAsistencia(asistencia)
                _state.value = _state.value.copy(
                    isLoading = false,
                    success = "Asistencia guardada correctamente",
                    fecha = "",
                    materia = "",
                    estado = "Presente"
                )
                cargarAsistencias()
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = "Error al guardar: ${e.message}"
                )
            }
        }
    }

    private fun cargarAsistencias() {
        viewModelScope.launch {
            try {
                val lista = obtenerAsistencias()
                _state.value = _state.value.copy(asistencias = lista)
            } catch (_: Exception) { }
        }
    }

    fun getEstados(): List<String> = listOf("Presente", "Ausente", "Justificado")
}
