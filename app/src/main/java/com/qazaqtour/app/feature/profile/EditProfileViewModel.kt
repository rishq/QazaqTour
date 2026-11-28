package com.qazaqtour.app.feature.profile

import androidx.lifecycle.SavedStateHandle
import kotlinx.coroutines.CancellationException
import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.qazaqtour.app.core.domain.model.Difficulty
import com.qazaqtour.app.core.domain.model.ProfileData
import com.qazaqtour.app.core.domain.repository.ProfileRepository
import com.qazaqtour.app.core.domain.util.ImageProcessor
import com.qazaqtour.app.core.domain.util.ProfileValidator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class EditProfileUiState(
    val initialProfile: ProfileData? = null,
    val displayName: String = "",
    val city: String = "",
    val bio: String = "",
    val fitnessLevel: Difficulty = Difficulty.MODERATE,
    val avatarFile: String? = null,
    val pendingAvatarUri: Uri? = null,
    val avatarRemoved: Boolean = false,
    val isSaving: Boolean = false,
    val saveSuccess: Boolean = false,
    val saveError: Boolean = false
) {
    val isDirty: Boolean
        get() = initialProfile != null && (
            displayName != initialProfile.displayName ||
                city != initialProfile.city ||
                bio != initialProfile.bio ||
                fitnessLevel != initialProfile.fitnessLevel ||
                pendingAvatarUri != null ||
                avatarRemoved
            )

    val validationResult = ProfileValidator.validate(displayName, bio, city)
    val isValid: Boolean get() = validationResult == com.qazaqtour.app.core.domain.util.ProfileValidationResult.Valid
    val canSave: Boolean get() = isDirty && isValid && !isSaving
}

class EditProfileViewModel(
    private val profileRepository: ProfileRepository,
    private val saved: SavedStateHandle = SavedStateHandle()
) : ViewModel() {

    private val _uiState = MutableStateFlow(EditProfileUiState())
    val uiState: StateFlow<EditProfileUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val initial = profileRepository.profile.firstOrNull() ?: ProfileData()
            _uiState.update {
                it.copy(
                    initialProfile = initial,
                    // unsaved edits from before process death win over the stored profile
                    displayName = saved["name"] ?: initial.displayName,
                    city = saved["city"] ?: initial.city,
                    bio = saved["bio"] ?: initial.bio,
                    fitnessLevel = initial.fitnessLevel,
                    avatarFile = initial.avatarFile
                )
            }
        }
    }

    fun onNameChange(name: String) {
        saved["name"] = name
        _uiState.update { it.copy(displayName = name) }
    }

    fun onCityChange(city: String) {
        saved["city"] = city
        _uiState.update { it.copy(city = city) }
    }

    fun onBioChange(bio: String) {
        saved["bio"] = bio
        _uiState.update { it.copy(bio = bio) }
    }

    fun onFitnessLevelChange(level: Difficulty) {
        _uiState.update { it.copy(fitnessLevel = level) }
    }

    fun onAvatarPicked(uri: Uri) {
        _uiState.update { it.copy(pendingAvatarUri = uri, avatarRemoved = false) }
    }

    fun onErrorShown() {
        _uiState.update { it.copy(saveError = false) }
    }

    fun onAvatarRemoved() {
        _uiState.update { it.copy(pendingAvatarUri = null, avatarRemoved = true) }
    }

    fun save(context: Context) {
        val state = _uiState.value
        if (!state.canSave || state.isSaving) return
        // Set before launching so a second tap sees it.
        _uiState.update { it.copy(isSaving = true) }

        viewModelScope.launch {
          try {
            if (state.pendingAvatarUri != null) {
                val processedFile = ImageProcessor.processAvatar(context, state.pendingAvatarUri)
                if (processedFile == null) {
                    _uiState.update { it.copy(isSaving = false, saveError = true) }
                    return@launch
                }
                profileRepository.setAvatar(processedFile)
            } else if (state.avatarRemoved) {
                profileRepository.removeAvatar()
            }

            profileRepository.updateProfile(
                displayName = state.displayName.trim(),
                bio = state.bio.trim(),
                city = state.city.trim(),
                fitnessLevel = state.fitnessLevel
            )

            _uiState.update { it.copy(isSaving = false, saveSuccess = true) }
          } catch (e: CancellationException) {
              throw e
          } catch (_: Exception) {
              _uiState.update { it.copy(isSaving = false, saveError = true) }
          }
        }
    }
}
