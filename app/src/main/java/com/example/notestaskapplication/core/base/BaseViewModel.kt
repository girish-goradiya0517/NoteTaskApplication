package com.example.notestaskapplication.core.base

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.basicprojectsetup.core.ui.BaseUiState
import com.example.crudoperationtask.core.ui.UiError
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

abstract class BaseViewModel : ViewModel() {

    protected val _baseState = MutableStateFlow(BaseUiState())
    val baseState = _baseState.asStateFlow()

    protected fun safeLaunch(
        isLoading: Boolean = true,
        dispatcher: CoroutineDispatcher = Dispatchers.Default,
        block: suspend () -> Unit,
    ) = viewModelScope.launch(dispatcher) {
        if (isLoading) showLoading()
        try {
            block()
        } catch (e: Exception) {
            showError(title = "Error", msg = e.message ?: "Error")
        } finally {
            hideLoading()
        }
    }

    protected fun showLoading() {
        _baseState.update { it.copy(isLoading = true) }
    }

    protected fun hideLoading() {
        _baseState.update { it.copy(isLoading = false) }
    }

    protected fun showUiMessage(msg: String) {
        _baseState.update { it.copy(uiMessage = msg) }
    }

    protected fun showEmptyState() {
        _baseState.update { it.copy(showEmptyState = true) }
    }

    protected fun hideEmptyState() {
        _baseState.update { it.copy(showEmptyState = false) }
    }


    fun hideUiMessage() {
        _baseState.update { it.copy(uiMessage = null) }
    }

    protected fun showError(title: String, msg: String) {
        _baseState.update { it.copy(uiError = UiError(title = title, message = msg)) }
    }

    fun dismissError() {
        _baseState.update { it.copy(uiError = null) }
    }

    fun clearState() {
        _baseState.update { BaseUiState() }
    }
}
