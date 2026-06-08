package com.example.educatemultiplataforma.navigation

sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object Login : Screen("login")
    data object Dashboard : Screen("dashboard")
    data object MainContainer : Screen("main_container")
    data object Asistencia : Screen("asistencia")
    data object Pagos : Screen("pagos")
    data object Admin : Screen("admin")
    data object Perfil : Screen("perfil")
    data object Noticias : Screen("noticias")
    data object AcercaDe : Screen("acerca_de")
}
