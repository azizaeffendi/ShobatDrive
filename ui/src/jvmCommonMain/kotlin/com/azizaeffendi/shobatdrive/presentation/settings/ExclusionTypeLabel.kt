package com.azizaeffendi.shobatdrive.presentation.settings

import androidx.compose.runtime.Composable
import com.azizaeffendi.shobatdrive.domain.model.ExclusionType
import com.azizaeffendi.shobatdrive.resources.Res
import com.azizaeffendi.shobatdrive.resources.exclusions_type_extension
import com.azizaeffendi.shobatdrive.resources.exclusions_type_file
import com.azizaeffendi.shobatdrive.resources.exclusions_type_folder
import com.azizaeffendi.shobatdrive.resources.exclusions_type_hidden
import com.azizaeffendi.shobatdrive.resources.exclusions_type_max_size
import com.azizaeffendi.shobatdrive.resources.exclusions_type_mime
import com.azizaeffendi.shobatdrive.resources.exclusions_type_pattern
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun labelFor(type: ExclusionType): String = when (type) {
    ExclusionType.FILE_PATH -> stringResource(Res.string.exclusions_type_file)
    ExclusionType.FOLDER_PATH -> stringResource(Res.string.exclusions_type_folder)
    ExclusionType.EXTENSION -> stringResource(Res.string.exclusions_type_extension)
    ExclusionType.MIME_TYPE -> stringResource(Res.string.exclusions_type_mime)
    ExclusionType.PATH_PATTERN -> stringResource(Res.string.exclusions_type_pattern)
    ExclusionType.MAX_SIZE -> stringResource(Res.string.exclusions_type_max_size)
    ExclusionType.HIDDEN -> stringResource(Res.string.exclusions_type_hidden)
}
