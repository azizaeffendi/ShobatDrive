package com.azizaeffendi.shobatdrive.presentation.home.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.azizaeffendi.shobatdrive.domain.model.StorageSlice
import com.azizaeffendi.shobatdrive.presentation.components.chartColor
import com.azizaeffendi.shobatdrive.presentation.components.popIn

/** Every slice keeps a sliver, so nothing vanishes entirely. The slices bounce in one by one. */
@Composable
internal fun StorageBar(
    slices: List<StorageSlice>,
    totalBytes: Long,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(BAR_HEIGHT),
        horizontalArrangement = Arrangement.spacedBy(BAR_GAP)
    ) {
        slices.forEachIndexed { index, slice ->
            val fraction = (slice.totalBytes.toFloat() / totalBytes).coerceAtLeast(MIN_SLICE)

            Box(
                modifier = Modifier
                    .weight(fraction)
                    .fillMaxHeight()
                    .popIn(index)
                    .clip(CircleShape)
                    .background(slice.category.chartColor())
            )
        }
    }
}

private val BAR_HEIGHT = 20.dp
private val BAR_GAP = 3.dp

private const val MIN_SLICE = 0.02f
