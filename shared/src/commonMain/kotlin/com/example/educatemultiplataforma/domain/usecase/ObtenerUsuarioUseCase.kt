package com.example.educatemultiplataforma.domain.usecase

import com.example.educatemultiplataforma.domain.model.Usuario
import com.example.educatemultiplataforma.domain.repository.UsuarioRepository

class ObtenerUsuarioUseCase(private val repository: UsuarioRepository) {
    suspend operator fun invoke(id: String): Usuario? {
        return repository.obtenerPorId(id)
    }

    suspend fun invokePorUsername(username: String): Usuario? {
        return repository.obtenerPorUsername(username)
    }

    suspend fun obtenerTodos(): List<Usuario> {
        return repository.obtenerTodos()
    }
}
