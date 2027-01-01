package com.azizaeffendi.shobatdrive.core.transfer

import com.azizaeffendi.shobatdrive.core.crypto.SecureFileDeleter
import com.azizaeffendi.shobatdrive.core.crypto.StreamCrypto
import com.azizaeffendi.shobatdrive.core.files.FileImporter
import com.azizaeffendi.shobatdrive.core.network.NetworkStatus
import com.azizaeffendi.shobatdrive.core.telegram.TelegramClient
import com.azizaeffendi.shobatdrive.core.telegram.TelegramPacer
import com.azizaeffendi.shobatdrive.data.local.database.ShobatDriveDatabase
import com.azizaeffendi.shobatdrive.data.remote.telegram.ManifestCodec
import com.azizaeffendi.shobatdrive.data.repository.ActiveChannel
import com.azizaeffendi.shobatdrive.data.repository.CountingScheduler
import com.azizaeffendi.shobatdrive.data.repository.FakeSettings
import com.azizaeffendi.shobatdrive.data.repository.FolderPathResolver
import com.azizaeffendi.shobatdrive.domain.model.UserPreferences
import com.azizaeffendi.shobatdrive.testing.testDriveKeys
import com.azizaeffendi.shobatdrive.testing.unused

internal fun testDrainer(
    database: ShobatDriveDatabase,
    prefs: UserPreferences = UserPreferences(),
    charging: Boolean = true,
    network: NetworkStatus = NetworkStatus.UNMETERED,
    resume: BackupResumeScheduler = RecordingBackupResumeScheduler(),
    telegram: TelegramClient = unused(),
    waits: RateLimitWaits = RateLimitWaits()
): TransferQueueDrainer {
    val transfers = database.transferDao()
    val settings = FakeSettings(prefs.copy(transferRetryCount = 0))
    val codec = ManifestCodec(StreamCrypto(), testDriveKeys())

    val partUploader = testPartUploader(database, codec)

    val executor = TransferExecutor(
        messages = namedErrorMessages(),
        storagePaths = unused(),
        telegramClient = telegram,
        transferDao = transfers,
        fileDao = database.fileDao(),
        backupDao = database.backupDao(),
        manifestCodec = codec,
        folderPathResolver = FolderPathResolver(
            database.folderDao(),
            ActiveChannel(settings),
            database.folderTombstoneDao()
        ),
        thumbnailStore = unused(),
        streamCrypto = StreamCrypto(),
        driveKeys = testDriveKeys(settings = settings),
        downloadWriter = unused(),
        fileImporter = unstagedImporter(),
        settingsRepository = settings,
        filePartDao = database.filePartDao(),
        partUploader = partUploader,
        partDownloader = PartDownloader(
            unused(), database.filePartDao(), StreamCrypto(), testDriveKeys(), unused()
        ),
        previewUploader = testPreviewUploader(database),
        localCopyDeleter = unused(),
        uploadVerifier = UploadVerifier(unused(), StreamCrypto(), testDriveKeys()),
        publishScheduler = CountingScheduler(),
        pacer = TelegramPacer()
    )

    return TransferQueueDrainer(
        transferDao = transfers,
        fileDao = database.fileDao(),
        transferExecutor = executor,
        backupSessionTracker = NoOpBackupSessionTracker(),
        settingsRepository = settings,
        networkMonitor = FakeNetworkMonitor(network),
        powerMonitor = FakePowerMonitor(charging),
        backupResumeScheduler = resume,
        damagedUploadNotifier = { _, _ -> },
        missingSourceCleaner = MissingSourceCleaner(
            fileDao = database.fileDao(),
            transferDao = transfers,
            backupDao = database.backupDao(),
            partUploader = partUploader,
            thumbnailDao = database.thumbnailDao(),
            secureFileDeleter = SecureFileDeleter(),
            backupSessionTracker = NoOpBackupSessionTracker(),
            storagePaths = unused()
        ),
        rateLimitWaits = waits
    )
}

private fun unstagedImporter(): FileImporter = object : FileImporter by unused() {
    override fun isStaged(path: String) = false
}

internal fun testPartUploader(database: ShobatDriveDatabase, codec: ManifestCodec): PartUploader =
    PartUploader(
        storagePaths = unused(),
        telegramClient = unused(),
        filePartDao = database.filePartDao(),
        manifestCodec = codec,
        streamCrypto = StreamCrypto(),
        driveKeys = testDriveKeys(),
        thumbnailStore = unused(),
        dispatchers = unused(),
        pendingDeleteDao = database.pendingDeleteDao(),
        publishScheduler = unused()
    )
