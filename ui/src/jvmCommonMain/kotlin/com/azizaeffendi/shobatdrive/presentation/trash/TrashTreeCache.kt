package com.azizaeffendi.shobatdrive.presentation.trash

import com.azizaeffendi.shobatdrive.domain.model.TrashItem

internal data class TrashTreeCache(
    val children: Map<String, List<TrashItem>> = emptyMap(),
    val counts: Map<String, Int> = emptyMap()
)
