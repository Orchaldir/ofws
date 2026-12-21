package at.orchaldir.ofws.model.utils

import kotlin.test.Test
import kotlin.test.assertEquals

class LookupUpdateUntilTest {

    private val lookup = Lookup.create(
        4000, listOf(
            LookupEntry(0, 100),
            LookupEntry(1, 200),
            LookupEntry(3, 300),
        )
    )

    @Test
    fun `Update the until of an entry`() {
        val result = Lookup.create(
            4000, listOf(
                LookupEntry(0, 100),
                LookupEntry(2, 200),
                LookupEntry(3, 300),
            )
        )

        assertEquals(result, lookup.updateUntil(1, 2))
    }

    @Test
    fun `Do nothing if there is no matching entry`() {
        assertEquals(lookup, lookup.updateUntil(2, 10))
    }

    @Test
    fun `Update causes reordering`() {
        val result = Lookup.create(
            4000, listOf(
                LookupEntry(0, 100),
                LookupEntry(3, 300),
                LookupEntry(10, 200),
            )
        )

        assertEquals(result, lookup.updateUntil(1, 10))
    }

    @Test
    fun `Ignore the last value`() {
        assertEquals(lookup, lookup.updateUntil(Int.MAX_VALUE, 10))
    }

}