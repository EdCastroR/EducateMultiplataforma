package com.example.educatemultiplataforma.data.repository

import com.example.educatemultiplataforma.domain.model.Usuario
import com.example.educatemultiplataforma.domain.repository.UsuarioRepository
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class InMemoryUsuarioRepository : UsuarioRepository {
    private val usuarios = mutableListOf<Usuario>()
    private val mutex = Mutex()

    override suspend fun guardar(usuario: Usuario) {
        mutex.withLock {
            usuarios.removeAll { it.id == usuario.id || it.username == usuario.username }
            usuarios.add(usuario)
        }
    }

    override suspend fun obtenerPorId(id: String): Usuario? {
        return mutex.withLock {
            usuarios.find { it.id == id }
        }
    }

    override suspend fun obtenerPorUsername(username: String): Usuario? {
        return mutex.withLock {
            usuarios.find { it.username == username }
        }
    }

    override suspend fun obtenerTodos(): List<Usuario> {
        return mutex.withLock {
            usuarios.toList()
        }
    }

    override suspend fun actualizar(usuario: Usuario) {
        mutex.withLock {
            val index = usuarios.indexOfFirst { it.id == usuario.id }
            if (index != -1) {
                usuarios[index] = usuario
            }
        }
    }

    override suspend fun eliminar(id: String) {
        mutex.withLock {
            usuarios.removeAll { it.id == id }
        }
    }
}
