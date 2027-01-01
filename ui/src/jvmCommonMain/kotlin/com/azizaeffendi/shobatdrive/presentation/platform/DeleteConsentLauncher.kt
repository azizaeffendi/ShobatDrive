package com.azizaeffendi.shobatdrive.presentation.platform

import androidx.compose.runtime.staticCompositionLocalOf
import com.azizaeffendi.shobatdrive.core.files.DeleteConsentRequest

fun interface DeleteConsentLauncher {

    fun launch(request: DeleteConsentRequest, onResult: (Boolean) -> Unit)
}

val LocalDeleteConsentLauncher = staticCompositionLocalOf<DeleteConsentLauncher> {
    error("DeleteConsentLauncher is not provided")
}
