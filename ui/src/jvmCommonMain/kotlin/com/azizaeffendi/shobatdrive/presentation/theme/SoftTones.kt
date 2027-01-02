package com.azizaeffendi.shobatdrive.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance

@Composable
fun Accent.softTone(): SoftTone = seed.harmonizedWithPrimary().softTone()

@Composable
fun Color.softTone(): SoftTone {
    val surface = MaterialTheme.colorScheme.surface

    return remember(this, surface) { softToneOf(this, surface) }
}

/** Mixing with the surface keeps every tone quiet in light, dark and pure black alike. */
internal fun softToneOf(seed: Color, surface: Color): SoftTone {
    val dark = surface.luminance() < DARK_LUMINANCE

    return if (dark) {
        SoftTone(
            container = lerp(surface, seed, 0.20f),
            badge = lerp(surface, seed, 0.40f),
            content = lerp(seed, Color.White, 0.55f)
        )
    } else {
        SoftTone(
            container = lerp(surface, seed, 0.24f),
            badge = lerp(surface, seed, 0.50f),
            content = lerp(seed, Color.Black, 0.62f)
        )
    }
}

private const val DARK_LUMINANCE = 0.5f
