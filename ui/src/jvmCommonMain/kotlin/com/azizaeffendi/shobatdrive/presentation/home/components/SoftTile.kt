package com.azizaeffendi.shobatdrive.presentation.home.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.azizaeffendi.shobatdrive.presentation.components.squishClickable
import com.azizaeffendi.shobatdrive.presentation.theme.SoftTone

@Composable
internal fun SoftTile(
    icon: ImageVector,
    title: String,
    subtitle: String,
    tone: SoftTone,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .squishClickable(tone.container, MaterialTheme.shapes.extraLarge, onClick)
            .padding(14.dp)
    ) {
        Box(
            modifier = Modifier
                .size(BADGE)
                .background(tone.badge, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = tone.content,
                modifier = Modifier.size(ICON)
            )
        }

        Spacer(Modifier.height(12.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodySmall,
            color = tone.content,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
    }
}

private val BADGE = 44.dp
private val ICON = 24.dp
