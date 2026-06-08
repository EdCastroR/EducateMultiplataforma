package com.example.educatemultiplataforma.domain.usecase

import com.example.educatemultiplataforma.domain.model.Nota
import com.example.educatemultiplataforma.domain.repository.NotaRepository

class GuardarNotaUseCase(private val repository: NotaRepository) {
    suspend operator fun invoke(nota: Nota) {
        repository.guardar(nota)
    }
}