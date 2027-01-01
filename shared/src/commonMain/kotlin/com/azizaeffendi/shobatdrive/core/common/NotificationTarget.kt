package com.azizaeffendi.shobatdrive.core.common

data class NotificationTarget(
    val destination: String,
    val chatId: Long? = null
)
