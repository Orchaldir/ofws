package at.orchaldir.ofws.model.utils

import kotlin.test.Test
import kotlin.test.assertEquals

class LookupInsertTest {

    private val lookup = Lookup.create(
        4000, listOf(
            LookupEntry(0, 100),
            LookupEntry(1, 200),
            LookupEntry(3, 300),
        )
    )
    val breakResult = Lookup.create(
        4000, listOf(
            LookupEntry(0, 100),
            LookupEntry(1, 200),
            LookupEntry(2, 42),
            LookupEntry(3, 300),
        )
    )

    @Test
    fun `Insert before first entry`() {
        val result = Lookup.create(
            4000, listOf(
                LookupEntry(-10, 42),
                LookupEntry(0, 100),
                LookupEntry(1, 200),
                LookupEntry(3, 300),
            )
        )

        assertEquals(result, lookup.insert(-10, 42))
    }

    @Test
    fun `Insert at first entry`() {
        val result = Lookup.create(
            4000, listOf(
                LookupEntry(-1, 42),
                LookupEntry(0, 100),
                LookupEntry(1, 200),
                LookupEntry(3, 300),
            )
        )

        assertEquals(result, lookup.insert(0, 42))
    }

    @Test
    fun `Insert into break`() {
        assertEquals(breakResult, lookup.insert(2, 42))
    }

    @Test
    fun `Insert at the end of the break`() {
        assertEquals(breakResult, lookup.insert(3, 42))
    }

    @Test
    fun `Insert after last entry`() {
        val result = Lookup.create(
            4000, listOf(
                LookupEntry(0, 100),
                LookupEntry(1, 200),
                LookupEntry(3, 300),
                LookupEntry(10, 42),
            )
        )

        assertEquals(result, lookup.insert(10, 42))
    }

    @Test
    fun `Insert at max until`() {
        val result = Lookup.create(
            4000, listOf(
                LookupEntry(0, 100),
                LookupEntry(1, 200),
                LookupEntry(3, 300),
                LookupEntry(4, 42),
            )
        )

        assertEquals(result, lookup.insert(Int.MAX_VALUE, 42))
    }
}