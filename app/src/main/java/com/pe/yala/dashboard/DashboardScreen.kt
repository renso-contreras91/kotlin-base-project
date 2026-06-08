package com.pe.yala.dashboard

import androidx.activity.compose.BackHandler
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.platform.LocalFocusManager
import androidx.navigation.compose.rememberNavController
import com.pe.common.destination.Home
import com.pe.common.ui.components.isPreviewMode
import com.pe.common.ui.uimodel.DrawerItem
import com.pe.yala.components.ComponentModalNavigationDrawer
import com.pe.yala.launcher.viewModel.LauncherViewModel
import com.pe.yala.notifications.NotificationDestination
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch

@Composable
fun DashboardScreen(
    dashboardViewModel: DashboardViewModel,
    launcherViewModel: LauncherViewModel,
    closeSession: () -> Unit,
    goBack: () -> Unit
) {
    val navController = rememberNavController()
    val focusManager = LocalFocusManager.current
    val scope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val drawerItems = remember { DrawerItem.createDrawerItems() }

    if (!isPreviewMode) {
        LaunchedEffect(key1 = drawerState) {
            snapshotFlow { drawerState.isOpen }
                .distinctUntilChanged()
                .collect { isOpen ->
                    if (isOpen) focusManager.clearFocus()
                }
        }
        LaunchedEffect(key1 = Unit) {
            launcherViewModel.pendingNotificationDestination.collect { pending ->
                if (pending != null) {
                    when (pending.destination) {
                        is NotificationDestination.Home -> navController.navigate(route = Home) {
                            popUpTo(id = navController.graph.startDestinationId) { inclusive = false }
                            launchSingleTop = true
                        }
                        else -> Unit
                    }
                    launcherViewModel.consumePendingNotificationDestination()
                }
            }
        }
    }
    BackHandler(enabled = drawerState.isOpen) {
        scope.launch { drawerState.snapTo(targetValue = DrawerValue.Closed) }
    }
    ComponentModalNavigationDrawer(
        navController = navController,
        drawerState = drawerState,
        drawerItems = drawerItems,
        closeSession = closeSession,
        goBack = goBack
    )
}
