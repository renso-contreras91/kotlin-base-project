package com.pe.yala.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavDestination
import com.pe.common.EMPTY_STRING
import com.pe.common.ui.ext.matches
import com.pe.common.ui.uimodel.DrawerItem

@Composable
fun resolveTitleFor(
    drawerItems: List<DrawerItem>,
    currentDestination: NavDestination?
): String {
    val titleFromDrawer = remember(key1 = currentDestination, key2 = drawerItems) {
        drawerItems.firstNotNullOfOrNull { item ->
            val itemDestination = item.destination
            if (itemDestination != null && currentDestination.matches(appRoute = itemDestination)) {
                item.titleId
            } else {
                null
            }
        }
    }
    return if (titleFromDrawer != null) stringResource(id = titleFromDrawer) else EMPTY_STRING
}
