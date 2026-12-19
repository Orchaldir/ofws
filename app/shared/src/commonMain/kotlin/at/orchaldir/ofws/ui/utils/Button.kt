package at.orchaldir.ofws.ui.utils

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Circle
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.KeyboardArrowUp
import androidx.compose.material3.*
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
) = OutlinedButton(
    enabled = enabled,
    onClick = onClick,
) {
    Text("Add")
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
) = OutlinedButton(
    enabled = enabled,
    onClick = onClick,
) {
    Text("Delete")
}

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
) {
    if (usage.canDelete()) {
        content(true)
    } else {
        TooltipBox(
            positionProvider = TooltipDefaults
                .rememberTooltipPositionProvider(TooltipAnchorPosition.Above),
            tooltip = {
                RichTooltip(
                    title = { Text("Cannot delete because it is used by:") }
                ) {
                    ShowUsage(state, usage)
                }
            },
            state = rememberTooltipState()
        ) {
            content(false)
        }
    }
}

@Composable
fun BackButton(
    onClick: () -> Unit,
) = OutlinedButton(onClick = onClick) {
    Text("Back")
}

@Composable
fun CancelButton(
    enabled: Boolean = true,
    onClick: () -> Unit,
) = OutlinedButton(
    enabled = enabled,
    onClick = onClick,
) {
    Text("Cancel")
}

@Composable
fun EditButton(
    enabled: Boolean = true,
    onClick: () -> Unit,
) = OutlinedButton(
    enabled = enabled,
    onClick = onClick,
) {
    Text("Edit")
}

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
) = OutlinedButton(
    enabled = enabled,
    onClick = onClick,
) {
    Text("Update")
}