package com.pe.data.di

import javax.inject.Qualifier

@Qualifier
annotation class ApplicationScope

@Qualifier
@Retention(value = AnnotationRetention.BINARY)
annotation class RetrofitWithoutToken

@Qualifier
@Retention(value = AnnotationRetention.BINARY)
annotation class RetrofitWithToken