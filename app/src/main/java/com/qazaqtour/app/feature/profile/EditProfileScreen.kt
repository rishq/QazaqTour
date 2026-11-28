package com.qazaqtour.app.feature.profile

import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.foundation.layout.heightIn
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Photo
import androidx.compose.material3.ripple
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.FileProvider
import coil.compose.AsyncImage
import com.qazaqtour.app.R
import com.qazaqtour.app.core.domain.model.Difficulty
import com.qazaqtour.app.core.domain.util.ProfileValidationResult
import com.qazaqtour.app.core.ui.model.labelRes
import java.io.File

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun EditProfileScreen(
    viewModel: EditProfileViewModel,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    var showDiscardDialog by rememberSaveable { mutableStateOf(false) }
    var showAvatarSheet by rememberSaveable { mutableStateOf(false) }
    var cameraPhotoUri by rememberSaveable { mutableStateOf<Uri?>(null) }

    LaunchedEffect(uiState.saveSuccess) {
        if (uiState.saveSuccess) {
            onBackClick()
        }
    }

    val errorContext = LocalContext.current
    LaunchedEffect(uiState.saveError) {
        if (uiState.saveError) {
            Toast.makeText(errorContext, R.string.common_error, Toast.LENGTH_SHORT).show()
            viewModel.onErrorShown()
        }
    }

    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            viewModel.onAvatarPicked(uri)
        }
        showAvatarSheet = false
    }

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        if (success) {
            cameraPhotoUri?.let { viewModel.onAvatarPicked(it) }
        }
        showAvatarSheet = false
    }

    BackHandler(enabled = uiState.isDirty && !uiState.isSaving) {
        showDiscardDialog = true
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(R.string.nav_profile), maxLines = 1) },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            if (uiState.isDirty && !uiState.isSaving) {
                                showDiscardDialog = true
                            } else {
                                onBackClick()
                            }
                        }
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.common_back)
                        )
                    }
                },
                actions = {
                    TextButton(
                        onClick = { viewModel.save(context) },
                        enabled = uiState.canSave
                    ) {
                        if (uiState.isSaving) {
                            CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                        } else {
                            Text(
                                text = stringResource(R.string.common_save),
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            )
        },
        modifier = modifier
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = paddingValues.calculateTopPadding())
                .consumeWindowInsets(PaddingValues(top = paddingValues.calculateTopPadding()))
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(bottom = paddingValues.calculateBottomPadding())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Avatar with camera icon (unclipped overlay badge with surface border)
            Box(
                modifier = Modifier
                    .size(104.dp)
                    // No clip here: it would cut the badge in the corner.
                    .clickable(
                        interactionSource = null,
                        indication = ripple(bounded = false, radius = 52.dp)
                    ) { showAvatarSheet = true },
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(96.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    val avatarModel: Any? = when {
                        uiState.pendingAvatarUri != null -> uiState.pendingAvatarUri
                        !uiState.avatarRemoved && uiState.avatarFile != null -> File(context.filesDir, "avatars/${uiState.avatarFile}")
                        else -> null
                    }

                    if (avatarModel != null) {
                        AsyncImage(
                            model = avatarModel,
                            contentDescription = stringResource(R.string.profile_edit_avatar_change),
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        val initial = uiState.displayName.trim().firstOrNull()?.uppercase() ?: "T"
                        Text(
                            text = initial,
                            fontSize = 36.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }

                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.primary,
                    shadowElevation = 3.dp,
                    border = BorderStroke(2.dp, MaterialTheme.colorScheme.surface),
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .size(32.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.CameraAlt,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimary,
                            modifier = Modifier.size(17.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            TextButton(onClick = { showAvatarSheet = true }, modifier = Modifier.heightIn(min = 48.dp)) {
                Text(stringResource(R.string.profile_edit_avatar_change), fontSize = 13.sp)
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Display Name field
            val nameError = uiState.validationResult == com.qazaqtour.app.core.domain.util.ProfileValidationResult.NameTooShort ||
                uiState.validationResult == com.qazaqtour.app.core.domain.util.ProfileValidationResult.NameTooLong ||
                uiState.validationResult == com.qazaqtour.app.core.domain.util.ProfileValidationResult.NameHasControlChars
            OutlinedTextField(
                value = uiState.displayName,
                onValueChange = viewModel::onNameChange,
                label = { Text(text = stringResource(R.string.profile_edit_name)) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                isError = nameError,
                supportingText = {
                    if (nameError) {
                        Text(text = stringResource(R.string.profile_validation_name_length))
                    }
                }
            )

            Spacer(modifier = Modifier.height(12.dp))

            // City field
            val cityError = uiState.validationResult == com.qazaqtour.app.core.domain.util.ProfileValidationResult.CityTooLong
            OutlinedTextField(
                value = uiState.city,
                onValueChange = viewModel::onCityChange,
                label = { Text(text = stringResource(R.string.profile_edit_city)) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                isError = cityError,
                supportingText = {
                    if (cityError) {
                        Text(text = stringResource(R.string.profile_validation_city_length))
                    }
                }
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Bio field
            val bioError = uiState.validationResult == com.qazaqtour.app.core.domain.util.ProfileValidationResult.BioTooLong
            OutlinedTextField(
                value = uiState.bio,
                onValueChange = viewModel::onBioChange,
                label = { Text(text = stringResource(R.string.profile_edit_bio)) },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3,
                maxLines = 5,
                isError = bioError,
                supportingText = {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        if (bioError) {
                            Text(text = stringResource(R.string.profile_validation_bio_length))
                        } else {
                            Spacer(modifier = Modifier.width(1.dp))
                        }
                        Text(text = "${uiState.bio.length}/200")
                    }
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Fitness Level
            Text(
                text = stringResource(R.string.profile_edit_fitness),
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp)
            )

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Difficulty.entries.forEach { level ->
                    val selected = uiState.fitnessLevel == level
                    FilterChip(
                        selected = selected,
                        onClick = { viewModel.onFitnessLevelChange(level) },
                        label = { Text(text = stringResource(level.labelRes)) },
                        leadingIcon = if (selected) {
                            { Icon(imageVector = Icons.Default.Check, contentDescription = null, modifier = Modifier.size(16.dp)) }
                        } else null
                    )
                }
            }
        }
    }

    if (showAvatarSheet) {
        ModalBottomSheet(onDismissRequest = { showAvatarSheet = false }) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 32.dp, top = 8.dp, start = 16.dp, end = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = stringResource(R.string.profile_edit_avatar_change),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            galleryLauncher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                        }
                        .padding(vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(imageVector = Icons.Default.Photo, contentDescription = null)
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(text = stringResource(R.string.profile_edit_avatar_gallery), fontSize = 16.sp)
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            val cameraDir = File(context.cacheDir, "camera").apply { mkdirs() }
                            val tempFile = File(cameraDir, "avatar_temp_${System.currentTimeMillis()}.jpg")
                            val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", tempFile)
                            cameraPhotoUri = uri
                            cameraLauncher.launch(uri)
                        }
                        .padding(vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(imageVector = Icons.Default.CameraAlt, contentDescription = null)
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(text = stringResource(R.string.profile_edit_avatar_camera), fontSize = 16.sp)
                }

                if (uiState.avatarFile != null || uiState.pendingAvatarUri != null) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                viewModel.onAvatarRemoved()
                                showAvatarSheet = false
                            }
                            .padding(vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(imageVector = Icons.Default.Delete, contentDescription = null, tint = MaterialTheme.colorScheme.error)
                        Spacer(modifier = Modifier.width(16.dp))
                        Text(
                            text = stringResource(R.string.profile_edit_avatar_delete),
                            fontSize = 16.sp,
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }
            }
        }
    }

    if (showDiscardDialog) {
        AlertDialog(
            onDismissRequest = { showDiscardDialog = false },
            title = { Text(text = stringResource(R.string.profile_edit_discard_dialog_title)) },
            text = { Text(text = stringResource(R.string.profile_edit_discard_dialog_desc)) },
            confirmButton = {
                Button(
                    onClick = {
                        showDiscardDialog = false
                        onBackClick()
                    }
                ) {
                    Text(text = stringResource(R.string.profile_edit_discard_btn))
                }
            },
            dismissButton = {
                TextButton(onClick = { showDiscardDialog = false }) {
                    Text(text = stringResource(R.string.common_cancel))
                }
            }
        )
    }
}
