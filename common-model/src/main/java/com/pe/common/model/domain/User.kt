package com.pe.common.model.domain

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
class User(
    val id: String,
    val email: String,
    val fullName: String,
    val birthdate: String,
    val countryCode: String
) : Parcelable