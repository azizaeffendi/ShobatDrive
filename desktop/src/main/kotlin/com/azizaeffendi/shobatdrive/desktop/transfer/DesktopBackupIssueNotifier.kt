package com.azizaeffendi.shobatdrive.desktop.transfer

import com.azizaeffendi.shobatdrive.core.transfer.BackupIssueNotifier

class DesktopBackupIssueNotifier : BackupIssueNotifier {

    override suspend fun foldersUnreadable(chatId: Long) = Unit

    override fun foldersReadable(chatId: Long) = Unit
}
