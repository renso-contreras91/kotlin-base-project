package com.pe.authentication

import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import com.pe.authentication.host.NavigationAuthHost

@Composable
fun AuthScreen(
    navigateAuth: () -> Unit,
    navigateDashboard: () -> Unit
) {
    val navController = rememberNavController()
    NavigationAuthHost(
        navController = navController,
        closeActivity = navigateAuth,
        goToDashboard = navigateDashboard
    )
}
