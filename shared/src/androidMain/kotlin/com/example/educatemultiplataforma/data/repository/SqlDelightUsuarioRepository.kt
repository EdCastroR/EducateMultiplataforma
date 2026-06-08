package com.example.educatemultiplataforma.data.repository

import com.example.educatemultiplataforma.database.EducateDatabase
import com.example.educatemultiplataforma.domain.model.Rol
import com.example.educatemultiplataforma.domain.model.Usuario
import com.example.educatemultiplataforma.domain.repository.UsuarioRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class SqlDelightUsuarioRepository(private val database: EducateDatabase) : UsuarioRepository {

    override suspend fun guardar(usuario: Usuario) {
        withContext(Dispatchers.IO) {
            database.educateDatabaseQueries.insertUsuario(
                id = usuario.id,
                username = usuario.username,
                nombre = usuario.nombre,
                password = usuario.password,
                correo = usuario.correo,
                universidad = usuario.universidad,
                programa = usuario.programa,
                rol = usuario.rol.name
            )
        }
    }

    override suspend fun obtenerPorId(id: String): Usuario? {
        return withContext(Dispatchers.IO) {
            database.educateDatabaseQueries.selectUsuarioById(id).executeAsOneOrNull()?.let {
                Usuario(
                    id = it.id,
                    username = it.username,
                    nombre = it.nombre,
                    password = it.password,
                    correo = it.correo,
                    universidad = it.universidad,
                    programa = it.programa,
                    rol = Rol.valueOf(it.rol)
                )
            }
        }
    }

    override suspend fun obtenerPorUsername(username: String): Usuario? {
        return withContext(Dispatchers.IO) {
            database.educateDatabaseQueries.selectUsuarioByUsername(username).executeAsOneOrNull()?.let {
                Usuario(
                    id = it.id,
                    username = it.username,
                    nombre = it.nombre,
                    password = it.password,
                    correo = it.correo,
                    universidad = it.universidad,
                    programa = it.programa,
                    rol = Rol.valueOf(it.rol)
                )
            }
        }
    }

    override suspend fun obtenerTodos(): List<Usuario> {
        return withContext(Dispatchers.IO) {
            database.educateDatabaseQueries.selectAllUsuarios().executeAsList().map {
                Usuario(
                    id = it.id,
                    username = it.username,
                    nombre = it.nombre,
                    password = it.password,
                    correo = it.correo,
                    universidad = it.universidad,
                    programa = it.programa,
                    rol = Rol.valueOf(it.rol)
                )
            }
        }
    }

    override suspend fun actualizar(usuario: Usuario) {
        withContext(Dispatchers.IO) {
            database.educateDatabaseQueries.updateUsuario(
                username = usuario.username,
                nombre = usuario.nombre,
                password = usuario.password,
                correo = usuario.correo,
                universidad = usuario.universidad,
                programa = usuario.programa,
                rol = usuario.rol.name,
                id = usuario.id
            )
        }
    }

    override suspend fun eliminar(id: String) {
        withContext(Dispatchers.IO) {
            database.educateDatabaseQueries.deleteUsuario(id)
        }
    }
}