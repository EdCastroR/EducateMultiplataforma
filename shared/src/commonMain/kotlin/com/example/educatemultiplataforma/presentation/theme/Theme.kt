package com.example.educatemultiplataforma.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = EducateColors.PrimaryPurple,
    onPrimary = OnPrimary,
    secondary = EducateColors.LightPurple,
    onSecondary = OnSecondary,
    background = EducateColors.Background,
    onBackground = EducateColors.TextPrimary,
    surface = EducateColors.Surface,
    onSurface = EducateColors.TextPrimary,
    error = EducateColors.Error,
    onError = OnError,
    surfaceVariant = CardBackground,
    outline = DividerColor
)

@Composable
fun EducateTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = AppTypography,
        content = content
    )
}
