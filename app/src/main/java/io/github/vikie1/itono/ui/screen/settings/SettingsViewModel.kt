package io.github.vikie1.itono.ui.screen.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.github.vikie1.itono.data.dto.ThemeSettings
import io.github.vikie1.itono.data.repository.SettingsRepository
import io.github.vikie1.itono.ui.theme.ItonoColourScheme
import io.github.vikie1.itono.ui.theme.ItonoColourSchemeContrast
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class SettingsViewModel(private val settingsRepository: SettingsRepository): ViewModel() {
    val themeUiState: StateFlow<ThemeSettings>
        get() = settingsRepository.theme
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
                initialValue = ThemeSettings(
                    dynamicColor = true,
                    colourScheme = ItonoColourScheme.SYSTEM_DEFAULT,
                    contrast = ItonoColourSchemeContrast.DEFAULT
                )
            )

    fun updateThemeUiState(dynamicColor: Boolean) {
        saveDynamicColorPrefs(dynamicColor)
    }

    fun updateThemeUiState(colourScheme: ItonoColourScheme) {
        saveColourScheme(colourScheme)
    }

    fun updateThemeUiState(contrast: ItonoColourSchemeContrast) {
        saveContrast(contrast)
    }

    private fun saveColourScheme(colourScheme: ItonoColourScheme) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                settingsRepository.saveColourScheme(colourScheme)
            }
        }
    }

    private fun saveDynamicColorPrefs(dynamicColor: Boolean) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                settingsRepository.saveDynamicColourOption(dynamicColor)
            }
        }
    }

    private fun saveContrast(contrast: ItonoColourSchemeContrast) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                settingsRepository.saveColourSchemeContrast(contrast)
            }
        }
    }

    companion object {
        private const val TIMEOUT_MILLIS = 5_000L
    }
}