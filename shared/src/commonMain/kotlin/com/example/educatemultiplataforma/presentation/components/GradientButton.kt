package com.example.educatemultiplataforma.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.educatemultiplataforma.presentation.theme.EducateColors

@Composable
fun GradientButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isLoading: Boolean = false,
    height: Dp = 56.dp,
    cornerRadius: Dp = 24.dp,
    gradientStart: Color = EducateColors.GradientStart,
    gradientEnd: Color = EducateColors.GradientEnd,
    textColor: Color = Color.White
) {
    val shape = RoundedCornerShape(cornerRadius)
    val isActive = enabled && !isLoading

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .clip(shape)
            .let { mod ->
                if (isActive) {
                    mod
                        .background(Brush.verticalGradient(listOf(gradientStart, gradientEnd)))
                        .clickable { onClick() }
                } else {
                    mod.background(Color.Gray.copy(alpha = 0.3f), shape)
                }
            },
        contentAlignment = Alignment.Center
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.size(24.dp),
                color = textColor,
                strokeWidth = 2.dp
            )
        } else {
            Text(
                text = text,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = if (isActive) textColor else Color.White.copy(alpha = 0.5f)
            )
        }
    }
}
