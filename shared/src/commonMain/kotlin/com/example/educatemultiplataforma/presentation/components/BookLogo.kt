package com.example.educatemultiplataforma.presentation.components

import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import educatemultiplataforma.shared.generated.resources.Res
import educatemultiplataforma.shared.generated.resources.logo
import org.jetbrains.compose.resources.painterResource

@Composable
fun BookLogo(
    modifier: Modifier = Modifier,
    sizeDp: Float = 120f
) {
    androidx.compose.foundation.Image(
        painter = painterResource(Res.drawable.logo),
        contentDescription = "Educate logo",
        modifier = modifier.size(sizeDp.dp),
        contentScale = ContentScale.Fit
    )
}
