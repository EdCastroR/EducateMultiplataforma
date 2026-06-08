package com.example.educatemultiplataforma.data.repository

import com.example.educatemultiplataforma.domain.model.Nota
import com.example.educatemultiplataforma.domain.repository.NotaRepository
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class InMemoryNotaRepository : NotaRepository {
    private val notas = mutableListOf<Nota>()
    private val mutex = Mutex()

    init {
        notas.addAll(mockNotas)
    }

    override suspend fun guardar(nota: Nota) {
        mutex.withLock {
            notas.removeAll { it.id == nota.id }
            notas.add(nota)
        }
    }

    override suspend fun obtenerPorId(id: String): Nota? {
        return mutex.withLock { notas.find { it.id == id } }
    }

    override suspend fun obtenerPorEstudiante(estudianteId: String): List<Nota> {
        return mutex.withLock { notas.filter { it.estudianteId == estudianteId }.toList() }
    }

    override suspend fun obtenerPorMateria(materia: String): List<Nota> {
        return mutex.withLock { notas.filter { it.materia == materia }.toList() }
    }

    override suspend fun obtenerTodas(): List<Nota> {
        return mutex.withLock { notas.toList() }
    }

    override suspend fun actualizar(nota: Nota) {
        mutex.withLock {
            val index = notas.indexOfFirst { it.id == nota.id }
            if (index != -1) notas[index] = nota
        }
    }

    override suspend fun eliminar(id: String) {
        mutex.withLock { notas.removeAll { it.id == id } }
    }

    override suspend fun contarTodas(): Long {
        return mutex.withLock { notas.size.toLong() }
    }

    override suspend fun promedioPorEstudiante(estudianteId: String): Double {
        return mutex.withLock {
            val delEstudiante = notas.filter { it.estudianteId == estudianteId }
            if (delEstudiante.isEmpty()) 0.0
            else delEstudiante.sumOf { it.calificacion } / delEstudiante.size
        }
    }

    companion object {
        val mockNotas = listOf(
            Nota("n1", "est1", "Carlos López", "Programación Móvil Multiplataforma", 4.5, "1", 2026),
            Nota("n2", "est1", "Carlos López", "Estructuras de Datos", 3.8, "1", 2026),
            Nota("n3", "est1", "Carlos López", "Bases de Datos", 4.2, "1", 2026),
            Nota("n4", "est1", "Carlos López", "Ingeniería de Software", 3.5, "1", 2026),
            Nota("n5", "est1", "Carlos López", "Matemáticas Discretas", 4.0, "1", 2026),
            Nota("n6", "est2", "María García", "Programación Móvil Multiplataforma", 3.0, "1", 2026),
            Nota("n7", "est2", "María García", "Estructuras de Datos", 2.5, "1", 2026),
            Nota("n8", "est2", "María García", "Bases de Datos", 3.2, "1", 2026),
            Nota("n9", "est2", "María García", "Ingeniería de Software", 2.8, "1", 2026),
            Nota("n10", "est2", "María García", "Matemáticas Discretas", 3.5, "1", 2026),
        )
    }
}