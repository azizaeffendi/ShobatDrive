package com.azizaeffendi.shobatdrive.core.media

import com.azizaeffendi.shobatdrive.core.files.AppStoragePaths
import com.azizaeffendi.shobatdrive.testing.unused
import java.io.File

internal class FakeDisk(
    private val total: Long,
    private val used: () -> Long
) : AppStoragePaths by unused() {

    override val filesDir: File = object : File(".") {
        override fun getTotalSpace(): Long = total

        override fun getUsableSpace(): Long = total - used()
    }
}
