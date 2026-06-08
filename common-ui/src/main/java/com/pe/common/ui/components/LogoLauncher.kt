package com.pe.common.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.pe.common.ui.R
import com.pe.common.ui.theme.Dimens
import com.pe.common.ui.theme.YalaTheme

@Composable
fun LogoLauncher(
    modifier: Modifier = Modifier
) {
    Image(
        modifier = modifier
            .fillMaxWidth()
            .height(height = Dimens.Icon.logo),
        painter = painterResource(
            id = R.drawable.ic_launcher
        ),
        contentDescription = stringResource(
            id = R.string.txt_android
        ),
        alignment = Alignment.Center
    )
}

@Preview(
    showSystemUi = false,
    showBackground = false,
    name = "Dark mode"
)
@Composable
fun LogoLauncherPreview() {
    YalaTheme(
        darkTheme = true
    ) {
        Surface(
            color = MaterialTheme.colorScheme.background
        ) {
            LogoLauncher()
        }
    }
}