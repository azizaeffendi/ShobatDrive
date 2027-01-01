package com.azizaeffendi.shobatdrive.desktop.transfer

import com.azizaeffendi.shobatdrive.core.transfer.BackupResumeScheduler

class DesktopBackupResumeScheduler : BackupResumeScheduler {
    override fun resumeWhen(chargingOnly: Boolean, wifiOnly: Boolean) = Unit
}
