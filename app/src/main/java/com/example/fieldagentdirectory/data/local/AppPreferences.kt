package com.example.fieldagentdirectory.data.local

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore by preferencesDataStore(name = "agent_settings")

@Singleton
class AppPreferences @Inject constructor(@ApplicationContext private val context: Context) {

    private val OFFLINE_MODE_KEY = booleanPreferencesKey("offline_mode")
    private val AUTO_REFRESH_KEY = booleanPreferencesKey("auto_refresh")

    val isOfflineMode: Flow<Boolean> = context.dataStore.data.map { it[OFFLINE_MODE_KEY] ?: false }
    val isAutoRefresh: Flow<Boolean> = context.dataStore.data.map { it[AUTO_REFRESH_KEY] ?: true }

    suspend fun setOfflineMode(enabled: Boolean) {
        context.dataStore.edit { it[OFFLINE_MODE_KEY] = enabled }
    }

    suspend fun setAutoRefresh(enabled: Boolean) {
        context.dataStore.edit { it[AUTO_REFRESH_KEY] = enabled }
    }
}