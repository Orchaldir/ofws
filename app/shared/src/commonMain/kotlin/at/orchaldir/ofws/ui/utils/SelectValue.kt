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
    onValueChange: (ID) -> Unit,
) = SelectElement(
    guiState.elements().getStorage<ID, ELEMENT>(id).getAll().toList(),
    id,
    onValueChange,
)

@Composable
fun <ID : Id, ELEMENT : Element<ID>> SelectElement(
    values: List<ELEMENT>,
    id: ID,
    onValueChange: (ID) -> Unit,
) = SelectValue(
    values,
    values.indexOfFirst { it.id() == id },
    { it.name().text },
) {
    onValueChange(it.id())
}

@Composable
fun <T : Enum<T>> SelectValue(
    values: List<T>,
    current: T,
    onValueChange: (T) -> Unit,
) = SelectValue(
    values,
    current.ordinal,
    { it.nameWithSpaces() },
    onValueChange,
)

@Composable
fun <T> SelectValue(
    values: List<T>,
    currentIndex: Int,
    getName: (T) -> String,
    onValueChange: (T) -> Unit,
) {
    SingleChoiceSegmentedButtonRow {
        values.forEachIndexed { index, value ->
            SegmentedButton(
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