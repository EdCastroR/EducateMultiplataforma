package com.example.educatemultiplataforma.domain.usecase

import com.example.educatemultiplataforma.domain.model.Usuario
import com.example.educatemultiplataforma.domain.repository.UsuarioRepository

class ActualizarPerfilUseCase(private val repository: UsuarioRepository) {
    suspend operator fun invoke(usuario: Usuario) {
        repository.actualizar(usuario)
    }
}
