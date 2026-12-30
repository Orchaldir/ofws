package at.orchaldir.ofws.ui.model

import androidx.compose.runtime.Composable
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.ui.utils.ElementScreen
import at.orchaldir.ofws.ui.utils.table.EnumTableColumn
import at.orchaldir.ofws.ui.utils.table.ElementNameTableColumn

@Composable
fun UserScreen(
    state: GuiState,
) {
    ElementScreen(
        state,
        state.clients.user,
    ) {
        listOf(
            ElementNameTableColumn(state),
            EnumTableColumn("Role") { it.role },
        )
    }
}