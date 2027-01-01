package com.azizaeffendi.shobatdrive.data.local.dao

import com.azizaeffendi.shobatdrive.domain.model.FileCategory

data class CategoryUsage(
    val category: FileCategory,
    val fileCount: Int,
    val totalBytes: Long
)
