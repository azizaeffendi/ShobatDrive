package com.azizaeffendi.shobatdrive.desktop.ui.preview

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Download
import androidx.compose.runtime.Composable
import com.azizaeffendi.shobatdrive.presentation.common.Formatters
import com.azizaeffendi.shobatdrive.presentation.components.EmptyState
import com.azizaeffendi.shobatdrive.resources.Res
import com.azizaeffendi.shobatdrive.resources.common_download
import com.azizaeffendi.shobatdrive.resources.preview_download_view
import com.azizaeffendi.shobatdrive.resources.preview_requires_download
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun DownloadState(sizeBytes: Long, onDownload: () -> Unit) {
    EmptyState(
        icon = Icons.Filled.Download,
        title = stringResource(Res.string.preview_download_view),
        description = stringResource(
            Res.string.preview_requires_download,
            Formatters.bytes(sizeBytes)
        ),
        actionLabel = stringResource(Res.string.common_download),
        onAction = onDownload
    )
}
