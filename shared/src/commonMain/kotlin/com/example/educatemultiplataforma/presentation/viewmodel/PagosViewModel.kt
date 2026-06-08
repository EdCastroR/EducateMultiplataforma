package com.example.educatemultiplataforma.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.educatemultiplataforma.domain.model.Pago
import com.example.educatemultiplataforma.domain.usecase.GuardarPagoUseCase
import com.example.educatemultiplataforma.domain.usecase.ObtenerPagosUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

data class PagosState(
    val concepto: String = "",
    val valor: String = "",
    val fecha: String = "",
    val estado: String = "Pendiente",
    val pagos: List<Pago> = emptyList(),
    val error: String? = null,
    val success: String? = null,
    val isLoading: Boolean = false
)

class PagosViewModel(
    private val guardarPago: GuardarPagoUseCase,
    private val obtenerPagos: ObtenerPagosUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(PagosState())
    val state: StateFlow<PagosState> = _state.asStateFlow()

    init {
        cargarPagos()
    }

    fun onConceptoChange(concepto: String) {
        _state.value = _state.value.copy(concepto = concepto, error = null, success = null)
    }

    fun onValorChange(valor: String) {
        _state.value = _state.value.copy(valor = valor, error = null, success = null)
    }

    fun onFechaChange(fecha: String) {
        _state.value = _state.value.copy(fecha = fecha, error = null, success = null)
    }

    fun onEstadoChange(estado: String) {
        _state.value = _state.value.copy(estado = estado, error = null, success = null)
    }

    @OptIn(ExperimentalUuidApi::class)
    fun guardar() {
        val current = _state.value
        if (current.concepto.isBlank() || current.valor.isBlank() || current.fecha.isBlank()) {
            _state.value = current.copy(error = "Todos los campos son requeridos")
            return
        }

        val valorDouble = current.valor.toDoubleOrNull()
        if (valorDouble == null || valorDouble <= 0) {
            _state.value = current.copy(error = "Valor inválido")
            return
        }

        _state.value = current.copy(isLoading = true, error = null, success = null)

        viewModelScope.launch {
            try {
                val pago = Pago(
                    id = Uuid.random().toString(),
                    concepto = current.concepto,
                    valor = valorDouble,
                    fecha = current.fecha,
                    estado = current.estado
                )
                guardarPago(pago)
                _state.value = _state.value.copy(
                    isLoading = false,
                    success = "Pago guardado correctamente",
                    concepto = "",
                    valor = "",
                    fecha = "",
                    estado = "Pendiente"
                )
                cargarPagos()
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = "Error al guardar: ${e.message}"
                )
            }
        }
    }

    private fun cargarPagos() {
        viewModelScope.launch {
            try {
                val lista = obtenerPagos()
                _state.value = _state.value.copy(pagos = lista)
            } catch (_: Exception) { }
        }
    }

    fun getEstados(): List<String> = listOf("Pagado", "Pendiente")
}
