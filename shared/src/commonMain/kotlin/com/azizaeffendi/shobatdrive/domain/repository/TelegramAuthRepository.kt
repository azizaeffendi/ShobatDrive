package com.azizaeffendi.shobatdrive.domain.repository

import com.azizaeffendi.shobatdrive.core.common.AppResult
import com.azizaeffendi.shobatdrive.core.telegram.TelegramAuthState
import com.azizaeffendi.shobatdrive.core.telegram.TelegramConnectionState
import com.azizaeffendi.shobatdrive.core.telegram.TelegramCredentials
import com.azizaeffendi.shobatdrive.core.telegram.TelegramUser
import com.azizaeffendi.shobatdrive.domain.model.CountryList
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

interface TelegramAuthRepository {

    val authState: StateFlow<TelegramAuthState>

    val sessionRevoked: Flow<Unit>

    val connectionState: StateFlow<TelegramConnectionState>

    fun hasCredentials(): Flow<Boolean>

    suspend fun configure(credentials: TelegramCredentials): AppResult<Unit>

    suspend fun startFromStoredCredentials(): AppResult<Boolean>

    suspend fun countries(): AppResult<CountryList>

    suspend fun submitPhoneNumber(phoneNumber: String): AppResult<Unit>

    suspend fun requestQrCodeAuthentication(): AppResult<Unit>

    suspend fun restartAuthentication(): AppResult<Unit>

    suspend fun submitEmailAddress(email: String): AppResult<Unit>

    suspend fun submitEmailCode(code: String): AppResult<Unit>

    suspend fun submitCode(code: String): AppResult<Unit>

    suspend fun submitPassword(password: String): AppResult<Unit>

    suspend fun resendCode(): AppResult<Unit>

    suspend fun logout(): AppResult<Unit>

    suspend fun getCurrentUser(): AppResult<TelegramUser>
}
