package com.example.educatemultiplataforma.data.repository

import com.example.educatemultiplataforma.database.EducateDatabase
import com.example.educatemultiplataforma.domain.model.Nota
import com.example.educatemultiplataforma.domain.repository.NotaRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class SqlDelightNotaRepository(private val database: EducateDatabase) : NotaRepository {

    override suspend fun guardar(nota: Nota) {
        withContext(Dispatchers.IO) {
            database.educateDatabaseQueries.insertNota(
                id = nota.id,
                estudianteId = nota.estudianteId,
                estudianteNombre = nota.estudianteNombre,
                materia = nota.materia,
                calificacion = nota.calificacion,
                periodo = nota.periodo,
                ano = nota.ano.toLong()
            )
        }
    }

    override suspend fun obtenerPorId(id: String): Nota? {
        return withContext(Dispatchers.IO) {
            database.educateDatabaseQueries.selectNotaById(id).executeAsOneOrNull()?.let {
                Nota(
                    id = it.id,
                    estudianteId = it.estudianteId,
                    estudianteNombre = it.estudianteNombre,
                    materia = it.materia,
                    calificacion = it.calificacion,
                    periodo = it.periodo,
                    ano = it.ano.toInt()
                )
            }
        }
    }

    override suspend fun obtenerPorEstudiante(estudianteId: String): List<Nota> {
        return withContext(Dispatchers.IO) {
            database.educateDatabaseQueries.selectNotasByEstudiante(estudianteId).executeAsList().map {
                Nota(
                    id = it.id,
                    estudianteId = it.estudianteId,
                    estudianteNombre = it.estudianteNombre,
                    materia = it.materia,
                    calificacion = it.calificacion,
                    periodo = it.periodo,
                    ano = it.ano.toInt()
                )
            }
        }
    }

    override suspend fun obtenerPorMateria(materia: String): List<Nota> {
        return withContext(Dispatchers.IO) {
            database.educateDatabaseQueries.selectNotasByMateria(materia).executeAsList().map {
                Nota(
                    id = it.id,
                    estudianteId = it.estudianteId,
                    estudianteNombre = it.estudianteNombre,
                    materia = it.materia,
                    calificacion = it.calificacion,
                    periodo = it.periodo,
                    ano = it.ano.toInt()
                )
            }
        }
    }

    override suspend fun obtenerTodas(): List<Nota> {
        return withContext(Dispatchers.IO) {
            database.educateDatabaseQueries.selectAllNotas().executeAsList().map {
                Nota(
                    id = it.id,
                    estudianteId = it.estudianteId,
                    estudianteNombre = it.estudianteNombre,
                    materia = it.materia,
                    calificacion = it.calificacion,
                    periodo = it.periodo,
                    ano = it.ano.toInt()
                )
            }
        }
    }

    override suspend fun actualizar(nota: Nota) {
        withContext(Dispatchers.IO) {
            database.educateDatabaseQueries.updateNota(
                estudianteId = nota.estudianteId,
                estudianteNombre = nota.estudianteNombre,
                materia = nota.materia,
                calificacion = nota.calificacion,
                periodo = nota.periodo,
                ano = nota.ano.toLong(),
                id = nota.id
            )
        }
    }

    override suspend fun eliminar(id: String) {
        withContext(Dispatchers.IO) {
            database.educateDatabaseQueries.deleteNota(id)
        }
    }

    override suspend fun contarTodas(): Long {
        return withContext(Dispatchers.IO) {
            database.educateDatabaseQueries.countNotas().executeAsOne()
        }
    }

    override suspend fun promedioPorEstudiante(estudianteId: String): Double {
        return withContext(Dispatchers.IO) {
            database.educateDatabaseQueries.promedioNotasByEstudiante(estudianteId).executeAsOneOrNull()?.promedio ?: 0.0
        }
    }
}