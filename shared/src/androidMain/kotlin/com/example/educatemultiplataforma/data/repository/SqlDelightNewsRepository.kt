package com.example.educatemultiplataforma.data.repository

import com.example.educatemultiplataforma.database.EducateDatabase
import com.example.educatemultiplataforma.domain.model.Article
import com.example.educatemultiplataforma.domain.repository.NewsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class SqlDelightNewsRepository(private val database: EducateDatabase) : NewsRepository {

    override suspend fun getNewsByCategory(category: String): List<Article> {
        return withContext(Dispatchers.IO) {
            database.educateDatabaseQueries.selectNewsByCategory(category).executeAsList().map {
                Article(
                    id = it.id,
                    title = it.title,
                    description = it.description,
                    image = it.image,
                    url = it.url,
                    publishedAt = it.publishedAt,
                    category = it.category,
                    source = ""
                )
            }
        }
    }

    override suspend fun saveNews(articles: List<Article>, category: String) {
        withContext(Dispatchers.IO) {
            val now = currentTimeMillis()
            database.educateDatabaseQueries.transaction {
                articles.forEach { article ->
                    database.educateDatabaseQueries.insertNews(
                        id = article.id,
                        title = article.title,
                        description = article.description,
                        image = article.image,
                        url = article.url,
                        publishedAt = article.publishedAt,
                        category = category,
                        timestamp = now
                    )
                }
            }
        }
    }

    override suspend fun getCachedNews(category: String): List<Article> {
        return getNewsByCategory(category)
    }

    override suspend fun countNews(): Long {
        return withContext(Dispatchers.IO) {
            database.educateDatabaseQueries.countNews().executeAsOne()
        }
    }

    private fun currentTimeMillis(): Long {
        return System.currentTimeMillis()
    }
}