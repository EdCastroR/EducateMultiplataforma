package com.example.educatemultiplataforma.domain.model

data class Pago(
    val id: String,
    val concepto: String,
    val valor: Double,
    val fecha: String,
    val estado: String
)
