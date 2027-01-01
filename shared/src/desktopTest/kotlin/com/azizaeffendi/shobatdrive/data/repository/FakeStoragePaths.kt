package com.azizaeffendi.shobatdrive.data.repository

import com.azizaeffendi.shobatdrive.core.files.AppStoragePaths
import com.azizaeffendi.shobatdrive.testing.unused
import java.io.File

internal class FakeStoragePaths : AppStoragePaths by unused() {
    private val root = File.createTempFile("shobatdrive-paths", "").also {
        it.delete()
        it.mkdirs()
    }

    override val cacheDir: File = File(root, "cache").also { it.mkdirs() }
    override val filesDir: File = File(root, "files").also { it.mkdirs() }
}
