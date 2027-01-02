package com.azizaeffendi.shobatdrive.presentation.components.sobat

/** One frame. [bite] runs from 0, a file above the opening, to 1, the file gone. */
internal data class SobatPose(
    val mood: SobatMood,
    val bite: Float,
    val snack: Int,
    val blink: Float,
    val wave: Float
) {
    val eating: Boolean get() = bite < 1f
}
