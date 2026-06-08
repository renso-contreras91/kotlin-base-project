package com.pe.common.ui.uimodel

import android.os.Parcelable
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.runtime.Stable
import kotlinx.parcelize.Parcelize

@Stable
@Parcelize
data class ActionItem(
    val id: Int,
    @field:StringRes val titleResId: Int,
    @field:StringRes val descriptionResId: Int,
    @field:DrawableRes val drawableResId: Int,
    val isSelected: Boolean
) : Parcelable {
    companion object {
        fun createActionItem(
            id: Int = -1,
            titleResId: Int = 0,
            descriptionResId: Int = 0,
            drawableResId: Int = 0,
            isSelected: Boolean = false
        ): ActionItem {
            return ActionItem(
                id = id,
                titleResId = titleResId,
                descriptionResId = descriptionResId,
                drawableResId = drawableResId,
                isSelected = isSelected
            )
        }
    }
}