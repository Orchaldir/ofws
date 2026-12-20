package at.orchaldir.ofws.ui.utils

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.TextFieldLineLimits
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
import kotlin.text.map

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
    range: RangeInt,
    onChange: (Int) -> Unit,
) = SelectInt2(
    start,
    range.min,
    range.max,
    onChange,
)

class DecimalFormatter {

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


@Composable
fun SelectInt2(
    number: Int,
    min: Int,
    max: Int,
    onChange: (Int) -> Unit,
) {
    var current by remember { mutableStateOf(number.toString()) }
    val formatter = DecimalFormatter()

    TextField(
        value = current,
        onValueChange = {
            current = formatter.cleanup(it)
            onChange(current.toInt())
        },
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Number
        ),
        singleLine = true,
    )
}