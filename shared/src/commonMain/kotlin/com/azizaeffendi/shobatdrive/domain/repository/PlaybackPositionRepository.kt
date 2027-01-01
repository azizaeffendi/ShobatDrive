package com.azizaeffendi.shobatdrive.domain.repository

interface PlaybackPositionRepository {

    suspend fun resumePosition(fileId: String): Long

    fun save(fileId: String, positionMs: Long, durationMs: Long)
}
