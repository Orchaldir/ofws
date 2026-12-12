package at.orchaldir.ofws.ui.utils

import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.utils.Element
import at.orchaldir.ofws.utils.Id

@Composable
fun <ID : Id, ELEMENT : Element<ID>> ElementLink(
    elements: List<ELEMENT>,
    id: ID,
    onClick: (ELEMENT) -> Unit,
) {
    val element = elements.find { it.id() == id }

    if (element == null) {
        Text("Unknown")
    } else {
        ElementLink(element, onClick)
    }
}

@Composable
fun <ID : Id, ELEMENT : Element<ID>> ElementLink(
    state: GuiState,
    id: ID,
    onClick: (ELEMENT) -> Unit,
) = ElementLink(
    state.elements().getStorage<ID, ELEMENT>(id).getOrThrow(id),
    onClick,
)

@Composable
fun <ID : Id, ELEMENT : Element<ID>> ElementLink(
    element: ELEMENT,
    onClick: (ELEMENT) -> Unit,
) = OutlinedButton(
    onClick = {
        onClick(element)
    },
) {
    ShowName(element)
}
