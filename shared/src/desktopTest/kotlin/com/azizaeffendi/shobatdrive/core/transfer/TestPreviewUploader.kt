package com.azizaeffendi.shobatdrive.core.transfer

import com.azizaeffendi.shobatdrive.core.crypto.StreamCrypto
import com.azizaeffendi.shobatdrive.core.media.ThumbnailMemoryCache
import com.azizaeffendi.shobatdrive.core.media.ThumbnailStore
import com.azizaeffendi.shobatdrive.core.telegram.TelegramClient
import com.azizaeffendi.shobatdrive.data.local.database.ShobatDriveDatabase
import com.azizaeffendi.shobatdrive.data.remote.telegram.ManifestCodec
import com.azizaeffendi.shobatdrive.data.repository.ActiveChannel
import com.azizaeffendi.shobatdrive.data.repository.FileManifestPublisher
import com.azizaeffendi.shobatdrive.data.repository.FolderPathResolver
import com.azizaeffendi.shobatdrive.testing.testDriveKeys
import com.azizaeffendi.shobatdrive.testing.unused

internal fun testPreviewUploader(
    database: ShobatDriveDatabase,
    telegram: TelegramClient = unused(),
    thumbnails: ThumbnailStore = unused()
): PreviewUploader = PreviewUploader(
    telegramClient = telegram,
    driveKeys = testDriveKeys(),
    streamCrypto = StreamCrypto(),
    thumbnailStore = thumbnails,
    storagePaths = unused(),
    fileDao = database.fileDao(),
    thumbnailDao = database.thumbnailDao(),
    thumbnailMemoryCache = object : ThumbnailMemoryCache {
        override fun remove(fileId: String) = Unit
        override fun clear() = Unit
    },
    manifestPublisher = FileManifestPublisher(
        telegram,
        ManifestCodec(StreamCrypto(), testDriveKeys()),
        FolderPathResolver(
            database.folderDao(),
            ActiveChannel(unused()),
            database.folderTombstoneDao()
        ),
        database.filePartDao(),
        database.captionOverrideDao()
    )
)
