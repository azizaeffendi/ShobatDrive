package com.azizaeffendi.shobatdrive.data.repository

import com.azizaeffendi.shobatdrive.core.publish.PublishScheduler

internal class CountingScheduler : PublishScheduler {
    var kicks = 0

    override fun kick() {
        kicks++
    }
}
