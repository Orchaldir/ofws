package at.orchaldir.ofws.model.utils

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class LookupCanInsertTest {

    private val lookup = Lookup.create(
        4000, listOf(
            LookupEntry(0, 100),
            LookupEntry(1, 200),
            LookupEntry(3, 300),
        )
    )

    @Test
    fun `Can insert before first entry`() {
        assertTrue(lookup.canInsert(Int.MIN_VALUE))
        assertTrue(lookup.canInsert(-1))
        assertTrue(lookup.canInsert(0))
    }

    @Test
    fun `Cannot insert into too small entry`() {
        assertFalse(lookup.canInsert(1))
    }

    @Test
    fun `Can insert into big enough entry`() {
        assertTrue(lookup.canInsert(2))
        assertTrue(lookup.canInsert(3))
    }

    @Test
    fun `Can insert before last value`() {
        assertTrue(lookup.canInsert(4))
        assertTrue(lookup.canInsert(Int.MAX_VALUE))
    }

    @Test
    fun `Can insert without entries`() {
        val noEntries = Lookup.create(100)

        assertTrue(noEntries.canInsert(4))
        assertTrue(noEntries.canInsert(Int.MAX_VALUE))
    }
}