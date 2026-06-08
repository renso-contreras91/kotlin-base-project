package com.pe.common.ui.uimodel

import androidx.compose.runtime.Stable

@Stable
data class UpdateAppUiState(
    val title: String,
    val message: String,
    val required: Boolean,
    val isBanner: Boolean,
    val eventId: Long = System.currentTimeMillis()
)