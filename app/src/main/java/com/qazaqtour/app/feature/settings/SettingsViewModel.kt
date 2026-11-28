package com.qazaqtour.app.feature.settings

import android.net.Uri
import androidx.annotation.StringRes
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.qazaqtour.app.R
import com.qazaqtour.app.core.domain.util.UnitSystem
import com.qazaqtour.app.core.domain.repository.SettingsRepository
import com.qazaqtour.app.core.domain.util.AppLanguage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(
    private val settingsRepository: SettingsRepository
) : ViewModel() {

    val language: StateFlow<String> = settingsRepository.language
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "system")

    val unitSystem: StateFlow<UnitSystem> = settingsRepository.unitSystem
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), UnitSystem.METRIC)

    val themeMode: StateFlow<String> = settingsRepository.themeMode
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "system")

    private val _isExporting = MutableStateFlow(false)
    val isExporting: StateFlow<Boolean> = _isExporting.asStateFlow()

    private val _exportResultRes = MutableStateFlow<Int?>(null)
    @StringRes
    val exportResultRes: StateFlow<Int?> = _exportResultRes.asStateFlow()

    private val _isDeleting = MutableStateFlow(false)
    val isDeleting: StateFlow<Boolean> = _isDeleting.asStateFlow()

    fun setLanguage(lang: String) {
        viewModelScope.launch {
            settingsRepository.setLanguage(lang)
            AppLanguage.apply(lang)
        }
    }

    fun setUnitSystem(unit: UnitSystem) {
        viewModelScope.launch {
            settingsRepository.setUnitSystem(unit)
        }
    }

    fun setThemeMode(mode: String) {
        viewModelScope.launch {
            settingsRepository.setThemeMode(mode)
        }
    }

    fun exportData(uri: Uri) {
        viewModelScope.launch {
            _isExporting.value = true
            val success = settingsRepository.exportAllData(uri)
            _exportResultRes.value = if (success) {
                R.string.settings_export_success
            } else {
                R.string.settings_export_error
            }
            _isExporting.value = false
        }
    }

    fun clearExportResult() {
        _exportResultRes.value = null
    }

    fun deleteAllData(onDeleted: () -> Unit) {
        viewModelScope.launch {
            _isDeleting.value = true
            val deleted = runCatching { settingsRepository.deleteAllUserData() }.isSuccess
            _isDeleting.value = false
            if (deleted) onDeleted() else _exportResultRes.value = R.string.common_error
        }
    }
}
