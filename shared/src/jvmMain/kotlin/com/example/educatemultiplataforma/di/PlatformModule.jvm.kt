package com.example.educatemultiplataforma.di

import com.example.educatemultiplataforma.data.repository.InMemoryAsistenciaRepository
import com.example.educatemultiplataforma.data.repository.InMemoryNewsRepository
import com.example.educatemultiplataforma.data.repository.InMemoryNotaRepository
import com.example.educatemultiplataforma.data.repository.InMemoryPagoRepository
import com.example.educatemultiplataforma.data.repository.InMemoryUsuarioRepository
import com.example.educatemultiplataforma.domain.repository.AsistenciaRepository
import com.example.educatemultiplataforma.domain.repository.NewsRepository
import com.example.educatemultiplataforma.domain.repository.NotaRepository
import com.example.educatemultiplataforma.domain.repository.PagoRepository
import com.example.educatemultiplataforma.domain.repository.UsuarioRepository
import com.example.educatemultiplataforma.util.JvmNetworkMonitor
import com.example.educatemultiplataforma.util.NetworkMonitor
import com.example.educatemultiplataforma.util.SessionManager
import org.koin.core.module.Module
import org.koin.dsl.module

actual fun platformModule(): Module = module {
    single<NetworkMonitor> { JvmNetworkMonitor() }
    single<UsuarioRepository> { InMemoryUsuarioRepository() }
    single<AsistenciaRepository> { InMemoryAsistenciaRepository() }
    single<NotaRepository> { InMemoryNotaRepository() }
    single<PagoRepository> { InMemoryPagoRepository() }
    single<NewsRepository> { InMemoryNewsRepository() }
    single { SessionManager() }
}
