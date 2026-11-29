package at.orchaldir.ofws.ui

import androidx.compose.runtime.*
import at.orchaldir.ofws.localize
import at.orchaldir.ofws.model.user.User
import at.orchaldir.ofws.model.user.UserRole
import at.orchaldir.ofws.network.UserClient
import at.orchaldir.ofws.utils.ElementEditor
import at.orchaldir.ofws.utils.SelectValue
import io.ktor.client.*
import kotlinx.coroutines.launch

@Composable
fun UserEditor(
    client: HttpClient,
    user: User,
    onBack: () -> Unit,
) {
    val userClient = remember { UserClient(client) }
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

                userClient.update(newUser)

                onBack()
            }
        },
        onBack,
    ) {
        SelectValue(
            UserRole.entries,
            user.role,
            { it.localize() }
        ) {
            role = it
        }
    }
}