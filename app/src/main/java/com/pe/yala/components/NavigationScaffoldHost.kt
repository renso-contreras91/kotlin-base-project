package com.pe.yala.components

import androidx.compose.material3.DrawerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.pe.common.destination.Home
import com.pe.common.ui.enums.SnackbarEnum
import com.pe.common.ui.uimodel.UiText
import com.pe.home.HomeScreen

@Composable
fun NavigationScaffoldHost(
    modifier: Modifier = Modifier,
    navController: NavHostController,
    drawerState: DrawerState,
    onShowSnackBarMessage: (UiText, SnackbarEnum) -> Unit,
    onCloseSession: () -> Unit,
    onNavigateBack: () -> Unit
) {
    NavHost(
        navController = navController,
        startDestination = Home
    ) {
        composable<Home> {
            HomeScreen(modifier = modifier)
        }
    }
}
