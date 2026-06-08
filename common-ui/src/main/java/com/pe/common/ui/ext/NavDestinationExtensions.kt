package com.pe.common.ui.ext

import android.annotation.SuppressLint
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavHostController
import androidx.navigation.NavOptionsBuilder
import com.pe.common.destination.AppRoute
import com.pe.common.destination.Home
import com.pe.common.destination.SignIn

// Helper para comparar destino actual con tu AppRoute type-safe
@SuppressLint("RestrictedApi")
@Suppress("UNCHECKED_CAST")
fun NavDestination?.matches(
    appRoute: AppRoute
): Boolean = when (appRoute) {
    // Auth routes
    is SignIn -> this?.hasRoute<SignIn>() == true

    //Drawer routes
    // Objetos sin argumentos
    is Home -> this?.hasRoute<Home>() == true
}

// Navegación type-safe a partir de tu AppRoute
fun NavHostController.navigateTo(
    appRoute: AppRoute,
    builder: NavOptionsBuilder.() -> Unit = {}
) {
    when (appRoute) {
        /* Auth routes*/
        is SignIn -> navigate(route = SignIn, builder = builder)

        /* Drawer routes*/
        is Home -> navigate(route = Home, builder = builder)
    }
}

inline fun <reified T : Any> NavBackStackEntry?.isRoute(): Boolean {
    val dest = this?.destination ?: return false
    return dest.hasRoute(route = T::class)
}