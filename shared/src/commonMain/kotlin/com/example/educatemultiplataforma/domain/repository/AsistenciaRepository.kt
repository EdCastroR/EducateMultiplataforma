package com.example.educatemultiplataforma.domain.repository

import com.example.educatemultiplataforma.domain.model.Asistencia

interface AsistenciaRepository {
    suspend fun guardar(asistencia: Asistencia)
    suspend fun obtenerTodas(): List<Asistencia>
    suspend fun obtenerPorId(id: String): Asistencia?
    suspend fun eliminar(id: String)
    suspend fun contarTodas(): Long
    suspend fun contarPorEstado(estado: String): Long
}
