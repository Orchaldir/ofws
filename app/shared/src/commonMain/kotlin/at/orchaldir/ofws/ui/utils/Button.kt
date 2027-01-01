package at.orchaldir.ofws.ui.utils

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.unit.dp
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.utils.Element
import at.orchaldir.ofws.utils.ElementUsage
import at.orchaldir.ofws.utils.Id

@Composable
fun AddButton(
    enabled: Boolean = true,
    onClick: () -> Unit,
) = SimpleButton("Add", enabled, onClick)

@Composable
fun AddIconButton(
    enabled: Boolean = true,
    tooltip: String? = null,
    onClick: () -> Unit,
) = SimpleTooltip(tooltip) {
    IconButton(
        enabled = enabled,
        onClick = onClick,
    ) {
        Icon(rememberVectorPainter(Icons.Rounded.Add), "Add")
    }
}

@Composable
fun <ID : Id, ELEMENT : Element<ID>> DeleteButton(
    state: GuiState,
    element: ELEMENT,
    onClick: () -> Unit,
) = DeleteTooltip(state, element) { enabled ->
    DeleteButton(enabled, onClick)
}

@Composable
fun DeleteButton(
    state: GuiState,
    usage: ElementUsage,
    onClick: () -> Unit,
) = DeleteTooltip(state, usage) { enabled ->
    DeleteButton(enabled, onClick)
}

@Composable
fun DeleteButton(
    enabled: Boolean = true,
    onClick: () -> Unit,
) = SimpleButton("Delete", enabled, onClick)

@Composable
fun <ID : Id, ELEMENT : Element<ID>> DeleteIconButton(
    state: GuiState,
    element: ELEMENT,
    onClick: () -> Unit,
) = DeleteTooltip(state, element) { enabled ->
    DeleteIconButton(enabled, onClick)
}

@Composable
fun DeleteIconButton(
    enabled: Boolean = true,
    onClick: () -> Unit,
) = IconButton(
    enabled = enabled,
    onClick = onClick,
) {
    Icon(rememberVectorPainter(Icons.Rounded.Delete), "Delete")
}

@Composable
fun <ID : Id, ELEMENT : Element<ID>> DeleteTooltip(
    state: GuiState,
    element: ELEMENT,
    content: @Composable (Boolean) -> Unit,
) = DeleteTooltip(
    state,
    element.getUsage(state.elements()),
    content,
)

@Composable
fun DeleteTooltip(
    state: GuiState,
    usage: ElementUsage,
    content: @Composable (Boolean) -> Unit,
) = ComplexTooltip(
    "Cannot delete because it is used by:",
    usage.canDelete(),
    {
        ShowUsage(state, usage)
    },
    content,
)

@Composable
fun BackButton(
    onClick: () -> Unit,
) = SimpleButton("Back", true, onClick)

@Composable
fun CancelButton(
    enabled: Boolean = true,
    onClick: () -> Unit,
) = SimpleButton("Cancel", enabled, onClick)

@Composable
fun EditButton(
    enabled: Boolean = true,
    onClick: () -> Unit,
) = SimpleButton("Edit", enabled, onClick)

@Composable
fun EditIconButton(
    enabled: Boolean = true,
    onClick: () -> Unit,
) = IconButton(
    enabled = enabled,
    onClick = onClick,
) {
    Icon(rememberVectorPainter(Icons.Rounded.Edit), "Edit")
}

@Composable
fun MoveDownIconButton(
    enabled: Boolean = true,
    onClick: () -> Unit,
) = IconButton(
    enabled = enabled,
    onClick = onClick,
) {
    Icon(rememberVectorPainter(Icons.Rounded.MoveDown), "Move Down")
}

@Composable
fun MoveUpIconButton(
    enabled: Boolean = true,
    onClick: () -> Unit,
) = IconButton(
    enabled = enabled,
    onClick = onClick,
) {
    Icon(rememberVectorPainter(Icons.Rounded.MoveUp), "Move Up")
}

@Composable
fun SortableIconButton(
    onClick: () -> Unit,
) = IconButton(
    onClick = onClick,
) {
    Icon(
        rememberVectorPainter(Icons.Rounded.Circle),
        "Sortable",
        Modifier.size(12.dp),
    )
}

@Composable
fun SortableAscendingIconButton(
    onClick: () -> Unit,
) = IconButton(
    onClick = onClick,
) {
    Icon(rememberVectorPainter(Icons.Rounded.KeyboardArrowUp), "Sorted Ascending")
}

@Composable
fun SortableDescendingIconButton(
    onClick: () -> Unit,
) = IconButton(
    onClick = onClick,
) {
    Icon(rememberVectorPainter(Icons.Rounded.KeyboardArrowDown), "Sorted Descending")
}

@Composable
fun UpdateButton(
    enabled: Boolean = true,
    onClick: () -> Unit,
) = SimpleButton("Update", enabled, onClick)

@Composable
fun SimpleButton(
    text: String,
    enabled: Boolean = true,
    onClick: () -> Unit,
) = OutlinedButton(
    enabled = enabled,
    onClick = onClick,
) {
    Text(text)
}