package com.example.educatemultiplataforma.di

import com.example.educatemultiplataforma.data.remote.NewsApiService
import com.example.educatemultiplataforma.data.remote.createHttpClient
import com.example.educatemultiplataforma.domain.usecase.ActualizarPerfilUseCase
import com.example.educatemultiplataforma.domain.usecase.GetEducationNewsUseCase
import com.example.educatemultiplataforma.domain.usecase.GetScienceNewsUseCase
import com.example.educatemultiplataforma.domain.usecase.GetTechnologyNewsUseCase
import com.example.educatemultiplataforma.domain.usecase.GetTelecomunicacionesNewsUseCase
import com.example.educatemultiplataforma.domain.usecase.GuardarAsistenciaUseCase
import com.example.educatemultiplataforma.domain.usecase.GuardarNotaUseCase
import com.example.educatemultiplataforma.domain.usecase.GuardarPagoUseCase
import com.example.educatemultiplataforma.domain.usecase.GuardarUsuarioUseCase
import com.example.educatemultiplataforma.domain.usecase.ObtenerAsistenciasUseCase
import com.example.educatemultiplataforma.domain.usecase.ObtenerNotasUseCase
import com.example.educatemultiplataforma.domain.usecase.ObtenerPagosUseCase
import com.example.educatemultiplataforma.domain.usecase.ObtenerUsuarioUseCase
import com.example.educatemultiplataforma.presentation.viewmodel.AdminViewModel
import com.example.educatemultiplataforma.presentation.viewmodel.AsistenciaViewModel
import com.example.educatemultiplataforma.presentation.viewmodel.DashboardViewModel
import com.example.educatemultiplataforma.presentation.viewmodel.LoginViewModel
import com.example.educatemultiplataforma.presentation.viewmodel.NewsViewModel
import com.example.educatemultiplataforma.presentation.viewmodel.NotasViewModel
import com.example.educatemultiplataforma.presentation.viewmodel.PagosViewModel
import com.example.educatemultiplataforma.presentation.viewmodel.PerfilViewModel
import org.koin.core.module.Module
import org.koin.dsl.module

expect fun platformModule(): Module

val networkModule = module {
    single { createHttpClient() }
    single { NewsApiService(get()) }
}

val useCaseModule = module {
    factory { GuardarUsuarioUseCase(get()) }
    factory { ObtenerUsuarioUseCase(get()) }
    factory { GuardarAsistenciaUseCase(get()) }
    factory { ObtenerAsistenciasUseCase(get()) }
    factory { GuardarPagoUseCase(get()) }
    factory { ObtenerPagosUseCase(get()) }
    factory { GuardarNotaUseCase(get()) }
    factory { ObtenerNotasUseCase(get()) }
    factory { ActualizarPerfilUseCase(get()) }
    factory { GetEducationNewsUseCase(get(), get(), get()) }
    factory { GetTechnologyNewsUseCase(get(), get(), get()) }
    factory { GetScienceNewsUseCase(get(), get(), get()) }
    factory { GetTelecomunicacionesNewsUseCase(get(), get(), get()) }
}

val viewModelModule = module {
    factory { LoginViewModel(get(), get(), get()) }
    factory { DashboardViewModel(get(), get(), get(), get()) }
    factory { AsistenciaViewModel(get(), get()) }
    factory { NotasViewModel(get(), get()) }
    factory { PagosViewModel(get(), get()) }
    factory { PerfilViewModel(get(), get(), get()) }
    factory { AdminViewModel(get(), get(), get()) }
    factory { NewsViewModel(get(), get(), get(), get()) }
}

val appModules = listOf(
    networkModule,
    useCaseModule,
    viewModelModule
)
