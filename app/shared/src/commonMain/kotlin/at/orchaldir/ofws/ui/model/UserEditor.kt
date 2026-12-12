package at.orchaldir.ofws.ui.model

import androidx.compose.runtime.*
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.user.User
import at.orchaldir.ofws.model.user.UserId
import at.orchaldir.ofws.model.user.UserRole
import at.orchaldir.ofws.network.UserClient
import at.orchaldir.ofws.ui.utils.ElementEditor
import at.orchaldir.ofws.ui.utils.SelectValue
import io.ktor.client.*
import kotlinx.coroutines.launch

@Composable
fun UserEditor(
    state: GuiState,
    id: UserId,
    onBack: () -> Unit,
) {
    var user by remember { mutableStateOf(state.elements().getUserStorage().getOrThrow(id)) }

    LaunchedEffect(id) {
        user = state.elements().getUserStorage().getOrThrow(id)
    }

    UserEditor(
        state,
        user,
        onBack,
    )
}

@Composable
private fun UserEditor(
    state: GuiState,
    user: User,
    onBack: () -> Unit,
) {
    var role by remember { mutableStateOf(user.role) }

    ElementEditor(
        state,
        state.clients.user,
        user,
        { name ->
            User(
                    user.id,
                    name,
                    role,
                )
        },
        { onBack() },
        onBack,
    ) {
        SelectValue(
            UserRole.entries,
            user.role,
        ) {
            role = it
        }
    }
}