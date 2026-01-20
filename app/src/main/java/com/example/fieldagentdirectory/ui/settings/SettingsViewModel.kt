package com.example.fieldagentdirectory.ui.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fieldagentdirectory.data.local.AppPreferences
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val preferences: AppPreferences
) : ViewModel() {

    val isOfflineMode = preferences.isOfflineMode
    val isAutoRefresh = preferences.isAutoRefresh

    fun toggleOfflineMode(enabled: Boolean) {
        viewModelScope.launch { preferences.setOfflineMode(enabled) }
    }

    fun toggleAutoRefresh(enabled: Boolean) {
        viewModelScope.launch { preferences.setAutoRefresh(enabled) }
    }
}