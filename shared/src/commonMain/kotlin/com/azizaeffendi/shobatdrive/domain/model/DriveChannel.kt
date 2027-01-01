package com.azizaeffendi.shobatdrive.domain.model

data class DriveChannel(
    val chatId: Long,
    val title: String,
    val fileCount: Int,
    val remoteFileCount: Int,
    val storedBytes: Long,
    val backupFolders: Set<String>,
    val pausedBackupFolders: Set<String> = emptySet(),
    val replacingBackupFolders: Set<String> = emptySet(),
    val backupPaused: Boolean = false,
    val ownKey: Boolean = false,
    val keyReady: Boolean = false,
    val encryptUploads: Boolean = false,
    val photoPath: String?,
    val isActive: Boolean,
    val isIndexed: Boolean,
    val lastOpenedAt: Long,
    val lockedFiles: Int = 0
) {

    /** The part the user chose, empty for a drive that was never named. */
    val label: String
        get() = labelOf(title)

    val activeBackupFolders: Set<String>
        get() = backupFolders - pausedBackupFolders

    val backingUpFolders: Set<String>
        get() = if (backupPaused) emptySet() else activeBackupFolders

    val displayName: String
        get() = displayNameOf(title)

    companion object {
        const val DRIVE_PREFIX = "ShobatDrive"

        /** Drives made by TeleDrive, which share the channel format, keep this title. */
        const val TELEDRIVE_PREFIX = "TeleDrive"

        val PREFIXES = listOf(DRIVE_PREFIX, TELEDRIVE_PREFIX)

        fun isUnnamedDrive(title: String): Boolean = title in PREFIXES

        fun isDriveTitle(title: String): Boolean =
            PREFIXES.any { title == it || title.startsWith("$it ") }

        fun labelOf(title: String): String {
            val prefix = PREFIXES.firstOrNull { title.startsWith(it) } ?: return title.trim()
            return title.removePrefix(prefix).trim()
        }

        fun displayNameOf(title: String): String =
            labelOf(title).ifEmpty { title.trim().ifEmpty { DRIVE_PREFIX } }
    }
}
