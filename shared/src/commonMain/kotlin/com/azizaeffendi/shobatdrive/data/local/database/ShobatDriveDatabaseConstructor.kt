package com.azizaeffendi.shobatdrive.data.local.database

import androidx.room.RoomDatabaseConstructor

@Suppress("KotlinNoActualForExpect")
expect object ShobatDriveDatabaseConstructor : RoomDatabaseConstructor<ShobatDriveDatabase> {
    override fun initialize(): ShobatDriveDatabase
}
