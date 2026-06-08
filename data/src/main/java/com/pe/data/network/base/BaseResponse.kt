package com.pe.data.network.base

import com.google.gson.annotations.SerializedName

/** Created by Renso Contreras on 02/12/2021.
 * rensocontreras91@gmail.com
 * Lima, Peru.
 **/

open class BaseResponse<T>(
    @SerializedName("status", alternate = ["statusCode"]) val status: Int?,
    @SerializedName("message") val message: String?,
    @SerializedName("data") val data: T?
) {
    val isProcessedSuccessfully
        get() = (status in 200..299)
}