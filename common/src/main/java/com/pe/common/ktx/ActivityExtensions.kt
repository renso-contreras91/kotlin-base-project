package com.pe.common.ktx

import android.app.Activity
import android.view.inputmethod.InputMethodManager

fun Activity.clearFocus() {
    currentFocus?.clearFocus()
}

fun Activity.hideKeyboard(
    clearFocus: Boolean = true
) {
    val imm = getSystemService(Activity.INPUT_METHOD_SERVICE) as InputMethodManager
    currentFocus?.let { view ->
        imm.hideSoftInputFromWindow(view.windowToken, 0)
        if (clearFocus) view.clearFocus()
    }
}