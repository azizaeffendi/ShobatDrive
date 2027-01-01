package com.azizaeffendi.shobatdrive.presentation.components

internal object KeyboardHandoff {

    var armed = false

    fun take(): Boolean = armed.also { armed = false }
}
