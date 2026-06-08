package com.pe.common.ui.uimodel

import android.os.Parcelable
import com.pe.common.EMPTY_STRING
import kotlinx.parcelize.Parcelize

@Parcelize
data class LocalUser(
    val email: String,
    val fullName: String,
    val birthdate: String,
    val password: String,
    val countryName: String,
    val countryCode: String
) : Parcelable {
    companion object {
        fun createLocalUser(
            email: String = EMPTY_STRING,
            fullName: String = EMPTY_STRING,
            birthdate: String = EMPTY_STRING,
            password: String = EMPTY_STRING,
            countryName: String = EMPTY_STRING,
            countryCode: String = EMPTY_STRING
        ): LocalUser {
            return LocalUser(
                email = email,
                fullName = fullName,
                birthdate = birthdate,
                password = password,
                countryName = countryName,
                countryCode = countryCode
            )
        }
    }
}