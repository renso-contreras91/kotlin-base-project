package com.pe.common.ui.uimodel

import com.pe.common.EMPTY_STRING
import com.pe.common.ui.enums.SnackbarEnum

sealed interface GlobalUiEvent {

    data class ShowSnackbar(
        val message: UiText = UiText.DynamicString(value = EMPTY_STRING),
        val type: SnackbarEnum
    ) : GlobalUiEvent

    data class ShowDialog(
        val title: UiText = UiText.DynamicString(value = EMPTY_STRING),
        val message: UiText = UiText.DynamicString(value = EMPTY_STRING)
    ) : GlobalUiEvent

    data object NavigateBack : GlobalUiEvent

    data object NavigateToSignIn : GlobalUiEvent

    data object NavigateToHome : GlobalUiEvent
}