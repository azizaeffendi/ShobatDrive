package com.azizaeffendi.shobatdrive.desktop.di

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.room.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.azizaeffendi.shobatdrive.core.crypto.CredentialCipher
import com.azizaeffendi.shobatdrive.core.crypto.FileWrappedKeyRepository
import com.azizaeffendi.shobatdrive.core.crypto.KeyBackupCodec
import com.azizaeffendi.shobatdrive.core.crypto.PassphraseKdf
import com.azizaeffendi.shobatdrive.core.crypto.SecureFileDeleter
import com.azizaeffendi.shobatdrive.core.crypto.StreamCrypto
import com.azizaeffendi.shobatdrive.core.crypto.TdlibDatabaseKeyProviderImpl
import com.azizaeffendi.shobatdrive.core.crypto.WrappedKeyRepository
import com.azizaeffendi.shobatdrive.core.dispatchers.DefaultDispatcherProvider
import com.azizaeffendi.shobatdrive.core.dispatchers.DispatcherProvider
import com.azizaeffendi.shobatdrive.core.files.AppStoragePaths
import com.azizaeffendi.shobatdrive.core.files.DownloadWriter
import com.azizaeffendi.shobatdrive.core.files.FileImporter
import com.azizaeffendi.shobatdrive.core.files.LocalCopyDeleter
import com.azizaeffendi.shobatdrive.core.files.PendingShare
import com.azizaeffendi.shobatdrive.core.files.SpaceCleanupScheduler
import com.azizaeffendi.shobatdrive.core.files.sharedFilesModule
import com.azizaeffendi.shobatdrive.core.logging.debugLogModule
import com.azizaeffendi.shobatdrive.core.media.ChannelPhotoPreparer
import com.azizaeffendi.shobatdrive.core.media.MediaMetadataExtractor
import com.azizaeffendi.shobatdrive.core.media.ThumbnailMemoryCache
import com.azizaeffendi.shobatdrive.core.media.ThumbnailStore
import com.azizaeffendi.shobatdrive.core.network.NetworkMonitor
import com.azizaeffendi.shobatdrive.core.permissions.PermissionChecker
import com.azizaeffendi.shobatdrive.core.power.PowerMonitor
import com.azizaeffendi.shobatdrive.core.proxy.ProxyProbe
import com.azizaeffendi.shobatdrive.core.publish.PublishOutboxDrainer
import com.azizaeffendi.shobatdrive.core.publish.PublishScheduler
import com.azizaeffendi.shobatdrive.core.security.AppLockManager
import com.azizaeffendi.shobatdrive.core.telegram.DesktopTelegramClient
import com.azizaeffendi.shobatdrive.core.telegram.TdlibDatabaseKeyProvider
import com.azizaeffendi.shobatdrive.core.telegram.TelegramClient
import com.azizaeffendi.shobatdrive.core.telegram.TelegramPacer
import com.azizaeffendi.shobatdrive.core.transfer.BackupIssueNotifier
import com.azizaeffendi.shobatdrive.core.transfer.BackupResumeScheduler
import com.azizaeffendi.shobatdrive.core.transfer.BackupSessionTracker
import com.azizaeffendi.shobatdrive.core.transfer.CountingBackupSessionTracker
import com.azizaeffendi.shobatdrive.core.transfer.DamagedUploadNotifier
import com.azizaeffendi.shobatdrive.core.transfer.MaintenanceScheduler
import com.azizaeffendi.shobatdrive.core.transfer.TransferErrorMessages
import com.azizaeffendi.shobatdrive.core.transfer.TransferScheduler
import com.azizaeffendi.shobatdrive.core.transfer.transferEngineModule
import com.azizaeffendi.shobatdrive.core.update.UpdateChecker
import com.azizaeffendi.shobatdrive.core.update.UpdateNotices
import com.azizaeffendi.shobatdrive.data.local.database.MIGRATION_10_11
import com.azizaeffendi.shobatdrive.data.local.database.MIGRATION_11_12
import com.azizaeffendi.shobatdrive.data.local.database.MIGRATION_12_13
import com.azizaeffendi.shobatdrive.data.local.database.MIGRATION_13_14
import com.azizaeffendi.shobatdrive.data.local.database.MIGRATION_14_15
import com.azizaeffendi.shobatdrive.data.local.database.MIGRATION_15_16
import com.azizaeffendi.shobatdrive.data.local.database.MIGRATION_16_17
import com.azizaeffendi.shobatdrive.data.local.database.MIGRATION_17_18
import com.azizaeffendi.shobatdrive.data.local.database.MIGRATION_18_19
import com.azizaeffendi.shobatdrive.data.local.database.MIGRATION_19_20
import com.azizaeffendi.shobatdrive.data.local.database.MIGRATION_20_21
import com.azizaeffendi.shobatdrive.data.local.database.MIGRATION_21_22
import com.azizaeffendi.shobatdrive.data.local.database.MIGRATION_22_23
import com.azizaeffendi.shobatdrive.data.local.database.MIGRATION_23_24
import com.azizaeffendi.shobatdrive.data.local.database.MIGRATION_24_25
import com.azizaeffendi.shobatdrive.data.local.database.MIGRATION_25_26
import com.azizaeffendi.shobatdrive.data.local.database.MIGRATION_26_27
import com.azizaeffendi.shobatdrive.data.local.database.MIGRATION_27_28
import com.azizaeffendi.shobatdrive.data.local.database.MIGRATION_28_29
import com.azizaeffendi.shobatdrive.data.local.database.MIGRATION_1_2
import com.azizaeffendi.shobatdrive.data.local.database.MIGRATION_29_30
import com.azizaeffendi.shobatdrive.data.local.database.MIGRATION_30_31
import com.azizaeffendi.shobatdrive.data.local.database.MIGRATION_31_32
import com.azizaeffendi.shobatdrive.data.local.database.MIGRATION_2_3
import com.azizaeffendi.shobatdrive.data.local.database.MIGRATION_3_4
import com.azizaeffendi.shobatdrive.data.local.database.MIGRATION_4_5
import com.azizaeffendi.shobatdrive.data.local.database.MIGRATION_5_6
import com.azizaeffendi.shobatdrive.data.local.database.MIGRATION_6_7
import com.azizaeffendi.shobatdrive.data.local.database.MIGRATION_7_8
import com.azizaeffendi.shobatdrive.data.local.database.MIGRATION_8_9
import com.azizaeffendi.shobatdrive.data.local.database.MIGRATION_9_10
import com.azizaeffendi.shobatdrive.data.local.database.ShobatDriveDatabase
import com.azizaeffendi.shobatdrive.data.local.database.daosModule
import com.azizaeffendi.shobatdrive.data.repository.LocalDataWiper
import com.azizaeffendi.shobatdrive.data.repository.repositoryModule
import com.azizaeffendi.shobatdrive.desktop.BuildInfo
import com.azizaeffendi.shobatdrive.desktop.DesktopPlatformCapabilities
import com.azizaeffendi.shobatdrive.desktop.power.DesktopPowerSaveMonitor
import com.azizaeffendi.shobatdrive.desktop.crypto.DpapiCredentialCipher
import com.azizaeffendi.shobatdrive.desktop.crypto.LocalKeyCredentialCipher
import com.azizaeffendi.shobatdrive.desktop.data.DesktopLocalDataWiper
import com.azizaeffendi.shobatdrive.desktop.files.DesktopDownloadWriter
import com.azizaeffendi.shobatdrive.desktop.files.DesktopFileImporter
import com.azizaeffendi.shobatdrive.desktop.files.DesktopLocalCopyDeleter
import com.azizaeffendi.shobatdrive.desktop.files.DesktopPendingShare
import com.azizaeffendi.shobatdrive.desktop.files.DesktopSpaceCleanupScheduler
import com.azizaeffendi.shobatdrive.desktop.files.DesktopStandardFolderPaths
import com.azizaeffendi.shobatdrive.desktop.files.DesktopStoragePaths
import com.azizaeffendi.shobatdrive.desktop.media.DesktopChannelPhotoPreparer
import com.azizaeffendi.shobatdrive.desktop.media.DesktopMediaMetadataExtractor
import com.azizaeffendi.shobatdrive.desktop.media.DesktopThumbnailStore
import com.azizaeffendi.shobatdrive.desktop.media.ExternalMediaPlayer
import com.azizaeffendi.shobatdrive.desktop.media.MediaStreamServer
import com.azizaeffendi.shobatdrive.desktop.media.NoopThumbnailMemoryCache
import com.azizaeffendi.shobatdrive.desktop.network.DesktopNetworkMonitor
import com.azizaeffendi.shobatdrive.desktop.permissions.DesktopPermissionChecker
import com.azizaeffendi.shobatdrive.desktop.power.DesktopPowerMonitor
import com.azizaeffendi.shobatdrive.desktop.publish.DesktopPublishScheduler
import com.azizaeffendi.shobatdrive.desktop.startup.DesktopAutoStart
import com.azizaeffendi.shobatdrive.desktop.transfer.DesktopBackupIssueNotifier
import com.azizaeffendi.shobatdrive.desktop.transfer.DesktopBackupResumeScheduler
import com.azizaeffendi.shobatdrive.desktop.transfer.DesktopDamagedUploadNotifier
import com.azizaeffendi.shobatdrive.desktop.transfer.DesktopFolderWatcher
import com.azizaeffendi.shobatdrive.desktop.transfer.DesktopMaintenanceScheduler
import com.azizaeffendi.shobatdrive.desktop.transfer.DesktopTransferErrorMessages
import com.azizaeffendi.shobatdrive.desktop.transfer.DesktopTransferScheduler
import com.azizaeffendi.shobatdrive.desktop.tray.DesktopBackgroundPolicy
import com.azizaeffendi.shobatdrive.domain.usecase.useCaseModule
import com.azizaeffendi.shobatdrive.presentation.di.sharedUiModule
import com.azizaeffendi.shobatdrive.presentation.platform.PlatformCapabilities
import com.azizaeffendi.shobatdrive.presentation.platform.PowerSaveMonitor
import com.azizaeffendi.shobatdrive.presentation.platform.StandardFolderPaths
import java.io.File
import kotlinx.coroutines.Dispatchers
import okio.Path.Companion.toOkioPath
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val desktopModule = module {
    includes(
        daosModule,
        repositoryModule,
        useCaseModule,
        sharedFilesModule,
        debugLogModule,
        transferEngineModule,
        sharedUiModule
    )

    singleOf(::DesktopStoragePaths) bind AppStoragePaths::class

    single<CredentialCipher> {
        val os = System.getProperty("os.name").orEmpty().lowercase()
        if (os.contains("win")) DpapiCredentialCipher() else LocalKeyCredentialCipher(get())
    }

    singleOf(::FileWrappedKeyRepository) bind WrappedKeyRepository::class
    singleOf(::TdlibDatabaseKeyProviderImpl) bind TdlibDatabaseKeyProvider::class
    singleOf(::DefaultDispatcherProvider) bind DispatcherProvider::class
    singleOf(::StreamCrypto)
    singleOf(::SecureFileDeleter)
    singleOf(::PassphraseKdf)
    singleOf(::KeyBackupCodec)
    singleOf(::TelegramPacer)
    singleOf(::ProxyProbe)
    singleOf(::AppLockManager)
    single { UpdateChecker(BuildInfo.VERSION) }
    singleOf(::UpdateNotices)
    singleOf(::DesktopPermissionChecker) bind PermissionChecker::class
    singleOf(::DesktopStandardFolderPaths) bind StandardFolderPaths::class
    singleOf(::DesktopPlatformCapabilities) bind PlatformCapabilities::class
    singleOf(::DesktopPowerSaveMonitor) bind PowerSaveMonitor::class
    singleOf(::PublishOutboxDrainer)
    singleOf(::DesktopNetworkMonitor) bind NetworkMonitor::class
    singleOf(::DesktopPowerMonitor) bind PowerMonitor::class
    singleOf(::DesktopTransferErrorMessages) bind TransferErrorMessages::class
    singleOf(::DesktopBackupIssueNotifier) bind BackupIssueNotifier::class
    singleOf(::DesktopDamagedUploadNotifier) bind DamagedUploadNotifier::class
    singleOf(::DesktopDownloadWriter) bind DownloadWriter::class
    single { MediaStreamServer() }
    singleOf(::ExternalMediaPlayer)
    singleOf(::DesktopFileImporter) bind FileImporter::class
    singleOf(::DesktopPendingShare) bind PendingShare::class
    singleOf(::DesktopLocalCopyDeleter) bind LocalCopyDeleter::class
    singleOf(::DesktopSpaceCleanupScheduler) bind SpaceCleanupScheduler::class
    singleOf(::DesktopMediaMetadataExtractor) bind MediaMetadataExtractor::class
    singleOf(::DesktopThumbnailStore) bind ThumbnailStore::class
    singleOf(::DesktopChannelPhotoPreparer) bind ChannelPhotoPreparer::class
    singleOf(::NoopThumbnailMemoryCache) bind ThumbnailMemoryCache::class
    singleOf(::CountingBackupSessionTracker) bind BackupSessionTracker::class
    singleOf(::DesktopTransferScheduler) bind TransferScheduler::class
    singleOf(::DesktopBackupResumeScheduler) bind BackupResumeScheduler::class
    singleOf(::DesktopMaintenanceScheduler) bind MaintenanceScheduler::class
    singleOf(::DesktopFolderWatcher)
    singleOf(::DesktopAutoStart)
    singleOf(::DesktopBackgroundPolicy)
    singleOf(::DesktopLocalDataWiper) bind LocalDataWiper::class
    singleOf(::DesktopPublishScheduler) bind PublishScheduler::class

    single<TelegramClient> {
        DesktopTelegramClient(get(), get(), get(), BuildInfo.VERSION)
    }

    single<DataStore<Preferences>> {
        val storagePaths = get<AppStoragePaths>()
        PreferenceDataStoreFactory.createWithPath {
            File(File(storagePaths.filesDir, "datastore"), "settings.preferences_pb")
                .apply { parentFile?.mkdirs() }
                .toOkioPath()
        }
    }

    single<ShobatDriveDatabase> {
        val storagePaths = get<AppStoragePaths>()
        Room.databaseBuilder<ShobatDriveDatabase>(
            name = File(storagePaths.filesDir, "shobatdrive.db").absolutePath
        )
            .addMigrations(
                MIGRATION_1_2,
                MIGRATION_2_3,
                MIGRATION_3_4,
                MIGRATION_4_5,
                MIGRATION_5_6,
                MIGRATION_6_7,
                MIGRATION_7_8,
                MIGRATION_8_9,
                MIGRATION_9_10,
                MIGRATION_10_11,
                MIGRATION_11_12,
                MIGRATION_12_13,
                MIGRATION_13_14,
                MIGRATION_14_15,
                MIGRATION_15_16,
                MIGRATION_16_17,
                MIGRATION_17_18,
                MIGRATION_18_19,
                MIGRATION_19_20,
                MIGRATION_20_21,
                MIGRATION_21_22,
                MIGRATION_22_23,
                MIGRATION_23_24,
                MIGRATION_24_25,
                MIGRATION_25_26,
                MIGRATION_26_27,
                MIGRATION_27_28,
                MIGRATION_28_29,
                MIGRATION_29_30,
                MIGRATION_30_31,
                MIGRATION_31_32
            )
            .setDriver(BundledSQLiteDriver())
            .setQueryCoroutineContext(Dispatchers.IO)
            .build()
    }
}
