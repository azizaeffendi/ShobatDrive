package com.azizaeffendi.shobatdrive.presentation.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import org.junit.Assert.assertTrue
import org.junit.Test

class SoftToneTest {

    @Test
    fun `text stays readable on every tile in light, dark and pure black`() {
        forEveryTone { name, tone ->
            assertContrast("$name on its tile", tone.content, tone.container, TEXT)
        }
    }

    @Test
    fun `icons stay visible on every badge`() {
        forEveryTone { name, tone ->
            assertContrast("$name on its badge", tone.content, tone.badge, GRAPHIC)
        }
    }

    private fun forEveryTone(check: (String, SoftTone) -> Unit) {
        val seeds = Accent.entries.associate { it.name to it.seed } + mapOf(
            "chart blue" to ChartPalette.Blue,
            "chart violet" to ChartPalette.Violet,
            "chart teal" to ChartPalette.Teal,
            "chart green" to ChartPalette.Green,
            "chart brown" to ChartPalette.Brown,
            "chart slate" to ChartPalette.Slate
        )

        for ((surfaceName, surface) in SURFACES) {
            for ((seedName, seed) in seeds) {
                check("$seedName, $surfaceName", softToneOf(seed, surface))
            }
        }
    }

    private fun assertContrast(what: String, a: Color, b: Color, least: Float) {
        val (dark, light) = listOf(a.luminance(), b.luminance()).sorted()
        val ratio = (light + 0.05f) / (dark + 0.05f)

        assertTrue("$what has contrast $ratio, needs $least", ratio >= least)
    }

    private companion object {
        const val TEXT = 4.5f
        const val GRAPHIC = 3f
        val SURFACES = mapOf(
            "light" to Color(0xFFF8F9FF),
            "dark" to Color(0xFF111318),
            "pure black" to Color.Black
        )
    }
}
