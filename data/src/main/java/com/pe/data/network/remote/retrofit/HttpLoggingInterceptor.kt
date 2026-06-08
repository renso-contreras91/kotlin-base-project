package com.pe.data.network.remote.retrofit

import com.pe.data.utils.DataUtils
import okhttp3.logging.HttpLoggingInterceptor

fun createHttpLoggingInterceptor(): HttpLoggingInterceptor {
    val httpLoggingInterceptor = HttpLoggingInterceptor()
    httpLoggingInterceptor.level = if (DataUtils.isDebug()) {
        HttpLoggingInterceptor.Level.BODY
    } else {
        HttpLoggingInterceptor.Level.NONE
    }
    return httpLoggingInterceptor
}