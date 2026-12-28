package at.orchaldir.ofws.ui.utils

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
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
) = SelectOptionalInt(
    value,
    label,
    range,
) {
    onChange(it ?: 0)
}

@Composable
fun SelectOptionalInt(
    value: Int?,
    label: String?,
    range: RangeInt,
    onChange: (Int?) -> Unit,
) {
    val formatter = NumberFormatter(range, null)
    val rangeText = displayRangeInt(range)

    TextField(
        value = value?.toString() ?: "",
        onValueChange = {
            onChange(formatter.cleanup(it))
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