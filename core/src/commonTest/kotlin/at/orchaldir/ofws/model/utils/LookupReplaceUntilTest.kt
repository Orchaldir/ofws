package at.orchaldir.ofws.model.utils

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class LookupReplaceUntilTest {

    private val lookup = Lookup(4000, listOf(
        LookupEntry(0, 100),
        LookupEntry(1, 200),
        LookupEntry(3, 300),
    ))

    @Test
    fun `Replace the until of an entry`() {
        val result = Lookup(4000, listOf(
            LookupEntry(0, 100),
            LookupEntry(2, 200),
            LookupEntry(3, 300),
        ))

        assertEquals(result, lookup.replaceUntil(1, 2))
    }

    @Test
    fun `Do nothing if there is no matching entry`() {
        assertEquals(lookup, lookup.replaceUntil(2, 10))
    }

    @Test
    fun `Ignore the last value`() {
        assertEquals(lookup, lookup.replaceUntil(Int.MAX_VALUE, 10))
    }

}