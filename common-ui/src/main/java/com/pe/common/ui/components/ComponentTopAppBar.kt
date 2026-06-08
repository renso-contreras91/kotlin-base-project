package com.pe.common.ui.components

import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import com.pe.common.ui.ext.nunitoFamily
import com.pe.common.ui.theme.Dimens
import com.pe.common.ui.theme.TextSize
import com.pe.common.ui.theme.YalaTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComponentTopAppBar(
    modifier: Modifier = Modifier,
    imageVector: ImageVector?,
    title: String,
    containerColor: Color = MaterialTheme.colorScheme.background,
    navigationIconContentColor: Color = MaterialTheme.colorScheme.onBackground,
    titleContentColor: Color = MaterialTheme.colorScheme.onBackground,
    scrollBehavior: TopAppBarScrollBehavior? = null,
    windowInsets: WindowInsets = TopAppBarDefaults.windowInsets,
    actions: @Composable RowScope.() -> Unit = {},
    onClick: () -> Unit
) {
    val colors = TopAppBarDefaults.topAppBarColors(
        containerColor = containerColor,
        scrolledContainerColor = containerColor,
        navigationIconContentColor = navigationIconContentColor,
        titleContentColor = titleContentColor
    )
    val navIcon: @Composable () -> Unit = {
        imageVector?.let {
            IconButton(onClick = onClick) {
                Icon(
                    imageVector = it,
                    contentDescription = "Icon"
                )
            }
        }
    }
    val titleSmall: @Composable () -> Unit = {
        Text(
            text = title,
            style = TextStyle(
                fontSize = TextSize.bodyMedium,
                fontFamily = nunitoFamily,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center
            ),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
    val titleLarge: @Composable () -> Unit = {
        Text(
            text = title,
            style = TextStyle(
                fontSize = TextSize.titleLarge,
                fontFamily = nunitoFamily,
                fontWeight = FontWeight.SemiBold
            ),
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
    }

    if (scrollBehavior != null) {
        LargeTopAppBar(
            modifier = modifier,
            colors = colors,
            scrollBehavior = scrollBehavior,
            expandedHeight = Dimens.Component.largeTopBarExpandedHeight,
            windowInsets = windowInsets,
            title = titleLarge,
            navigationIcon = navIcon,
            actions = actions
        )
    } else {
        TopAppBar(
            modifier = modifier,
            colors = colors,
            windowInsets = windowInsets,
            title = titleSmall,
            navigationIcon = navIcon,
            actions = actions
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(
    showSystemUi = false,
    showBackground = false,
    name = "Small - Light mode"
)
@Composable
fun ComponentTopAppBarPreview() {
    YalaTheme(darkTheme = false) {
        Surface(color = MaterialTheme.colorScheme.background) {
            ComponentTopAppBar(
                imageVector = Icons.Default.Menu,
                title = "MyApp",
                onClick = {}
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(
    showSystemUi = false,
    showBackground = false,
    name = "Large - Light mode"
)
@Composable
fun ComponentTopAppBarLargePreview() {
    YalaTheme(darkTheme = false) {
        Surface(color = MaterialTheme.colorScheme.background) {
            ComponentTopAppBar(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                title = "FIFA World Cup Qatar 2022 - Extra Stickers",
                scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior(),
                onClick = {}
            )
        }
    }
}