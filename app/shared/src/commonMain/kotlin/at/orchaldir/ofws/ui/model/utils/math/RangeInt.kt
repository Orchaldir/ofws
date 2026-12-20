package at.orchaldir.ofws.ui.model.utils.math

import androidx.compose.runtime.*
import at.orchaldir.ofws.model.utils.math.RangeInt
import at.orchaldir.ofws.ui.utils.SelectInt

val DEFAULT_INT_RANGE = RangeInt(-1000, 1000)

// display

fun displayRangeInt(range: RangeInt) = if (range.min == range.max) {
    range.min.toString()
} else {
    "${range.min} to ${range.max}"
}

// edit

@Composable
fun EditRangeInt(
    value: RangeInt,
    range: RangeInt = DEFAULT_INT_RANGE,
    onChange: (RangeInt) -> Unit,
) = EditRangeInt(
    value,
    "Min",
    "Max",
    range,
    onChange,
)

@Composable
fun EditRangeInt(
    value: RangeInt,
    minLabel: String,
    maxLabel: String,
    range: RangeInt = DEFAULT_INT_RANGE,
    onChange: (RangeInt) -> Unit,
) {
    var min by remember { mutableStateOf(value.min) }
    var max by remember { mutableStateOf(value.max) }
    val update: () -> Unit = {
        onChange(RangeInt(min, max))
    }

    SelectInt(min, minLabel, range.min, max - 1) {
        min = it
        update()
    }
    SelectInt(max, maxLabel, min + 1, range.max) {
        max = it
        update()
    }
}