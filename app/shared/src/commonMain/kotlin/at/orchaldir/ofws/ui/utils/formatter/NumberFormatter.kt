package at.orchaldir.ofws.ui.utils.formatter

import at.orchaldir.ofws.model.utils.math.RangeInt

data class NumberFormatter(
    val range: RangeInt,
    val default: Int = 0,
) {

    fun cleanup(input: String): Int {
        val sb = StringBuilder()
        var isFirst = true

        for (char in input) {
            if (char == '-' && isFirst) {
                sb.append(char)
                isFirst = false
            }
            else if (char.isDigit()) {
                sb.append(char)
                isFirst = false
            }
        }

        val clean = sb.toString()

        if (clean.isEmpty()) {
            return default
        }

        val number = clean.toInt()

        return range.limit(number)
    }
}