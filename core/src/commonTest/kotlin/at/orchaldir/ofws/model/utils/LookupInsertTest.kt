package at.orchaldir.ofws.model.utils

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class LookupInsertTest {

    private val lookup = Lookup(4000, listOf(
        LookupEntry(0, 100),
        LookupEntry(1, 200),
        LookupEntry(3, 300),
    ))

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
    fun `Can insert before last entry`() {
        assertTrue(lookup.canInsert(4))
        assertTrue(lookup.canInsert(Int.MAX_VALUE))
    }
}