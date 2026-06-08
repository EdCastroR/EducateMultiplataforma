package com.example.educatemultiplataforma.util

import com.example.educatemultiplataforma.domain.model.Rol

expect class SessionManager {
    fun saveSession(userId: String, username: String, rol: Rol)
    fun getUserId(): String?
    fun getUsername(): String?
    fun getRol(): Rol?
    fun clearSession()
    fun isLoggedIn(): Boolean
}
