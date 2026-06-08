package com.example.educatemultiplataforma.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.educatemultiplataforma.presentation.theme.EducateColors

private data class Curso(
    val nombre: String,
    val estudiantes: Int,
    val horario: String
)

@Composable
fun CursosScreen() {
    val cursos = remember {
        listOf(
            Curso("Programación Móvil Multiplataforma", 8, "Lun-Mie 10:00-12:00"),
            Curso("Estructuras de Datos", 12, "Mar-Jue 14:00-16:00"),
            Curso("Bases de Datos", 10, "Lun-Mie 16:00-18:00"),
            Curso("Ingeniería de Software", 15, "Mar-Jue 08:00-10:00")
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
            text = "Mis Cursos",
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
            cursos.forEach { curso ->
                CursoCard(curso)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun CursoCard(curso: Curso) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = EducateColors.Surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .background(EducateColors.PrimaryPurple.copy(alpha = 0.1f), RoundedCornerShape(10.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = curso.nombre.take(1),
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = EducateColors.PrimaryPurple
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = curso.nombre,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = EducateColors.TextPrimary
                    )
                    Text(
                        text = "${curso.estudiantes} estudiantes",
                        fontSize = 12.sp,
                        color = EducateColors.TextSecondary
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = curso.horario,
                fontSize = 12.sp,
                color = EducateColors.PrimaryPurple.copy(alpha = 0.7f)
            )
        }
    }
}
