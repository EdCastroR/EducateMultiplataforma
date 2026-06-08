package com.example.educatemultiplataforma.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class ArticleDto(
    val title: String = "",
    val description: String = "",
    val content: String? = null,
    val url: String = "",
    val image: String? = null,
    val publishedAt: String = "",
    val source: SourceDto? = null
)
