package com.azizaeffendi.shobatdrive.presentation.settings

import com.azizaeffendi.shobatdrive.core.telegram.TelegramConnectionState
import com.azizaeffendi.shobatdrive.core.telegram.TelegramUser
import com.azizaeffendi.shobatdrive.domain.model.UserPreferences
import com.azizaeffendi.shobatdrive.domain.repository.CacheStats

data class SettingsUiState(
    val preferences: UserPreferences = UserPreferences(),
    val user: TelegramUser? = null,
    val connection: TelegramConnectionState = TelegramConnectionState.CONNECTING,
    val cacheStats: CacheStats = CacheStats(0, 0, 0, 0, 0),
    val syncing: Boolean = false,
    val loading: Boolean = true
)
