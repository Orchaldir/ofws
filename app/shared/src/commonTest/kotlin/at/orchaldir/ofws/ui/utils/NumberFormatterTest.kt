package at.orchaldir.ofws.ui.utils

import at.orchaldir.ofws.model.utils.math.RangeInt
import at.orchaldir.ofws.ui.utils.formatter.NumberFormatter
import kotlin.test.Test
import kotlin.test.assertEquals

class NumberFormatterTest {

    private val range = RangeInt(-1, 12)
    private val default = 42
    private val formatter = NumberFormatter(range, default)

    @Test
    fun `An empty string`() {
        assertEquals(default, formatter.cleanup(""))
    }

    @Test
    fun `Only whitespaces`() {
        assertEquals(default, formatter.cleanup("  "))
    }

    @Test
    fun `A valid numbers`() {
        range.toRange().forEach { number ->
            assertEquals(number, formatter.cleanup(number.toString()))
        }
    }

    @Test
    fun `Too small numbers`() {
        assertEquals(-1, formatter.cleanup("-13"))
        assertEquals(-1, formatter.cleanup("-3"))
        assertEquals(-1, formatter.cleanup("-2"))
    }

    @Test
    fun `Too big numbers`() {
        assertEquals(12, formatter.cleanup("13"))
        assertEquals(12, formatter.cleanup("14"))
        assertEquals(12, formatter.cleanup("200"))
    }

    @Test
    fun `Ivalid text`() {
        assertEquals(default, formatter.cleanup("abc"))
    }

}