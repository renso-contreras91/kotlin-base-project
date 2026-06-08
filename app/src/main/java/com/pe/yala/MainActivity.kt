package com.pe.yala

import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.pe.authentication.AuthScreen
import com.pe.common.destination.AppDestination
import com.pe.common.ui.components.LocalDarkTheme
import com.pe.common.ui.components.isPreviewMode
import com.pe.common.ui.theme.YalaTheme
import com.pe.data.network.session.SessionManager
import com.pe.yala.dashboard.DashboardScreen
import com.pe.yala.dashboard.DashboardViewModel
import com.pe.yala.launcher.LauncherScreen
import com.pe.yala.launcher.viewModel.LauncherViewModel
import com.pe.yala.notifications.NotificationDestination
import com.pe.yala.notifications.YalaMessagingService
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var sessionManager: SessionManager

    private val launcherViewModel: LauncherViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        handleNotificationIntent(intent = intent)
        setContent {
            val isDarkMode by launcherViewModel.isDarkMode.collectAsStateWithLifecycle()
            val navController = rememberNavController()
            YalaTheme(darkTheme = isDarkMode ?: isSystemInDarkTheme()) {
                CompositionLocalProvider(value = LocalDarkTheme provides (isDarkMode ?: isSystemInDarkTheme())) {
                    if (!isPreviewMode) {
                        LaunchedEffect(key1 = Unit) {
                            sessionManager.sessionExpired.collect {
                                val currentRoute = navController.currentBackStackEntry
                                    ?.destination
                                    ?.route
                                if (currentRoute != AppDestination.Auth::class.qualifiedName) {
                                    navController.navigate(route = AppDestination.Auth) {
                                        popUpTo(id = navController.graph.startDestinationId) {
                                            inclusive = true
                                        }
                                        launchSingleTop = true
                                    }
                                }
                            }
                        }
                    }
                    Surface(
                        modifier = Modifier.fillMaxSize(),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        Box(modifier = Modifier.fillMaxSize()) {
                            NavHost(
                                navController = navController,
                                startDestination = AppDestination.Launcher
                            ) {
                                launcherGraph(
                                    navController = navController,
                                    launcherViewModel = launcherViewModel
                                )
                                authGraph(
                                    navController = navController
                                )
                                dashboardGraph(
                                    navController = navController,
                                    launcherViewModel = launcherViewModel
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        handleNotificationIntent(intent = intent)
    }

    fun NavGraphBuilder.launcherGraph(
        navController: NavHostController,
        launcherViewModel: LauncherViewModel
    ) {
        composable<AppDestination.Launcher> { _ ->
            LauncherScreen(
                launcherViewModel = launcherViewModel,
                navigateAuth = {
                    navController.navigate(route = AppDestination.Auth) {
                        popUpTo(navController.graph.startDestinationId) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                },
                navigateDashboard = {
                    navController.navigate(route = AppDestination.Dashboard) {
                        popUpTo(navController.graph.startDestinationId) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }
    }

    fun NavGraphBuilder.authGraph(
        navController: NavHostController
    ) {
        composable<AppDestination.Auth> { _ ->
            AuthScreen(
                navigateAuth = { finish() },
                navigateDashboard = {
                    navController.navigate(route = AppDestination.Dashboard) {
                        popUpTo(navController.graph.startDestinationId) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }
    }

    fun NavGraphBuilder.dashboardGraph(
        navController: NavHostController,
        launcherViewModel: LauncherViewModel
    ) {
        composable<AppDestination.Dashboard> { navBackStackEntry ->
            val dashboardViewModel: DashboardViewModel = hiltViewModel(viewModelStoreOwner = navBackStackEntry)
            DashboardScreen(
                dashboardViewModel = dashboardViewModel,
                launcherViewModel = launcherViewModel,
                closeSession = {
                    launcherViewModel.logOut()
                    navController.navigate(route = AppDestination.Auth) {
                        popUpTo(navController.graph.startDestinationId) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                },
                goBack = {
                    finish()
                }
            )
        }
    }

    private fun handleNotificationIntent(
        intent: Intent
    ) {
        val destination = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra(
                YalaMessagingService.EXTRA_NOTIFICATION_DESTINATION,
                NotificationDestination::class.java
            )
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra(YalaMessagingService.EXTRA_NOTIFICATION_DESTINATION)
        }
        destination?.let {
            launcherViewModel.setPendingNotificationDestination(destination = it)
        }
    }
}