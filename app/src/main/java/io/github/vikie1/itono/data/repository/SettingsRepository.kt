package io.github.vikie1.itono.data.repository

import io.github.vikie1.itono.data.dto.ThemeSettings
import io.github.vikie1.itono.ui.theme.ItonoColourScheme
import io.github.vikie1.itono.ui.theme.ItonoColourSchemeContrast
import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    val theme: Flow<ThemeSettings>
    suspend fun saveDynamicColourOption(dynamicColor: Boolean)
    suspend fun saveColourScheme(colourScheme: ItonoColourScheme)
    suspend fun saveColourSchemeContrast(contrast: ItonoColourSchemeContrast)
}