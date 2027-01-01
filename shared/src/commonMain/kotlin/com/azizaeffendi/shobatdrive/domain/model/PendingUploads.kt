package com.azizaeffendi.shobatdrive.domain.model

import com.azizaeffendi.shobatdrive.core.common.AppError

data class PendingUploads(
    val queued: Int,
    val removed: Int = 0,
    val unavailable: Int = 0,
    val rejection: AppError? = null
)
