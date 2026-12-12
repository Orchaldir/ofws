package at.orchaldir.ofws.ui.model

import androidx.compose.runtime.*
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.user.User
import at.orchaldir.ofws.model.user.UserRole
import at.orchaldir.ofws.network.UserClient
import at.orchaldir.ofws.ui.utils.ElementEditor
import at.orchaldir.ofws.ui.utils.SelectValue
import io.ktor.client.*
import kotlinx.coroutines.launch

@Composable
fun UserEditor(
    state: GuiState,
    user: User,
    onBack: () -> Unit,
) {
    val scope = rememberCoroutineScope()
    var role by remember { mutableStateOf(user.role) }

    ElementEditor(
        user,
        { name ->
            scope.launch {
                val newUser = User(
                    user.id,
                    name,
                    role,
                )

                state.clients.user.update(newUser)

                onBack()
            }
        },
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