package com.pe.authentication.host

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.pe.authentication.screen.signin.SignInScreen
import com.pe.authentication.screen.signin.SignInViewModel
import com.pe.common.destination.SignIn
import com.pe.common.ui.components.ComponentSnackbarHost
import com.pe.common.ui.components.rememberSnackbarHandler
import com.pe.common.ui.theme.Dimens

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavigationAuthHost(
    navController: NavHostController,
    closeActivity: () -> Unit,
    goToDashboard: () -> Unit
) {
    val snackBarHostState = remember { SnackbarHostState() }
    val onShowSnackBarMessage = rememberSnackbarHandler(hostState = snackBarHostState)

    Scaffold { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    top = innerPadding.calculateTopPadding(),
                    bottom = innerPadding.calculateBottomPadding()
                )
        ) {
            NavHost(
                navController = navController,
                startDestination = SignIn
            ) {
                composable<SignIn> { navBackStackEntry ->
                    val signInViewModel: SignInViewModel =
                        hiltViewModel(viewModelStoreOwner = navBackStackEntry)
                    SignInScreen(
                        signInViewModel = signInViewModel,
                        onShowSnackBarMessage = onShowSnackBarMessage,
                        onNavigateBack = { closeActivity() },
                        onGoToHome = { goToDashboard() }
                    )
                }
            }
            ComponentSnackbarHost(
                hostState = snackBarHostState,
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .fillMaxWidth()
                    .padding(top = Dimens.Spacing.sm)
            )
        }
    }
}
