package at.orchaldir.ofws.model.utils

import at.orchaldir.ofws.model.utils.math.RangeInt
import kotlin.test.Test
import kotlin.test.assertEquals

class LookupGetTest {

    private val lookup = Lookup.create(4000, listOf(
        LookupEntry(0, 100),
        LookupEntry(1, 200),
        LookupEntry(3, 300),
    ))

    @Test
    fun `Before first entry`() {
        val expected = 100

        assertEquals(expected, lookup.get(Int.MIN_VALUE))
        assertEquals(expected, lookup.get(-1))
        assertEquals(expected, lookup.get(0))
    }

    @Test
    fun `Short entry`() {
        assertEquals(200, lookup.get(1))
    }

    @Test
    fun `Big entry`() {
        val expected = 300

        assertEquals(expected, lookup.get(2))
        assertEquals(expected, lookup.get(3))
    }

    @Test
    fun `After last until`() {
        val expected = 4000

        assertEquals(expected, lookup.get(4))
        assertEquals(expected, lookup.get(Int.MAX_VALUE))
    }
}