package io.github.vikie1.itono

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import io.github.vikie1.itono.data.prefs.SETTINGS_PREFERENCE_NAME
import io.github.vikie1.itono.data.prefs.SettingsDao
import io.github.vikie1.itono.data.repository.SettingsRepository
import io.github.vikie1.itono.data.service.SettingsService
import kotlin.getValue

interface AppContainer {
    val settingsRepository: SettingsRepository
}

class ItonoAppContainer(private val context: Context): AppContainer {
    override val settingsRepository: SettingsRepository by lazy {
        SettingsService(SettingsDao(context.settingsDataStore))
    }
}

private val Context.settingsDataStore: DataStore<Preferences> by preferencesDataStore(
    name = SETTINGS_PREFERENCE_NAME
)