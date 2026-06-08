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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.educatemultiplataforma.presentation.components.GradientButton
import com.example.educatemultiplataforma.presentation.theme.*
import com.example.educatemultiplataforma.presentation.viewmodel.AdminViewModel

@Composable
fun AdminScreen(
    viewModel: AdminViewModel,
    onBack: () -> Unit
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.cargarDatos()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(EducateColors.Background)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(EducateColors.DarkPurple)
                .padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(onClick = onBack) {
                    Text("< Volver", color = OnPrimary, fontSize = 14.sp)
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Panel Administrativo",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = OnPrimary
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            Text(
                text = "Dashboard Administrativo",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = EducateColors.TextPrimary
            )

            Spacer(modifier = Modifier.height(16.dp))

            if (state.isLoading) {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = EducateColors.PrimaryPurple)
                }
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    AdminStatCard(
                        title = "Usuarios",
                        value = state.totalUsuarios.toString(),
                        color = EducateColors.PrimaryPurple,
                        modifier = Modifier.weight(1f)
                    )
                    AdminStatCard(
                        title = "Asistencias",
                        value = state.totalAsistencias.toString(),
                        color = EducateColors.LightPurple,
                        modifier = Modifier.weight(1f)
                    )
                    AdminStatCard(
                        title = "Pagos",
                        value = state.totalPagos.toString(),
                        color = EducateColors.Success,
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Detalle de Asistencias",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = EducateColors.TextPrimary
                )

                Spacer(modifier = Modifier.height(12.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = EducateColors.Surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        DetailRow("Presentes", state.asistenciasPresente.toString(), PresentColor)
                        DetailRow("Ausentes", state.asistenciasAusente.toString(), AbsentColor)
                        DetailRow("Justificados", state.asistenciasJustificado.toString(), JustifiedColor)
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Detalle de Pagos",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = EducateColors.TextPrimary
                )

                Spacer(modifier = Modifier.height(12.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = EducateColors.Surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        DetailRow("Pagados", state.pagosPagados.toString(), PaidColor)
                        DetailRow("Pendientes", state.pagosPendientes.toString(), PendingColor)
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                GradientButton(
                    text = "Actualizar Datos",
                    onClick = { viewModel.cargarDatos() },
                    gradientStart = EducateColors.DarkPurple,
                    gradientEnd = EducateColors.PrimaryPurple
                )
            }
        }
    }
}

@Composable
private fun AdminStatCard(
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
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = color
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = title,
                fontSize = 14.sp,
                color = EducateColors.TextSecondary
            )
        }
    }
}

@Composable
private fun DetailRow(label: String, value: String, color: Color) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            fontSize = 15.sp,
            color = EducateColors.TextPrimary
        )
        Text(
            text = value,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = color
        )
    }
    HorizontalDivider(color = DividerColor.copy(alpha = 0.3f))
}
