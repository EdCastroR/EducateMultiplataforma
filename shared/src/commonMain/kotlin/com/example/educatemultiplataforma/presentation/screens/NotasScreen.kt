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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.educatemultiplataforma.domain.model.Nota
import com.example.educatemultiplataforma.domain.model.Rol
import com.example.educatemultiplataforma.presentation.theme.EducateColors
import com.example.educatemultiplataforma.presentation.viewmodel.NotasViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotasScreen(
    viewModel: NotasViewModel,
    rol: Rol,
    usuarioId: String? = null
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(rol, usuarioId) {
        viewModel.init(rol, usuarioId)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(EducateColors.Background)
            .verticalScroll(rememberScrollState())
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Rendimiento Académico",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = EducateColors.TextPrimary,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        val promedio = viewModel.promedioActual()
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            StatItem("Promedio", (kotlin.math.round(promedio * 10) / 10).toString(), EducateColors.PrimaryPurple, Modifier.weight(1f))
            StatItem("Materias", "${state.notas.size}", EducateColors.Success, Modifier.weight(1f))
            StatItem("Estado", estadoGeneral(state.notas), colorGeneral(state.notas), Modifier.weight(1f))
        }

        if (state.error != null) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = state.error!!,
                color = EducateColors.Error,
                fontSize = 13.sp,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }
        if (state.success != null) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = state.success!!,
                color = EducateColors.Success,
                fontSize = 13.sp,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (rol == Rol.DOCENTE || rol == Rol.ADMIN) {
            Text(
                text = "Registrar Nota",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = EducateColors.TextPrimary,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                colors = CardDefaults.cardColors(containerColor = EducateColors.Surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = state.estudianteId,
                        onValueChange = viewModel::onEstudianteIdChange,
                        label = { Text("ID Estudiante") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = EducateColors.PrimaryPurple,
                            focusedLabelColor = EducateColors.PrimaryPurple
                        )
                    )

                    OutlinedTextField(
                        value = state.estudianteNombre,
                        onValueChange = viewModel::onEstudianteNombreChange,
                        label = { Text("Nombre Estudiante") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = EducateColors.PrimaryPurple,
                            focusedLabelColor = EducateColors.PrimaryPurple
                        )
                    )

                    var materiaExpanded by remember { mutableStateOf(false) }
                    ExposedDropdownMenuBox(
                        expanded = materiaExpanded,
                        onExpandedChange = { materiaExpanded = it }
                    ) {
                        OutlinedTextField(
                            value = state.materia,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Materia") },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = materiaExpanded) },
                            modifier = Modifier.fillMaxWidth().menuAnchor(type = MenuAnchorType.PrimaryNotEditable, enabled = true),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = EducateColors.PrimaryPurple,
                                focusedLabelColor = EducateColors.PrimaryPurple
                            )
                        )
                        ExposedDropdownMenu(
                            expanded = materiaExpanded,
                            onDismissRequest = { materiaExpanded = false }
                        ) {
                            viewModel.materias().forEach { materia ->
                                DropdownMenuItem(
                                    text = { Text(materia) },
                                    onClick = {
                                        viewModel.onMateriaChange(materia)
                                        materiaExpanded = false
                                    }
                                )
                            }
                        }
                    }

                    var periodoExpanded by remember { mutableStateOf(false) }
                    ExposedDropdownMenuBox(
                        expanded = periodoExpanded,
                        onExpandedChange = { periodoExpanded = it }
                    ) {
                        OutlinedTextField(
                            value = "Periodo ${state.periodo}",
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Periodo") },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = periodoExpanded) },
                            modifier = Modifier.fillMaxWidth().menuAnchor(type = MenuAnchorType.PrimaryNotEditable, enabled = true),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = EducateColors.PrimaryPurple,
                                focusedLabelColor = EducateColors.PrimaryPurple
                            )
                        )
                        ExposedDropdownMenu(
                            expanded = periodoExpanded,
                            onDismissRequest = { periodoExpanded = false }
                        ) {
                            viewModel.periodos().forEach { p ->
                                DropdownMenuItem(
                                    text = { Text("Periodo $p") },
                                    onClick = {
                                        viewModel.onPeriodoChange(p)
                                        periodoExpanded = false
                                    }
                                )
                            }
                        }
                    }

                    OutlinedTextField(
                        value = state.calificacion,
                        onValueChange = viewModel::onCalificacionChange,
                        label = { Text("Calificación (0.0 - 5.0)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = EducateColors.PrimaryPurple,
                            focusedLabelColor = EducateColors.PrimaryPurple
                        )
                    )

                    Button(
                        onClick = { viewModel.guardarNota() },
                        enabled = !state.isLoading,
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = EducateColors.PrimaryPurple)
                    ) {
                        if (state.isLoading) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(20.dp),
                                color = Color.White,
                                strokeWidth = 2.dp
                            )
                        } else {
                            Text("Guardar Nota", color = Color.White)
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        Text(
            text = "Materias",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = EducateColors.TextPrimary,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (state.notas.isEmpty() && !state.isLoading) {
            Text(
                text = "No hay notas registradas",
                fontSize = 14.sp,
                color = EducateColors.TextSecondary,
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .padding(top = 16.dp)
            )
        }

        Column(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            state.notas.forEach { nota ->
                NotaCard(nota)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun NotaCard(nota: Nota) {
    val notaColor = when {
        nota.calificacion >= 4.0 -> EducateColors.Success
        nota.calificacion >= 3.0 -> EducateColors.Warning
        else -> EducateColors.Error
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
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = nota.materia,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = EducateColors.TextPrimary
                )
                Text(
                    text = "${nota.estudianteNombre} · Periodo ${nota.periodo}",
                    fontSize = 12.sp,
                    color = EducateColors.TextSecondary
                )
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = (kotlin.math.round(nota.calificacion * 10) / 10).toString(),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = notaColor
                )
                Text(
                    text = nota.estadoNota.label,
                    fontSize = 10.sp,
                    color = notaColor
                )
            }
        }
    }
}

@Composable
private fun StatItem(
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

private fun estadoGeneral(notas: List<Nota>): String {
    if (notas.isEmpty()) return "N/A"
    val promedio = notas.sumOf { it.calificacion } / notas.size
    return when {
        promedio >= 4.0 -> "Excelente"
        promedio >= 3.0 -> "Riesgo medio"
        else -> "Riesgo académico"
    }
}

private fun colorGeneral(notas: List<Nota>): Color {
    if (notas.isEmpty()) return EducateColors.TextSecondary
    val promedio = notas.sumOf { it.calificacion } / notas.size
    return when {
        promedio >= 4.0 -> EducateColors.Success
        promedio >= 3.0 -> EducateColors.Warning
        else -> EducateColors.Error
    }
}