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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.educatemultiplataforma.presentation.theme.EducateColors
import com.example.educatemultiplataforma.presentation.theme.OnPrimary

@Composable
fun ConfigScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(EducateColors.Background)
            .verticalScroll(rememberScrollState())
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Configuración",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = EducateColors.TextPrimary,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            colors = CardDefaults.cardColors(containerColor = EducateColors.Surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                ConfigItem("Notificaciones", "Configurar alertas y notificaciones")
                HorizontalDivider(color = EducateColors.TextSecondary.copy(alpha = 0.1f), modifier = Modifier.padding(vertical = 8.dp))
                ConfigItem("Tema", "Personalizar apariencia")
                HorizontalDivider(color = EducateColors.TextSecondary.copy(alpha = 0.1f), modifier = Modifier.padding(vertical = 8.dp))
                ConfigItem("Privacidad", "Configuración de datos")
                HorizontalDivider(color = EducateColors.TextSecondary.copy(alpha = 0.1f), modifier = Modifier.padding(vertical = 8.dp))
                ConfigItem("Seguridad", "Cambiar contraseña")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Información",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = EducateColors.TextPrimary,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .clickable { },
            colors = CardDefaults.cardColors(containerColor = EducateColors.Surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Acerca de",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    color = EducateColors.TextPrimary,
                    modifier = Modifier.weight(1f)
                )
                Text(">", fontSize = 16.sp, color = EducateColors.TextSecondary)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun ConfigItem(title: String, subtitle: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,
                color = EducateColors.TextPrimary
            )
            Text(
                text = subtitle,
                fontSize = 12.sp,
                color = EducateColors.TextSecondary
            )
        }
    }
}
