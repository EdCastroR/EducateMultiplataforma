package com.example.educatemultiplataforma.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.educatemultiplataforma.presentation.components.BookLogo
import com.example.educatemultiplataforma.presentation.theme.EducateColors
import com.example.educatemultiplataforma.util.SessionManager
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    sessionManager: SessionManager,
    onSplashComplete: () -> Unit
) {
    LaunchedEffect(Unit) {
        delay(2000)
        onSplashComplete()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(EducateColors.Surface),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            BookLogo(
                sizeDp = 140f
            )
            Spacer(modifier = Modifier.height(32.dp))
            CircularProgressIndicator(
                color = EducateColors.PrimaryPurple,
                strokeWidth = 3.dp
            )
        }
    }
}
