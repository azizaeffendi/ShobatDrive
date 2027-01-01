package com.azizaeffendi.shobatdrive.core.media

interface ThumbnailMemoryCache {

    fun remove(fileId: String)

    fun clear()
}
