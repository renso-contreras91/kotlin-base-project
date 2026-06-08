package com.pe.data.network.request

import com.google.gson.annotations.SerializedName

data class RefreshTokenRequest(
    @SerializedName(value = "refreshToken") val refreshToken: String
)