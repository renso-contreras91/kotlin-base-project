package com.pe.yala.launcher

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.pe.common.DELAY_ONE_SECONDS
import com.pe.common.ui.components.LogoLauncher
import com.pe.common.ui.components.isPreviewMode
import com.pe.common.ui.theme.Dimens
import com.pe.common.ui.theme.YalaTheme
import com.pe.yala.launcher.viewModel.FakeLauncherViewModel
import com.pe.yala.launcher.viewModel.LauncherContract
import com.pe.yala.launcher.viewModel.LauncherViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

@Composable
fun LauncherScreen(
    modifier: Modifier = Modifier,
    launcherViewModel: LauncherViewModel,
    navigateAuth: () -> Unit,
    navigateDashboard: () -> Unit
) {
    LauncherBody(
        modifier = modifier,
        launcherViewModel = launcherViewModel,
        navigateAuth = navigateAuth,
        navigateDashboard = navigateDashboard,
    )
}

@Composable
fun LauncherBody(
    modifier: Modifier = Modifier,
    launcherViewModel: LauncherContract,
    navigateAuth: () -> Unit,
    navigateDashboard: () -> Unit
) {
    val onNavigateAuth by rememberUpdatedState(newValue = navigateAuth)
    val onNavigateDashboard by rememberUpdatedState(newValue = navigateDashboard)
    val showReviewBanner = remember { (1..100).random() % 2 == 0 }
    if (!isPreviewMode) {
        LaunchedEffect(
            key1 = Unit
        ) {
            delay(timeMillis = DELAY_ONE_SECONDS)
            val user = withContext(Dispatchers.IO) {
                launcherViewModel.getUser()
            }
            if (user == null) {
                onNavigateAuth()
            } else {
                onNavigateDashboard()
            }
        }
    }
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colorStops = arrayOf(
                        0.0f to MaterialTheme.colorScheme.primary,
                        0.8f to MaterialTheme.colorScheme.primary,
                        1.0f to MaterialTheme.colorScheme.primary.copy(alpha = 0.7f)
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        LogoLauncher()

        AnimatedVisibility(
            visible = showReviewBanner,
            modifier = Modifier
                .padding(
                    horizontal = Dimens.Spacing.xxl,
                    vertical = Dimens.Spacing.xxxl * 2
                )
                .align(Alignment.BottomCenter),
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            Text(
                text = stringResource(id = com.pe.common.ui.R.string.txt_dont_forget_to_leave_us_a_review_on_the_play_store),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Preview(
    showSystemUi = true,
    showBackground = true,
    name = "Light mode"
)
@Composable
fun LauncherBodyPreview() {
    YalaTheme(darkTheme = false) {
        Surface(
            modifier = Modifier.fillMaxSize()
        ) {
            LauncherBody(
                launcherViewModel = FakeLauncherViewModel(),
                navigateAuth = {},
                navigateDashboard = {}
            )
        }
    }
}
