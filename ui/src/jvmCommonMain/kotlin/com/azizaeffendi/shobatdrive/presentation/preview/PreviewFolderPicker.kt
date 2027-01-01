package com.azizaeffendi.shobatdrive.presentation.preview

import androidx.compose.runtime.Composable
import com.azizaeffendi.shobatdrive.domain.model.DriveFile
import com.azizaeffendi.shobatdrive.presentation.files.FolderPickerHost
import com.azizaeffendi.shobatdrive.resources.Res
import com.azizaeffendi.shobatdrive.resources.files_copy_here
import com.azizaeffendi.shobatdrive.resources.files_copy_to
import com.azizaeffendi.shobatdrive.resources.files_move_here
import com.azizaeffendi.shobatdrive.resources.files_move_to
import org.jetbrains.compose.resources.stringResource

@Composable
fun PreviewFolderPicker(
    file: DriveFile,
    moving: Boolean,
    viewModel: PreviewViewModel,
    onDismiss: () -> Unit
) {
    FolderPickerHost(
        title = stringResource(if (moving) Res.string.files_move_to else Res.string.files_copy_to),
        confirmLabel = stringResource(
            if (moving) Res.string.files_move_here else Res.string.files_copy_here
        ),
        loadChildren = viewModel::childFolders,
        createFolder = viewModel::createFolderIn,
        onConfirm = { target ->
            onDismiss()
            if (moving) viewModel.move(file, target) else viewModel.copy(file, target)
        },
        onDismiss = onDismiss
    )
}
