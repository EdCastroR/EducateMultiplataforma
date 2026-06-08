package com.example.educatemultiplataforma.domain.usecase

import com.example.educatemultiplataforma.domain.model.Article
import com.example.educatemultiplataforma.domain.repository.NewsRepository
import com.example.educatemultiplataforma.data.remote.NewsApiService
import com.example.educatemultiplataforma.data.remote.dto.ArticleDto
import com.example.educatemultiplataforma.util.NetworkMonitor
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

class GetEducationNewsUseCase(
    private val apiService: NewsApiService,
    private val repository: NewsRepository,
    private val networkMonitor: NetworkMonitor
) {
    @OptIn(ExperimentalUuidApi::class)
    suspend operator fun invoke(): List<Article> {
        return try {
            if (networkMonitor.isOnline()) {
                try {
                    val dtos = apiService.getNewsByCategory("educación")
                    val articles = dtos.map { it.toArticle("educación") }
                    repository.saveNews(articles, "educación")
                    articles
                } catch (_: Exception) {
                    getSafeCached("educación")
                }
            } else {
                getSafeCached("educación")
            }
        } catch (_: Exception) {
            getMockEducationNews()
        }
    }

    private suspend fun getSafeCached(category: String): List<Article> {
        return try {
            repository.getCachedNews(category).ifEmpty { getMockEducationNews() }
        } catch (_: Exception) {
            getMockEducationNews()
        }
    }

    fun getCached(): Flow<List<Article>> = flow {
        emit(repository.getCachedNews("educación"))
    }

    @OptIn(ExperimentalUuidApi::class)
    private fun getMockEducationNews(): List<Article> {
        return listOf(
            Article(
                id = Uuid.random().toString(),
                title = "Nuevas tendencias en educación digital",
                description = "La educación digital está transformando la forma en que los estudiantes aprenden en todo el mundo.",
                image = null,
                url = "https://example.com/education-1",
                publishedAt = "2026-06-01",
                category = "educación",
                source = "Educación Hoy"
            ),
            Article(
                id = Uuid.random().toString(),
                title = "Programas universitarios innovadores",
                description = "Las universidades están adoptando nuevos enfoques educativos para preparar a los estudiantes.",
                image = null,
                url = "https://example.com/education-2",
                publishedAt = "2026-05-28",
                category = "educación",
                source = "Universidad Nacional"
            ),
            Article(
                id = Uuid.random().toString(),
                title = "Becas y oportunidades académicas 2026",
                description = "Descubre las principales becas disponibles para estudiantes Latinoamericanos.",
                image = null,
                url = "https://example.com/education-3",
                publishedAt = "2026-05-25",
                category = "educación",
                source = "Ministerio de Educación"
            )
        )
    }
}

@OptIn(ExperimentalUuidApi::class)
internal fun ArticleDto.toArticle(category: String) = Article(
    id = Uuid.random().toString(),
    title = title,
    description = description,
    image = image,
    url = url,
    publishedAt = publishedAt.take(10),
    category = category,
    source = source?.name ?: ""
)
