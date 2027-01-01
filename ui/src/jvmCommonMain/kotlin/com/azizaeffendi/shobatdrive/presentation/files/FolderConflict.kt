package com.azizaeffendi.shobatdrive.presentation.files

import com.azizaeffendi.shobatdrive.core.files.ImportSource

data class FolderConflict(
    val names: List<String>,
    val renamed: Map<String, String>,
    val sources: List<ImportSource>,
    val target: String?
)
