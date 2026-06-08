package com.example.educatemultiplataforma.di

import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import com.example.educatemultiplataforma.AndroidContextHolder
import com.example.educatemultiplataforma.data.repository.SqlDelightAsistenciaRepository
import com.example.educatemultiplataforma.data.repository.SqlDelightNewsRepository
import com.example.educatemultiplataforma.data.repository.SqlDelightNotaRepository
import com.example.educatemultiplataforma.data.repository.SqlDelightPagoRepository
import com.example.educatemultiplataforma.data.repository.SqlDelightUsuarioRepository
import com.example.educatemultiplataforma.database.EducateDatabase
import com.example.educatemultiplataforma.domain.repository.AsistenciaRepository
import com.example.educatemultiplataforma.domain.repository.NewsRepository
import com.example.educatemultiplataforma.domain.repository.NotaRepository
import com.example.educatemultiplataforma.domain.repository.PagoRepository
import com.example.educatemultiplataforma.domain.repository.UsuarioRepository
import com.example.educatemultiplataforma.util.AndroidNetworkMonitor
import com.example.educatemultiplataforma.util.NetworkMonitor
import com.example.educatemultiplataforma.util.SessionManager
import org.koin.core.module.Module
import org.koin.dsl.module

actual fun platformModule(): Module = module {
    single<NetworkMonitor> { AndroidNetworkMonitor() }
    single<SqlDriver> {
        val context = AndroidContextHolder.context
        val dbName = "educate.db"

        // Forzar recreación de base de datos cuando cambia el esquema
        if (schemaHaCambiado(context, dbName)) {
            context.deleteDatabase(dbName)
        }

        AndroidSqliteDriver(
            EducateDatabase.Schema,
            context,
            dbName
        )
    }
    single { EducateDatabase(get()) }
    single<UsuarioRepository> { SqlDelightUsuarioRepository(get()) }
    single<AsistenciaRepository> { SqlDelightAsistenciaRepository(get()) }
    single<NotaRepository> { SqlDelightNotaRepository(get()) }
    single<PagoRepository> { SqlDelightPagoRepository(get()) }
    single<NewsRepository> { SqlDelightNewsRepository(get()) }
    single { SessionManager() }
}

// Incrementar manualmente cuando se cambie el esquema SQLDelight
private const val DATABASE_SCHEMA_VERSION = 3L

private fun schemaHaCambiado(context: Context, dbName: String): Boolean {
    val prefs = context.getSharedPreferences("educate_db_prefs", Context.MODE_PRIVATE)
    val versionGuardada = prefs.getLong("schema_version", -1L)
    if (versionGuardada != DATABASE_SCHEMA_VERSION) {
        prefs.edit().putLong("schema_version", DATABASE_SCHEMA_VERSION).apply()
        return versionGuardada != -1L && versionGuardada != DATABASE_SCHEMA_VERSION
    }
    return false
}
