package com.pe.common.ktx

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.OpenableColumns
import androidx.annotation.DrawableRes
import androidx.core.net.toUri
import timber.log.Timber
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun Context.resourceUri(
    @DrawableRes id: Int
): Uri {
    return "android.resource://$packageName/$id".toUri()
}

fun Context.getLocalCountryCode(): String {
    val locale = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
        this.resources.configuration.locales.get(0)
    } else {
        @Suppress("DEPRECATION")
        this.resources.configuration.locale
    }
    return locale.country
}

fun Context.getLocalCountryName(): String {
    val locale = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
        this.resources.configuration.locales.get(0)
    } else {
        @Suppress("DEPRECATION")
        this.resources.configuration.locale
    }
    return locale.displayCountry
}

@SuppressLint("SimpleDateFormat")
fun Context.createImageFile(): File {
    // Create an image file name
    val timeStamp = SimpleDateFormat("yyyyMMdd_HHmmss").format(Date())
    val imageFileName = "JPEG_" + timeStamp + "_"
    return File.createTempFile(
        imageFileName, /* prefix */
        ".jpg", /* suffix */
        externalCacheDir      /* directory */
    )
}

@SuppressLint("SimpleDateFormat")
fun Context.createCameraImageFile(): File {
    val dir = getExternalFilesDir(Environment.DIRECTORY_PICTURES)
        ?: throw IllegalStateException("External files dir not available")
    if (!dir.exists()) {
        dir.mkdirs()
    }
    val timeStamp = SimpleDateFormat(
        "yyyyMMdd_HHmmss",
        Locale.US
    ).format(Date())
    return File(
        dir,
        "JPEG_${timeStamp}.jpg"
    )
}

fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}

fun Context.getFileName(
    uri: Uri
): String? {
    contentResolver.query(
        uri,
        null,
        null,
        null,
        null
    )?.use { cursor ->
        val nameIndex = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
        if (cursor.moveToFirst() && nameIndex != -1) {
            return cursor.getString(nameIndex)
        }
    }
    return uri.lastPathSegment
}

@SuppressLint("MissingPermission")
fun Context.hasInternetConnection(): Boolean {
    try {
        val connectivityManager = getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val network = connectivityManager.activeNetwork ?: return false
        val capabilities = connectivityManager.getNetworkCapabilities(network) ?: return false
        return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    } catch (e: Exception) {
        Timber.e(t = e)
        return false
    }
}