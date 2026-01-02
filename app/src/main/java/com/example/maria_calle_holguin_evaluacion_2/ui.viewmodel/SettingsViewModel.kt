package com.example.maria_calle_holguin_evaluacion_2.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

private val Application.dataStore by preferencesDataStore(name = "settings")

class SettingsViewModel(app: Application) : AndroidViewModel(app) {
    private val keyAllowDelete = booleanPreferencesKey("allow_delete_on_home")

    val allowDeleteOnHome: Flow<Boolean> =
        app.dataStore.data.map { it[keyAllowDelete] ?: false }

    fun setAllowDelete(allow: Boolean) = viewModelScope.launch {
        getApplication<Application>().dataStore.edit { prefs ->
            prefs[keyAllowDelete] = allow
        }
    }
}
