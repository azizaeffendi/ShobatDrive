package com.azizaeffendi.shobatdrive.presentation.home

import com.azizaeffendi.shobatdrive.domain.model.BackupSession

internal fun List<BackupSession>.ofDrive(chatId: Long?): BackupSession? =
    firstOrNull { it.chatId == chatId } ?: firstOrNull { it.chatId == null }
