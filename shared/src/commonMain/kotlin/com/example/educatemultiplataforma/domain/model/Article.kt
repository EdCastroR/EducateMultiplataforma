package com.example.educatemultiplataforma.domain.model

data class Article(
    val id: String,
    val title: String,
    val description: String,
    val image: String?,
    val url: String,
    val publishedAt: String,
    val category: String,
    val source: String = ""
)
