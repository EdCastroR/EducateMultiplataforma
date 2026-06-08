package com.example.educatemultiplataforma.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.educatemultiplataforma.domain.repository.NewsRepository
import com.example.educatemultiplataforma.domain.usecase.ObtenerAsistenciasUseCase
import com.example.educatemultiplataforma.domain.usecase.ObtenerPagosUseCase
import com.example.educatemultiplataforma.util.NetworkMonitor
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class DashboardState(
    val totalAsistencias: Long = 0,
    val asistenciasPresente: Long = 0,
    val totalPagos: Long = 0,
    val pagosRealizados: Long = 0,
    val porcentajeAsistencia: Float = 0f,
    val porcentajePagos: Float = 0f,
    val noticiasConsultadas: Long = 0,
    val isOnline: Boolean = true,
    val isLoading: Boolean = false
)

class DashboardViewModel(
    private val obtenerAsistencias: ObtenerAsistenciasUseCase,
    private val obtenerPagos: ObtenerPagosUseCase,
    private val newsRepository: NewsRepository,
    private val networkMonitor: NetworkMonitor
) : ViewModel() {

    private val _state = MutableStateFlow(DashboardState())
    val state: StateFlow<DashboardState> = _state.asStateFlow()

    init {
        cargarIndicadores()
    }

    fun cargarIndicadores() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, isOnline = networkMonitor.isOnline())
            try {
                val totalAsistencias = obtenerAsistencias.contarTodas()
                val asistenciasPresente = obtenerAsistencias.contarPorEstado("Presente")
                val totalPagos = obtenerPagos.contarTodos()
                val pagosRealizados = obtenerPagos.contarPorEstado("Pagado")
                val noticiasConsultadas = newsRepository.countNews()

                val pAsistencia = if (totalAsistencias > 0) {
                    (asistenciasPresente.toFloat() / totalAsistencias.toFloat()) * 100f
                } else 0f

                val pPagos = if (totalPagos > 0) {
                    (pagosRealizados.toFloat() / totalPagos.toFloat()) * 100f
                } else 0f

                _state.value = DashboardState(
                    totalAsistencias = totalAsistencias,
                    asistenciasPresente = asistenciasPresente,
                    totalPagos = totalPagos,
                    pagosRealizados = pagosRealizados,
                    porcentajeAsistencia = pAsistencia,
                    porcentajePagos = pPagos,
                    noticiasConsultadas = noticiasConsultadas,
                    isOnline = networkMonitor.isOnline(),
                    isLoading = false
                )
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    isOnline = networkMonitor.isOnline()
                )
            }
        }
    }
}
