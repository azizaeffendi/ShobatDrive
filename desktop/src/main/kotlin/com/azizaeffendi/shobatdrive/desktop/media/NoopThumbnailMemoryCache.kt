package com.azizaeffendi.shobatdrive.desktop.media

import com.azizaeffendi.shobatdrive.core.media.ThumbnailMemoryCache

class NoopThumbnailMemoryCache : ThumbnailMemoryCache {

    override fun remove(fileId: String) {
    }

    override fun clear() {
    }
}
