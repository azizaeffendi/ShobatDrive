package com.azizaeffendi.shobatdrive.data.repository

data class FolderStatePull(
    val folderChanges: Int = 0,
    val changedOverrides: Set<Long> = emptySet()
)
