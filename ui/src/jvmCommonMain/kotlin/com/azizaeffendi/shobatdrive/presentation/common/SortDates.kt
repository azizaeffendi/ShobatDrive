package com.azizaeffendi.shobatdrive.presentation.common

import com.azizaeffendi.shobatdrive.domain.model.DriveFile
import com.azizaeffendi.shobatdrive.domain.model.FileSortField

fun DriveFile.dateFor(field: FileSortField): Long = when (field) {
    FileSortField.DATE_ADDED -> addedAt
    FileSortField.DATE_TAKEN -> createdAt
    else -> modifiedAt
}
