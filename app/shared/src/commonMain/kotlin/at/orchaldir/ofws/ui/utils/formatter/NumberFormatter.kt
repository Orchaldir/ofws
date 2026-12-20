package at.orchaldir.ofws.ui.utils.formatter

import kotlin.text.iterator

class NumberFormatter {

    fun cleanup(input: String): String {
        if (input.matches("\\D".toRegex())) return "0"
        if (input.matches("0+".toRegex())) return "0"

        val sb = StringBuilder()

        for (char in input) {
            if (char.isDigit()) {
                sb.append(char)
                continue
            }
        }

        return sb.toString()
    }
}