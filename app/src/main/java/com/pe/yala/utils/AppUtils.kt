package com.pe.yala.utils

import com.pe.yala.BuildConfig

object AppUtils {
    fun isDebug(): Boolean {
        return BuildConfig.DEBUG
    }
}