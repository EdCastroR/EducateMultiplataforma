package com.example.educatemultiplataforma.data.remote

import com.example.educatemultiplataforma.data.remote.dto.ArticleDto
import com.example.educatemultiplataforma.data.remote.dto.NewsResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class NewsApiService(private val client: HttpClient) {

    suspend fun getNewsByCategory(category: String): List<ArticleDto> {
        val response: NewsResponse = client.get("${ApiConfig.GNEWS_BASE_URL}/search") {
            parameter("q", category)
            parameter("lang", "es")
            parameter("country", "co")
            parameter("max", "10")
            parameter("apikey", ApiConfig.GNEWS_API_KEY)
        }.body()
        return response.articles
    }

    suspend fun getNewsByQuery(query: String): List<ArticleDto> {
        val response: NewsResponse = client.get("${ApiConfig.GNEWS_BASE_URL}/search") {
            parameter("q", query)
            parameter("lang", "es")
            parameter("country", "co")
            parameter("max", "10")
            parameter("apikey", ApiConfig.GNEWS_API_KEY)
        }.body()
        return response.articles
    }
}
