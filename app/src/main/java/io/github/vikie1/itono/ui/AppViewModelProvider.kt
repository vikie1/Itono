package io.github.vikie1.itono.ui

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import io.github.vikie1.itono.ItonoApplication
import io.github.vikie1.itono.ui.screen.ScreenManagerViewModel
import io.github.vikie1.itono.ui.screen.home.HomeViewModel
import io.github.vikie1.itono.ui.screen.settings.SettingsViewModel
import io.github.vikie1.itono.ui.theme.ThemeViewModel

object AppViewModelProvider {
    fun Factory() = viewModelFactory {
        initializer {
            ThemeViewModel(itonoApplication().container.settingsRepository)
        }
        initializer {
            HomeViewModel()
        }
        initializer {
            SettingsViewModel(itonoApplication().container.settingsRepository)
        }
        initializer {
            ScreenManagerViewModel()
        }
    }
}

fun CreationExtras.itonoApplication(): ItonoApplication = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as ItonoApplication)