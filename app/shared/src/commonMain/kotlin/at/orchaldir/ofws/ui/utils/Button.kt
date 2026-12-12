package at.orchaldir.ofws.ui.utils

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.rememberVectorPainter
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
) = DeleteButton(
    element.canDelete(state.elements()),
    onClick,
)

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
) = DeleteIconButton(
    element.canDelete(state.elements()),
    onClick,
)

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