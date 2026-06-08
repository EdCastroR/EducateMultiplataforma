package com.example.educatemultiplataforma.domain.usecase

import com.example.educatemultiplataforma.domain.model.Article
import com.example.educatemultiplataforma.domain.repository.NewsRepository
import com.example.educatemultiplataforma.data.remote.NewsApiService
import com.example.educatemultiplataforma.util.NetworkMonitor
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

class GetTelecomunicacionesNewsUseCase(
    private val apiService: NewsApiService,
    private val repository: NewsRepository,
    private val networkMonitor: NetworkMonitor
) {
    @OptIn(ExperimentalUuidApi::class)
    suspend operator fun invoke(): List<Article> {
        return try {
            if (networkMonitor.isOnline()) {
                try {
                    val dtos = apiService.getNewsByCategory("telecomunicaciones")
                    val articles = dtos.map { it.toArticle("telecomunicaciones") }
                    repository.saveNews(articles, "telecomunicaciones")
                    articles
                } catch (_: Exception) {
                    getSafeCached("telecomunicaciones")
                }
            } else {
                getSafeCached("telecomunicaciones")
            }
        } catch (_: Exception) {
            getMockTelecomunicacionesNews()
        }
    }

    private suspend fun getSafeCached(category: String): List<Article> {
        return try {
            repository.getCachedNews(category).ifEmpty { getMockTelecomunicacionesNews() }
        } catch (_: Exception) {
            getMockTelecomunicacionesNews()
        }
    }

    fun getCached(): Flow<List<Article>> = flow {
        emit(repository.getCachedNews("telecomunicaciones"))
    }

    @OptIn(ExperimentalUuidApi::class)
    private fun getMockTelecomunicacionesNews(): List<Article> {
        return listOf(
            Article(
                id = Uuid.random().toString(),
                title = "Avances en redes 5G en Latinoamérica",
                description = "La implementación de redes 5G está transformando las telecomunicaciones en la región, mejorando la conectividad y velocidad de transmisión de datos.",
                image = null,
                url = "https://example.com/telecom-1",
                publishedAt = "2026-06-04",
                category = "telecomunicaciones",
                source = "Telecom Latinoamérica"
            ),
            Article(
                id = Uuid.random().toString(),
                title = "Fibra óptica: el futuro de internet",
                description = "La expansión de la fibra óptica permite velocidades de internet ultrarrápidas en zonas rurales y urbanas.",
                image = null,
                url = "https://example.com/telecom-2",
                publishedAt = "2026-06-01",
                category = "telecomunicaciones",
                source = "TechNews"
            ),
            Article(
                id = Uuid.random().toString(),
                title = "Telecomunicaciones satelitales para educación",
                description = "Nuevos satélites de comunicaciones están llevando internet a comunidades educativas remotas.",
                image = null,
                url = "https://example.com/telecom-3",
                publishedAt = "2026-05-29",
                category = "telecomunicaciones",
                source = "SpaceCom"
            )
        )
    }
}
