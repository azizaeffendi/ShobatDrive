package com.azizaeffendi.shobatdrive.presentation

import com.azizaeffendi.shobatdrive.presentation.di.sharedUiModule
import com.azizaeffendi.shobatdrive.presentation.platform.AndroidPlatformCapabilities
import com.azizaeffendi.shobatdrive.presentation.platform.AndroidPowerSaveMonitor
import com.azizaeffendi.shobatdrive.presentation.platform.AndroidStandardFolderPaths
import com.azizaeffendi.shobatdrive.presentation.platform.PlatformCapabilities
import com.azizaeffendi.shobatdrive.presentation.platform.PowerSaveMonitor
import com.azizaeffendi.shobatdrive.presentation.platform.StandardFolderPaths
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val presentationModule = module {
    singleOf(::AndroidStandardFolderPaths) bind StandardFolderPaths::class
    singleOf(::AndroidPlatformCapabilities) bind PlatformCapabilities::class
    singleOf(::AndroidPowerSaveMonitor) bind PowerSaveMonitor::class
    includes(sharedUiModule)
}
