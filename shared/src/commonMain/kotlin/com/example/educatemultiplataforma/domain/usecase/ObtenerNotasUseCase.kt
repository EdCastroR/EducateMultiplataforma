package com.example.educatemultiplataforma.domain.usecase

import com.example.educatemultiplataforma.domain.model.Nota
import com.example.educatemultiplataforma.domain.repository.NotaRepository

class ObtenerNotasUseCase(private val repository: NotaRepository) {
    suspend operator fun invoke(): List<Nota> {
        return repository.obtenerTodas()
    }

    suspend fun porEstudiante(estudianteId: String): List<Nota> {
        return repository.obtenerPorEstudiante(estudianteId)
    }

    suspend fun porMateria(materia: String): List<Nota> {
        return repository.obtenerPorMateria(materia)
    }

    suspend fun promedioEstudiante(estudianteId: String): Double {
        return repository.promedioPorEstudiante(estudianteId)
    }

    suspend fun contarTodas(): Long {
        return repository.contarTodas()
    }
}