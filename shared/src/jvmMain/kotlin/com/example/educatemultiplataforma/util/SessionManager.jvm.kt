package com.example.educatemultiplataforma.util

import com.example.educatemultiplataforma.domain.model.Rol

actual class SessionManager {
    private var userId: String? = null
    private var username: String? = null
    private var rol: Rol? = null

    actual fun saveSession(userId: String, username: String, rol: Rol) {
        this.userId = userId
        this.username = username
        this.rol = rol
    }

    actual fun getUserId(): String? = userId

    actual fun getUsername(): String? = username

    actual fun getRol(): Rol? = rol

    actual fun clearSession() {
        userId = null
        username = null
        rol = null
    }

    actual fun isLoggedIn(): Boolean = userId != null
}
