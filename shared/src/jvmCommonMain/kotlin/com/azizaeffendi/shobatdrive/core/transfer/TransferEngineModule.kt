package com.azizaeffendi.shobatdrive.core.transfer

import com.azizaeffendi.shobatdrive.core.files.CacheTrimmer
import com.azizaeffendi.shobatdrive.core.media.LocalStreamServer
import com.azizaeffendi.shobatdrive.core.media.MediaSourceFactory
import com.azizaeffendi.shobatdrive.core.media.StreamedFiles
import com.azizaeffendi.shobatdrive.core.media.StreamedFrameSource
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val transferEngineModule = module {
    singleOf(::PreviewUploader)
    singleOf(::PartUploader)
    singleOf(::PartDownloader)
    single { UploadVerifier(get(), get(), get()) }
    singleOf(::DamagedUploads)
    singleOf(::LocalStreamServer)
    single { StreamedFiles(get(), get(), get(), get()) }
    singleOf(::CacheTrimmer)
    singleOf(::MediaSourceFactory)
    singleOf(::StreamedFrameSource)
    singleOf(::MissingSourceCleaner)
    singleOf(::TransferExecutor)
    singleOf(::RateLimitWaits)
    singleOf(::TransferQueueDrainer)
}
