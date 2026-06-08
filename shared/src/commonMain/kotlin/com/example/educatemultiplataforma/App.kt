package com.example.educatemultiplataforma

import androidx.compose.runtime.*
import com.example.educatemultiplataforma.di.appModules
import com.example.educatemultiplataforma.di.platformModule
import com.example.educatemultiplataforma.navigation.NavGraph
import com.example.educatemultiplataforma.navigation.NavigationManager
import com.example.educatemultiplataforma.presentation.theme.EducateTheme
import org.koin.compose.KoinApplication

@Composable
fun App() {
    KoinApplication(application = {
        modules(appModules + platformModule())
    }) {
        EducateTheme {
            val navigationManager = remember { NavigationManager() }
            NavGraph(navigationManager = navigationManager)
        }
    }
}
