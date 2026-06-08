package com.example.educatemultiplataforma.domain.usecase

import com.example.educatemultiplataforma.domain.model.Pago
import com.example.educatemultiplataforma.domain.repository.PagoRepository

class GuardarPagoUseCase(private val repository: PagoRepository) {
    suspend operator fun invoke(pago: Pago) {
        repository.guardar(pago)
    }
}
