package com.qazaqtour.app.feature.lists

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.qazaqtour.app.core.data.local.ListWithCount
import com.qazaqtour.app.core.data.repository.TrailRepository
import com.qazaqtour.app.core.domain.model.Trail
import com.qazaqtour.app.core.domain.repository.ListsRepository
import com.qazaqtour.app.core.domain.util.ListNameValidationResult
import com.qazaqtour.app.core.domain.util.ListNameValidator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class TrailListItem(
    val trailId: String,
    val trail: Trail?
)

data class TrailListDetailUiState(
    val list: ListWithCount? = null,
    val items: List<TrailListItem> = emptyList(),
    val isLoading: Boolean = true,
    val isDeleted: Boolean = false,
    val showRenameDialog: Boolean = false,
    val showDeleteDialog: Boolean = false,
    val renameInput: String = "",
    val renameValidation: ListNameValidationResult = ListNameValidationResult.Valid
)

class TrailListDetailViewModel(
    val listId: String,
    private val listsRepository: ListsRepository,
    private val trailRepository: TrailRepository,
    private val saved: SavedStateHandle = SavedStateHandle()
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        TrailListDetailUiState(
            showRenameDialog = saved.get<String>("rename") != null,
            renameInput = saved["rename"] ?: ""
        )
    )
    val uiState: StateFlow<TrailListDetailUiState> = _uiState.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            combine(
                listsRepository.lists(),
                listsRepository.listTrailIds(listId),
                trailRepository.allTrails
            ) { lists, trailIds, allTrails ->
                val currentList = lists.find { it.id == listId }
                val trailMap = allTrails.associateBy { it.id }
                val items = trailIds.map { id ->
                    TrailListItem(
                        trailId = id,
                        trail = trailMap[id]
                    )
                }
                Triple(currentList, items, lists)
            }.collect { (currentList, items, _) ->
                if (currentList == null && !_uiState.value.isLoading) {
                    _uiState.update { it.copy(isDeleted = true, isLoading = false) }
                } else {
                    _uiState.update {
                        it.copy(
                            list = currentList,
                            items = items,
                            isLoading = false
                        )
                    }
                }
            }
        }
    }

    fun openRenameDialog() {
        val currentName = _uiState.value.list?.name.orEmpty()
        saved["rename"] = currentName
        _uiState.update {
            it.copy(
                showRenameDialog = true,
                renameInput = currentName,
                renameValidation = ListNameValidationResult.Valid
            )
        }
    }

    fun closeRenameDialog() {
        saved.remove<String>("rename")
        _uiState.update { it.copy(showRenameDialog = false) }
    }

    fun onRenameInputChanged(newName: String) {
        saved["rename"] = newName
        _uiState.update { it.copy(renameInput = newName, renameValidation = ListNameValidationResult.Valid) }
    }

    fun saveRename() {
        val newName = _uiState.value.renameInput.trim()
        viewModelScope.launch {
            val existingNames = listsRepository.lists().first()
                .filterNot { it.id == listId }
                .map { it.name }
            val validation = ListNameValidator.validate(newName, existingNames)
            if (validation != ListNameValidationResult.Valid) {
                _uiState.update { it.copy(renameValidation = validation) }
                return@launch
            }
            listsRepository.rename(listId, newName)
            saved.remove<String>("rename")
            _uiState.update { it.copy(showRenameDialog = false) }
        }
    }

    fun openDeleteDialog() {
        _uiState.update { it.copy(showDeleteDialog = true) }
    }

    fun closeDeleteDialog() {
        _uiState.update { it.copy(showDeleteDialog = false) }
    }

    fun confirmDelete(onDeleted: () -> Unit) {
        viewModelScope.launch {
            listsRepository.delete(listId)
            _uiState.update { it.copy(showDeleteDialog = false, isDeleted = true) }
            onDeleted()
        }
    }

    fun removeTrail(trailId: String) {
        viewModelScope.launch {
            listsRepository.removeTrail(listId, trailId)
        }
    }
}
