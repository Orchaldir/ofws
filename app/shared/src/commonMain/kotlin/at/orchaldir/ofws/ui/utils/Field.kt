package at.orchaldir.ofws.ui.utils

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.utils.Element
import at.orchaldir.ofws.utils.Id

@Composable
fun FieldText(
    label: String,
    text: String,
) = Field(label) {
    Text(text)
}

@Composable
fun Field(
    label: String,
    content: @Composable () -> Unit,
) = SpacedRow {
    Text("$label:", fontWeight = FontWeight.Bold)
    content()
}

@Composable
fun <T : Enum<T>> Field(
    label: String,
    value: T,
) = SpacedRow {
    Text("$label:", fontWeight = FontWeight.Bold)
    ShowEnum(value)
}

@Composable
fun <T> FieldList(
    label: String,
    list: List<T>,
    content: @Composable (T) -> Unit,
) = SpacedColumn(horizontalAlignment = Alignment.Start) {
    Text("$label:", fontWeight = FontWeight.Bold)

    list.forEach {
        SpacedRow {
            Text(text = "\u2022 \t\t")
            content(it)
        }
    }
}

@Composable
fun <ID : Id, ELEMENT : Element<ID>> FieldElementLinks(
    state: GuiState,
    label: String,
    ids: List<ID>,
    onClick: (ID) -> Unit,
) = FieldElementLinks(
    label,
    state.elements().getOptionalStorage<ID, ELEMENT>(ids.firstOrNull())?.get(ids) ?: emptyList(),
    onClick,
)

@Composable
fun <ID : Id, ELEMENT : Element<ID>> FieldElementLinks(
    label: String,
    elements: List<ELEMENT>,
    onClick: (ID) -> Unit,
) = FieldList(label, elements) {
    ElementLink(it, onClick)
}
