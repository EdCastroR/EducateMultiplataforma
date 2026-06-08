package com.example.educatemultiplataforma.domain.repository

import com.example.educatemultiplataforma.domain.model.Nota

interface NotaRepository {
    suspend fun guardar(nota: Nota)
    suspend fun obtenerPorId(id: String): Nota?
    suspend fun obtenerPorEstudiante(estudianteId: String): List<Nota>
    suspend fun obtenerPorMateria(materia: String): List<Nota>
    suspend fun obtenerTodas(): List<Nota>
    suspend fun actualizar(nota: Nota)
    suspend fun eliminar(id: String)
    suspend fun contarTodas(): Long
    suspend fun promedioPorEstudiante(estudianteId: String): Double
}