package io.github.vikie1.itono.ui.screen

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import io.github.vikie1.itono.ui.AppViewModelProvider
import io.github.vikie1.itono.ui.component.rememberNavState
import io.github.vikie1.itono.ui.navigation.Navigator
import io.github.vikie1.itono.ui.navigation.toEntries
import io.github.vikie1.itono.ui.screen.home.HomeScreen
import io.github.vikie1.itono.ui.screen.settings.SettingsScreen

@Composable
fun ScreenManager(
    startDestination: NavKey,
    modifier: Modifier = Modifier,
    viewModel: ScreenManagerViewModel = viewModel(factory = AppViewModelProvider.Factory())
) {
    val navigationState = rememberNavState(startDestination, viewModel.appRoutes)
    val navigator = Navigator(navigationState)

    val entryProvider = entryProvider {
        entry<HomeScreen> {
            HomeScreen(
                navigateToSettings = { navigator.navigate(SettingsScreen) },
                modifier = Modifier.fillMaxSize()
            )
        }

        entry<SettingsScreen> {
            SettingsScreen(
                navigateUp = { navigator.goBack() },
                modifier = Modifier.fillMaxSize()
            )
        }
    }

    NavDisplay(
        entries = navigationState.toEntries(entryProvider),
        onBack = { navigator.goBack() },
        modifier = modifier
    )
}