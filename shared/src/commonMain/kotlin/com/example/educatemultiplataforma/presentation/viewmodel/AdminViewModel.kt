package com.example.educatemultiplataforma.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.educatemultiplataforma.domain.usecase.ObtenerAsistenciasUseCase
import com.example.educatemultiplataforma.domain.usecase.ObtenerPagosUseCase
import com.example.educatemultiplataforma.domain.usecase.ObtenerUsuarioUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class AdminState(
    val totalUsuarios: Long = 0,
    val totalAsistencias: Long = 0,
    val totalPagos: Long = 0,
    val asistenciasPresente: Long = 0,
    val asistenciasAusente: Long = 0,
    val asistenciasJustificado: Long = 0,
    val pagosPagados: Long = 0,
    val pagosPendientes: Long = 0,
    val isLoading: Boolean = false
)

class AdminViewModel(
    private val obtenerAsistencias: ObtenerAsistenciasUseCase,
    private val obtenerPagos: ObtenerPagosUseCase,
    private val obtenerUsuarios: ObtenerUsuarioUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(AdminState())
    val state: StateFlow<AdminState> = _state.asStateFlow()

    init {
        cargarDatos()
    }

    fun cargarDatos() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)
            try {
                val todos = obtenerUsuarios.obtenerTodos()
                val totalAsistencias = obtenerAsistencias.contarTodas()
                val asistenciasPresente = obtenerAsistencias.contarPorEstado("Presente")
                val asistenciasAusente = obtenerAsistencias.contarPorEstado("Ausente")
                val asistenciasJustificado = obtenerAsistencias.contarPorEstado("Justificado")
                val totalPagos = obtenerPagos.contarTodos()
                val pagosPagados = obtenerPagos.contarPorEstado("Pagado")
                val pagosPendientes = obtenerPagos.contarPorEstado("Pendiente")

                _state.value = AdminState(
                    totalUsuarios = todos.size.toLong(),
                    totalAsistencias = totalAsistencias,
                    totalPagos = totalPagos,
                    asistenciasPresente = asistenciasPresente,
                    asistenciasAusente = asistenciasAusente,
                    asistenciasJustificado = asistenciasJustificado,
                    pagosPagados = pagosPagados,
                    pagosPendientes = pagosPendientes,
                    isLoading = false
                )
            } catch (e: Exception) {
                _state.value = _state.value.copy(isLoading = false)
            }
        }
    }
}
