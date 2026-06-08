package com.example.educatemultiplataforma.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.educatemultiplataforma.domain.model.Rol
import com.example.educatemultiplataforma.domain.model.Usuario
import com.example.educatemultiplataforma.domain.usecase.GuardarUsuarioUseCase
import com.example.educatemultiplataforma.domain.usecase.ObtenerUsuarioUseCase
import com.example.educatemultiplataforma.presentation.theme.EducateColors
import kotlinx.coroutines.launch
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid
import org.koin.compose.koinInject

@OptIn(ExperimentalUuidApi::class)
@Composable
fun UsersScreen() {
    val guardarUsuario: GuardarUsuarioUseCase = koinInject()
    val obtenerUsuario: ObtenerUsuarioUseCase = koinInject()
    val scope = rememberCoroutineScope()

    var usuarios by remember { mutableStateOf<List<Usuario>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }

    var showForm by remember { mutableStateOf(false) }
    var newUsername by remember { mutableStateOf("") }
    var newNombre by remember { mutableStateOf("") }
    var newPassword by remember { mutableStateOf("") }
    var newCorreo by remember { mutableStateOf("") }
    var newUniversidad by remember { mutableStateOf("") }
    var newPrograma by remember { mutableStateOf("") }
    var newRol by remember { mutableStateOf(Rol.ESTUDIANTE) }
    var errorMsg by remember { mutableStateOf<String?>(null) }
    var successMsg by remember { mutableStateOf<String?>(null) }

    fun cargarUsuarios() {
        scope.launch {
            isLoading = true
            try {
                usuarios = obtenerUsuario.obtenerTodos()
            } catch (_: Exception) {}
            isLoading = false
        }
    }

    LaunchedEffect(Unit) { cargarUsuarios() }

    val estudiantes = usuarios.count { it.rol == Rol.ESTUDIANTE }
    val docentes = usuarios.count { it.rol == Rol.DOCENTE }
    val padres = usuarios.count { it.rol == Rol.PADRE }
    val admins = usuarios.count { it.rol == Rol.ADMIN }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(EducateColors.Background)
            .verticalScroll(rememberScrollState())
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Gestión de Usuarios",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = EducateColors.TextPrimary,
                modifier = Modifier.weight(1f)
            )
            Button(
                onClick = { showForm = !showForm; errorMsg = null; successMsg = null },
                colors = ButtonDefaults.buttonColors(containerColor = EducateColors.PrimaryPurple),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(if (showForm) "Cancelar" else "Nuevo", color = Color.White)
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            StatCard("Est.", estudiantes.toString(), EducateColors.PrimaryPurple, Modifier.weight(1f))
            StatCard("Doc.", docentes.toString(), EducateColors.Success, Modifier.weight(1f))
            StatCard("Pad.", padres.toString(), EducateColors.Warning, Modifier.weight(1f))
            StatCard("Adm.", admins.toString(), EducateColors.LightPurple, Modifier.weight(1f))
        }

        if (showForm) {
            Spacer(modifier = Modifier.height(16.dp))
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                colors = CardDefaults.cardColors(containerColor = EducateColors.Surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Crear Nuevo Usuario", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = EducateColors.TextPrimary)
                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = newUsername,
                        onValueChange = { newUsername = it; errorMsg = null },
                        label = { Text("Usuario") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = newNombre,
                        onValueChange = { newNombre = it },
                        label = { Text("Nombre completo") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = newPassword,
                        onValueChange = { newPassword = it },
                        label = { Text("Contraseña") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = newCorreo,
                        onValueChange = { newCorreo = it },
                        label = { Text("Correo") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = newUniversidad,
                        onValueChange = { newUniversidad = it },
                        label = { Text("Universidad") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = newPrograma,
                        onValueChange = { newPrograma = it },
                        label = { Text("Programa") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                    Text("Rol:", fontSize = 14.sp, color = EducateColors.TextSecondary)
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(Rol.ESTUDIANTE, Rol.DOCENTE, Rol.PADRE).forEach { rol ->
                            FilterChip(
                                selected = newRol == rol,
                                onClick = { newRol = rol },
                                label = { Text(rol.name, fontSize = 12.sp) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = EducateColors.PrimaryPurple.copy(alpha = 0.2f)
                                )
                            )
                        }
                    }

                    if (errorMsg != null) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(errorMsg!!, color = EducateColors.Error, fontSize = 13.sp)
                    }
                    if (successMsg != null) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(successMsg!!, color = EducateColors.Success, fontSize = 13.sp)
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = {
                            if (newUsername.isBlank() || newNombre.isBlank() || newPassword.isBlank()) {
                                errorMsg = "Usuario, nombre y contraseña son requeridos"
                                return@Button
                            }
                            scope.launch {
                                try {
                                    val existe = obtenerUsuario.invokePorUsername(newUsername)
                                    if (existe != null) {
                                        errorMsg = "El usuario '${newUsername}' ya existe"
                                        return@launch
                                    }
                                    val nuevo = Usuario(
                                        id = Uuid.random().toString(),
                                        username = newUsername,
                                        nombre = newNombre,
                                        password = newPassword,
                                        correo = newCorreo,
                                        universidad = newUniversidad,
                                        programa = newPrograma,
                                        rol = newRol
                                    )
                                    guardarUsuario(nuevo)
                                    successMsg = "Usuario '${newUsername}' creado como ${newRol.name}"
                                    errorMsg = null
                                    newUsername = ""; newNombre = ""; newPassword = ""
                                    newCorreo = ""; newUniversidad = ""; newPrograma = ""
                                    newRol = Rol.ESTUDIANTE
                                    cargarUsuarios()
                                } catch (e: Exception) {
                                    errorMsg = "Error: ${e.message}"
                                }
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = EducateColors.PrimaryPurple),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Guardar Usuario", color = Color.White)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Usuarios del Sistema",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = EducateColors.TextPrimary,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Spacer(modifier = Modifier.height(12.dp))

        if (isLoading) {
            Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = EducateColors.PrimaryPurple)
            }
        } else if (usuarios.isEmpty()) {
            Text(
                "No hay usuarios registrados",
                modifier = Modifier.padding(horizontal = 16.dp),
                fontSize = 14.sp,
                color = EducateColors.TextSecondary
            )
        } else {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                usuarios.forEach { usuario ->
                    UserCard(usuario = usuario)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun UserCard(usuario: Usuario) {
    val rolColor = when (usuario.rol) {
        Rol.ADMIN -> EducateColors.LightPurple
        Rol.DOCENTE -> EducateColors.Success
        Rol.ESTUDIANTE -> EducateColors.PrimaryPurple
        Rol.PADRE -> EducateColors.Warning
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = EducateColors.Surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(rolColor.copy(alpha = 0.1f), RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(usuario.nombre.take(1), fontSize = 18.sp, fontWeight = FontWeight.Bold, color = rolColor)
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(usuario.nombre, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = EducateColors.TextPrimary)
                Text(usuario.username, fontSize = 11.sp, color = EducateColors.TextSecondary)
            }
            Surface(
                color = rolColor.copy(alpha = 0.1f),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    usuario.rol.name,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
                    color = rolColor
                )
            }
        }
    }
}

@Composable
private fun StatCard(title: String, value: String, color: Color, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = EducateColors.Surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(value, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = color)
            Text(title, fontSize = 11.sp, color = EducateColors.TextSecondary)
        }
    }
}