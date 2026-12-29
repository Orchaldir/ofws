package at.orchaldir.ofws.ui.utils

import at.orchaldir.ofws.model.utils.math.RangeInt
import at.orchaldir.ofws.ui.utils.formatter.NumberFormatter
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class NumberFormatterTest {

    private val range = RangeInt(-3, 12)
    private val default = 42
    private val formatter = NumberFormatter(range, default)
    private val optional = NumberFormatter(range, null)

    @Test
    fun `An empty string`() {
        assertEquals(default, formatter.cleanup(""))
    }

    @Test
    fun `An empty string for an optional number`() {
        assertNull(optional.cleanup(""))
    }

    @Test
    fun `Only whitespaces`() {
        assertEquals(default, formatter.cleanup("  "))
    }

    @Test
    fun `Only whitespaces for an optional number`() {
        assertNull(optional.cleanup("     "))
    }

    @Test
    fun `A valid numbers`() {
        range.toRange().forEach { number ->
            assertEquals(number, formatter.cleanup(number.toString()))
        }
    }

    @Test
    fun `Whitespaces around a valid number`() {
        assertEquals(5, formatter.cleanup(" 5  "))
    }

    @Test
    fun `Whitespaces around a valid negative number`() {
        assertEquals(-2, formatter.cleanup(" -2  "))
    }

    @Test
    fun `Double minus`() {
        assertEquals(-2, formatter.cleanup("--2"))
    }

    @Test
    fun `Ignore minus after number`() {
        assertEquals(5, formatter.cleanup("5-"))
    }

    @Test
    fun `Too small numbers`() {
        assertEquals(-3, formatter.cleanup("-13"))
        assertEquals(-3, formatter.cleanup("-5"))
        assertEquals(-3, formatter.cleanup("-4"))
    }

    @Test
    fun `Too big numbers`() {
        assertEquals(12, formatter.cleanup("13"))
        assertEquals(12, formatter.cleanup("14"))
        assertEquals(12, formatter.cleanup("200"))
    }

    @Test
    fun `Invalid text`() {
        assertEquals(default, formatter.cleanup("abc"))
    }

}