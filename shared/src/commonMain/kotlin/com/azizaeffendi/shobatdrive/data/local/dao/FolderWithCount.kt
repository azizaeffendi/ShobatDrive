package com.azizaeffendi.shobatdrive.data.local.dao

import androidx.room.Embedded
import com.azizaeffendi.shobatdrive.data.local.entity.FolderEntity

data class FolderWithCount(
    @Embedded val folder: FolderEntity,
    val fileCount: Int,
    val folderCount: Int
)
