package com.azizaeffendi.shobatdrive.presentation.preview

import com.azizaeffendi.shobatdrive.domain.model.LinkMetadata

internal sealed interface LinkState {
    data object Loading : LinkState
    data object Bare : LinkState
    data class Article(val metadata: LinkMetadata) : LinkState
}
