package com.pe.common.model.domain

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Item(
    val id: String,
    val name: String,
    val alias: String,
    val type: String,
    val haveCount: Int,
    val isFavorite: Boolean,
    val orderNumber: Int,
    val displayMode: String
) : Parcelable