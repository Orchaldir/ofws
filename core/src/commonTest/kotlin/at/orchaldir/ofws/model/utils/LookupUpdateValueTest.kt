package at.orchaldir.ofws.model.utils

import kotlin.test.Test
import kotlin.test.assertEquals

class LookupUpdateValueTest {

    private val entries = listOf(
        LookupEntry(0, 100),
        LookupEntry(1, 200),
        LookupEntry(3, 300),
    )
    private val lookup = Lookup.create(4000, entries)

    @Test
    fun `Update the value of an entry`() {
        val result = Lookup.create(
            4000, listOf(
                LookupEntry(0, 100),
                LookupEntry(1, 42),
                LookupEntry(3, 300),
            )
        )

        assertEquals(result, lookup.updateValue(1, 42))
    }

    @Test
    fun `Do nothing if there is no matching entry`() {
        assertEquals(lookup, lookup.updateValue(2, 42))
    }


    @Test
    fun `Update the last value`() {
        val result = Lookup.create(42, entries)

        assertEquals(result, lookup.updateValue(Int.MAX_VALUE, 42))
    }

}