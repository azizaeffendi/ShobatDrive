package com.azizaeffendi.shobatdrive.presentation.platform

import androidx.compose.runtime.Composable
import com.azizaeffendi.shobatdrive.presentation.preview.PreviewScreen

object AndroidPlatformScreens : PlatformScreens {

    @Composable
    override fun Preview(onBack: () -> Unit, onEditNote: (String, String) -> Unit) {
        PreviewScreen(onBack = onBack, onEditNote = onEditNote)
    }
}
