package com.azizaeffendi.shobatdrive.data.mapper

import com.azizaeffendi.shobatdrive.data.local.dao.FolderWithCount
import com.azizaeffendi.shobatdrive.data.local.entity.FolderEntity
import com.azizaeffendi.shobatdrive.domain.model.DriveFolder

fun FolderEntity.toDomain(): DriveFolder = DriveFolder(
    id = id,
    parentId = parentId,
    name = name,
    isHidden = isHidden,
    isArchived = isArchived,
    isFavorite = isFavorite,
    isAvailableOffline = isAvailableOffline,
    icon = icon,
    trashedAt = trashedAt,
    createdAt = createdAt,
    modifiedAt = modifiedAt
)

fun FolderWithCount.toDomain(): DriveFolder = folder.toDomain().copy(
    fileCount = fileCount,
    folderCount = folderCount
)
