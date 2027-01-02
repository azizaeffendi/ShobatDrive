package com.azizaeffendi.shobatdrive.presentation.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

/** One colour in three strengths: the tile, the badge on it, and the icon or text on either. */
@Immutable
data class SoftTone(
    val container: Color,
    val badge: Color,
    val content: Color
)
