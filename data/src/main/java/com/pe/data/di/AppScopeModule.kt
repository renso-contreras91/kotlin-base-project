package com.pe.data.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import javax.inject.Singleton

/*
🚫 No sobrevive a:
    * Proceso muerto/forzado por el SO o “Forzar detención”.
    * Reinicio del dispositivo.
    * Que canceles explícitamente el Job devuelto antes de entrar al withContext(NonCancellable) (ver detalle abajo).
 */
@Module
@InstallIn(SingletonComponent::class)
object AppScopeModule {

    @ApplicationScope
    @Provides
    @Singleton
    fun provideAppScope(): CoroutineScope {
        return CoroutineScope(context = SupervisorJob() + Dispatchers.IO)
    }
}