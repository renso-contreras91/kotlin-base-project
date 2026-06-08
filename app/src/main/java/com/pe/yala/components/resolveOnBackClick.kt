package com.pe.yala.components

import androidx.compose.material3.DrawerState
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun resolveOnBackClick(
    usesDrawer: Boolean,
    drawerState: DrawerState,
    navController: NavHostController,
    scope: CoroutineScope
): () -> Unit {
    if (usesDrawer) {
        return {
            scope.launch {
                drawerState.open()
            }
        }
    }
    return {
        navController.popBackStack()
    }
}
