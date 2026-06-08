package com.example.educatemultiplataforma.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.educatemultiplataforma.domain.model.Pago
import com.example.educatemultiplataforma.presentation.components.GradientButton
import com.example.educatemultiplataforma.presentation.theme.*
import com.example.educatemultiplataforma.presentation.viewmodel.PagosViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PagosScreen(
    viewModel: PagosViewModel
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
                        text = "Nuevo Pago",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = EducateColors.TextPrimary
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        value = state.concepto,
                        onValueChange = { viewModel.onConceptoChange(it) },
                        label = { Text("Concepto") },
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
                        value = state.valor,
                        onValueChange = { viewModel.onValorChange(it) },
                        label = { Text("Valor") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = EducateColors.PrimaryPurple,
                            cursorColor = EducateColors.PrimaryPurple
                        )
                    )

                    Spacer(modifier = Modifier.height(12.dp))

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
                text = "Listado de Pagos",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = EducateColors.TextPrimary
            )

            Spacer(modifier = Modifier.height(12.dp))

            if (state.pagos.isEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = EducateColors.Surface),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text(
                        text = "No hay pagos registrados",
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        textAlign = TextAlign.Center,
                        color = EducateColors.TextSecondary
                    )
                }
            } else {
                state.pagos.forEach { pago ->
                    PagoItem(pago)
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }
}

    private fun formatValor(valor: Double): String {
        val wholePart = valor.toInt()
        val decimalPart = ((valor - wholePart) * 100).toInt()
        return "$wholePart.${if (decimalPart < 10) "0" else ""}$decimalPart"
    }

    @Composable
    private fun PagoItem(pago: Pago) {
    val estadoColor = when (pago.estado) {
        "Pagado" -> PaidColor
        "Pendiente" -> PendingColor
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
                    text = pago.concepto,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = EducateColors.TextPrimary
                )
                Text(
                    text = pago.fecha,
                    fontSize = 12.sp,
                    color = EducateColors.TextSecondary
                )
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "$${formatValor(pago.valor)}",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = EducateColors.TextPrimary
                )
                Surface(
                    color = estadoColor.copy(alpha = 0.1f),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = pago.estado,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                        color = estadoColor,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}
