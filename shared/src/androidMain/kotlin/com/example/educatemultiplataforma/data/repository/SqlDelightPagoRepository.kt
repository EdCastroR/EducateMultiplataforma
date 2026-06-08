package com.example.educatemultiplataforma.data.repository

import com.example.educatemultiplataforma.database.EducateDatabase
import com.example.educatemultiplataforma.domain.model.Pago
import com.example.educatemultiplataforma.domain.repository.PagoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class SqlDelightPagoRepository(private val database: EducateDatabase) : PagoRepository {

    override suspend fun guardar(pago: Pago) {
        withContext(Dispatchers.IO) {
            database.educateDatabaseQueries.insertPago(
                id = pago.id,
                concepto = pago.concepto,
                valor = pago.valor,
                fecha = pago.fecha,
                estado = pago.estado
            )
        }
    }

    override suspend fun obtenerTodos(): List<Pago> {
        return withContext(Dispatchers.IO) {
            database.educateDatabaseQueries.selectAllPagos().executeAsList().map {
                Pago(
                    id = it.id,
                    concepto = it.concepto,
                    valor = it.valor,
                    fecha = it.fecha,
                    estado = it.estado
                )
            }
        }
    }

    override suspend fun obtenerPorId(id: String): Pago? {
        return withContext(Dispatchers.IO) {
            database.educateDatabaseQueries.selectPagoById(id).executeAsOneOrNull()?.let {
                Pago(
                    id = it.id,
                    concepto = it.concepto,
                    valor = it.valor,
                    fecha = it.fecha,
                    estado = it.estado
                )
            }
        }
    }

    override suspend fun eliminar(id: String) {
        withContext(Dispatchers.IO) {
            database.educateDatabaseQueries.deletePago(id)
        }
    }

    override suspend fun contarTodos(): Long {
        return withContext(Dispatchers.IO) {
            database.educateDatabaseQueries.countPagos().executeAsOne()
        }
    }

    override suspend fun contarPorEstado(estado: String): Long {
        return withContext(Dispatchers.IO) {
            database.educateDatabaseQueries.countPagosByEstado(estado).executeAsOne()
        }
    }
}