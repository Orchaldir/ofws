package at.orchaldir.ofws.ui.model

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import at.orchaldir.ofws.model.user.User
import at.orchaldir.ofws.network.UserClient
import at.orchaldir.ofws.ui.utils.ElementScreen
import at.orchaldir.ofws.ui.utils.ShowName
import at.orchaldir.ofws.utils.nameWithSpaces
import com.mamon.tablekmp.model.TableColumn
import io.ktor.client.*

@Composable
fun UserScreen(
    client: HttpClient,
    onEdit: (User) -> Unit,
) {
    val userClient = remember { UserClient(client) }

    ElementScreen(
        userClient,
        {},
        onEdit,
    ) {
        listOf(
            TableColumn("Name") { ShowName(it.name) },
            TableColumn("Role") { Text(it.role.nameWithSpaces()) },
        )
    }
}