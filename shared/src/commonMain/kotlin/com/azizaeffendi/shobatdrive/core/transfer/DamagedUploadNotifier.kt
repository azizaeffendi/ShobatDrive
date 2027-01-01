package com.azizaeffendi.shobatdrive.core.transfer

fun interface DamagedUploadNotifier {
    suspend fun report(fileName: String, chatId: Long?)
}
