package com.azizaeffendi.shobatdrive.presentation.preview

import com.azizaeffendi.shobatdrive.domain.model.DriveFile

data class PreviewUiState(
    val files: List<DriveFile> = emptyList(),
    val initialIndex: Int = 0,
    val ready: Boolean = false,
    val closed: Boolean = false
)
