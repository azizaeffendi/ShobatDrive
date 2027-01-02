package com.azizaeffendi.shobatdrive.presentation.home.components

import androidx.compose.animation.animateContentSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.SwapVert
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.azizaeffendi.shobatdrive.presentation.collection.CollectionType
import com.azizaeffendi.shobatdrive.presentation.common.Formatters
import com.azizaeffendi.shobatdrive.presentation.components.popIn
import com.azizaeffendi.shobatdrive.presentation.theme.Accent
import com.azizaeffendi.shobatdrive.presentation.theme.softTone
import com.azizaeffendi.shobatdrive.resources.Res
import com.azizaeffendi.shobatdrive.resources.collection_offline_on_device
import com.azizaeffendi.shobatdrive.resources.home_active_transfers
import com.azizaeffendi.shobatdrive.resources.home_deleted_files_kept_removal
import com.azizaeffendi.shobatdrive.resources.home_transfer_history
import com.azizaeffendi.shobatdrive.resources.home_transfer_history_subtitle
import com.azizaeffendi.shobatdrive.resources.trash
import org.jetbrains.compose.resources.pluralStringResource
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun CollectionLinks(
    showArchived: Boolean,
    showHidden: Boolean,
    activeTransferCount: Int,
    offlineBytes: Long,
    onOpenCollection: (CollectionType) -> Unit,
    onOpenTransfers: () -> Unit,
    onOpenTrash: () -> Unit
) {
    val collections = CollectionType.entries.filter { collection ->
        when (collection) {
            CollectionType.ARCHIVED -> showArchived
            CollectionType.HIDDEN -> showHidden
            else -> true
        }
    }

    TileGrid(
        count = collections.size + EXTRA_TILES,
        modifier = Modifier.animateContentSize()
    ) { index, modifier ->
        val tile = modifier.popIn(index)

        when (val collection = collections.getOrNull(index)) {
            null -> if (index == collections.size) {
                SoftTile(
                    icon = Icons.Filled.SwapVert,
                    title = stringResource(Res.string.home_transfer_history),
                    subtitle = if (activeTransferCount > 0) {
                        pluralStringResource(
                            Res.plurals.home_active_transfers,
                            activeTransferCount,
                            activeTransferCount
                        )
                    } else {
                        stringResource(Res.string.home_transfer_history_subtitle)
                    },
                    tone = Accent.SKY.softTone(),
                    onClick = onOpenTransfers,
                    modifier = tile
                )
            } else {
                SoftTile(
                    icon = Icons.Filled.Delete,
                    title = stringResource(Res.string.trash),
                    subtitle = stringResource(Res.string.home_deleted_files_kept_removal),
                    tone = Accent.ROSE.softTone(),
                    onClick = onOpenTrash,
                    modifier = tile
                )
            }

            else -> SoftTile(
                icon = collection.icon,
                title = stringResource(collection.titleRes),
                subtitle = if (
                    collection == CollectionType.AVAILABLE_OFFLINE && offlineBytes > 0
                ) {
                    stringResource(
                        Res.string.collection_offline_on_device,
                        Formatters.bytes(offlineBytes)
                    )
                } else {
                    stringResource(collection.subtitleRes)
                },
                tone = collection.accent.softTone(),
                onClick = { onOpenCollection(collection) },
                modifier = tile
            )
        }
    }
}

private val CollectionType.accent: Accent
    get() = when (this) {
        CollectionType.FAVORITES -> Accent.APRICOT
        CollectionType.AVAILABLE_OFFLINE -> Accent.MINT
        CollectionType.ARCHIVED -> Accent.ORCHID
        CollectionType.HIDDEN -> Accent.APRICOT
    }

/** Transfers and trash, which are not collections. */
private const val EXTRA_TILES = 2
