package com.azizaeffendi.shobatdrive.desktop.ui.preview

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.PlayCircleOutline
import androidx.compose.runtime.Composable
import com.azizaeffendi.shobatdrive.desktop.resources.Res as DesktopRes
import com.azizaeffendi.shobatdrive.desktop.resources.preview_open_externally
import com.azizaeffendi.shobatdrive.domain.model.DriveFile
import com.azizaeffendi.shobatdrive.domain.model.FileCategory
import com.azizaeffendi.shobatdrive.presentation.components.MenuAction
import com.azizaeffendi.shobatdrive.presentation.preview.PreviewActionMenu
import com.azizaeffendi.shobatdrive.presentation.preview.PreviewViewModel
import com.azizaeffendi.shobatdrive.resources.Res
import com.azizaeffendi.shobatdrive.resources.preview_copy_image
import com.azizaeffendi.shobatdrive.resources.preview_play_in_another_app
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun PreviewOverflowMenu(
    expanded: Boolean,
    file: DriveFile,
    viewModel: PreviewViewModel,
    onDismiss: () -> Unit,
    onRename: (DriveFile) -> Unit,
    onMove: (DriveFile) -> Unit,
    onCopy: (DriveFile) -> Unit,
    onTrash: (DriveFile) -> Unit,
    onPlayInAnotherApp: (DriveFile) -> Unit,
    onOpenExternally: (String) -> Unit,
    onCopyImage: (String, String) -> Unit
) {
    val playable = file.category == FileCategory.VIDEO || file.category == FileCategory.AUDIO
    val openablePath = viewModel.openablePath(file).takeUnless { playable }
    val imagePath = viewModel.copyableImagePath(file)

    val openActions = buildList {
        if (playable) {
            add(
                MenuAction(
                    label = stringResource(Res.string.preview_play_in_another_app),
                    icon = Icons.Filled.PlayCircleOutline
                ) { onPlayInAnotherApp(file) }
            )
        }

        if (openablePath != null) {
            add(
                MenuAction(
                    label = stringResource(DesktopRes.string.preview_open_externally),
                    icon = Icons.AutoMirrored.Filled.OpenInNew
                ) { onOpenExternally(openablePath) }
            )
        }

        if (imagePath != null) {
            add(
                MenuAction(
                    label = stringResource(Res.string.preview_copy_image),
                    icon = Icons.Filled.Image
                ) { onCopyImage(imagePath, file.mimeType) }
            )
        }
    }

    PreviewActionMenu(
        expanded = expanded,
        file = file,
        viewModel = viewModel,
        openActions = openActions,
        onDismiss = onDismiss,
        onRename = onRename,
        onMove = onMove,
        onCopy = onCopy,
        onTrash = onTrash
    )
}
