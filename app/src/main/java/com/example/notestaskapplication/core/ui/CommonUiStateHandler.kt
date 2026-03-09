package com.example.crudoperationtask.core.ui

import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.example.basicprojectsetup.core.ui.BaseUiState
import com.example.notestaskapplication.core.base.BaseViewModel
import com.example.notestaskapplication.ui.components.CommonDialog
import com.example.notestaskapplication.ui.components.CommonFullScreenLoader

@Composable
fun CommonUiStateHandler(
    viewModel: BaseViewModel,
    baseState: BaseUiState,
    onDismissError: () -> Unit = {},
    content: @Composable () -> Unit = {},
) {

    val c = LocalContext.current
    Box(Modifier.fillMaxSize()) {

        LaunchedEffect(baseState.uiMessage) {
            baseState.uiMessage?.let {
                Toast.makeText(c, it, Toast.LENGTH_SHORT).show()
                viewModel.hideUiMessage()
            }
        }

        content()

        CommonFullScreenLoader(isVisible = baseState.isLoading)

        baseState.uiError?.let {
            CommonDialog(
                show = true,
                title = it.title,
                message = it.message,
                onPositiveClick = onDismissError,
                cancelable = true,
            )
        }
    }
}
