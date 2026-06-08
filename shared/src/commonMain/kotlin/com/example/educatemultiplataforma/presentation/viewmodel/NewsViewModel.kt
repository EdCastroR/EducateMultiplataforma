package com.example.educatemultiplataforma.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.educatemultiplataforma.domain.model.Article
import com.example.educatemultiplataforma.domain.usecase.GetEducationNewsUseCase
import com.example.educatemultiplataforma.domain.usecase.GetScienceNewsUseCase
import com.example.educatemultiplataforma.domain.usecase.GetTechnologyNewsUseCase
import com.example.educatemultiplataforma.domain.usecase.GetTelecomunicacionesNewsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class NewsUiState {
    data object Loading : NewsUiState()
    data class Success(val articles: List<Article>) : NewsUiState()
    data class Error(val message: String) : NewsUiState()
}

data class NewsScreenState(
    val selectedTab: Int = 0,
    val educationState: NewsUiState = NewsUiState.Loading,
    val technologyState: NewsUiState = NewsUiState.Loading,
    val scienceState: NewsUiState = NewsUiState.Loading,
    val telecomState: NewsUiState = NewsUiState.Loading,
    val currentArticles: List<Article> = emptyList(),
    val isLoading: Boolean = false
)

class NewsViewModel(
    private val getEducationNews: GetEducationNewsUseCase,
    private val getTechnologyNews: GetTechnologyNewsUseCase,
    private val getScienceNews: GetScienceNewsUseCase,
    private val getTelecomunicacionesNews: GetTelecomunicacionesNewsUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(NewsScreenState())
    val state: StateFlow<NewsScreenState> = _state.asStateFlow()

    init {
        loadAllNews()
    }

    fun selectTab(index: Int) {
        _state.value = _state.value.copy(selectedTab = index)
        updateCurrentArticles()
    }

    private fun updateCurrentArticles() {
        val current = _state.value
        val articles = when (current.selectedTab) {
            0 -> (current.educationState as? NewsUiState.Success)?.articles ?: emptyList()
            1 -> (current.technologyState as? NewsUiState.Success)?.articles ?: emptyList()
            2 -> (current.scienceState as? NewsUiState.Success)?.articles ?: emptyList()
            3 -> (current.telecomState as? NewsUiState.Success)?.articles ?: emptyList()
            else -> emptyList()
        }
        _state.value = current.copy(currentArticles = articles)
    }

    fun loadAllNews() {
        loadEducationNews()
        loadTechnologyNews()
        loadScienceNews()
        loadTelecomNews()
    }

    private fun loadEducationNews() {
        viewModelScope.launch {
            _state.value = _state.value.copy(educationState = NewsUiState.Loading)
            try {
                val articles = getEducationNews()
                _state.value = _state.value.copy(
                    educationState = NewsUiState.Success(articles)
                )
                updateCurrentArticles()
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    educationState = NewsUiState.Error(e.message ?: "Error al cargar noticias de educación")
                )
            }
        }
    }

    private fun loadTechnologyNews() {
        viewModelScope.launch {
            _state.value = _state.value.copy(technologyState = NewsUiState.Loading)
            try {
                val articles = getTechnologyNews()
                _state.value = _state.value.copy(
                    technologyState = NewsUiState.Success(articles)
                )
                updateCurrentArticles()
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    technologyState = NewsUiState.Error(e.message ?: "Error al cargar noticias de tecnología")
                )
            }
        }
    }

    private fun loadScienceNews() {
        viewModelScope.launch {
            _state.value = _state.value.copy(scienceState = NewsUiState.Loading)
            try {
                val articles = getScienceNews()
                _state.value = _state.value.copy(
                    scienceState = NewsUiState.Success(articles)
                )
                updateCurrentArticles()
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    scienceState = NewsUiState.Error(e.message ?: "Error al cargar noticias de ciencia")
                )
            }
        }
    }

    private fun loadTelecomNews() {
        viewModelScope.launch {
            _state.value = _state.value.copy(telecomState = NewsUiState.Loading)
            try {
                val articles = getTelecomunicacionesNews()
                _state.value = _state.value.copy(
                    telecomState = NewsUiState.Success(articles)
                )
                updateCurrentArticles()
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    telecomState = NewsUiState.Error(e.message ?: "Error al cargar noticias de telecomunicaciones")
                )
            }
        }
    }

    fun retry() {
        loadAllNews()
    }
}
