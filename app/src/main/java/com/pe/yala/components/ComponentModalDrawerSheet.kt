package com.pe.yala.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.navigation.NavDestination
import androidx.navigation.NavHostController
import com.pe.common.destination.Home
import com.pe.common.ui.enums.DrawerAction
import com.pe.common.ui.ext.matches
import com.pe.common.ui.ext.navigateTo
import com.pe.common.ui.ext.nunitoFamily
import com.pe.common.ui.theme.Dimens
import com.pe.common.ui.theme.TextSize
import com.pe.common.ui.uimodel.DrawerItem
import com.pe.common.utils.DeviceUtils

@Composable
fun ComponentModalDrawerSheet(
    modifier: Modifier = Modifier,
    navController: NavHostController,
    currentDestination: NavDestination?,
    enabled: Boolean,
    drawerItems: List<DrawerItem>,
    onClickDrawerItem: (DrawerItem) -> Unit
) {
    val itemColors = NavigationDrawerItemDefaults.colors(
        selectedContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
        unselectedContainerColor = Color.Transparent,
        selectedTextColor = MaterialTheme.colorScheme.primary,
        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
        selectedIconColor = MaterialTheme.colorScheme.primary,
        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant
    )
    ModalDrawerSheet(
        modifier = modifier.width(width = Dimens.Component.drawerWidth),
        drawerTonalElevation = Dimens.Spacing.xs
    ) {
        ComponentDrawerHeader()
        Column(modifier = Modifier.weight(weight = 1f)) {
            drawerItems.forEach { drawerItem ->
                val itemDestination = drawerItem.destination
                val isSelected = itemDestination != null &&
                        currentDestination.matches(appRoute = itemDestination)
                NavigationDrawerItem(
                    modifier = Modifier.padding(paddingValues = NavigationDrawerItemDefaults.ItemPadding),
                    selected = isSelected,
                    label = {
                        Text(text = stringResource(id = drawerItem.titleId))
                    },
                    icon = {
                        Icon(
                            modifier = Modifier.height(height = Dimens.Spacing.xl),
                            painter = painterResource(id = drawerItem.icon),
                            contentDescription = null
                        )
                    },
                    onClick = {
                        when {
                            drawerItem.action != null -> {
                                if (enabled) onClickDrawerItem(drawerItem)
                            }
                            itemDestination != null -> {
                                if (!isSelected) {
                                    navController.navigateTo(appRoute = itemDestination) {
                                        if (itemDestination is Home) {
                                            popUpTo<Home> { inclusive = true }
                                        }
                                        launchSingleTop = true
                                    }
                                }
                                if (enabled) onClickDrawerItem(drawerItem)
                            }
                            else -> {
                                if (enabled) onClickDrawerItem(drawerItem)
                            }
                        }
                    },
                    colors = itemColors
                )
            }
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(all = Dimens.Spacing.xl),
            contentAlignment = Alignment.BottomEnd
        ) {
            Text(
                text = "v${DeviceUtils.getVersionName()}",
                style = TextStyle(
                    fontSize = TextSize.bodyMedium,
                    fontFamily = nunitoFamily,
                    fontWeight = FontWeight.Normal,
                    textAlign = TextAlign.Center
                )
            )
        }
    }
}
