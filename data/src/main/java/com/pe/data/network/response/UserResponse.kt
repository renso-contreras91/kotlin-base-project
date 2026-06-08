package com.pe.data.network.response

import com.google.gson.annotations.SerializedName
import com.pe.common.model.domain.User

data class UserResponse(
    @SerializedName(value = "id") val id: String,
    @SerializedName(value = "email") val email: String?,
    @SerializedName(value = "name") val fullName: String?,
    @SerializedName(value = "birthdate") val birthdate: String?,
    @SerializedName(value = "countryCode") val countryCode: String?
) {
    companion object {
        fun toUser(
            response: UserResponse
        ): User {
            return User(
                id = response.id,
                email = response.email.orEmpty(),
                fullName = response.fullName.orEmpty(),
                birthdate = response.birthdate.orEmpty(),
                countryCode = response.countryCode.orEmpty()
            )
        }
    }
}