package com.azizaeffendi.shobatdrive.data.mapper

import com.azizaeffendi.shobatdrive.data.local.entity.ExclusionEntity
import com.azizaeffendi.shobatdrive.domain.model.Exclusion

fun ExclusionEntity.toDomain(): Exclusion = Exclusion(
    id = id,
    type = type,
    value = value,
    enabled = enabled,
    createdAt = createdAt
)
