package com.example.educatemultiplataforma.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.educatemultiplataforma.domain.model.Nota
import com.example.educatemultiplataforma.domain.model.Rol
import com.example.educatemultiplataforma.domain.usecase.GuardarNotaUseCase
import com.example.educatemultiplataforma.domain.usecase.ObtenerNotasUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

data class NotasState(
    val notas: List<Nota> = emptyList(),
    val estudianteId: String = "",
    val estudianteNombre: String = "",
    val materia: String = "",
    val calificacion: String = "",
    val periodo: String = "1",
    val error: String? = null,
    val success: String? = null,
    val isLoading: Boolean = false,
    val rol: Rol = Rol.ESTUDIANTE,
    val materiasDisponibles: List<String> = emptyList()
)

class NotasViewModel(
    private val guardarNotaUseCase: GuardarNotaUseCase,
    private val obtenerNotas: ObtenerNotasUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(NotasState())
    val state: StateFlow<NotasState> = _state.asStateFlow()

    fun init(rol: Rol, usuarioId: String? = null) {
        _state.value = _state.value.copy(rol = rol)
        when (rol) {
            Rol.ESTUDIANTE, Rol.PADRE -> {
                val id = usuarioId ?: ""
                _state.value = _state.value.copy(estudianteId = id)
                cargarNotas(id)
            }
            Rol.DOCENTE, Rol.ADMIN -> {
                cargarTodasLasNotas()
            }
        }
    }

    fun onEstudianteIdChange(id: String) {
        _state.value = _state.value.copy(estudianteId = id, error = null, success = null)
    }

    fun onEstudianteNombreChange(nombre: String) {
        _state.value = _state.value.copy(estudianteNombre = nombre, error = null, success = null)
    }

    fun onMateriaChange(materia: String) {
        _state.value = _state.value.copy(materia = materia, error = null, success = null)
    }

    fun onCalificacionChange(cal: String) {
        _state.value = _state.value.copy(calificacion = cal, error = null, success = null)
    }

    fun onPeriodoChange(periodo: String) {
        _state.value = _state.value.copy(periodo = periodo, error = null, success = null)
    }

    fun cargarNotas(estudianteId: String) {
        viewModelScope.launch {
            try {
                _state.value = _state.value.copy(isLoading = true)
                val notas = obtenerNotas.porEstudiante(estudianteId)
                _state.value = _state.value.copy(notas = notas, isLoading = false, estudianteId = estudianteId)
            } catch (e: Exception) {
                _state.value = _state.value.copy(isLoading = false, error = "Error al cargar notas: ${e.message}")
            }
        }
    }

    fun cargarTodasLasNotas() {
        viewModelScope.launch {
            try {
                _state.value = _state.value.copy(isLoading = true)
                val notas = obtenerNotas()
                _state.value = _state.value.copy(notas = notas, isLoading = false)
            } catch (e: Exception) {
                _state.value = _state.value.copy(isLoading = false, error = "Error al cargar notas: ${e.message}")
            }
        }
    }

    @OptIn(ExperimentalUuidApi::class)
    fun guardarNota() {
        val current = _state.value
        if (current.estudianteId.isBlank() || current.materia.isBlank() || current.calificacion.isBlank()) {
            _state.value = current.copy(error = "Todos los campos son requeridos")
            return
        }

        val cal = current.calificacion.toDoubleOrNull()
        if (cal == null || cal < 0.0 || cal > 5.0) {
            _state.value = current.copy(error = "Calificación debe ser un número entre 0.0 y 5.0")
            return
        }

        _state.value = current.copy(isLoading = true, error = null, success = null)

        viewModelScope.launch {
            try {
                val nota = Nota(
                    id = Uuid.random().toString(),
                    estudianteId = current.estudianteId,
                    estudianteNombre = current.estudianteNombre,
                    materia = current.materia,
                    calificacion = cal,
                    periodo = current.periodo,
                    ano = 2026
                )
                guardarNotaUseCase(nota)
                _state.value = _state.value.copy(
                    isLoading = false,
                    success = "Nota guardada correctamente",
                    calificacion = ""
                )
                cargarTodasLasNotas()
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = "Error al guardar: ${e.message}"
                )
            }
        }
    }

    fun promedioActual(): Double {
        val notas = _state.value.notas
        if (notas.isEmpty()) return 0.0
        return notas.sumOf { it.calificacion } / notas.size
    }

    fun materias(): List<String> = listOf(
        "Programación Móvil Multiplataforma",
        "Estructuras de Datos",
        "Bases de Datos",
        "Ingeniería de Software",
        "Matemáticas Discretas",
        "Redes de Computadores",
        "Inteligencia Artificial",
        "Sistemas Operativos"
    )

    fun periodos(): List<String> = listOf("1", "2", "3")

    fun limpiarMensajes() {
        _state.value = _state.value.copy(error = null, success = null)
    }
}