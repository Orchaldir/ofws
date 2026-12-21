package at.orchaldir.ofws.ui.utils

import at.orchaldir.ofws.model.utils.math.RangeInt
import at.orchaldir.ofws.ui.utils.formatter.NumberFormatter
import kotlin.test.Test
import kotlin.test.assertEquals

class NumberFormatterTest {

    private val formatter = NumberFormatter(RangeInt(2, 4))

    @Test
    fun `Format empty string`() {
        assertEquals(0, formatter.cleanup(""))
    }

    @Test
    fun `Format whitespaces`() {
        assertEquals(0, formatter.cleanup("  "))
    }

}