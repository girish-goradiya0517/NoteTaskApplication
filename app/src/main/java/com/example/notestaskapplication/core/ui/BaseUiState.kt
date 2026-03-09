package com.example.basicprojectsetup.core.ui

import com.example.crudoperationtask.core.ui.UiError


data class BaseUiState(
    val isLoading: Boolean = false,
    val uiError: UiError? = null,
    val apiError: String? = null,
    val showEmptyState: Boolean = false,
    val uiMessage: String? = null
)
