package at.orchaldir.ofws.ui.utils.formatter

import at.orchaldir.ofws.model.utils.math.RangeInt
import kotlin.text.iterator

data class NumberFormatter(val range: RangeInt) {

    fun cleanup(input: String): Int {
        val sb = StringBuilder()

        for (char in input) {
            if (char.isDigit()) {
                sb.append(char)
                continue
            }
        }

        val clean = sb.toString()
        val number = clean.toInt()

        return range.limit(number)
    }
}