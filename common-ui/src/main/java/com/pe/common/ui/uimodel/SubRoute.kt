package com.pe.common.ui.uimodel

import androidx.annotation.StringRes
import com.pe.common.destination.AppRoute

data class SubRoute(
    @field:StringRes val titleId: Int,
    val destination: AppRoute
) {
    companion object {
        fun createHomeSubRoute(): List<SubRoute> = emptyList()
    }
}
