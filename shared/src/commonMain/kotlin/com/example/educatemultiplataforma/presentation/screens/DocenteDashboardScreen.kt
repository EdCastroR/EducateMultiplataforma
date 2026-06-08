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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.educatemultiplataforma.presentation.components.BookLogo
import com.example.educatemultiplataforma.presentation.theme.*

@Composable
fun DocenteDashboardScreen(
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
                        text = "Panel Docente",
                        fontSize = 14.sp,
                        color = OnPrimary.copy(alpha = 0.8f)
                    )
                    Text(
                        text = "Docente",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = OnPrimary
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Mis Cursos",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = EducateColors.TextPrimary,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        val cursos = listOf(
            "Programación Móvil Multiplataforma",
            "Estructuras de Datos",
            "Bases de Datos",
            "Ingeniería de Software"
        )

        Column(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            cursos.forEach { curso ->
                CourseCard(curso)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Estudiantes",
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
            StudentStatCard("Total", "32", EducateColors.PrimaryPurple, Modifier.weight(1f))
            StudentStatCard("Activos", "28", EducateColors.Success, Modifier.weight(1f))
            StudentStatCard("Inactivos", "4", EducateColors.Warning, Modifier.weight(1f))
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Acciones rápidas",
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
            MenuCard("Asistencia", "Tomar lista de asistencia", EducateColors.PrimaryPurple, onNavigateToAsistencia)
            MenuCard("Notas", "Registrar calificaciones", EducateColors.Success, onNavigateToPagos)
            MenuCard("Noticias", "Noticias educativas", EducateColors.LightPurple, onNavigateToNoticias)
            MenuCard("Perfil", "Mi perfil", EducateColors.TextSecondary, onNavigateToPerfil)
            MenuCard("Acerca de", "Información", EducateColors.TextSecondary.copy(alpha = 0.6f), onNavigateToAcercaDe)
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun CourseCard(curso: String) {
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
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(EducateColors.PrimaryPurple.copy(alpha = 0.1f), RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = curso.take(1),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = EducateColors.PrimaryPurple
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = curso,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = EducateColors.TextPrimary
                )
                Text(
                    text = "8 estudiantes",
                    fontSize = 12.sp,
                    color = EducateColors.TextSecondary
                )
            }
        }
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
