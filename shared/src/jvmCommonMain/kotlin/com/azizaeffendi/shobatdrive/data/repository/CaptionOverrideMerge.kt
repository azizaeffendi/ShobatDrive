package com.azizaeffendi.shobatdrive.data.repository

import com.azizaeffendi.shobatdrive.data.remote.telegram.RemoteCaptionOverride

internal object CaptionOverrideMerge {

    fun merge(vararg sources: List<RemoteCaptionOverride>): List<RemoteCaptionOverride> =
        sources.asList().flatten()
            .groupBy { it.messageId }
            .map { (_, copies) -> copies.maxWith(compareBy({ it.clock }, { it.caption })) }
            .sortedBy { it.messageId }
}
