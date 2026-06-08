package com.pe.data.network.request

import com.google.gson.annotations.SerializedName

data class LogOutRequest(
    @SerializedName(value = "refreshToken") val refreshToken: String
)