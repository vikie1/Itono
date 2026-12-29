package io.github.vikie1.itono.ui.screen

import androidx.lifecycle.ViewModel
import androidx.navigation3.runtime.NavKey
import io.github.vikie1.itono.ui.screen.home.HomeScreen
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ScreenManagerViewModel: ViewModel() {
    private val _startScreen = MutableStateFlow<NavKey?>(null)
    val startScreen: StateFlow<NavKey?> = _startScreen.asStateFlow()
    val appRoutes = setOf<NavKey>(HomeScreen)

    private fun initScreens(initialScreen: NavKey) {
        _startScreen.update { initialScreen }
    }

    init {
        initScreens(HomeScreen)
    }
}