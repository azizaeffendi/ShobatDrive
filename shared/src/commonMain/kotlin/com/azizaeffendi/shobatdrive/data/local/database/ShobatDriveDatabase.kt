package com.azizaeffendi.shobatdrive.data.local.database

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import com.azizaeffendi.shobatdrive.data.local.dao.BackupDao
import com.azizaeffendi.shobatdrive.data.local.dao.CacheDao
import com.azizaeffendi.shobatdrive.data.local.dao.CaptionOverrideDao
import com.azizaeffendi.shobatdrive.data.local.dao.ExclusionDao
import com.azizaeffendi.shobatdrive.data.local.dao.FileDao
import com.azizaeffendi.shobatdrive.data.local.dao.FilePartDao
import com.azizaeffendi.shobatdrive.data.local.dao.ProxyDao
import com.azizaeffendi.shobatdrive.data.local.dao.FolderDao
import com.azizaeffendi.shobatdrive.data.local.dao.FolderTombstoneDao
import com.azizaeffendi.shobatdrive.data.local.dao.PendingDeleteDao
import com.azizaeffendi.shobatdrive.data.local.dao.PlaybackPositionDao
import com.azizaeffendi.shobatdrive.data.local.dao.StorageChannelDao
import com.azizaeffendi.shobatdrive.data.local.dao.ThumbnailDao
import com.azizaeffendi.shobatdrive.data.local.dao.TransferDao
import com.azizaeffendi.shobatdrive.data.local.entity.BackupRecordEntity
import com.azizaeffendi.shobatdrive.data.local.entity.BackupSessionEntity
import com.azizaeffendi.shobatdrive.data.local.entity.CacheEntryEntity
import com.azizaeffendi.shobatdrive.data.local.entity.CaptionOverrideEntity
import com.azizaeffendi.shobatdrive.data.local.entity.ExclusionEntity
import com.azizaeffendi.shobatdrive.data.local.entity.FileEntity
import com.azizaeffendi.shobatdrive.data.local.entity.FilePartEntity
import com.azizaeffendi.shobatdrive.data.local.entity.ProxyEntity
import com.azizaeffendi.shobatdrive.data.local.entity.FolderEntity
import com.azizaeffendi.shobatdrive.data.local.entity.FolderTombstoneEntity
import com.azizaeffendi.shobatdrive.data.local.entity.PendingDeleteEntity
import com.azizaeffendi.shobatdrive.data.local.entity.PlaybackPositionEntity
import com.azizaeffendi.shobatdrive.data.local.entity.StorageChannelEntity
import com.azizaeffendi.shobatdrive.data.local.entity.ThumbnailEntity
import com.azizaeffendi.shobatdrive.data.local.entity.TransferEntity

@Database(
    entities = [
        FileEntity::class,
        FolderEntity::class,
        TransferEntity::class,
        BackupSessionEntity::class,
        BackupRecordEntity::class,
        ExclusionEntity::class,
        ThumbnailEntity::class,
        CacheEntryEntity::class,
        StorageChannelEntity::class,
        PendingDeleteEntity::class,
        FilePartEntity::class,
        ProxyEntity::class,
        FolderTombstoneEntity::class,
        PlaybackPositionEntity::class,
        CaptionOverrideEntity::class
    ],
    version = 32,
    exportSchema = true
)
@ConstructedBy(ShobatDriveDatabaseConstructor::class)
abstract class ShobatDriveDatabase : RoomDatabase() {
    abstract fun fileDao(): FileDao
    abstract fun folderDao(): FolderDao
    abstract fun transferDao(): TransferDao
    abstract fun backupDao(): BackupDao
    abstract fun exclusionDao(): ExclusionDao
    abstract fun thumbnailDao(): ThumbnailDao
    abstract fun cacheDao(): CacheDao
    abstract fun storageChannelDao(): StorageChannelDao
    abstract fun pendingDeleteDao(): PendingDeleteDao
    abstract fun filePartDao(): FilePartDao
    abstract fun proxyDao(): ProxyDao
    abstract fun folderTombstoneDao(): FolderTombstoneDao
    abstract fun playbackPositionDao(): PlaybackPositionDao
    abstract fun captionOverrideDao(): CaptionOverrideDao

    companion object {
        const val NAME = "shobatdrive.db"
    }
}
