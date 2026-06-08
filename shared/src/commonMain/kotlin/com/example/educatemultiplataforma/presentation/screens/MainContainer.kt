package com.example.educatemultiplataforma.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.educatemultiplataforma.domain.model.Rol
import com.example.educatemultiplataforma.navigation.NavigationManager
import com.example.educatemultiplataforma.navigation.Screen
import com.example.educatemultiplataforma.presentation.components.BottomNavigationEducate
import com.example.educatemultiplataforma.presentation.components.BottomNavItem
import com.example.educatemultiplataforma.presentation.components.getBottomNavItems
import com.example.educatemultiplataforma.presentation.theme.EducateColors
import com.example.educatemultiplataforma.presentation.theme.OnPrimary
import com.example.educatemultiplataforma.presentation.viewmodel.AdminViewModel
import com.example.educatemultiplataforma.presentation.viewmodel.AsistenciaViewModel
import com.example.educatemultiplataforma.presentation.viewmodel.NewsViewModel
import com.example.educatemultiplataforma.presentation.viewmodel.NotasViewModel
import com.example.educatemultiplataforma.presentation.viewmodel.PagosViewModel
import com.example.educatemultiplataforma.presentation.viewmodel.PerfilViewModel
import com.example.educatemultiplataforma.util.SessionManager

enum class SecondaryScreen {
    NONE, PERFIL, ACERCA_DE, NOTICIAS
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainContainer(
    rol: Rol,
    navigationManager: NavigationManager,
    sessionManager: SessionManager,
    adminVM: AdminViewModel,
    asistenciaVM: AsistenciaViewModel,
    notasVM: NotasViewModel,
    pagosVM: PagosViewModel,
    perfilVM: PerfilViewModel,
    newsVM: NewsViewModel
) {
    val bottomItems = remember(rol) { getBottomNavItems(rol) }
    var selectedItem by remember { mutableStateOf(BottomNavItem.INICIO) }
    var secondaryScreen by remember { mutableStateOf(SecondaryScreen.NONE) }

    fun navegar(item: BottomNavItem) {
        secondaryScreen = SecondaryScreen.NONE
        selectedItem = item
    }

    fun logout() {
        sessionManager.clearSession()
        navigationManager.navigateAndClearStack(Screen.Login)
    }

    val screenTitle: String = when {
        secondaryScreen == SecondaryScreen.NOTICIAS -> "Noticias"
        secondaryScreen == SecondaryScreen.PERFIL -> "Mi Perfil"
        secondaryScreen == SecondaryScreen.ACERCA_DE -> "Acerca de"
        secondaryScreen != SecondaryScreen.NONE -> ""
        else -> when (selectedItem) {
            BottomNavItem.INICIO -> "Inicio"
            BottomNavItem.NOTAS -> "Rendimiento Académico"
            BottomNavItem.CURSOS -> "Cursos"
            BottomNavItem.ASISTENCIA -> "Asistencia"
            BottomNavItem.COMUNICADOS -> "Comunicados"
            BottomNavItem.PAGOS -> "Pagos"
            BottomNavItem.PERFIL -> "Mi Perfil"
            BottomNavItem.USUARIOS -> "Usuarios"
            BottomNavItem.REPORTES -> "Reportes"
            BottomNavItem.CONFIGURACION -> "Configuración"
        }
    }

    Scaffold(
        topBar = {
            Surface(
                color = EducateColors.PrimaryPurple,
                shadowElevation = 4.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = screenTitle,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = OnPrimary
                    )
                    TextButton(onClick = ::logout) {
                        Text(
                            text = "Salir",
                            fontSize = 14.sp,
                            color = OnPrimary
                        )
                    }
                }
            }
        },
        bottomBar = {
            BottomNavigationEducate(
                items = bottomItems,
                selectedItem = selectedItem,
                onItemSelected = ::navegar
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(EducateColors.Background)
        ) {
            when {
                secondaryScreen == SecondaryScreen.PERFIL -> PerfilScreen(viewModel = perfilVM)
                secondaryScreen == SecondaryScreen.ACERCA_DE -> AcercaDeScreen()
                secondaryScreen == SecondaryScreen.NOTICIAS -> NoticiasScreen(viewModel = newsVM)
                else -> {
                    when (selectedItem) {
                        BottomNavItem.INICIO -> {
                            when (rol) {
                                Rol.ADMIN -> AdminDashboardScreen(
                                    viewModel = adminVM,
                                    onNavigateToAsistencia = { selectedItem = BottomNavItem.ASISTENCIA },
                                    onNavigateToPagos = { selectedItem = BottomNavItem.PAGOS },
                                    onNavigateToPerfil = { secondaryScreen = SecondaryScreen.PERFIL },
                                    onNavigateToAcercaDe = { secondaryScreen = SecondaryScreen.ACERCA_DE },
                                    onNavigateToNoticias = { secondaryScreen = SecondaryScreen.NOTICIAS }
                                )
                                Rol.DOCENTE -> DocenteDashboardScreen(
                                    onNavigateToAsistencia = { selectedItem = BottomNavItem.ASISTENCIA },
                                    onNavigateToPagos = { selectedItem = BottomNavItem.PAGOS },
                                    onNavigateToPerfil = { selectedItem = BottomNavItem.PERFIL },
                                    onNavigateToAcercaDe = { secondaryScreen = SecondaryScreen.ACERCA_DE },
                                    onNavigateToNoticias = { secondaryScreen = SecondaryScreen.NOTICIAS }
                                )
                                Rol.ESTUDIANTE -> EstudianteDashboardScreen(
                                    onNavigateToAsistencia = { selectedItem = BottomNavItem.ASISTENCIA },
                                    onNavigateToPagos = { selectedItem = BottomNavItem.PAGOS },
                                    onNavigateToPerfil = { secondaryScreen = SecondaryScreen.PERFIL },
                                    onNavigateToAcercaDe = { secondaryScreen = SecondaryScreen.ACERCA_DE },
                                    onNavigateToNoticias = { secondaryScreen = SecondaryScreen.NOTICIAS }
                                )
                                Rol.PADRE -> PadreDashboardScreen(
                                    onNavigateToAsistencia = { selectedItem = BottomNavItem.ASISTENCIA },
                                    onNavigateToPagos = { selectedItem = BottomNavItem.PAGOS },
                                    onNavigateToPerfil = { secondaryScreen = SecondaryScreen.PERFIL },
                                    onNavigateToAcercaDe = { secondaryScreen = SecondaryScreen.ACERCA_DE },
                                    onNavigateToNoticias = { secondaryScreen = SecondaryScreen.NOTICIAS }
                                )
                            }
                        }
                        BottomNavItem.NOTAS -> NotasScreen(viewModel = notasVM, rol = rol)
                        BottomNavItem.CURSOS -> CursosScreen()
                        BottomNavItem.ASISTENCIA -> AsistenciaScreen(viewModel = asistenciaVM)
                        BottomNavItem.COMUNICADOS -> ComunicadosScreen()
                        BottomNavItem.PAGOS -> PagosScreen(viewModel = pagosVM)
                        BottomNavItem.PERFIL -> PerfilScreen(viewModel = perfilVM)
                        BottomNavItem.USUARIOS -> UsersScreen()
                        BottomNavItem.REPORTES -> UsersScreen()
                        BottomNavItem.CONFIGURACION -> ConfigScreen()
                    }
                }
            }
        }
    }
}