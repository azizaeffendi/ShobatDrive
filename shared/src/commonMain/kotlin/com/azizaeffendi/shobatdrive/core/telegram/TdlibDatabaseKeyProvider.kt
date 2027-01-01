package com.azizaeffendi.shobatdrive.core.telegram

interface TdlibDatabaseKeyProvider {
    fun databaseKey(): ByteArray
}
