package com.example.notestaskapplication.ui.components

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.material3.Icon
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CommonDialog(
    show: Boolean,
    title: String? = null,
    message: String? = null,
    icon: ImageVector? = null,
    positiveButtonText: String = "OK",
    onPositiveClick: () -> Unit,
    negativeButtonText: String? = null,
    onNegativeClick: (() -> Unit)? = null,
    cancelable: Boolean = true,
    clickOutsideToDismiss: Boolean = true,
    onDismiss: () -> Unit = {},
    customContent: (@Composable () -> Unit)? = null
) {
    if (!show) return

    AlertDialog(
        onDismissRequest = {
            if (clickOutsideToDismiss && cancelable) onDismiss()
        },
        icon = {
            icon?.let {
                Icon(imageVector = it, contentDescription = null)
            }
        },
        title = {
            title?.let { Text(text = it) }
        },
        text = {
            Column(modifier = Modifier.padding(top = 4.dp)) {
                message?.let { Text(text = it) }
                customContent?.invoke()
            }
        },

        confirmButton = {
            TextButton(onClick = onPositiveClick) {
                Text(text = positiveButtonText)
            }
        },
        dismissButton = {
            if (negativeButtonText != null && onNegativeClick != null) {
                TextButton(onClick = onNegativeClick) {
                    Text(text = negativeButtonText)
                }
            }
        }
    )
}
