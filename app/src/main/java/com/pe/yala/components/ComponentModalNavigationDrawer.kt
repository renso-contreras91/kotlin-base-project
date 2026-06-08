package com.pe.yala.components

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.exclude
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.pe.common.ui.R
import com.pe.common.ui.components.ComponentSnackbarHost
import com.pe.common.ui.components.ComponentTopAppBar
import com.pe.common.ui.components.isPreviewMode
import com.pe.common.ui.components.rememberCurrentDestination
import com.pe.common.ui.components.show
import com.pe.common.ui.enums.DrawerAction
import com.pe.common.ui.enums.SnackbarEnum
import com.pe.common.ui.ext.asString
import com.pe.common.ui.ext.getPermissionsNotifications
import com.pe.common.ui.ext.matches
import com.pe.common.ui.theme.Dimens
import com.pe.common.ui.uimodel.DrawerItem
import com.pe.common.ui.uimodel.UiText
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComponentModalNavigationDrawer(
    navController: NavHostController,
    drawerState: DrawerState,
    drawerItems: List<DrawerItem>,
    closeSession: () -> Unit,
    goBack: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val snackBarHostState = remember { SnackbarHostState() }
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = rememberCurrentDestination(navController = navController)
    val title = resolveTitleFor(
        drawerItems = drawerItems,
        currentDestination = currentDestination
    )
    val usesDrawer = remember(key1 = currentDestination, key2 = drawerItems) {
        drawerItems.any { item ->
            item.destination?.let { currentDestination.matches(appRoute = it) } == true
        }
    }
    val onBackClick = resolveOnBackClick(
        usesDrawer = usesDrawer,
        drawerState = drawerState,
        navController = navController,
        scope = scope
    )
    if (!isPreviewMode) {
        LaunchedEffect(key1 = usesDrawer) {
            if (!usesDrawer && drawerState.isOpen) {
                drawerState.snapTo(targetValue = DrawerValue.Closed)
            }
        }
    }

    val requestPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (!isGranted) {
            scope.launch {
                snackBarHostState.show(
                    message = UiText.StringResource(R.string.txt_permission_denied)
                        .asString(context = context),
                    snackbarEnum = SnackbarEnum.ERROR
                )
            }
        }
    }
    if (!isPreviewMode) {
        LaunchedEffect(key1 = Unit) {
            val permissions = getPermissionsNotifications()
            if (permissions.isNotEmpty()) {
                requestPermissionLauncher.launch(permissions.first())
            }
        }
    }

    ModalNavigationDrawer(
        modifier = Modifier,
        gesturesEnabled = usesDrawer,
        drawerState = drawerState,
        drawerContent = {
            ComponentModalDrawerSheet(
                navController = navController,
                currentDestination = currentDestination,
                enabled = usesDrawer,
                drawerItems = drawerItems,
                onClickDrawerItem = { drawerItem ->
                    when (drawerItem.action) {
                        DrawerAction.EXIT -> closeSession()
                        else -> scope.launch {
                            drawerState.snapTo(targetValue = DrawerValue.Closed)
                        }
                    }
                }
            )
        }
    ) {
        Scaffold(
            containerColor = MaterialTheme.colorScheme.background,
            contentColor = MaterialTheme.colorScheme.onBackground,
            contentWindowInsets = WindowInsets.safeDrawing.exclude(insets = WindowInsets.ime),
            topBar = {
                Column {
                    ComponentTopAppBar(
                        title = title,
                        imageVector = if (usesDrawer) {
                            Icons.Default.Menu
                        } else {
                            Icons.AutoMirrored.Filled.ArrowBack
                        },
                        onClick = onBackClick
                    )
                }
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(
                        top = innerPadding.calculateTopPadding(),
                        bottom = innerPadding.calculateBottomPadding()
                    )
            ) {
                NavigationScaffoldHost(
                    navController = navController,
                    drawerState = drawerState,
                    onShowSnackBarMessage = { message, snackbarEnum ->
                        scope.launch {
                            snackBarHostState.show(
                                message = message.asString(context = context),
                                snackbarEnum = snackbarEnum
                            )
                        }
                    },
                    onCloseSession = closeSession,
                    onNavigateBack = goBack
                )
                ComponentSnackbarHost(
                    hostState = snackBarHostState,
                    modifier = Modifier
                        .align(alignment = Alignment.TopCenter)
                        .fillMaxWidth()
                        .padding(top = Dimens.Spacing.sm)
                )
            }
        }
    }
}
