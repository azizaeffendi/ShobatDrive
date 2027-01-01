package com.azizaeffendi.shobatdrive.presentation.home

import com.azizaeffendi.shobatdrive.presentation.components.ConnectionIndicator
import org.jetbrains.compose.resources.StringResource

internal data class ConnectionStatus(
    val indicator: ConnectionIndicator,
    val labelRes: StringResource
)
