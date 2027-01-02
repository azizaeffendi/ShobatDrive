package com.azizaeffendi.shobatdrive.presentation.home.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp

/** Tiles of equal height per row; a short last row stretches to fill the width. */
@Composable
internal fun TileGrid(
    count: Int,
    modifier: Modifier = Modifier,
    tile: @Composable (index: Int, modifier: Modifier) -> Unit
) {
    BoxWithConstraints(modifier) {
        val minWidth = MIN_TILE_WIDTH * LocalDensity.current.fontScale
        val columns = (maxWidth / minWidth).toInt().coerceIn(1, MAX_COLUMNS)

        Column(verticalArrangement = Arrangement.spacedBy(GAP)) {
            (0 until count).chunked(columns).forEach { row ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(IntrinsicSize.Min),
                    horizontalArrangement = Arrangement.spacedBy(GAP)
                ) {
                    row.forEach { index ->
                        tile(
                            index,
                            Modifier
                                .weight(1f)
                                .fillMaxHeight()
                        )
                    }
                }
            }
        }
    }
}

private val MIN_TILE_WIDTH = 128.dp
private val GAP = 10.dp
private const val MAX_COLUMNS = 4
