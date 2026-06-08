package com.example.educatemultiplataforma.presentation.screens

import androidx.compose.foundation.Canvas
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.educatemultiplataforma.presentation.components.BookLogo
import com.example.educatemultiplataforma.presentation.theme.*

@Composable
fun EstudianteDashboardScreen(
    onNavigateToAsistencia: () -> Unit,
    onNavigateToPagos: () -> Unit,
    onNavigateToPerfil: () -> Unit,
    onNavigateToAcercaDe: () -> Unit,
    onNavigateToNoticias: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(EducateColors.Background)
            .verticalScroll(rememberScrollState())
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(EducateColors.PrimaryPurple)
                .padding(24.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                BookLogo(sizeDp = 36f)
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "Panel Estudiante",
                        fontSize = 14.sp,
                        color = OnPrimary.copy(alpha = 0.8f)
                    )
                    Text(
                        text = "Estudiante",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = OnPrimary
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Rendimiento Académico",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = EducateColors.TextPrimary,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            StudentStatCard("Nota Mín.", "3.2", EducateColors.Warning, Modifier.weight(1f))
            StudentStatCard("Promedio", "4.1", EducateColors.Success, Modifier.weight(1f))
            StudentStatCard("Nota Máx.", "4.8", EducateColors.PrimaryPurple, Modifier.weight(1f))
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Asistencia",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = EducateColors.TextSecondary
                )
                Spacer(modifier = Modifier.height(8.dp))
                CircularProgressChart(85f, EducateColors.PrimaryPurple)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "85%",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = EducateColors.PrimaryPurple
                )
            }
            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Pagos",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = EducateColors.TextSecondary
                )
                Spacer(modifier = Modifier.height(8.dp))
                CircularProgressChart(70f, EducateColors.Success)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "70%",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = EducateColors.Success
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Últimas Notas",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = EducateColors.TextPrimary,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        val notas = listOf(
            Triple("Programación Móvil", "4.5", EducateColors.Success),
            Triple("Estructuras de Datos", "3.8", EducateColors.Warning),
            Triple("Bases de Datos", "4.2", EducateColors.Success),
            Triple("Ingeniería de Software", "3.5", EducateColors.Warning)
        )

        Column(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            notas.forEach { (materia, nota, color) ->
                NotaCard(materia, nota, color)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Módulos",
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
            MenuCard("Asistencia", "Ver mi asistencia", EducateColors.PrimaryPurple, onNavigateToAsistencia)
            MenuCard("Pagos", "Mis pagos", EducateColors.Success, onNavigateToPagos)
            MenuCard("Noticias", "Noticias educativas", EducateColors.LightPurple, onNavigateToNoticias)
            MenuCard("Perfil", "Mi perfil", EducateColors.TextSecondary, onNavigateToPerfil)
            MenuCard("Acerca de", "Información", EducateColors.TextSecondary.copy(alpha = 0.6f), onNavigateToAcercaDe)
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun CircularProgressChart(percentage: Float, color: Color) {
    val sweepAngle = (percentage / 100f) * 360f
    val strokeWidth = 8.dp

    Canvas(modifier = Modifier.size(80.dp)) {
        val canvasSize = size
        val stroke = Stroke(width = strokeWidth.toPx(), cap = StrokeCap.Round)

        drawArc(
            color = Color.LightGray.copy(alpha = 0.3f),
            startAngle = -90f,
            sweepAngle = 360f,
            useCenter = false,
            topLeft = Offset(strokeWidth.toPx() / 2, strokeWidth.toPx() / 2),
            size = Size(canvasSize.width - strokeWidth.toPx(), canvasSize.height - strokeWidth.toPx()),
            style = stroke
        )

        drawArc(
            color = color,
            startAngle = -90f,
            sweepAngle = sweepAngle,
            useCenter = false,
            topLeft = Offset(strokeWidth.toPx() / 2, strokeWidth.toPx() / 2),
            size = Size(canvasSize.width - strokeWidth.toPx(), canvasSize.height - strokeWidth.toPx()),
            style = stroke
        )
    }
}

@Composable
private fun StudentStatCard(
    title: String,
    value: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = EducateColors.Surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = color
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = title,
                fontSize = 11.sp,
                color = EducateColors.TextSecondary,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun NotaCard(materia: String, nota: String, color: Color) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = EducateColors.Surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = materia,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = EducateColors.TextPrimary,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = nota,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = color
            )
        }
    }
}

@Composable
private fun MenuCard(
    title: String,
    subtitle: String,
    color: Color,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = EducateColors.Surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(color.copy(alpha = 0.1f), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = title.take(1),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = color
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    text = title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = EducateColors.TextPrimary
                )
                Text(
                    text = subtitle,
                    fontSize = 13.sp,
                    color = EducateColors.TextSecondary
                )
            }
        }
    }
}
