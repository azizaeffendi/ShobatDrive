package com.azizaeffendi.shobatdrive.presentation.settings

import com.azizaeffendi.shobatdrive.core.update.AppRelease

sealed interface UpdateState {
    data object Idle : UpdateState
    data object Checking : UpdateState
    data class Available(val release: AppRelease) : UpdateState
}
