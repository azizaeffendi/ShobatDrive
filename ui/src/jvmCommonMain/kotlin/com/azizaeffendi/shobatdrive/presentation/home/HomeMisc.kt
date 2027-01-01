package com.azizaeffendi.shobatdrive.presentation.home

import com.azizaeffendi.shobatdrive.core.network.NetworkStatus
import com.azizaeffendi.shobatdrive.core.permissions.AppPermission
import com.azizaeffendi.shobatdrive.core.telegram.TelegramConnectionState
import com.azizaeffendi.shobatdrive.domain.model.BackupHold
import com.azizaeffendi.shobatdrive.domain.model.BackupSession
import com.azizaeffendi.shobatdrive.domain.model.DriveChannel

internal data class HomeMisc(
    val syncing: Boolean,
    val session: BackupSession?,
    val connection: TelegramConnectionState,
    val network: NetworkStatus,
    val missing: List<AppPermission>,
    val activeDrive: DriveChannel?,
    val autoBackupEnabled: Boolean,
    val appLockEnabled: Boolean,
    val showArchivedSection: Boolean,
    val showHiddenSection: Boolean,
    val showRecentSection: Boolean,
    val backupHold: BackupHold?
)
