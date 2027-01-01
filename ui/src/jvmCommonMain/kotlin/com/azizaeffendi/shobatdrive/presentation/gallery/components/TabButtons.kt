package com.azizaeffendi.shobatdrive.presentation.gallery.components

import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.LocalMinimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.unit.Dp
import com.azizaeffendi.shobatdrive.presentation.components.glass.GlassBackdrop
import com.azizaeffendi.shobatdrive.presentation.gallery.GalleryTab

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
internal fun TabButtons(
    selected: GalleryTab,
    onSelect: (GalleryTab) -> Unit,
    backdrop: GlassBackdrop?,
    compact: Boolean
) {
    if (backdrop == null) {
        TabButtonRow(selected, onSelect, null, compact)
        return
    }

    CompositionLocalProvider(LocalMinimumInteractiveComponentSize provides Dp.Unspecified) {
        TabButtonRow(selected, onSelect, backdrop, compact)
    }
}
