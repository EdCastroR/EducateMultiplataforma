package com.example.educatemultiplataforma.domain.repository

import com.example.educatemultiplataforma.domain.model.Pago

interface PagoRepository {
    suspend fun guardar(pago: Pago)
    suspend fun obtenerTodos(): List<Pago>
    suspend fun obtenerPorId(id: String): Pago?
    suspend fun eliminar(id: String)
    suspend fun contarTodos(): Long
    suspend fun contarPorEstado(estado: String): Long
}
