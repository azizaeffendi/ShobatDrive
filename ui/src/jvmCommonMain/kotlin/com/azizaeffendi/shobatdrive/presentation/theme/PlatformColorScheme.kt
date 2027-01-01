package com.azizaeffendi.shobatdrive.presentation.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.Composable

@Composable
internal expect fun platformColorScheme(darkTheme: Boolean): ColorScheme?
