package com.example.educatemultiplataforma.domain.usecase

import com.example.educatemultiplataforma.domain.model.Asistencia
import com.example.educatemultiplataforma.domain.repository.AsistenciaRepository

class GuardarAsistenciaUseCase(private val repository: AsistenciaRepository) {
    suspend operator fun invoke(asistencia: Asistencia) {
        repository.guardar(asistencia)
    }
}
