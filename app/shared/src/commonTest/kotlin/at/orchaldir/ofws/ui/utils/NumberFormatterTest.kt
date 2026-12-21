package at.orchaldir.ofws.ui.utils

import at.orchaldir.ofws.model.utils.math.RangeInt
import at.orchaldir.ofws.ui.utils.formatter.NumberFormatter
import kotlin.test.Test
import kotlin.test.assertEquals

class NumberFormatterTest {

    private val range = RangeInt(-1, 12)
    private val formatter = NumberFormatter(range, 42)

    @Test
    fun `Format empty string`() {
        assertEquals(42, formatter.cleanup(""))
    }

    @Test
    fun `Format whitespaces`() {
        assertEquals(42, formatter.cleanup("  "))
    }

    @Test
    fun `Format valid numbers`() {
        range.toRange().forEach { number ->
            assertEquals(number, formatter.cleanup(number.toString()))
        }
    }

    @Test
    fun `Format too small numbers`() {
        assertEquals(-1, formatter.cleanup("-13"))
        assertEquals(-1, formatter.cleanup("-3"))
        assertEquals(-1, formatter.cleanup("-2"))
    }

    @Test
    fun `Format too big numbers`() {
        assertEquals(12, formatter.cleanup("13"))
        assertEquals(12, formatter.cleanup("14"))
        assertEquals(12, formatter.cleanup("200"))
    }

    @Test
    fun `Format text`() {
        assertEquals(42, formatter.cleanup("abc"))
    }

}