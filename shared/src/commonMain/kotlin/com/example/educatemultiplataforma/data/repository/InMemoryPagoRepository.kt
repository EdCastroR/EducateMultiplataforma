package com.example.educatemultiplataforma.data.repository

import com.example.educatemultiplataforma.domain.model.Pago
import com.example.educatemultiplataforma.domain.repository.PagoRepository
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class InMemoryPagoRepository : PagoRepository {
    private val pagos = mutableListOf<Pago>()
    private val mutex = Mutex()

    override suspend fun guardar(pago: Pago) {
        mutex.withLock {
            pagos.removeAll { it.id == pago.id }
            pagos.add(pago)
        }
    }

    override suspend fun obtenerTodos(): List<Pago> {
        return mutex.withLock {
            pagos.sortedByDescending { it.fecha }.toList()
        }
    }

    override suspend fun obtenerPorId(id: String): Pago? {
        return mutex.withLock {
            pagos.find { it.id == id }
        }
    }

    override suspend fun eliminar(id: String) {
        mutex.withLock {
            pagos.removeAll { it.id == id }
        }
    }

    override suspend fun contarTodos(): Long {
        return mutex.withLock { pagos.size.toLong() }
    }

    override suspend fun contarPorEstado(estado: String): Long {
        return mutex.withLock {
            pagos.count { it.estado == estado }.toLong()
        }
    }
}
