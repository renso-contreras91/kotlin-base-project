package com.pe.data.network.response

import com.google.gson.annotations.SerializedName
import com.pe.common.model.domain.DataAuth

data class DataAuthResponse(
    @SerializedName(value = "accessToken") val accessToken: String?,
    @SerializedName(value = "refreshToken") val refreshToken: String?,
    @SerializedName(value = "user") val userResponse: UserResponse?
) {
    companion object {
        fun toDataAuth(
            response: DataAuthResponse
        ): DataAuth {
            return DataAuth(
                accessToken = response.accessToken.orEmpty(),
                refreshToken = response.refreshToken.orEmpty(),
                user = response.userResponse?.let {
                    UserResponse.toUser(
                        response = it
                    )
                }
            )
        }
    }
}