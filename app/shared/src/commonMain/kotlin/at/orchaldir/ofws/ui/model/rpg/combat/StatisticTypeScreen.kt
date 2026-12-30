package at.orchaldir.ofws.ui.model.rpg.combat

import androidx.compose.runtime.Composable
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.ui.utils.ElementScreen
import at.orchaldir.ofws.ui.utils.table.ElementNameTableColumn

@Composable
fun DamageTypeScreen(
    state: GuiState,
) {
    ElementScreen(
        state,
        state.clients.damageType,
    ) {
        listOf(
            ElementNameTableColumn(state),
        )
    }
}