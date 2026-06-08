package com.example.educatemultiplataforma.navigation

import androidx.compose.runtime.*
import com.example.educatemultiplataforma.domain.model.Rol
import com.example.educatemultiplataforma.presentation.screens.LoginScreen
import com.example.educatemultiplataforma.presentation.screens.MainContainer
import com.example.educatemultiplataforma.presentation.screens.SplashScreen
import com.example.educatemultiplataforma.presentation.viewmodel.AdminViewModel
import com.example.educatemultiplataforma.presentation.viewmodel.AsistenciaViewModel
import com.example.educatemultiplataforma.presentation.viewmodel.LoginViewModel
import com.example.educatemultiplataforma.presentation.viewmodel.NewsViewModel
import com.example.educatemultiplataforma.presentation.viewmodel.NotasViewModel
import com.example.educatemultiplataforma.presentation.viewmodel.PagosViewModel
import com.example.educatemultiplataforma.presentation.viewmodel.PerfilViewModel
import com.example.educatemultiplataforma.util.SessionManager
import org.koin.compose.koinInject

@Composable
fun NavGraph(navigationManager: NavigationManager) {
    val currentScreen by navigationManager.currentScreen.collectAsState()

    val sessionManager: SessionManager = koinInject()
    val loginVM: LoginViewModel = koinInject()
    val asistenciaVM: AsistenciaViewModel = koinInject()
    val notasVM: NotasViewModel = koinInject()
    val pagosVM: PagosViewModel = koinInject()
    val perfilVM: PerfilViewModel = koinInject()
    val adminVM: AdminViewModel = koinInject()
    val newsVM: NewsViewModel = koinInject()

    var rolSesion by remember { mutableStateOf<Rol?>(null) }

    when (currentScreen) {
        Screen.Splash -> SplashScreen(
            sessionManager = sessionManager,
            onSplashComplete = {
                if (sessionManager.isLoggedIn()) {
                    rolSesion = sessionManager.getRol()
                    navigationManager.navigateAndClearStack(Screen.MainContainer)
                } else {
                    navigationManager.navigateAndClearStack(Screen.Login)
                }
            }
        )
        Screen.Login -> LoginScreen(
            viewModel = loginVM,
            onLoginSuccess = {
                navigationManager.navigateAndClearStack(Screen.MainContainer)
            }
        )
        Screen.MainContainer -> MainContainer(
            rol = rolSesion ?: loginVM.rolGuardado,
            navigationManager = navigationManager,
            sessionManager = sessionManager,
            adminVM = adminVM,
            asistenciaVM = asistenciaVM,
            notasVM = notasVM,
            pagosVM = pagosVM,
            perfilVM = perfilVM,
            newsVM = newsVM
        )
        else -> {}
    }
}
