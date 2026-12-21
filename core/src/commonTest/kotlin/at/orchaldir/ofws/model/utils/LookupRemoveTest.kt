package at.orchaldir.ofws.model.utils

import kotlin.test.Test
import kotlin.test.assertEquals

class LookupRemoveTest {

    private val lookup = Lookup.create(
        4000, listOf(
            LookupEntry(0, 100),
            LookupEntry(1, 200),
            LookupEntry(3, 300),
        )
    )

    @Test
    fun `Remove an entry`() {
        val result = Lookup.create(
            4000, listOf(
                LookupEntry(0, 100),
                LookupEntry(3, 300),
            )
        )

        assertEquals(result, lookup.remove(1))
    }

    @Test
    fun `Do nothing if there is no matching entry`() {
        assertEquals(lookup, lookup.remove(2))
    }

    @Test
    fun `Remove the last value`() {
        val result = Lookup.create(
            300, listOf(
                LookupEntry(0, 100),
                LookupEntry(1, 200),
            )
        )

        assertEquals(result, lookup.remove(Int.MAX_VALUE))
    }

}