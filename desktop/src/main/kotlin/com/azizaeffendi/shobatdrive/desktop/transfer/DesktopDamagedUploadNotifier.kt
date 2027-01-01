package com.azizaeffendi.shobatdrive.desktop.transfer

import com.azizaeffendi.shobatdrive.core.transfer.DamagedUploadNotifier
import com.azizaeffendi.shobatdrive.core.transfer.DamagedUploads

class DesktopDamagedUploadNotifier(
    private val damagedUploads: DamagedUploads
) : DamagedUploadNotifier {

    override suspend fun report(fileName: String, chatId: Long?) = damagedUploads.add(fileName)
}
