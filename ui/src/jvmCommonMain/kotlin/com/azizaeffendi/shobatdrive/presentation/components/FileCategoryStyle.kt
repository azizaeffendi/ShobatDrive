package com.azizaeffendi.shobatdrive.presentation.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import org.jetbrains.compose.resources.stringResource
import com.azizaeffendi.shobatdrive.resources.Res
import com.azizaeffendi.shobatdrive.resources.common_category_apps
import com.azizaeffendi.shobatdrive.resources.common_category_archives
import com.azizaeffendi.shobatdrive.resources.common_category_audio
import com.azizaeffendi.shobatdrive.resources.common_category_books
import com.azizaeffendi.shobatdrive.resources.common_category_documents
import com.azizaeffendi.shobatdrive.resources.common_category_other
import com.azizaeffendi.shobatdrive.resources.common_category_photos
import com.azizaeffendi.shobatdrive.resources.common_category_videos
import com.azizaeffendi.shobatdrive.domain.model.FileCategory
import com.azizaeffendi.shobatdrive.presentation.theme.ChartPalette
import com.azizaeffendi.shobatdrive.presentation.theme.harmonizedWithPrimary

@Composable
fun FileCategory.label(): String = stringResource(
    when (this) {
        FileCategory.IMAGE -> Res.string.common_category_photos
        FileCategory.VIDEO -> Res.string.common_category_videos
        FileCategory.AUDIO -> Res.string.common_category_audio
        FileCategory.DOCUMENT -> Res.string.common_category_documents
        FileCategory.BOOK -> Res.string.common_category_books
        FileCategory.ARCHIVE -> Res.string.common_category_archives
        FileCategory.APP -> Res.string.common_category_apps
        FileCategory.OTHER -> Res.string.common_category_other
    }
)

@Composable
fun FileCategory.chartColor(): Color = when (this) {
    FileCategory.IMAGE -> ChartPalette.Blue
    FileCategory.VIDEO -> ChartPalette.Violet
    FileCategory.AUDIO -> ChartPalette.Teal
    FileCategory.DOCUMENT -> ChartPalette.Amber
    FileCategory.BOOK -> ChartPalette.Brown
    FileCategory.ARCHIVE -> ChartPalette.Rose
    FileCategory.APP -> ChartPalette.Green
    FileCategory.OTHER -> ChartPalette.Slate
}.harmonizedWithPrimary()
