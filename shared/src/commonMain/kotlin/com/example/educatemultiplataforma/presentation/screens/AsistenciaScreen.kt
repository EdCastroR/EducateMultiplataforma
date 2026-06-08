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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.educatemultiplataforma.domain.model.Asistencia
import com.example.educatemultiplataforma.presentation.components.GradientButton
import com.example.educatemultiplataforma.presentation.theme.*
import com.example.educatemultiplataforma.presentation.viewmodel.AsistenciaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AsistenciaScreen(
    viewModel: AsistenciaViewModel
) {
    val state by viewModel.state.collectAsState()
    var expanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(EducateColors.Background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = EducateColors.Surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Nueva Asistencia",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = EducateColors.TextPrimary
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        value = state.fecha,
                        onValueChange = { viewModel.onFechaChange(it) },
                        label = { Text("Fecha (YYYY-MM-DD)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = EducateColors.PrimaryPurple,
                            cursorColor = EducateColors.PrimaryPurple
                        )
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = state.materia,
                        onValueChange = { viewModel.onMateriaChange(it) },
                        label = { Text("Materia") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = EducateColors.PrimaryPurple,
                            cursorColor = EducateColors.PrimaryPurple
                        )
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    ExposedDropdownMenuBox(
                        expanded = expanded,
                        onExpandedChange = { expanded = !expanded }
                    ) {
                        OutlinedTextField(
                            value = state.estado,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Estado") },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .menuAnchor(type = MenuAnchorType.PrimaryNotEditable, enabled = true),
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = EducateColors.PrimaryPurple,
                                cursorColor = EducateColors.PrimaryPurple
                            )
                        )
                        ExposedDropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false }
                        ) {
                            viewModel.getEstados().forEach { estado ->
                                DropdownMenuItem(
                                    text = { Text(estado) },
                                    onClick = {
                                        viewModel.onEstadoChange(estado)
                                        expanded = false
                                    }
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    if (state.error != null) {
                        Text(
                            text = state.error!!,
                            color = EducateColors.Error,
                            fontSize = 13.sp
                        )
                    }
                    if (state.success != null) {
                        Text(
                            text = state.success!!,
                            color = EducateColors.Success,
                            fontSize = 13.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    GradientButton(
                        text = "Guardar",
                        onClick = { viewModel.guardar() },
                        enabled = !state.isLoading,
                        isLoading = state.isLoading
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Historial de Asistencias",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = EducateColors.TextPrimary
            )

            Spacer(modifier = Modifier.height(12.dp))

            if (state.asistencias.isEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = EducateColors.Surface),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text(
                        text = "No hay asistencias registradas",
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        textAlign = TextAlign.Center,
                        color = EducateColors.TextSecondary
                    )
                }
            } else {
                state.asistencias.forEach { asistencia ->
                    AsistenciaItem(asistencia)
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }
}

@Composable
private fun AsistenciaItem(asistencia: Asistencia) {
    val estadoColor = when (asistencia.estado) {
        "Presente" -> PresentColor
        "Ausente" -> AbsentColor
        "Justificado" -> JustifiedColor
        else -> OnSurface
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = EducateColors.Surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = asistencia.materia,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = EducateColors.TextPrimary
                )
                Text(
                    text = asistencia.fecha,
                    fontSize = 12.sp,
                    color = EducateColors.TextSecondary
                )
            }
            Surface(
                color = estadoColor.copy(alpha = 0.1f),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = asistencia.estado,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                    color = estadoColor,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}
