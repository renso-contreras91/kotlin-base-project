package com.pe.common.ui.uimodel

import android.os.Parcelable
import com.pe.common.EMPTY_STRING
import com.pe.common.model.domain.User
import kotlinx.parcelize.Parcelize

@Parcelize
class UserUiModel(
    val id: String,
    val email: String,
    val fullName: String,
    val birthdate: String,
    val countryCode: String
) : Parcelable {
    companion object {
        fun createUserUiModel(
            id: String = EMPTY_STRING,
            email: String = EMPTY_STRING,
            fullName: String = EMPTY_STRING,
            birthdate: String = EMPTY_STRING,
            countryCode: String = EMPTY_STRING
        ): UserUiModel {
            return UserUiModel(
                id = id,
                email = email,
                fullName = fullName,
                birthdate = birthdate,
                countryCode = countryCode
            )
        }
    }
}

fun User.toUi(): UserUiModel = UserUiModel(
    id = id,
    email = email,
    fullName = fullName,
    birthdate = birthdate,
    countryCode = countryCode
)

fun UserUiModel.toDomain(): User = User(
    id = id,
    email = email,
    fullName = fullName,
    birthdate = birthdate,
    countryCode = countryCode
)