package com.azizaeffendi.shobatdrive.presentation.preview

import com.azizaeffendi.shobatdrive.core.common.AppResult
import com.azizaeffendi.shobatdrive.domain.model.DriveFolder
import com.azizaeffendi.shobatdrive.domain.repository.FileRepository
import com.azizaeffendi.shobatdrive.domain.usecase.MakeAvailableOfflineUseCase
import com.azizaeffendi.shobatdrive.presentation.common.UiText
import com.azizaeffendi.shobatdrive.presentation.common.toUiText
import com.azizaeffendi.shobatdrive.resources.Res
import com.azizaeffendi.shobatdrive.resources.common_content_description_available_offline
import com.azizaeffendi.shobatdrive.resources.files_copied_all
import com.azizaeffendi.shobatdrive.resources.message_download_queued
import com.azizaeffendi.shobatdrive.resources.message_moved_count
import kotlinx.coroutines.flow.first

class PreviewFileActions(
    private val fileRepository: FileRepository,
    private val makeAvailableOffline: MakeAvailableOfflineUseCase
) {

    suspend fun move(fileId: String, targetFolderId: String?): UiText =
        when (val result = fileRepository.moveFiles(listOf(fileId), targetFolderId)) {
            is AppResult.Success -> UiText.PluralResource(Res.plurals.message_moved_count, 1, 1)
            is AppResult.Failure -> result.error.toUiText()
        }

    suspend fun copy(fileId: String, targetFolderId: String?): UiText =
        when (val result = fileRepository.copyFiles(listOf(fileId), targetFolderId)) {
            is AppResult.Success ->
                UiText.PluralResource(Res.plurals.files_copied_all, result.value, result.value)

            is AppResult.Failure -> result.error.toUiText()
        }

    suspend fun setAvailableOffline(fileId: String, available: Boolean): UiText? {
        val queued = makeAvailableOffline(listOf(fileId), available = available)

        return when {
            !available -> null
            queued > 0 -> UiText.Resource(Res.string.message_download_queued)
            else -> UiText.Resource(Res.string.common_content_description_available_offline)
        }
    }

    suspend fun childFolders(parentId: String?): List<DriveFolder> =
        fileRepository.observeFolders(parentId, showHidden = true, showArchived = true).first()

    suspend fun createFolder(parentId: String?, name: String): UiText? =
        when (val result = fileRepository.createFolder(parentId, name)) {
            is AppResult.Success -> null
            is AppResult.Failure -> result.error.toUiText()
        }
}
