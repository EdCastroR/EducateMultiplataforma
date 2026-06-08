package com.example.educatemultiplataforma.data.repository

import com.example.educatemultiplataforma.database.EducateDatabase
import com.example.educatemultiplataforma.domain.model.Asistencia
import com.example.educatemultiplataforma.domain.repository.AsistenciaRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class SqlDelightAsistenciaRepository(private val database: EducateDatabase) : AsistenciaRepository {

    override suspend fun guardar(asistencia: Asistencia) {
        withContext(Dispatchers.IO) {
            database.educateDatabaseQueries.insertAsistencia(
                id = asistencia.id,
                fecha = asistencia.fecha,
                materia = asistencia.materia,
                estado = asistencia.estado
            )
        }
    }

    override suspend fun obtenerTodas(): List<Asistencia> {
        return withContext(Dispatchers.IO) {
            database.educateDatabaseQueries.selectAllAsistencias().executeAsList().map {
                Asistencia(
                    id = it.id,
                    fecha = it.fecha,
                    materia = it.materia,
                    estado = it.estado
                )
            }
        }
    }

    override suspend fun obtenerPorId(id: String): Asistencia? {
        return withContext(Dispatchers.IO) {
            database.educateDatabaseQueries.selectAsistenciaById(id).executeAsOneOrNull()?.let {
                Asistencia(
                    id = it.id,
                    fecha = it.fecha,
                    materia = it.materia,
                    estado = it.estado
                )
            }
        }
    }

    override suspend fun eliminar(id: String) {
        withContext(Dispatchers.IO) {
            database.educateDatabaseQueries.deleteAsistencia(id)
        }
    }

    override suspend fun contarTodas(): Long {
        return withContext(Dispatchers.IO) {
            database.educateDatabaseQueries.countAsistencias().executeAsOne()
        }
    }

    override suspend fun contarPorEstado(estado: String): Long {
        return withContext(Dispatchers.IO) {
            database.educateDatabaseQueries.countAsistenciasByEstado(estado).executeAsOne()
        }
    }
}