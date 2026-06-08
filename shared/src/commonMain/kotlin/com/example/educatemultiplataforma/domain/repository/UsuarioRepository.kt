package com.example.educatemultiplataforma.domain.repository

import com.example.educatemultiplataforma.domain.model.Usuario

interface UsuarioRepository {
    suspend fun guardar(usuario: Usuario)
    suspend fun obtenerPorId(id: String): Usuario?
    suspend fun obtenerPorUsername(username: String): Usuario?
    suspend fun obtenerTodos(): List<Usuario>
    suspend fun actualizar(usuario: Usuario)
    suspend fun eliminar(id: String)
}
