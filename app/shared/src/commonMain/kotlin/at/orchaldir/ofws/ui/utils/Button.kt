package at.orchaldir.ofws.ui.utils

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.PlainTooltip
import androidx.compose.material3.RichTooltip
import androidx.compose.material3.Text
import androidx.compose.material3.TooltipBox
import androidx.compose.material3.TooltipDefaults
import androidx.compose.material3.rememberTooltipState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.unit.dp
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.utils.Element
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
    Icon(painter = rememberVectorPainter(Icons.Rounded.Delete), "Delete")
}

@Composable
fun <ID : Id, ELEMENT : Element<ID>> DeleteTooltip(
    state: GuiState,
    element: ELEMENT,
    content: @Composable (Boolean) -> Unit,
) {
    val usage = element.getUsage(state.elements())

    if (usage.canDelete()) {
        content(true)
    } else {
        TooltipBox(
            positionProvider = TooltipDefaults.rememberPlainTooltipPositionProvider(),
            tooltip = {
                RichTooltip(
                    title = { Text("Cannot delete because it is used by:") }
                ) {
                    SpacedColumn(spacedBy = 20.dp) {
                        usage.map.values.forEach { elements ->
                            val first = elements.first()

                            FieldList(
                                (first.id() as Id).plural(),
                                elements.toList(),
                            ) {
                                ShowName(it)
                            }
                        }
                    }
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
    Icon(painter = rememberVectorPainter(Icons.Rounded.Edit), "Edit")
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