package com.azizaeffendi.shobatdrive.domain.usecase

import com.azizaeffendi.shobatdrive.core.common.AppResult
import com.azizaeffendi.shobatdrive.domain.repository.TransferRepository
import com.azizaeffendi.shobatdrive.testing.unused

internal class FakeTransferRepository : TransferRepository by unused() {
    val downloads = mutableListOf<String>()

    override suspend fun enqueueDownload(fileId: String, priority: Int): AppResult<String> {
        downloads += fileId
        return AppResult.Success(fileId)
    }
}
