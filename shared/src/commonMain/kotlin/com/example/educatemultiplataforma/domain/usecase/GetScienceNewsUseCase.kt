package com.example.educatemultiplataforma.domain.usecase

import com.example.educatemultiplataforma.domain.model.Article
import com.example.educatemultiplataforma.domain.repository.NewsRepository
import com.example.educatemultiplataforma.data.remote.NewsApiService
import com.example.educatemultiplataforma.util.NetworkMonitor
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

class GetScienceNewsUseCase(
    private val apiService: NewsApiService,
    private val repository: NewsRepository,
    private val networkMonitor: NetworkMonitor
) {
    @OptIn(ExperimentalUuidApi::class)
    suspend operator fun invoke(): List<Article> {
        return try {
            if (networkMonitor.isOnline()) {
                try {
                    val dtos = apiService.getNewsByCategory("ciencia")
                    val articles = dtos.map { it.toArticle("ciencia") }
                    repository.saveNews(articles, "ciencia")
                    articles
                } catch (_: Exception) {
                    getSafeCached("ciencia")
                }
            } else {
                getSafeCached("ciencia")
            }
        } catch (_: Exception) {
            getMockScienceNews()
        }
    }

    private suspend fun getSafeCached(category: String): List<Article> {
        return try {
            repository.getCachedNews(category).ifEmpty { getMockScienceNews() }
        } catch (_: Exception) {
            getMockScienceNews()
        }
    }

    fun getCached(): Flow<List<Article>> = flow {
        emit(repository.getCachedNews("ciencia"))
    }

    @OptIn(ExperimentalUuidApi::class)
    private fun getMockScienceNews(): List<Article> {
        return listOf(
            Article(
                id = Uuid.random().toString(),
                title = "Descubrimiento científico en biotecnología",
                description = "Investigadores han desarrollado un nuevo método para la edición genética más precisa.",
                image = null,
                url = "https://example.com/science-1",
                publishedAt = "2026-06-03",
                category = "ciencia",
                source = "Science Daily"
            ),
            Article(
                id = Uuid.random().toString(),
                title = "Misión espacial a Marte 2026",
                description = "La nueva misión espacial buscará evidencia de vida pasada en el planeta rojo.",
                image = null,
                url = "https://example.com/science-2",
                publishedAt = "2026-05-29",
                category = "ciencia",
                source = "NASA"
            ),
            Article(
                id = Uuid.random().toString(),
                title = "Cambio climático: nuevas soluciones sostenibles",
                description = "Científicos proponen soluciones innovadoras para combatir el calentamiento global.",
                image = null,
                url = "https://example.com/science-3",
                publishedAt = "2026-05-26",
                category = "ciencia",
                source = "National Geographic"
            )
        )
    }
}
