package com.pe.common.ui.ext

import android.content.Context
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.grid.LazyGridState
import com.pe.common.ui.uimodel.DropdownItem
import com.pe.common.ui.uimodel.UiText

fun LazyGridState.isScrolledToTheEnd(): Boolean {
    return layoutInfo.visibleItemsInfo.lastOrNull()?.index == layoutInfo.totalItemsCount - 1
}

fun LazyListState.isScrolledToTheEnd(): Boolean {
    return layoutInfo.visibleItemsInfo.lastOrNull()?.index == layoutInfo.totalItemsCount - 1
}

fun UiText.asString(
    context: Context
): String {
    return when (this) {
        is UiText.DynamicString -> {
            value
        }

        is UiText.StringResource -> {
            context.getString(
                resId,
                *args.map { arg ->
                    if (arg is Int) {
                        context.getString(arg)
                    } else {
                        arg
                    }
                }.toTypedArray()
            )
        }
    }
}

fun <T : DropdownItem> List<T>.withAllOption(
    allItem: T
): List<T> = listOf(allItem) + this