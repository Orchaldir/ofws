package at.orchaldir.ofws.ui.model

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.user.UserId
import at.orchaldir.ofws.ui.utils.ElementScreen
import at.orchaldir.ofws.ui.utils.ShowName
import at.orchaldir.ofws.utils.nameWithSpaces
import com.mamon.tablekmp.model.TableColumn

@Composable
fun UserScreen(
    state: GuiState,
    onEdit: (UserId) -> Unit,
) {
    ElementScreen(
        state,
        state.clients.user,
        state.navigator::showDetails,
        onEdit,
    ) {
        listOf(
            TableColumn("Name") { ShowName(it) },
            TableColumn("Role") { Text(it.role.nameWithSpaces()) },
        )
    }
}