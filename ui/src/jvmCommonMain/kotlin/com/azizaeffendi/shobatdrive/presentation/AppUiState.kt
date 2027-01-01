package com.azizaeffendi.shobatdrive.presentation

import com.azizaeffendi.shobatdrive.domain.model.AppTheme
import com.azizaeffendi.shobatdrive.domain.model.AppLanguage
import com.azizaeffendi.shobatdrive.domain.model.ThemeColor
import com.azizaeffendi.shobatdrive.domain.model.ThemeStyle

data class AppUiState(
    val loading: Boolean = true,
    val onboardingComplete: Boolean = false,
    val theme: AppTheme = AppTheme.SYSTEM,
    val language: AppLanguage = AppLanguage.SYSTEM,
    val themeColor: ThemeColor? = null,
    val themeStyle: ThemeStyle = ThemeStyle.VIBRANT,
    val pureBlack: Boolean = false,
    val liquidGlass: Boolean = false,
    val compactLayout: Boolean = false,
    val locked: Boolean = false
)
