package com.azizaeffendi.shobatdrive.data.repository

import com.azizaeffendi.shobatdrive.core.crypto.DriveKeys
import com.azizaeffendi.shobatdrive.core.telegram.TelegramSession
import com.azizaeffendi.shobatdrive.data.remote.telegram.ManifestCodec
import com.azizaeffendi.shobatdrive.domain.repository.BackupRepository
import com.azizaeffendi.shobatdrive.domain.repository.CacheRepository
import com.azizaeffendi.shobatdrive.domain.repository.ChannelRepository
import com.azizaeffendi.shobatdrive.domain.repository.ExclusionRepository
import com.azizaeffendi.shobatdrive.domain.repository.FileRepository
import com.azizaeffendi.shobatdrive.domain.repository.KeyBackupRepository
import com.azizaeffendi.shobatdrive.domain.repository.PlaybackPositionRepository
import com.azizaeffendi.shobatdrive.domain.repository.ProxyRepository
import com.azizaeffendi.shobatdrive.domain.repository.SettingsRepository
import com.azizaeffendi.shobatdrive.domain.repository.SyncRepository
import com.azizaeffendi.shobatdrive.domain.repository.TelegramAuthRepository
import com.azizaeffendi.shobatdrive.domain.repository.TransferRepository
import com.azizaeffendi.shobatdrive.domain.repository.TrashRepository
import com.azizaeffendi.shobatdrive.core.files.MergedFolders
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val repositoryModule = module {
    singleOf(::DriveKeys)
    singleOf(::ManifestCodec)
    singleOf(::ActiveChannel)
    singleOf(::ChannelOwnership)
    singleOf(::FolderOwnershipRepair)
    singleOf(::FileManifestPublisher)
    singleOf(::FolderPathResolver)
    singleOf(::EmptyBackupFolders)
    singleOf(::MergedFolders)
    singleOf(::FolderMerger)
    singleOf(::IndexSnapshot)
    singleOf(::FolderStateSynchronizer)
    singleOf(::SettingsRepositoryImpl) bind SettingsRepository::class
    singleOf(::FileRepositoryImpl) bind FileRepository::class
    singleOf(::TrashRepositoryImpl) bind TrashRepository::class
    singleOf(::TransferRepositoryImpl) bind TransferRepository::class
    singleOf(::BackupRepositoryImpl) bind BackupRepository::class
    singleOf(::ExclusionRepositoryImpl) bind ExclusionRepository::class
    singleOf(::TelegramAuthRepositoryImpl) bind TelegramAuthRepository::class
    singleOf(::TelegramSession)
    singleOf(::ProxyRepositoryImpl) bind ProxyRepository::class
    singleOf(::SyncRepositoryImpl) bind SyncRepository::class
    singleOf(::ChannelRepositoryImpl) bind ChannelRepository::class
    singleOf(::CacheRepositoryImpl) bind CacheRepository::class
    singleOf(::KeyBackupRepositoryImpl) bind KeyBackupRepository::class
    singleOf(::PlaybackPositionRepositoryImpl) bind PlaybackPositionRepository::class
}
