package com.pe.yala.launcher.viewModel

import com.pe.common.model.domain.User

interface LauncherContract {

    suspend fun getUser(): User?
}
