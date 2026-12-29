package io.github.vikie1.itono.data.service

import io.github.vikie1.itono.data.dto.ThemeSettings
import io.github.vikie1.itono.data.prefs.SettingsDao
import io.github.vikie1.itono.data.repository.SettingsRepository
import io.github.vikie1.itono.ui.theme.ItonoColourScheme
import io.github.vikie1.itono.ui.theme.ItonoColourSchemeContrast
import kotlinx.coroutines.flow.Flow

class SettingsService(private val settingsDao: SettingsDao): SettingsRepository {
    override val theme: Flow<ThemeSettings> = settingsDao.themePrefs

    override suspend fun saveDynamicColourOption(dynamicColor: Boolean) {
        settingsDao.saveDynamicColourOption(dynamicColor)
    }

    override suspend fun saveColourScheme(colourScheme: ItonoColourScheme) {
        settingsDao.saveColourScheme(colourScheme)
    }

    override suspend fun saveColourSchemeContrast(contrast: ItonoColourSchemeContrast) {
        settingsDao.saveContrast(contrast)
    }
}