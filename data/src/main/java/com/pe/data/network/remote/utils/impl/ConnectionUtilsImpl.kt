package com.pe.data.network.remote.utils.impl

import android.annotation.SuppressLint
import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Build
import com.pe.common.utils.firebase.CrashlyticsLogger
import com.pe.data.network.remote.utils.interfaces.ConnectionUtils
import timber.log.Timber


class ConnectionUtilsImpl(
    private val context: Context
) : ConnectionUtils {
    override fun isNetworkAvailable(): Boolean {
        try {
            val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
            @SuppressLint("ObsoleteSdkInt")
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                val nw = connectivityManager.activeNetwork ?: return false
                val actNw = connectivityManager.getNetworkCapabilities(nw) ?: return false
                return when {
                    actNw.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> true
                    actNw.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) -> true
                    actNw.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET) -> true
                    actNw.hasTransport(NetworkCapabilities.TRANSPORT_BLUETOOTH) -> true
                    else -> false
                }
            } else @Suppress("DEPRECATION") {
                val nwInfo = connectivityManager.activeNetworkInfo ?: return false
                return nwInfo.isConnected
            }
        } catch (e: Exception) {
            Timber.e(t = e)
            CrashlyticsLogger.log(message = ConnectionUtils::class.java.simpleName)
            CrashlyticsLogger.recordException(throwable = e)
            Timber.tag("NetworkUtils").i("Exception happened: ${e.message}")
            return false
        }
    }
}