package at.orchaldir.ofws.ui.model

import androidx.compose.runtime.Composable
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.user.UserId
import at.orchaldir.ofws.ui.utils.ElementScreen
import at.orchaldir.ofws.ui.utils.ShowEnum
import at.orchaldir.ofws.ui.utils.ShowName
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
            TableColumn("Role") { ShowEnum(it.role) },
        )
    }
}