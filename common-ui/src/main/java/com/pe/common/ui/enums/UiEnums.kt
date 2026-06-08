package com.pe.common.ui.enums

import com.pe.common.enums.SystemThemeEnum
import com.pe.common.ui.R
import com.pe.common.ui.uimodel.ActionItem
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList

enum class SystemTheme(
    val id: Int,
    val descriptionResId: Int
) {
    AUTOMATIC(id = SystemThemeEnum.AUTOMATIC.id, descriptionResId = R.string.txt_device_settings),
    LIGHT(id = SystemThemeEnum.LIGHT.id, descriptionResId = R.string.txt_light_mode),
    DARK(id = SystemThemeEnum.DARK.id, descriptionResId = R.string.txt_dark_mode);

    companion object {
        fun isDarkTheme(
            code: Int?
        ): Boolean? {
            val codeValidated = entries.firstOrNull { systemTheme ->
                systemTheme.id == code
            } ?: AUTOMATIC
            return when (codeValidated) {
                AUTOMATIC -> null
                LIGHT -> false
                DARK -> true
            }
        }

        fun getSystemThemes(
            id: Int? = null
        ): ImmutableList<ActionItem> {
            return entries.map { systemTheme ->
                ActionItem.createActionItem(
                    id = systemTheme.id,
                    descriptionResId = systemTheme.descriptionResId,
                    isSelected = systemTheme.id == id
                )
            }.toImmutableList()
        }
    }
}

enum class SnackbarEnum {
    SUCCESS,
    ERROR,
    INFORMATIVE
}

enum class InputTypeEnum {
    ALL,
    PASSWORD,
    DROPDOWN,
    CODE
}

enum class DrawerAction {
    EXIT
}