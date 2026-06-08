package com.pe.common.ui.uimodel

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.pe.common.destination.AppRoute
import com.pe.common.destination.Home
import com.pe.common.ui.R
import com.pe.common.ui.enums.DrawerAction

data class DrawerItem(
    @field:DrawableRes val icon: Int,
    @field:StringRes val titleId: Int,
    val destination: AppRoute?,
    val action: DrawerAction?,
    val children: List<SubRoute>
) {
    companion object {
        fun createDrawerItems(): List<DrawerItem> {
            return listOf(
                DrawerItem(
                    icon = R.drawable.ic_home,
                    titleId = R.string.txt_home,
                    destination = Home,
                    action = null,
                    children = emptyList()
                ),
                DrawerItem(
                    icon = R.drawable.ic_exit,
                    titleId = R.string.txt_exit,
                    destination = null,
                    action = DrawerAction.EXIT,
                    children = emptyList()
                )
            )
        }
    }
}
