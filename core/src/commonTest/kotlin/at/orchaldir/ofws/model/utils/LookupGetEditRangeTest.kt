package at.orchaldir.ofws.model.utils

import at.orchaldir.ofws.model.utils.math.RangeInt
import kotlin.test.Test
import kotlin.test.assertEquals

class LookupGetEditRangeTest {

    private val lookup = Lookup(4000, listOf(
        LookupEntry(0, 100),
        LookupEntry(1, 200),
        LookupEntry(3, 300),
    ))

    @Test
    fun `Before first entry`() {
        val expected = RangeInt(Int.MIN_VALUE, 0)

        assertEquals(expected, lookup.getEditRange(Int.MIN_VALUE))
        assertEquals(expected, lookup.getEditRange(-1))
        assertEquals(expected, lookup.getEditRange(0))
    }
}