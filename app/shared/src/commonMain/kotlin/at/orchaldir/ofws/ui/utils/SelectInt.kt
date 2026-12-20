package at.orchaldir.ofws.ui.utils

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.ui.text.input.KeyboardType
import at.orchaldir.ofws.model.utils.math.RangeInt
import at.orchaldir.ofws.ui.model.utils.math.displayRangeInt
import at.orchaldir.ofws.ui.utils.formatter.NumberFormatter

@Composable
fun SelectInt(
    start: Int,
    label: String?,
    min: Int,
    max: Int,
    onChange: (Int) -> Unit,
) = SelectInt(
    start,
    label,
    RangeInt(min, max),
    onChange,
)


@Composable
fun SelectInt(
    value: Int,
    label: String?,
    range: RangeInt,
    onChange: (Int) -> Unit,
) {
    var current by remember { mutableStateOf(value.toString()) }
    val formatter = NumberFormatter(range)
    val rangeText = displayRangeInt(range)

    TextField(
        value = current,
        onValueChange = {
            val newValue = formatter.cleanup(it)
            current = newValue.toString()
            onChange(newValue)
        },
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Number
        ),
        label = {
            Text(
                if (label == null) {
                    rangeText
                } else {
                    "$label ($rangeText)"
                }
            )
        },
        singleLine = true,
    )
}