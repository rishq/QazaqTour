package com.qazaqtour.app.core.ui.state

/**
 * Generic UI state container for asynchronous operations in QazaqTour.
 * Guarantees explicit handling of loading, offline/network errors, and empty datasets.
 */
sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data object Empty : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String, val isOffline: Boolean = false) : UiState<Nothing>
}
