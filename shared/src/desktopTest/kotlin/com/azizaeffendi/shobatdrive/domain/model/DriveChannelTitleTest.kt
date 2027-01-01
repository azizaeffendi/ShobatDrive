package com.azizaeffendi.shobatdrive.domain.model

import com.azizaeffendi.shobatdrive.core.crypto.KeyBackupCodec
import com.azizaeffendi.shobatdrive.data.remote.telegram.IndexSnapshotFile
import com.azizaeffendi.shobatdrive.data.remote.telegram.RemoteFolderState
import com.azizaeffendi.shobatdrive.data.repository.KeyBackupRepositoryImpl
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class DriveChannelTitleTest {

    @Test
    fun `drives from both apps are recognised`() {
        listOf("ShobatDrive", "ShobatDrive Photos", "TeleDrive", "TeleDrive Photos").forEach {
            assertTrue(it, DriveChannel.isDriveTitle(it))
        }

        listOf("ShobatDriver", "TeleDrives", "My TeleDrive", "Photos", "").forEach {
            assertFalse(it, DriveChannel.isDriveTitle(it))
        }
    }

    @Test
    fun `only a bare title counts as unnamed`() {
        assertTrue(DriveChannel.isUnnamedDrive("ShobatDrive"))
        assertTrue(DriveChannel.isUnnamedDrive("TeleDrive"))
        assertFalse(DriveChannel.isUnnamedDrive("TeleDrive Photos"))
    }

    @Test
    fun `either prefix is left out of the name`() {
        assertEquals("Photos", DriveChannel.displayNameOf("ShobatDrive Photos"))
        assertEquals("Photos", DriveChannel.displayNameOf("TeleDrive Photos"))
        assertEquals("ShobatDrive", DriveChannel.displayNameOf("ShobatDrive"))
        assertEquals("TeleDrive", DriveChannel.displayNameOf("TeleDrive"))
        assertEquals("ShobatDrive", DriveChannel.displayNameOf(""))
        assertEquals("Renamed", DriveChannel.displayNameOf("Renamed"))
    }

    /** Changing any of these makes existing drives unreadable. */
    @Test
    fun `the channel format stays the one TeleDrive uses`() {
        assertEquals("teledrive.folders.json", RemoteFolderState.FILE_NAME)
        assertEquals("#teledrive-folders", RemoteFolderState.MARKER)
        assertEquals("teledrive.index.json.gz", IndexSnapshotFile.FILE_NAME)
        assertEquals("#teledrive-index", IndexSnapshotFile.MARKER)
        assertEquals("teledrive.keybackup", KeyBackupCodec.BACKUP_FILE_NAME)
        assertEquals("#teledrive-keybackup", KeyBackupRepositoryImpl.BACKUP_MARKER)
    }
}
