package com.azizaeffendi.shobatdrive.presentation.home

import com.azizaeffendi.shobatdrive.presentation.home.components.rowsOf
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TileGridTest {

    @Test
    fun `rows are shared out evenly`() {
        assertEquals(listOf(3, 2), rowsOf(5, 4).map { it.count() })
        assertEquals(listOf(2, 2, 1), rowsOf(5, 2).map { it.count() })
        assertEquals(emptyList<IntRange>(), rowsOf(0, 3))
    }

    @Test
    fun `every tile appears once, in order, within the columns`() {
        for (count in 1..12) {
            for (columns in 1..4) {
                val rows = rowsOf(count, columns)

                assertEquals((0 until count).toList(), rows.flatten())
                assertTrue(rows.all { it.count() <= columns })
            }
        }
    }
}
