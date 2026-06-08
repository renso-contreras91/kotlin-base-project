package com.pe.common.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import com.pe.common.ui.R
import com.pe.common.ui.theme.Dimens
import com.pe.common.ui.theme.YalaTheme

@Composable
fun ComponentHeader(
    modifier: Modifier = Modifier,
    height: Dp
) {
    Image(
        modifier = modifier
            .fillMaxWidth()
            .height(height = height),
        painter = painterResource(
            id = R.drawable.ic_launcher
        ),
        colorFilter = ColorFilter.tint(
            color = MaterialTheme.colorScheme.primary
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
    name = "Light mode"
)
@Composable
fun ComponentHeaderPreview() {
    YalaTheme(
        darkTheme = false
    ) {
        Surface(
            color = MaterialTheme.colorScheme.background
        ) {
            ComponentHeader(
                height = Dimens.Component.headerHeight
            )
        }
    }
}