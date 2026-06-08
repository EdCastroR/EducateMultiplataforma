package com.example.educatemultiplataforma.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class SourceDto(
    val name: String = "",
    val url: String? = null
)
