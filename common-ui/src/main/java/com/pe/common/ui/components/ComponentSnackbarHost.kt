package com.pe.common.ui.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pe.common.ui.enums.SnackbarEnum
import com.pe.common.ui.theme.ColorError
import com.pe.common.ui.theme.ColorInformative
import com.pe.common.ui.theme.ColorSuccess
import com.pe.common.ui.theme.Dimens
import com.pe.common.ui.theme.YalaTheme
import com.pe.common.ui.uimodel.SnackStyle

@Composable
fun ComponentSnackbarHost(
    modifier: Modifier = Modifier,
    hostState: SnackbarHostState
) {
    SnackbarHost(
        modifier = modifier
            .fillMaxWidth(),
        hostState = hostState
    ) { data ->
        val (typeEnum, text) = unpack(packed = data.visuals.message)
        ComponentSnackbar(
            text = text,
            snackbarEnum = typeEnum,
            actionLabel = data.visuals.actionLabel,
            onAction = {
                data.performAction() // respeta acción del Snackbar (si la hay)
            },
            onDismiss = {
                data.dismiss()
            }
        )
    }
}

@Composable
fun ComponentSnackbar(
    modifier: Modifier = Modifier,
    text: String,
    snackbarEnum: SnackbarEnum,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null,
    onDismiss: () -> Unit
) {
    val style = remember(key1 = snackbarEnum) {
        snackbarEnum.toStyle()
    }
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = Dimens.Spacing.lg),
        color = style.bg,
        contentColor = style.fg,
        shadowElevation = Dimens.Elevation.snackbar,
        tonalElevation = 0.dp,
        shape = RoundedCornerShape(size = Dimens.Shape.rounded)
    ) {
        Row(
            modifier = Modifier
                .padding(
                    horizontal = Dimens.Spacing.md,
                    vertical = Dimens.Spacing.md
                )
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = style.icon,
                contentDescription = null,
                modifier = Modifier
                    .size(size = Dimens.Spacing.xl)
                    .padding(end = Dimens.Spacing.sm)
            )
            Text(
                text = text,
                modifier = Modifier
                    .weight(weight = 1f)
                    .padding(end = Dimens.Spacing.sm),
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 4,
                overflow = TextOverflow.Ellipsis
            )
            if (actionLabel != null && onAction != null) {
                TextButton(
                    onClick = onAction,
                    contentPadding = PaddingValues(
                        horizontal = Dimens.Spacing.sm,
                        vertical = Dimens.Spacing.xs
                    ),
                    modifier = Modifier
                        .padding(end = Dimens.Spacing.xs)
                ) {
                    Text(text = actionLabel.uppercase())
                }
            }
            IconButton(
                onClick = onDismiss,
                modifier = Modifier
                    .size(size = Dimens.Icon.sm)
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Cerrar",
                )
            }
        }
    }
}

private fun SnackbarEnum.toStyle(): SnackStyle {
    return when (this) {
        SnackbarEnum.SUCCESS -> SnackStyle(
            bg = ColorSuccess,
            fg = Color.Black,
            icon = Icons.Default.CheckCircle
        )

        SnackbarEnum.ERROR -> SnackStyle(
            bg = ColorError,
            fg = Color.Black,
            icon = Icons.Default.Error
        )

        SnackbarEnum.INFORMATIVE -> SnackStyle(
            bg = ColorInformative,
            fg = Color.Black,
            icon = Icons.Default.Info
        )
    }
}

// 1) Utilidad: serializa tipo + mensaje en una sola String
private const val SEP = "¦" // poco probable en textos normales

fun pack(
    snackbarEnum: SnackbarEnum,
    message: String
): String {
    return "${snackbarEnum.name}$SEP$message"
}

fun unpack(
    packed: String
): Pair<SnackbarEnum, String> {
    val idx = packed.indexOf(string = SEP)
    if (idx <= 0) {
        return SnackbarEnum.INFORMATIVE to packed
    }
    val snackbarEnum = runCatching {
        SnackbarEnum.valueOf(value = packed.take(n = idx))
    }.getOrDefault(defaultValue = SnackbarEnum.INFORMATIVE)
    val msg = packed.substring(startIndex = idx + SEP.length)
    return snackbarEnum to msg
}

// 2) Helper para mostrar snack sin estados extra
suspend fun SnackbarHostState.show(
    snackbarEnum: SnackbarEnum,
    message: String
) {
    currentSnackbarData?.dismiss()
    showSnackbar(
        message = pack(
            snackbarEnum = snackbarEnum,
            message = message
        )
    )
}

@Preview(
    showSystemUi = false,
    showBackground = false,
    name = "Light mode"
)
@Composable
fun ComponentSnackbarPreview() {
    YalaTheme(
        darkTheme = false
    ) {
        Surface(
            color = MaterialTheme.colorScheme.background
        ) {
            ComponentSnackbar(
                text = "Text",
                snackbarEnum = SnackbarEnum.SUCCESS,
                actionLabel = "Action label",
                onAction = {},
                onDismiss = {}
            )
        }
    }
}