package com.example.educatemultiplataforma.domain.usecase

import com.example.educatemultiplataforma.domain.model.Asistencia
import com.example.educatemultiplataforma.domain.repository.AsistenciaRepository

class ObtenerAsistenciasUseCase(private val repository: AsistenciaRepository) {
    suspend operator fun invoke(): List<Asistencia> {
        return repository.obtenerTodas()
    }

    suspend fun contarTodas(): Long {
        return repository.contarTodas()
    }

    suspend fun contarPorEstado(estado: String): Long {
        return repository.contarPorEstado(estado)
    }
}
