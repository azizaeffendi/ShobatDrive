package com.azizaeffendi.shobatdrive.presentation.home.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.azizaeffendi.shobatdrive.domain.model.FileCategory
import com.azizaeffendi.shobatdrive.domain.model.StorageSlice
import com.azizaeffendi.shobatdrive.presentation.common.Formatters
import com.azizaeffendi.shobatdrive.presentation.components.chartColor
import com.azizaeffendi.shobatdrive.presentation.components.iconFor
import com.azizaeffendi.shobatdrive.presentation.components.label
import com.azizaeffendi.shobatdrive.presentation.components.popIn
import com.azizaeffendi.shobatdrive.presentation.theme.softTone
import com.azizaeffendi.shobatdrive.resources.Res
import com.azizaeffendi.shobatdrive.resources.file_count
import org.jetbrains.compose.resources.pluralStringResource

@Composable
internal fun StorageLegend(
    slices: List<StorageSlice>,
    onOpenCategory: (FileCategory) -> Unit,
    modifier: Modifier = Modifier
) {
    TileGrid(count = slices.size, modifier = modifier) { index, tileModifier ->
        val slice = slices[index]
        val count = pluralStringResource(Res.plurals.file_count, slice.fileCount, slice.fileCount)

        SoftTile(
            icon = iconFor(slice.category),
            title = slice.category.label(),
            subtitle = "$count · ${Formatters.bytes(slice.totalBytes)}",
            tone = slice.category.chartColor().softTone(),
            onClick = { onOpenCategory(slice.category) },
            modifier = tileModifier.popIn(index)
        )
    }
}
