package at.orchaldir.ofws.ui.model

import androidx.compose.runtime.Composable
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.ui.utils.ElementScreen
import at.orchaldir.ofws.ui.utils.nameColumn
import at.orchaldir.ofws.ui.utils.ShowEnum
import com.mamon.tablekmp.model.TableColumn

@Composable
fun UserScreen(
    state: GuiState,
) {
    ElementScreen(
        state,
        state.clients.user,
    ) {
        listOf(
            nameColumn(),
            TableColumn("Role") { ShowEnum(it.role) },
        )
    }
}