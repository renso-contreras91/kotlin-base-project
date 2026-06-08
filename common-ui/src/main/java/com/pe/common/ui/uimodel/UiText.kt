package com.pe.common.ui.uimodel

import androidx.annotation.StringRes

sealed interface UiText {

    data class DynamicString(
        val value: String
    ) : UiText

    data class StringResource(
        @param:StringRes val resId: Int,
        val args: List<Any> = emptyList()
    ) : UiText
}