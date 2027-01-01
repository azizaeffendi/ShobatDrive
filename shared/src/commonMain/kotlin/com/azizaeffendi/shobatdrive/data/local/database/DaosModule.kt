package com.azizaeffendi.shobatdrive.data.local.database

import org.koin.dsl.module

val daosModule = module {
    single { get<ShobatDriveDatabase>().storageChannelDao() }
    single { get<ShobatDriveDatabase>().fileDao() }
    single { get<ShobatDriveDatabase>().folderDao() }
    single { get<ShobatDriveDatabase>().transferDao() }
    single { get<ShobatDriveDatabase>().backupDao() }
    single { get<ShobatDriveDatabase>().exclusionDao() }
    single { get<ShobatDriveDatabase>().thumbnailDao() }
    single { get<ShobatDriveDatabase>().cacheDao() }
    single { get<ShobatDriveDatabase>().pendingDeleteDao() }
    single { get<ShobatDriveDatabase>().filePartDao() }
    single { get<ShobatDriveDatabase>().proxyDao() }
    single { get<ShobatDriveDatabase>().folderTombstoneDao() }
    single { get<ShobatDriveDatabase>().playbackPositionDao() }
    single { get<ShobatDriveDatabase>().captionOverrideDao() }
}
