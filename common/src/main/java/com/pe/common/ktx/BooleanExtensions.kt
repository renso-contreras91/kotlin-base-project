package com.pe.common.ktx

fun Boolean?.orFalse(): Boolean {
    return this ?: false
}