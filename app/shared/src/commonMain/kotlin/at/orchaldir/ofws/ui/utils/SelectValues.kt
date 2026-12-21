package at.orchaldir.ofws.ui.utils

import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import at.orchaldir.ofws.utils.Element
import at.orchaldir.ofws.utils.Id
import at.orchaldir.ofws.utils.nameWithSpaces

@Composable
fun <ID : Id, ELEMENT : Element<ID>> SelectElements(
    values: List<ELEMENT>,
    selection: Set<ID>,
    onValueChange: (Set<ID>) -> Unit,
) = SelectValues(
    values,
    selection
        .map { id -> values.indexOfFirst { it.id() == id } }
        .toSet(),
    { it.name().text },
) {
    onValueChange(it.map { it.id() }.toSet())
}

@Composable
fun <T : Enum<T>> SelectEnums(
    values: List<T>,
    selection: Set<T>,
    onSelectionChange: (Set<T>) -> Unit,
) = SelectValues(
    values,
    selection.map { it.ordinal }.toSet(),
    { it.nameWithSpaces() },
    onSelectionChange,
)

@Composable
fun <T> SelectValues(
    values: List<T>,
    selection: Set<Int>,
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
                    if (currentSelection.contains(index)) {
                        currentSelection = currentSelection - index
                    } else {
                        currentSelection = currentSelection + index
                    }

                    onSelectionChange(currentSelection.map { values[it] }.toSet())
                },
                selected = currentSelection.contains(index),
                label = { Text(getName(value)) }
            )
        }
    }
}