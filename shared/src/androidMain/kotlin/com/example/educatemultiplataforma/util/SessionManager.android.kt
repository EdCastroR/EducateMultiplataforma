package com.example.educatemultiplataforma.util

import android.content.Context
import android.content.SharedPreferences
import com.example.educatemultiplataforma.AndroidContextHolder
import com.example.educatemultiplataforma.domain.model.Rol

actual class SessionManager {
    private val prefs: SharedPreferences by lazy {
        AndroidContextHolder.context.getSharedPreferences("educate_session", Context.MODE_PRIVATE)
    }

    actual fun saveSession(userId: String, username: String, rol: Rol) {
        prefs.edit()
            .putString(KEY_USER_ID, userId)
            .putString(KEY_USERNAME, username)
            .putString(KEY_ROL, rol.name)
            .apply()
    }

    actual fun getUserId(): String? = prefs.getString(KEY_USER_ID, null)

    actual fun getUsername(): String? = prefs.getString(KEY_USERNAME, null)

    actual fun getRol(): Rol? {
        val rolName = prefs.getString(KEY_ROL, null) ?: return null
        return try { Rol.valueOf(rolName) } catch (_: Exception) { null }
    }

    actual fun clearSession() {
        prefs.edit().clear().apply()
    }

    actual fun isLoggedIn(): Boolean = getUserId() != null

    companion object {
        private const val KEY_USER_ID = "user_id"
        private const val KEY_USERNAME = "username"
        private const val KEY_ROL = "rol"
    }
}
