package com.azizaeffendi.shobatdrive.presentation.home

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.azizaeffendi.shobatdrive.domain.model.FileCategory
import com.azizaeffendi.shobatdrive.domain.model.StorageSlice
import com.azizaeffendi.shobatdrive.presentation.collection.CollectionType
import com.azizaeffendi.shobatdrive.presentation.home.components.CollectionLinks
import com.azizaeffendi.shobatdrive.presentation.home.components.StorageLegend
import java.util.Locale
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class HomeTilesTest {

    @get:Rule
    val rule = createComposeRule()

    private val locale = Locale.getDefault()

    @Before
    fun setUp() = Locale.setDefault(Locale.ENGLISH)

    @After
    fun tearDown() = Locale.setDefault(locale)

    @Test
    fun `each storage tile opens its own category`() {
        val opened = mutableListOf<FileCategory>()
        val slices = listOf(FileCategory.IMAGE, FileCategory.VIDEO, FileCategory.AUDIO)
            .map { StorageSlice(it, fileCount = 2, totalBytes = 2048) }

        rule.setContent {
            MaterialTheme { StorageLegend(slices, onOpenCategory = { opened += it }) }
        }

        rule.onNodeWithText("Videos", substring = true).performClick()
        rule.onNodeWithText("Photos", substring = true).performClick()

        assertEquals(listOf(FileCategory.VIDEO, FileCategory.IMAGE), opened)
    }

    @Test
    fun `hidden collections get no tile, transfers and trash always do`() {
        val opened = mutableListOf<String>()

        rule.setContent {
            MaterialTheme {
                CollectionLinks(
                    showArchived = true,
                    showHidden = false,
                    activeTransferCount = 0,
                    offlineBytes = 0,
                    onOpenCollection = { opened += it.name },
                    onOpenTransfers = { opened += "transfers" },
                    onOpenTrash = { opened += "trash" }
                )
            }
        }

        rule.onAllNodesWithText("Hidden").assertCountEquals(0)
        rule.onNodeWithText("Archive", substring = true).performClick()
        rule.onNodeWithText("Transfer history", substring = true).performClick()
        rule.onNodeWithText("Trash", substring = true).performClick()

        assertEquals(listOf(CollectionType.ARCHIVED.name, "transfers", "trash"), opened)
    }
}
