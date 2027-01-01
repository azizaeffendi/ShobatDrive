package com.azizaeffendi.shobatdrive.presentation.di

import com.azizaeffendi.shobatdrive.presentation.AppViewModel
import com.azizaeffendi.shobatdrive.presentation.channels.ChannelsViewModel
import com.azizaeffendi.shobatdrive.presentation.collection.CollectionViewModel
import com.azizaeffendi.shobatdrive.presentation.files.FileClipboard
import com.azizaeffendi.shobatdrive.presentation.files.FilesViewModel
import com.azizaeffendi.shobatdrive.presentation.gallery.GalleryViewModel
import com.azizaeffendi.shobatdrive.presentation.home.HomeViewModel
import com.azizaeffendi.shobatdrive.presentation.onboarding.OnboardingViewModel
import com.azizaeffendi.shobatdrive.presentation.note.NoteEditorViewModel
import com.azizaeffendi.shobatdrive.presentation.preview.PreviewContentResolver
import com.azizaeffendi.shobatdrive.presentation.preview.PreviewFileActions
import com.azizaeffendi.shobatdrive.presentation.preview.PreviewViewModel
import com.azizaeffendi.shobatdrive.presentation.proxy.ProxyViewModel
import com.azizaeffendi.shobatdrive.presentation.search.SearchViewModel
import com.azizaeffendi.shobatdrive.presentation.settings.ExclusionsViewModel
import com.azizaeffendi.shobatdrive.presentation.settings.SettingsViewModel
import com.azizaeffendi.shobatdrive.presentation.transfers.TransfersViewModel
import com.azizaeffendi.shobatdrive.presentation.trash.TrashViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import com.azizaeffendi.shobatdrive.presentation.common.UserNotices

val sharedUiModule = module {
    singleOf(::PreviewContentResolver)
    singleOf(::PreviewFileActions)
    singleOf(::FileClipboard)
    single { UserNotices() }

    viewModelOf(::AppViewModel)
    viewModelOf(::PreviewViewModel)
    viewModelOf(::ChannelsViewModel)
    viewModelOf(::CollectionViewModel)
    viewModelOf(::FilesViewModel)
    viewModelOf(::GalleryViewModel)
    viewModelOf(::HomeViewModel)
    viewModelOf(::OnboardingViewModel)
    viewModelOf(::NoteEditorViewModel)
    viewModelOf(::ProxyViewModel)
    viewModelOf(::SearchViewModel)
    viewModelOf(::SettingsViewModel)
    viewModelOf(::ExclusionsViewModel)
    viewModelOf(::TransfersViewModel)
    viewModelOf(::TrashViewModel)
}
