package com.example.educatemultiplataforma.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.educatemultiplataforma.presentation.components.BookLogo
import com.example.educatemultiplataforma.presentation.theme.*

@Composable
fun AcercaDeScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(EducateColors.Background)
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(8.dp))

        BookLogo(sizeDp = 80f)

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Educate",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = EducateColors.TextPrimary,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Aplicación académica desarrollada con Kotlin Multiplatform.",
            fontSize = 14.sp,
            color = EducateColors.TextSecondary,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(32.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = EducateColors.Surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "Créditos",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = EducateColors.PrimaryPurple
                )

                Spacer(modifier = Modifier.height(16.dp))

                CreditItem("Estudiante", "Camilo Castro")
                CreditItem("Código", "1234567890")
                CreditItem("Universidad", "Universidad del Cauca")
                CreditItem("Materia", "Programación Móvil Multiplataforma")
                CreditItem("Docente", "Docente")
                CreditItem("Fecha", "2026")
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Tecnologías utilizadas",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = EducateColors.TextPrimary
        )

        Spacer(modifier = Modifier.height(12.dp))

        val tecnologias = listOf(
            "Kotlin Multiplatform",
            "Compose Multiplatform",
            "MVVM + Clean Architecture",
            "SQLDelight",
            "Koin DI",
            "Material 3",
            "Coroutines + StateFlow",
            "Compose WASM"
        )

        tecnologias.forEach { tech ->
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = EducateColors.Surface,
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = "• $tech",
                    modifier = Modifier.padding(12.dp),
                    fontSize = 14.sp,
                    color = EducateColors.TextPrimary
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun CreditItem(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            fontSize = 14.sp,
            color = EducateColors.TextSecondary
        )
        Text(
            text = value,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = EducateColors.TextPrimary
        )
    }
    HorizontalDivider(color = DividerColor.copy(alpha = 0.2f))
}