package com.example.educatemultiplataforma.domain.repository

import com.example.educatemultiplataforma.domain.model.Article

interface NewsRepository {
    suspend fun getNewsByCategory(category: String): List<Article>
    suspend fun saveNews(articles: List<Article>, category: String)
    suspend fun getCachedNews(category: String): List<Article>
    suspend fun countNews(): Long
}
