package at.orchaldir.ofws.ui.utils

import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.utils.Element
import at.orchaldir.ofws.utils.Id
import at.orchaldir.ofws.utils.nameWithSpaces

@Composable
fun <ID : Id, ELEMENT : Element<ID>> SelectElement(
    guiState: GuiState,
    id: ID,
    isEnabled: (ELEMENT) -> Boolean = { true },
    onValueChange: (ID) -> Unit,
) = SelectElement(
    guiState.elements().getStorage<ID, ELEMENT>(id).getAll().toList(),
    id,
    isEnabled,
    onValueChange,
)

@Composable
fun <ID : Id, ELEMENT : Element<ID>> SelectElement(
    values: List<ELEMENT>,
    id: ID,
    isEnabled: (ELEMENT) -> Boolean = { true },
    onValueChange: (ID) -> Unit,
) = SelectValue(
    values,
    values.indexOfFirst { it.id() == id },
    { it.name().text },
    isEnabled,
) {
    onValueChange(it.id())
}

@Composable
fun <T : Enum<T>> SelectValue(
    values: List<T>,
    current: T,
    isEnabled: (T) -> Boolean = { true },
    onValueChange: (T) -> Unit,
) = SelectValue(
    values,
    current.ordinal,
    { it.nameWithSpaces() },
    isEnabled,
    onValueChange,
)

@Composable
fun <T> SelectValue(
    values: List<T>,
    currentIndex: Int,
    getName: (T) -> String,
    isEnabled: (T) -> Boolean = { true },
    onValueChange: (T) -> Unit,
) {
    SingleChoiceSegmentedButtonRow {
        values.forEachIndexed { index, value ->
            SegmentedButton(
                enabled = isEnabled(value),
                shape = SegmentedButtonDefaults.itemShape(
                    index = index,
                    count = values.size
                ),
                onClick = {
                    onValueChange(values[index])
                },
                selected = index == currentIndex,
                label = { Text(getName(value)) }
            )
        }
    }
}