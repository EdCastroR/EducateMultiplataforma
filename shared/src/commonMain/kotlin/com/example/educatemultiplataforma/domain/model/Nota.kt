package com.example.educatemultiplataforma.domain.model

data class Nota(
    val id: String,
    val estudianteId: String,
    val estudianteNombre: String = "",
    val materia: String,
    val calificacion: Double,
    val periodo: String,
    val ano: Int = 2026
) {
    val estadoNota: EstadoNota
        get() = when {
            calificacion >= 4.0 -> EstadoNota.EXCELENTE
            calificacion >= 3.0 -> EstadoNota.RIESGO_MEDIO
            else -> EstadoNota.RIESGO_ACADEMICO
        }
}

enum class EstadoNota(val label: String) {
    EXCELENTE("Excelente"),
    RIESGO_MEDIO("Riesgo medio"),
    RIESGO_ACADEMICO("Riesgo académico")
}