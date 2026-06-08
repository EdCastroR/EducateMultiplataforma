package com.example.educatemultiplataforma.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.educatemultiplataforma.domain.model.Article
import com.example.educatemultiplataforma.openInBrowser
import com.example.educatemultiplataforma.presentation.components.GradientButton
import com.example.educatemultiplataforma.presentation.theme.*
import com.example.educatemultiplataforma.presentation.viewmodel.NewsUiState
import com.example.educatemultiplataforma.presentation.viewmodel.NewsViewModel

@Composable
fun NoticiasScreen(
    viewModel: NewsViewModel
) {
    val state by viewModel.state.collectAsState()
    val tabs = listOf("Educación", "Tecnología", "Ciencia", "Telecomunicaciones")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(EducateColors.Background)
    ) {
        TabRow(
            selectedTabIndex = state.selectedTab,
            containerColor = EducateColors.Surface,
            contentColor = EducateColors.PrimaryPurple
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = state.selectedTab == index,
                    onClick = { viewModel.selectTab(index) },
                    text = {
                        Text(
                            text = title,
                            fontWeight = if (state.selectedTab == index) FontWeight.Bold else FontWeight.Normal,
                            fontSize = 14.sp
                        )
                    }
                )
            }
        }

        when (val currentState = getCurrentState(state)) {
            is NewsUiState.Loading -> LoadingState()
            is NewsUiState.Error -> ErrorState(
                message = currentState.message,
                onRetry = { viewModel.retry() }
            )
            is NewsUiState.Success -> {
                if (currentState.articles.isEmpty()) {
                    EmptyState()
                } else {
                    NewsList(
                        articles = currentState.articles,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}

private fun getCurrentState(state: com.example.educatemultiplataforma.presentation.viewmodel.NewsScreenState): NewsUiState {
    return when (state.selectedTab) {
        0 -> state.educationState
        1 -> state.technologyState
        2 -> state.scienceState
        3 -> state.telecomState
        else -> state.educationState
    }
}

@Composable
private fun LoadingState() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            CircularProgressIndicator(color = EducateColors.PrimaryPurple)
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Cargando noticias...",
                fontSize = 14.sp,
                color = EducateColors.TextSecondary
            )
        }
    }
}

@Composable
private fun ErrorState(message: String, onRetry: () -> Unit) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "Error al cargar",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = EducateColors.Error
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = message,
                fontSize = 13.sp,
                color = EducateColors.TextSecondary,
                modifier = Modifier.padding(horizontal = 32.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            GradientButton(
                text = "Reintentar",
                onClick = onRetry,
                height = 48.dp
            )
        }
    }
}

@Composable
private fun EmptyState() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "Sin noticias disponibles",
                fontSize = 16.sp,
                color = EducateColors.TextSecondary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Intenta nuevamente más tarde",
                fontSize = 13.sp,
                color = EducateColors.TextSecondary.copy(alpha = 0.5f)
            )
        }
    }
}

@Composable
private fun NewsList(articles: List<Article>, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        articles.forEach { article ->
            NewsCard(article = article)
        }
        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
private fun NewsCard(article: Article) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { openUrl(article.url) },
        colors = CardDefaults.cardColors(containerColor = EducateColors.Surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column {
            if (article.image != null) {
                AsyncImagePlaceholder(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                )
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp)
                        .background(EducateColors.PrimaryPurple.copy(alpha = 0.1f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = article.title.take(2),
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        color = EducateColors.PrimaryPurple.copy(alpha = 0.5f)
                    )
                }
            }

            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = article.title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = EducateColors.TextPrimary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = article.description,
                    fontSize = 13.sp,
                    color = EducateColors.TextSecondary,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (article.source.isNotEmpty()) {
                        Text(
                            text = article.source,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium,
                            color = EducateColors.PrimaryPurple.copy(alpha = 0.8f)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "•",
                            fontSize = 11.sp,
                            color = EducateColors.TextSecondary.copy(alpha = 0.3f)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                    }
                    Text(
                        text = article.publishedAt,
                        fontSize = 11.sp,
                        color = EducateColors.TextSecondary.copy(alpha = 0.4f)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Leer más →",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        color = EducateColors.PrimaryPurple
                    )
                }
            }
        }
    }
}

@Composable
private fun AsyncImagePlaceholder(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.background(Color.LightGray.copy(alpha = 0.3f)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "📰",
            fontSize = 40.sp
        )
    }
}

private fun openUrl(url: String) {
    openInBrowser(url)
}
