package com.pe.data.utils

import com.pe.data.BuildConfig

object DataUtils {

    fun isDebug(): Boolean {
        return BuildConfig.ENABLE_LOGS
    }
}