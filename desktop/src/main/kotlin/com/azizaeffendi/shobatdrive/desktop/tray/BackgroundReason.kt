package com.azizaeffendi.shobatdrive.desktop.tray

import com.azizaeffendi.shobatdrive.desktop.resources.Res
import com.azizaeffendi.shobatdrive.desktop.resources.tray_reason_streaming
import com.azizaeffendi.shobatdrive.desktop.resources.tray_reason_transfers
import com.azizaeffendi.shobatdrive.desktop.resources.tray_reason_updates
import org.jetbrains.compose.resources.StringResource

enum class BackgroundReason(val label: StringResource? = null) {
    NONE,
    BACKUP,
    TRANSFERS(Res.string.tray_reason_transfers),
    CAPTION_UPDATES(Res.string.tray_reason_updates),
    STREAMING(Res.string.tray_reason_streaming)
}
