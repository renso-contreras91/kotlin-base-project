package com.pe.common.utils.timber

import android.util.Log
import timber.log.Timber

class SelectiveProductionTree(
    private val allowedTags: Set<String>
) : Timber.Tree() {
    override fun log(
        priority: Int,
        tag: String?,
        message: String,
        t: Throwable?
    ) {
        if (tag in allowedTags) {
            Log.println(
                /* priority = */ priority,
                /* tag = */ tag,
                /* msg = */ message
            )
        }
    }
}