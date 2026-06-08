package com.pe.data.network.request

import com.google.gson.annotations.SerializedName

data class SignInRequest(
    @SerializedName(value = "email") val email: String?,
    @SerializedName(value = "password") val password: String?
)