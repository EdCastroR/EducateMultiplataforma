package com.example.educatemultiplataforma.presentation.theme

import androidx.compose.ui.graphics.Color

object EducateColors {
    val PrimaryPurple = Color(0xFF6F3FD6)
    val DarkPurple = Color(0xFF5A2BBF)
    val GradientStart = Color(0xFF7B4AE2)
    val GradientEnd = Color(0xFF8D58F0)
    val LightPurple = Color(0xFFB38AF7)
    val Background = Color(0xFFF8F7FB)
    val Surface = Color(0xFFFFFFFF)
    val TextPrimary = Color(0xFF2B2B35)
    val TextSecondary = Color(0xFF8C8C99)
    val Success = Color(0xFF4CC38A)
    val Warning = Color(0xFFE7B64B)
    val Error = Color(0xFFE96A78)
}

// Aliases for backward compatibility
val Primary = EducateColors.PrimaryPurple
val PrimaryDark = EducateColors.DarkPurple
val Secondary = EducateColors.LightPurple
val OnPrimary = Color(0xFFFFFFFF)
val OnSecondary = Color(0xFFFFFFFF)
val OnBackground = EducateColors.TextPrimary
val OnSurface = EducateColors.TextPrimary
val OnError = Color(0xFFFFFFFF)
val CardBackground = EducateColors.Surface
val DividerColor = EducateColors.TextSecondary.copy(alpha = 0.3f)
val Background = EducateColors.Background
val Surface = EducateColors.Surface
val Error = EducateColors.Error
val SuccessColor = EducateColors.Success
val WarningColor = EducateColors.Warning
val AbsentColor = EducateColors.Error
val PresentColor = EducateColors.Success
val JustifiedColor = EducateColors.Warning
val PaidColor = EducateColors.Success
val PendingColor = EducateColors.Warning
