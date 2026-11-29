package at.orchaldir.ofws.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import at.orchaldir.ofws.localize
import at.orchaldir.ofws.model.user.User
import at.orchaldir.ofws.network.UserClient
import at.orchaldir.ofws.utils.ElementScreen
import com.hyperether.resources.pluralStringResource
import com.mamon.tablekmp.model.TableColumn
import io.ktor.client.*
import ofws.app.shared.generated.resources.*

@Composable
fun UserScreen(
    client: HttpClient,
    onEdit: (User) -> Unit,
) {
    val userClient = remember { UserClient(client) }
    val textName = pluralStringResource(Res.plurals.name, 1)
    val textRole = pluralStringResource(Res.plurals.role, 1)

    ElementScreen(
        userClient,
        onEdit,
    ) {
        listOf(
            TableColumn(textName) { Text(it.name.text) },
            TableColumn(textRole) { Text(it.role.localize()) },
        )
    }
}