package com.example.educatemultiplataforma.data.repository

import com.example.educatemultiplataforma.domain.model.Asistencia
import com.example.educatemultiplataforma.domain.repository.AsistenciaRepository
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class InMemoryAsistenciaRepository : AsistenciaRepository {
    private val asistencias = mutableListOf<Asistencia>()
    private val mutex = Mutex()

    override suspend fun guardar(asistencia: Asistencia) {
        mutex.withLock {
            asistencias.removeAll { it.id == asistencia.id }
            asistencias.add(asistencia)
        }
    }

    override suspend fun obtenerTodas(): List<Asistencia> {
        return mutex.withLock {
            asistencias.sortedByDescending { it.fecha }.toList()
        }
    }

    override suspend fun obtenerPorId(id: String): Asistencia? {
        return mutex.withLock {
            asistencias.find { it.id == id }
        }
    }

    override suspend fun eliminar(id: String) {
        mutex.withLock {
            asistencias.removeAll { it.id == id }
        }
    }

    override suspend fun contarTodas(): Long {
        return mutex.withLock { asistencias.size.toLong() }
    }

    override suspend fun contarPorEstado(estado: String): Long {
        return mutex.withLock {
            asistencias.count { it.estado == estado }.toLong()
        }
    }
}
