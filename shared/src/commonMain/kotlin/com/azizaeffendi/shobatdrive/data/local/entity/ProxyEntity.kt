package com.azizaeffendi.shobatdrive.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.azizaeffendi.shobatdrive.core.telegram.TelegramProxyType

@Entity(tableName = "proxies")
data class ProxyEntity(
    @PrimaryKey val id: String,
    val label: String,
    val type: TelegramProxyType,
    val host: String,
    val port: Int,
    val username: String? = null,
    val password: String? = null,
    val secret: String? = null,
    val addedAt: Long
)
