package com.pe.analytics.utils

import com.pe.analytics.BuildConfig

object AnalyticsUtils {

    fun isAnalyticsEnabled(): Boolean {
        return BuildConfig.ENABLE_ANALYTICS
    }
}