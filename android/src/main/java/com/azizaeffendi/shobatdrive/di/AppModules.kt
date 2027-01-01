package com.azizaeffendi.shobatdrive.di

import com.azizaeffendi.shobatdrive.core.common.commonModule
import com.azizaeffendi.shobatdrive.core.crypto.cryptoModule
import com.azizaeffendi.shobatdrive.core.dispatchers.dispatchersModule
import com.azizaeffendi.shobatdrive.core.files.filesModule
import com.azizaeffendi.shobatdrive.core.files.sharedFilesModule
import com.azizaeffendi.shobatdrive.core.logging.debugLogModule
import com.azizaeffendi.shobatdrive.core.media.mediaModule
import com.azizaeffendi.shobatdrive.core.network.networkModule
import com.azizaeffendi.shobatdrive.core.power.powerModule
import com.azizaeffendi.shobatdrive.core.permissions.permissionsModule
import com.azizaeffendi.shobatdrive.core.proxy.proxyModule
import com.azizaeffendi.shobatdrive.core.publish.publishModule
import com.azizaeffendi.shobatdrive.core.security.securityModule
import com.azizaeffendi.shobatdrive.core.telegram.telegramModule
import com.azizaeffendi.shobatdrive.core.transfer.transferEngineModule
import com.azizaeffendi.shobatdrive.core.transfer.transferModule
import com.azizaeffendi.shobatdrive.core.update.updateModule
import com.azizaeffendi.shobatdrive.data.local.database.daosModule
import com.azizaeffendi.shobatdrive.data.local.database.databaseModule
import com.azizaeffendi.shobatdrive.data.local.preferences.preferencesModule
import com.azizaeffendi.shobatdrive.data.repository.localDataModule
import com.azizaeffendi.shobatdrive.data.repository.repositoryModule
import com.azizaeffendi.shobatdrive.domain.usecase.useCaseModule
import com.azizaeffendi.shobatdrive.presentation.presentationModule

val appModules = listOf(
    commonModule,
    cryptoModule,
    dispatchersModule,
    filesModule,
    mediaModule,
    networkModule,
    powerModule,
    permissionsModule,
    proxyModule,
    publishModule,
    securityModule,
    telegramModule,
    transferModule,
    updateModule,
    databaseModule,
    daosModule,
    preferencesModule,
    repositoryModule,
    localDataModule,
    sharedFilesModule,
    debugLogModule,
    transferEngineModule,
    useCaseModule,
    presentationModule
)
