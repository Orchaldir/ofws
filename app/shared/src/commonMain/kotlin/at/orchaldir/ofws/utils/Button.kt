package at.orchaldir.ofws.utils

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import com.hyperether.resources.stringResource
import ofws.app.shared.generated.resources.Res
import ofws.app.shared.generated.resources.button_add
import ofws.app.shared.generated.resources.button_cancel
import ofws.app.shared.generated.resources.button_update

@Composable
fun AddButton(
    enabled: Boolean = true,
    onClick: () -> Unit,
) = OutlinedButton(
    enabled = enabled,
    onClick = onClick,
) {
    Text(stringResource(Res.string.button_add))
}

@Composable
fun CancelButton(
    enabled: Boolean = true,
    onClick: () -> Unit,
) = OutlinedButton(
    enabled = enabled,
    onClick = onClick,
) {
    Text(stringResource(Res.string.button_cancel))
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
    Text(stringResource(Res.string.button_update))
}