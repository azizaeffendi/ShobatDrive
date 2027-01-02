package com.azizaeffendi.shobatdrive.presentation.theme

import androidx.compose.ui.graphics.Color

/** The playful colours, taken from the logo and its gradient ring. */
enum class Accent(val seed: Color) {
    ROSE(Color(0xFFF2617A)),
    SKY(Color(0xFF2FB4EC)),
    ORCHID(Color(0xFFA974EA)),
    APRICOT(Color(0xFFF4A62A)),
    MINT(Color(0xFF3DBE8B));

    companion object {
        fun at(index: Int): Accent = entries[index.mod(entries.size)]
    }
}
