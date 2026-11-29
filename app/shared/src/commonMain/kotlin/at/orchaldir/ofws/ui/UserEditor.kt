package at.orchaldir.ofws.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import at.orchaldir.ofws.model.user.User
import at.orchaldir.ofws.model.user.UserRole
import at.orchaldir.ofws.utils.SelectName
import at.orchaldir.ofws.utils.SelectValue
import at.orchaldir.ofws.utils.SpacedColumn

@Composable
fun UserEditor(
    user: User,
    onConfirm: (User) -> Unit,
) {
    var name by remember { mutableStateOf(user.name) }
    var selectedRole by remember { mutableStateOf(user.role) }

    SpacedColumn(modifier = Modifier.padding(10.dp)) {
        Text("Update ${user.name.text}", fontSize = 20.sp)
        SelectName(user.name) {
            name = it
        }
        SelectValue(UserRole.entries, user.role) { role ->
            selectedRole = role
        }
        OutlinedButton(onClick = {
            val newUser = User(
                user.id,
                name,
                selectedRole,
            )
            onConfirm(newUser)
        }) {
            Text("Update")
        }
    }
}