package io.github.vikie1.itono

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import io.github.vikie1.itono.ui.AppViewModelProvider
import io.github.vikie1.itono.ui.screen.ScreenManager
import io.github.vikie1.itono.ui.screen.ScreenManagerViewModel
import io.github.vikie1.itono.ui.theme.ItonoTheme

class MainActivity : ComponentActivity() {
    private val screensViewModel: ScreenManagerViewModel by viewModels {
        AppViewModelProvider.Factory()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Keep the system splash screen on screen until initial loading finishes
        splashScreen.setKeepOnScreenCondition { screensViewModel.startScreen.value == null }
        setContent {
            ItonoTheme {
                val startDestination by screensViewModel.startScreen.collectAsStateWithLifecycle()

                // Exit splashscreen and initialise Screens once the real starting route is ready
                startDestination?.let { resolvedStart ->
                    ScreenManager(
                        startDestination = resolvedStart,
                        viewModel = screensViewModel
                    )
                }
            }
        }
    }
}