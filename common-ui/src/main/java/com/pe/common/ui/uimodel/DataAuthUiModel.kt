package com.pe.common.ui.uimodel

import androidx.compose.runtime.Stable
import com.pe.common.model.domain.DataAuth

@Stable
class DataAuthUiModel(
    val accessToken: String,
    val refreshToken: String,
    val user: UserUiModel?
)

fun DataAuth.toUi(): DataAuthUiModel = DataAuthUiModel(
    accessToken = accessToken,
    refreshToken = refreshToken,
    user = user?.toUi()
)
