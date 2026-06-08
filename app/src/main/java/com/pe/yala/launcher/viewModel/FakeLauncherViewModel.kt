package com.pe.yala.launcher.viewModel

import com.pe.common.model.domain.User

class FakeLauncherViewModel : LauncherContract {

    override suspend fun getUser(): User? {
        return null
    }
}
