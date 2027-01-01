package com.azizaeffendi.shobatdrive.presentation.home

import com.azizaeffendi.shobatdrive.domain.model.DriveChannel
import com.azizaeffendi.shobatdrive.domain.model.UserPreferences

internal data class HomeSettings(
    val prefs: UserPreferences,
    val syncing: Boolean,
    val activeDrive: DriveChannel?,
    val charging: Boolean
)
