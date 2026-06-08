package com.example.educatemultiplataforma.data.repository

import com.example.educatemultiplataforma.domain.model.Article
import com.example.educatemultiplataforma.domain.repository.NewsRepository
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class InMemoryNewsRepository : NewsRepository {
    private val cache = mutableMapOf<String, MutableList<Article>>()
    private val mutex = Mutex()

    override suspend fun getNewsByCategory(category: String): List<Article> {
        return mutex.withLock {
            cache[category]?.toList() ?: emptyList()
        }
    }

    override suspend fun saveNews(articles: List<Article>, category: String) {
        mutex.withLock {
            cache[category] = articles.toMutableList()
        }
    }

    override suspend fun getCachedNews(category: String): List<Article> {
        return mutex.withLock {
            cache[category]?.toList() ?: emptyList()
        }
    }

    override suspend fun countNews(): Long {
        return mutex.withLock {
            cache.values.sumOf { it.size.toLong() }
        }
    }
}
