package com.example.educatemultiplataforma.navigation

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class NavigationManager {
    private val navigationStack = mutableListOf<Screen>()

    private val _currentScreen = MutableStateFlow<Screen>(Screen.Splash)
    val currentScreen: StateFlow<Screen> = _currentScreen.asStateFlow()

    private val _canGoBack = MutableStateFlow(false)
    val canGoBack: StateFlow<Boolean> = _canGoBack.asStateFlow()

    fun navigateTo(screen: Screen) {
        navigationStack.add(_currentScreen.value)
        _currentScreen.value = screen
        _canGoBack.value = navigationStack.isNotEmpty()
    }

    fun goBack(): Boolean {
        if (navigationStack.isNotEmpty()) {
            val previous = navigationStack.removeLast()
            _currentScreen.value = previous
            _canGoBack.value = navigationStack.isNotEmpty()
            return true
        }
        return false
    }

    fun navigateAndClearStack(screen: Screen) {
        navigationStack.clear()
        _currentScreen.value = screen
        _canGoBack.value = false
    }

    fun clearStack() {
        navigationStack.clear()
    }
}
