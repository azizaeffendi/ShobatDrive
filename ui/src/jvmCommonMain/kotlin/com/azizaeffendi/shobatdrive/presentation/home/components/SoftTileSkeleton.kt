package com.azizaeffendi.shobatdrive.presentation.home.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import com.azizaeffendi.shobatdrive.presentation.components.skeleton.SkeletonBlock

@Composable
internal fun SoftTileSkeleton(brush: Brush, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .clip(MaterialTheme.shapes.extraLarge)
            .background(MaterialTheme.colorScheme.surfaceContainer)
            .padding(14.dp)
    ) {
        SkeletonBlock(brush, Modifier.size(44.dp), CircleShape)
        Spacer(Modifier.height(14.dp))
        SkeletonBlock(brush, Modifier.fillMaxWidth(0.7f).height(14.dp))
        Spacer(Modifier.height(8.dp))
        SkeletonBlock(brush, Modifier.fillMaxWidth().height(10.dp))
    }
}
