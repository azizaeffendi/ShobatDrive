package com.azizaeffendi.shobatdrive.data.mapper

import com.azizaeffendi.shobatdrive.data.local.entity.AlbumSummary
import com.azizaeffendi.shobatdrive.domain.model.MediaAlbum

fun AlbumSummary.toDomain(): MediaAlbum = MediaAlbum(
    folderId = folderId,
    name = name,
    itemCount = itemCount,
    coverFileId = coverFileId,
    latestAt = latestAt
)
