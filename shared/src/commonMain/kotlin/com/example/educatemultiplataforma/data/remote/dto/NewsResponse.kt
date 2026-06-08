package com.example.educatemultiplataforma.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class NewsResponse(
    val totalArticles: Int = 0,
    val articles: List<ArticleDto> = emptyList()
)
