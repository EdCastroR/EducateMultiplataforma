package com.example.educatemultiplataforma.domain.usecase

import com.example.educatemultiplataforma.domain.model.Article
import com.example.educatemultiplataforma.domain.repository.NewsRepository
import com.example.educatemultiplataforma.data.remote.NewsApiService
import com.example.educatemultiplataforma.util.NetworkMonitor
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

class GetTechnologyNewsUseCase(
    private val apiService: NewsApiService,
    private val repository: NewsRepository,
    private val networkMonitor: NetworkMonitor
) {
    @OptIn(ExperimentalUuidApi::class)
    suspend operator fun invoke(): List<Article> {
        return try {
            if (networkMonitor.isOnline()) {
                try {
                    val dtos = apiService.getNewsByCategory("tecnología")
                    val articles = dtos.map { it.toArticle("tecnología") }
                    repository.saveNews(articles, "tecnología")
                    articles
                } catch (_: Exception) {
                    getSafeCached("tecnología")
                }
            } else {
                getSafeCached("tecnología")
            }
        } catch (_: Exception) {
            getMockTechnologyNews()
        }
    }

    private suspend fun getSafeCached(category: String): List<Article> {
        return try {
            repository.getCachedNews(category).ifEmpty { getMockTechnologyNews() }
        } catch (_: Exception) {
            getMockTechnologyNews()
        }
    }

    fun getCached(): Flow<List<Article>> = flow {
        emit(repository.getCachedNews("tecnología"))
    }

    @OptIn(ExperimentalUuidApi::class)
    private fun getMockTechnologyNews(): List<Article> {
        return listOf(
            Article(
                id = Uuid.random().toString(),
                title = "Inteligencia Artificial en la educación",
                description = "La IA está revolucionando los métodos de enseñanza y aprendizaje en las instituciones educativas.",
                image = null,
                url = "https://example.com/tech-1",
                publishedAt = "2026-06-02",
                category = "tecnología",
                source = "TechCrunch"
            ),
            Article(
                id = Uuid.random().toString(),
                title = "Kotlin Multiplatform: el futuro del desarrollo móvil",
                description = "KMP permite compartir código entre Android, iOS y Web con una sola base de código.",
                image = null,
                url = "https://example.com/tech-2",
                publishedAt = "2026-05-30",
                category = "tecnología",
                source = "Medium"
            ),
            Article(
                id = Uuid.random().toString(),
                title = "Computación cuántica: avances recientes",
                description = "Los ordenadores cuánticos prometen resolver problemas complejos en segundos.",
                image = null,
                url = "https://example.com/tech-3",
                publishedAt = "2026-05-27",
                category = "tecnología",
                source = "Nature"
            )
        )
    }
}
