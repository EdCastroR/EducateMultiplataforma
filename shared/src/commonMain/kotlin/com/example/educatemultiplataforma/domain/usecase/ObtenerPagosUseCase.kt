package com.example.educatemultiplataforma.domain.usecase

import com.example.educatemultiplataforma.domain.model.Pago
import com.example.educatemultiplataforma.domain.repository.PagoRepository

class ObtenerPagosUseCase(private val repository: PagoRepository) {
    suspend operator fun invoke(): List<Pago> {
        return repository.obtenerTodos()
    }

    suspend fun contarTodos(): Long {
        return repository.contarTodos()
    }

    suspend fun contarPorEstado(estado: String): Long {
        return repository.contarPorEstado(estado)
    }
}
