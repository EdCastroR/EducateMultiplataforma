package com.example.educatemultiplataforma.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.educatemultiplataforma.domain.model.Rol
import com.example.educatemultiplataforma.presentation.theme.EducateColors
import com.example.educatemultiplataforma.presentation.theme.OnPrimary

enum class BottomNavItem(
    val label: String,
    val icon: String
) {
    INICIO("Inicio", "🏠"),
    NOTAS("Notas", "📚"),
    CURSOS("Cursos", "📖"),
    ASISTENCIA("Asistencia", "📅"),
    COMUNICADOS("Comunicados", "📢"),
    PAGOS("Pagos", "💰"),
    PERFIL("Perfil", "👤"),
    USUARIOS("Usuarios", "👥"),
    REPORTES("Reportes", "📊"),
    CONFIGURACION("Config.", "⚙️")
}

fun getBottomNavItems(rol: Rol): List<BottomNavItem> {
    return when (rol) {
        Rol.ESTUDIANTE, Rol.PADRE -> listOf(
            BottomNavItem.INICIO,
            BottomNavItem.NOTAS,
            BottomNavItem.ASISTENCIA,
            BottomNavItem.COMUNICADOS,
            BottomNavItem.PAGOS
        )
        Rol.DOCENTE -> listOf(
            BottomNavItem.INICIO,
            BottomNavItem.NOTAS,
            BottomNavItem.CURSOS,
            BottomNavItem.ASISTENCIA,
            BottomNavItem.COMUNICADOS
        )
        Rol.ADMIN -> listOf(
            BottomNavItem.INICIO,
            BottomNavItem.NOTAS,
            BottomNavItem.USUARIOS,
            BottomNavItem.REPORTES,
            BottomNavItem.COMUNICADOS
        )
    }
}

@Composable
fun BottomNavigationEducate(
    items: List<BottomNavItem>,
    selectedItem: BottomNavItem,
    onItemSelected: (BottomNavItem) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shadowElevation = 8.dp,
        tonalElevation = 0.dp,
        color = EducateColors.Surface
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp, vertical = 4.dp)
                .navigationBarsPadding(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEach { item ->
                val isSelected = item == selectedItem
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 2.dp)
                        .clickable { onItemSelected(item) },
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .background(
                                if (isSelected) EducateColors.PrimaryPurple.copy(alpha = 0.1f)
                                else EducateColors.Surface,
                                RoundedCornerShape(8.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = item.icon,
                            fontSize = 18.sp
                        )
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = item.label,
                        fontSize = 10.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                        color = if (isSelected) EducateColors.PrimaryPurple
                        else EducateColors.TextSecondary,
                        textAlign = TextAlign.Center,
                        maxLines = 1
                    )
                }
            }
        }
    }
}
