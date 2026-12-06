package at.orchaldir.ofws.ui.utils

import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import at.orchaldir.ofws.utils.nameWithSpaces

@Composable
fun <T : Enum<T>> SelectValues(
    values: List<T>,
    selection: Set<T>,
    onSelectionChange: (Set<T>) -> Unit,
) = SelectValues(
    values,
    selection,
    { it.nameWithSpaces() },
    onSelectionChange,
)

@Composable
fun <T> SelectValues(
    values: List<T>,
    selection: Set<T>,
    getName: (T) -> String,
    onSelectionChange: (Set<T>) -> Unit,
) {
    var currentSelection by remember { mutableStateOf(selection) }

    SingleChoiceSegmentedButtonRow {
        values.forEachIndexed { index, value ->
            SegmentedButton(
                shape = SegmentedButtonDefaults.itemShape(
                    index = index,
                    count = values.size
                ),
                onClick = {
                    if (currentSelection.contains(value)) {
                        currentSelection = currentSelection - value
                    } else {
                        currentSelection = currentSelection + value
                    }

                    onSelectionChange(currentSelection)
                },
                selected = currentSelection.contains(value),
                label = { Text(getName(value)) }
            )
        }
    }
}