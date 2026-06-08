package com.example.educatemultiplataforma.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.educatemultiplataforma.presentation.theme.EducateColors

private data class Comunicado(
    val titulo: String,
    val contenido: String,
    val fecha: String,
    val tipo: TipoComunicado
)

private enum class TipoComunicado(val label: String, val color: Color) {
    ACADEMICO("Académico", EducateColors.PrimaryPurple),
    EVENTO("Evento", EducateColors.Success),
    AVISO("Aviso", EducateColors.Warning),
    GENERAL("General", EducateColors.TextSecondary)
}

@Composable
fun ComunicadosScreen() {
    val comunicados = remember {
        listOf(
            Comunicado(
                "Inicio de inscripciones 2026-2",
                "Las inscripciones para el próximo semestre estarán abiertas desde el 1 de julio.",
                "15 Jun 2026",
                TipoComunicado.ACADEMICO
            ),
            Comunicado(
                "Semana de la Ingeniería",
                "Del 20 al 24 de junio se realizará la semana de la ingeniería con conferencias y talleres.",
                "10 Jun 2026",
                TipoComunicado.EVENTO
            ),
            Comunicado(
                "Cierre de notas parciales",
                "Los docentes deben registrar las notas parciales antes del 30 de junio.",
                "5 Jun 2026",
                TipoComunicado.AVISO
            ),
            Comunicado(
                "Horario de atención biblioteca",
                "La biblioteca central extiende su horario hasta las 8 pm durante la temporada de exámenes.",
                "1 Jun 2026",
                TipoComunicado.GENERAL
            ),
            Comunicado(
                "Resultados becas 2026",
                "Publicación de resultados de becas académicas para el próximo semestre.",
                "28 May 2026",
                TipoComunicado.ACADEMICO
            )
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(EducateColors.Background)
            .verticalScroll(rememberScrollState())
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Comunicados",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = EducateColors.TextPrimary,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Column(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            comunicados.forEach { comunicado ->
                ComunicadoCard(comunicado)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun ComunicadoCard(comunicado: Comunicado) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = EducateColors.Surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = comunicado.tipo.color.copy(alpha = 0.1f),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = comunicado.tipo.label,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = comunicado.tipo.color
                    )
                }
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    text = comunicado.fecha,
                    fontSize = 11.sp,
                    color = EducateColors.TextSecondary.copy(alpha = 0.5f)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = comunicado.titulo,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = EducateColors.TextPrimary
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = comunicado.contenido,
                fontSize = 13.sp,
                color = EducateColors.TextSecondary,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
