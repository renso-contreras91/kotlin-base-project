package com.pe.common.destination

import kotlinx.serialization.Serializable

object AppDestination{
    @Serializable
    object Launcher

    @Serializable
    object Auth

    @Serializable
    object Dashboard
}