package com.pe.common.ui.ext

import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.pe.common.ui.theme.ColorPrimary
import com.pe.common.ui.theme.Dimens

fun Modifier.dashedBorder(
    strokeWidth: Dp,
    color: Color,
    cornerRadiusDp: Dp
) = this.drawWithCache {
    val strokeWidthPx = strokeWidth.toPx()
    val cornerRadiusPx = cornerRadiusDp.toPx()
    val stroke = Stroke(
        width = strokeWidthPx,
        pathEffect = PathEffect.dashPathEffect(
            intervals = floatArrayOf(10f, 10f),
            phase = 0f
        )
    )
    onDrawBehind {
        drawRoundRect(
            color = color,
            style = stroke,
            cornerRadius = CornerRadius(x = cornerRadiusPx)
        )
    }
}

fun Modifier.leftAccentBorder(
    color: Color,
    width: Dp = Dimens.Stroke.upload,
    cornerRadius: Dp = Dimens.Shape.rounded
): Modifier = this.drawBehind {
    val strokeWidth = width.toPx()
    val radius = cornerRadius.toPx()
    drawRoundRect(
        color = color,
        size = Size(width = strokeWidth * 2, height = size.height),
        cornerRadius = CornerRadius(x = radius, y = radius),
        topLeft = Offset.Zero
    )
}

fun Modifier.verticalScrollbar(
    scrollState: ScrollState,
    trackColor: Color = ColorPrimary.copy(alpha = 0.08f),
    thumbColor: Color = ColorPrimary.copy(alpha = 0.35f),
    thumbWidth: Dp = 3.dp,
    thumbMinHeight: Dp = 24.dp,
    endPadding: Dp = 2.dp
): Modifier = this.drawWithContent {
    drawContent()

    val contentHeight = scrollState.maxValue.toFloat() + size.height
    if (scrollState.maxValue <= 0) {
        return@drawWithContent
    }

    val trackWidthPx = thumbWidth.toPx()
    val endPaddingPx = endPadding.toPx()
    val trackX = size.width - trackWidthPx - endPaddingPx

    // Track
    drawRoundRect(
        color = trackColor,
        topLeft = Offset(x = trackX, y = 0f),
        size = Size(width = trackWidthPx, height = size.height),
        cornerRadius = CornerRadius(x = trackWidthPx / 2)
    )

    // Thumb
    val thumbHeightRatio = size.height / contentHeight
    val thumbHeight = (size.height * thumbHeightRatio)
        .coerceAtLeast(minimumValue = thumbMinHeight.toPx())

    val availableTrack = (size.height - thumbHeight).coerceAtLeast(minimumValue = 0f)
    val scrollFraction = scrollState.value.toFloat() / scrollState.maxValue.toFloat()
    val thumbTop = (scrollFraction * availableTrack)
        .coerceIn(0f, availableTrack)

    drawRoundRect(
        color = thumbColor,
        topLeft = Offset(x = trackX, y = thumbTop),
        size = Size(width = trackWidthPx, height = thumbHeight),
        cornerRadius = CornerRadius(x = trackWidthPx / 2)
    )
}

fun Modifier.verticalScrollbar(
    scrollState: LazyListState,
    trackColor: Color = ColorPrimary.copy(alpha = 0.08f),
    thumbColor: Color = ColorPrimary.copy(alpha = 0.35f),
    thumbWidth: Dp = 3.dp,
    thumbMinHeight: Dp = 24.dp,
    endPadding: Dp = 2.dp
): Modifier = this.drawWithContent {
    drawContent()

    val totalItems = scrollState.layoutInfo.totalItemsCount
    val visibleItems = scrollState.layoutInfo.visibleItemsInfo

    if (totalItems == 0 || visibleItems.isEmpty()) {
        return@drawWithContent
    }

    val visibleCount = visibleItems.size
    val thumbHeightRatio = visibleCount.toFloat() / totalItems.toFloat()

    if (thumbHeightRatio >= 1f) {
        return@drawWithContent
    }

    val trackWidthPx = thumbWidth.toPx()
    val endPaddingPx = endPadding.toPx()
    val trackX = size.width - trackWidthPx - endPaddingPx

    // Track
    drawRoundRect(
        color = trackColor,
        topLeft = Offset(x = trackX, y = 0f),
        size = Size(width = trackWidthPx, height = size.height),
        cornerRadius = CornerRadius(x = trackWidthPx / 2)
    )

    // Thumb
    val thumbHeight = (size.height * thumbHeightRatio)
        .coerceAtLeast(minimumValue = thumbMinHeight.toPx())

    val itemHeight = visibleItems.first().size.toFloat()
    val totalScrollable = (totalItems - visibleCount).toFloat()
    val currentScroll = scrollState.firstVisibleItemIndex +
            (scrollState.firstVisibleItemScrollOffset / itemHeight)
    val scrollFraction = if (totalScrollable > 0f) {
        (currentScroll / totalScrollable).coerceIn(0f, 1f)
    } else {
        0f
    }

    val availableTrack = (size.height - thumbHeight).coerceAtLeast(minimumValue = 0f)
    val thumbTop = (scrollFraction * availableTrack).coerceIn(0f, availableTrack)

    drawRoundRect(
        color = thumbColor,
        topLeft = Offset(x = trackX, y = thumbTop),
        size = Size(width = trackWidthPx, height = thumbHeight),
        cornerRadius = CornerRadius(x = trackWidthPx / 2)
    )
}