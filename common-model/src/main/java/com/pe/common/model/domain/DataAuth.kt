package com.pe.common.model.domain

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
class DataAuth(
    val accessToken: String,
    val refreshToken: String,
    val user: User?
) : Parcelable {
    fun isDataAuthValidated(): Boolean {
        return !(user?.id).isNullOrBlank() && accessToken.isNotBlank() && refreshToken.isNotBlank()
    }
}