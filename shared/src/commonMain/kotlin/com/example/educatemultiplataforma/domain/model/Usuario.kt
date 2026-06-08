package com.example.educatemultiplataforma.domain.model

data class Usuario(
    val id: String,
    val username: String,
    val nombre: String,
    val password: String = "",
    val correo: String = "",
    val universidad: String = "",
    val programa: String = "",
    val rol: Rol = Rol.ESTUDIANTE
)
