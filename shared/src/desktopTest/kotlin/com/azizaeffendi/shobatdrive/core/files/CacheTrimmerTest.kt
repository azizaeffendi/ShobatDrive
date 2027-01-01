package com.azizaeffendi.shobatdrive.core.files

import com.azizaeffendi.shobatdrive.core.media.FakeDisk
import com.azizaeffendi.shobatdrive.core.media.SparseTelegram
import com.azizaeffendi.shobatdrive.data.repository.FakeSettings
import com.azizaeffendi.shobatdrive.domain.model.UserPreferences
import com.azizaeffendi.shobatdrive.domain.repository.CacheRepository
import com.azizaeffendi.shobatdrive.testing.unused
import java.util.concurrent.atomic.AtomicInteger
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

class CacheTrimmerTest {

    @get:Rule
    val folder = TemporaryFolder()

    private val trims = AtomicInteger()

    @Test
    fun `opening a stored video trims nothing`() = runBlocking {
        val stored = folder.newFile().path

        trimmer(SparseTelegram(SIZE, localPath = stored)).makeRoomFor(listOf("remote"))

        assertEquals(0, trims.get())
    }

    @Test
    fun `opening a video that has to be streamed makes room`() = runBlocking {
        trimmer(SparseTelegram(SIZE)).makeRoomFor(listOf("remote"))

        assertEquals(1, trims.get())
    }

    private fun trimmer(telegram: SparseTelegram) = CacheTrimmer(
        telegramClient = telegram,
        cacheRepository = object : CacheRepository by unused() {
            override suspend fun enforceLimit(maxBytes: Long) {
                trims.incrementAndGet()
            }
        },
        settingsRepository = FakeSettings(UserPreferences()),
        storageInspector = StorageInspector(FakeDisk(SIZE) { SIZE })
    )

    private companion object {
        const val SIZE = 1024L * 1024 * 1024
    }
}
