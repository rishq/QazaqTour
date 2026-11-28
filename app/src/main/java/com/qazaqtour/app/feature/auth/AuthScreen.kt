package com.qazaqtour.app.feature.auth

import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.heightIn
import kotlinx.coroutines.Job
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.qazaqtour.app.core.data.local.UserPreferencesDataStore
import com.qazaqtour.app.core.domain.model.Difficulty
import com.qazaqtour.app.core.domain.repository.ProfileRepository
import com.qazaqtour.app.core.ui.theme.MountainGreenPrimary
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

import androidx.compose.ui.res.stringResource
import com.qazaqtour.app.R
import com.qazaqtour.app.core.ui.model.labelRes

data class AuthUiState(
    val userName: String = "",
    val fitnessLevel: Difficulty = Difficulty.MODERATE,
    val isCompleted: Boolean = false
)

class AuthViewModel(
    private val userPreferencesDataStore: UserPreferencesDataStore,
    private val profileRepository: ProfileRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    fun onNameChanged(name: String) {
        _uiState.update { it.copy(userName = name) }
    }

    fun onFitnessLevelChanged(level: Difficulty) {
        _uiState.update { it.copy(fitnessLevel = level) }
    }

    private var submitJob: Job? = null

    fun continueAsGuest(onSuccess: () -> Unit) {
        if (submitJob != null) return
        submitJob = viewModelScope.launch {
            userPreferencesDataStore.saveUserProfile(
                userName = _uiState.value.userName.trim(),
                fitnessLevel = _uiState.value.fitnessLevel.name,
                isGuest = true
            )
            val currentProfile = profileRepository.getProfileSnapshot()
            profileRepository.updateProfile(
                displayName = _uiState.value.userName.trim(),
                bio = currentProfile.bio,
                city = currentProfile.city,
                fitnessLevel = _uiState.value.fitnessLevel
            )
            _uiState.update { it.copy(isCompleted = true) }
            onSuccess()
        }
    }
}

@Composable
fun AuthScreen(
    viewModel: AuthViewModel,
    onNavigateToMain: () -> Unit,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .safeDrawingPadding()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "QazaqTour",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = MountainGreenPrimary
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = stringResource(R.string.auth_desc),
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(36.dp))

        // The name is optional, but when given it follows the Edit Profile rule.
        val nameLength = state.userName.trim().length
        val nameValid = nameLength == 0 || nameLength in 2..40

        OutlinedTextField(
            value = state.userName,
            isError = !nameValid,
            supportingText = if (nameValid) null else {
                { Text(stringResource(R.string.profile_validation_name_length)) }
            },
            onValueChange = viewModel::onNameChanged,
            label = { Text(stringResource(R.string.auth_name_hint)) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = stringResource(R.string.auth_fitness_level),
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Difficulty.entries.forEach { diff ->
                FilterChip(
                    selected = state.fitnessLevel == diff,
                    onClick = { viewModel.onFitnessLevelChanged(diff) },
                    label = { Text(stringResource(diff.labelRes)) }
                )
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        Button(
            onClick = { viewModel.continueAsGuest(onNavigateToMain) },
            enabled = nameValid,
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 52.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = MountainGreenPrimary)
        ) {
            Text(
                text = stringResource(R.string.auth_guest_btn),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
