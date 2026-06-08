package com.pe.common.ui.ext

import android.Manifest
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import androidx.core.content.ContextCompat
import androidx.core.net.toUri
import com.pe.common.ui.R
import com.pe.common.ui.enums.SnackbarEnum
import timber.log.Timber

fun Context.hasPermissions(
    permissions: Array<String>
): Boolean {
    return permissions.all { permission ->
        ContextCompat.checkSelfPermission(this, permission) == PackageManager.PERMISSION_GRANTED
    }
}

fun Context.hasWorkingCamera(): Boolean {
    return this.packageManager.hasSystemFeature(PackageManager.FEATURE_CAMERA_ANY)
}

fun getPermissionsCamera(): Array<String> {
    return arrayOf(Manifest.permission.CAMERA)
}

fun getPermissionsStorage(): Array<String> {
    return arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE)
}

fun getPermissionsNotifications(): Array<String> {
    return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        arrayOf(Manifest.permission.POST_NOTIFICATIONS)
    } else {
        emptyArray()
    }
}

fun Context.openPdf(
    uri: Uri,
    callbackResIdError: (Int) -> Unit
) {
    try {
        val intent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(uri, "application/pdf")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            addFlags(Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        Timber.d("Opening PDF - uri: $uri, type: ${contentResolver.getType(uri)}")
        startActivity(intent)
    } catch (e: ActivityNotFoundException) {
        Timber.e(t = e)
        callbackResIdError(R.string.txt_there_is_no_pdf_viewer_installed)
    }
}

fun Context.shareText(
    text: String,
    callbackMessageError: (Int, SnackbarEnum) -> Unit
) {
    try {
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, text)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        startActivity(Intent.createChooser(intent, null).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        })
    } catch (e: ActivityNotFoundException) {
        Timber.e(t = e)
        callbackMessageError(
            R.string.txt_no_app_available_to_share,
            SnackbarEnum.ERROR
        )
    }
}

fun Context.openEmail(
    email: String,
    subject: String,
    body: String,
    callbackError: (Int, SnackbarEnum) -> Unit
) {
    try {
        val intent = Intent(Intent.ACTION_SENDTO).apply {
            data = "mailto:".toUri()
            putExtra(Intent.EXTRA_EMAIL, arrayOf(email))
            putExtra(Intent.EXTRA_SUBJECT, subject)
            putExtra(Intent.EXTRA_TEXT, body)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        startActivity(intent)
    } catch (e: ActivityNotFoundException) {
        Timber.e(t = e)
        callbackError(
            R.string.txt_no_email_app_installed,
            SnackbarEnum.ERROR
        )
    }
}