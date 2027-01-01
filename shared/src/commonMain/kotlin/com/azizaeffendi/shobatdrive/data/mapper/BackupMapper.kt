package com.azizaeffendi.shobatdrive.data.mapper

import com.azizaeffendi.shobatdrive.data.local.entity.BackupSessionEntity
import com.azizaeffendi.shobatdrive.domain.model.BackupSession

fun BackupSessionEntity.toDomain(): BackupSession = BackupSession(
    id = id,
    trigger = trigger,
    status = status,
    totalFiles = totalFiles,
    completedFiles = completedFiles,
    failedFiles = failedFiles,
    skippedFiles = skippedFiles,
    totalBytes = totalBytes,
    transferredBytes = transferredBytes,
    startedAt = startedAt,
    completedAt = completedAt,
    chatId = chatId
)
