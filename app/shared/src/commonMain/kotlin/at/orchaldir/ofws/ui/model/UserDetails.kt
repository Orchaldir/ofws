package at.orchaldir.ofws.ui.model

import androidx.compose.runtime.*
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.user.UserId
import at.orchaldir.ofws.ui.utils.ElementDetails
import at.orchaldir.ofws.ui.utils.Field

@Composable
fun UserDetails(
    state: GuiState,
    id: UserId,
    onDelete: () -> Unit,
) {
    var user by remember { mutableStateOf(state.elements().getUserStorage().getOrThrow(id)) }

    LaunchedEffect(id) {
        user = state.elements().getUserStorage().getOrThrow(id)
    }

    ElementDetails(
        state,
        state.clients.user,
        user,
        onDelete = onDelete,
    ) {
        Field("Role", user.role)
    }
}