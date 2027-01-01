package at.orchaldir.ofws.ui.model.character

import androidx.compose.runtime.Composable
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.ui.model.rpg.combat.DisplayAttacks
import at.orchaldir.ofws.ui.model.rpg.statblock.DisplayStatblockLookup
import at.orchaldir.ofws.ui.utils.ElementScreen
import at.orchaldir.ofws.ui.utils.table.ElementNameTableColumn
import at.orchaldir.ofws.ui.utils.table.GenericTableColumn

@Composable
fun CharacterTemplateScreen(
    state: GuiState,
) {
    ElementScreen(
        state,
        state.clients.characterTemplate,
    ) {
        listOf(
            ElementNameTableColumn(state),
            GenericTableColumn("Statblock") { DisplayStatblockLookup(state, it.statblock) },
            GenericTableColumn("Attacks") { DisplayAttacks(state, it.attacks) },
        )
    }
}