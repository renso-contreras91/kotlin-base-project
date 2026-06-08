package com.pe.common.ui.ext

import androidx.navigation.NavHostController

fun NavHostController.setResult(
    key: String,
    value: Any
) {
    previousBackStackEntry
        ?.savedStateHandle
        ?.set(key, value)
}