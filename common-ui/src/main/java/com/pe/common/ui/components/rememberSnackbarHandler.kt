package com.pe.common.ui.components

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import com.pe.common.ui.enums.SnackbarEnum
import com.pe.common.ui.ext.asString
import com.pe.common.ui.uimodel.UiText
import kotlinx.coroutines.launch

@Composable
fun rememberSnackbarHandler(
    hostState: SnackbarHostState
): (UiText, SnackbarEnum) -> Unit {

    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    return remember(
        key1 = hostState,
        key2 = context
    ) {
        { message, snackbarEnum ->
            scope.launch {
                hostState.show(
                    message = message.asString(context = context),
                    snackbarEnum = snackbarEnum
                )
            }
        }
    }
}