package com.azizaeffendi.shobatdrive.presentation.files

import com.azizaeffendi.shobatdrive.core.files.ImportedFile

data class PendingImport(
    val file: ImportedFile,
    val destination: String?,
    val clashingIds: List<String>
)
