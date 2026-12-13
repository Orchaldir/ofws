package at.orchaldir.ofws.ui.model

import androidx.compose.runtime.*
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.user.UserId
import at.orchaldir.ofws.ui.utils.ElementDetails

@Composable
fun UserDetails(
    state: GuiState,
    id: UserId,
    onBack: () -> Unit,
    onDelete: () -> Unit,
    onEdit: () -> Unit,
) {
    var user by remember { mutableStateOf(state.elements().getUserStorage().getOrThrow(id)) }

    LaunchedEffect(id) {
        user = state.elements().getUserStorage().getOrThrow(id)
    }

    ElementDetails(
        state,
        state.clients.user,
        user,
        onBack = onBack,
        onDelete = onDelete,
        onEdit = onEdit
    )
}