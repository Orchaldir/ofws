package at.orchaldir.ofws.ui.utils

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import at.orchaldir.ofws.model.utils.math.RangeInt
import at.orchaldir.ofws.ui.model.utils.math.displayRangeInt
import at.orchaldir.ofws.ui.utils.formatter.NumberFormatter

@Composable
fun SelectInt(
    start: Int,
    label: String?,
    range: RangeInt,
    onChange: (Int) -> Unit,
) = SelectInt(
    start,
    label,
    range.min,
    range.max,
    onChange,
)

@Composable
fun SelectInt(
    start: Int,
    label: String?,
    min: Int,
    max: Int,
    onChange: (Int) -> Unit,
) {
    var current by remember { mutableFloatStateOf(start.toFloat()) }
    val boxWidth = Modifier.width(10.dp)

    Row(
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (label != null) {
            Text(
                text = "$label:",
                fontWeight = FontWeight.Bold,
            )
        }
        Box(modifier = boxWidth)
        Text(text = current.toInt().toString())
        Box(modifier = boxWidth)
        Slider(
            value = current,
            onValueChange = {
                current = it
                onChange(current.toInt())
            },
            steps = (max - min - 1),
            valueRange = min.toFloat()..max.toFloat()
        )
    }
}

@Composable
fun SelectInt2(
    start: Int,
    label: String?,
    min: Int,
    max: Int,
    onChange: (Int) -> Unit,
) = SelectInt2(
    start,
    label,
    RangeInt(min, max),
    onChange,
)


@Composable
fun SelectInt2(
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