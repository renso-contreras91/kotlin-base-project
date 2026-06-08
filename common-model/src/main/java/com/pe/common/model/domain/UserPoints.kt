package com.pe.common.model.domain

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
class UserPoints(
    val userId: String,
    val score: Int,
    val lastActionAt: Long
) : Parcelable