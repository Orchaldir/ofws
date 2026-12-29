package at.orchaldir.ofws.ui.model.character

import androidx.compose.runtime.*
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.character.CharacterTemplateId
import at.orchaldir.ofws.ui.model.rpg.combat.ShowAttacks
import at.orchaldir.ofws.ui.model.rpg.statblock.ShowStatblockLookup
import at.orchaldir.ofws.ui.utils.ElementDetails

@Composable
fun CharacterTemplateDetails(
    state: GuiState,
    id: CharacterTemplateId,
    onDelete: () -> Unit,
) {
    var template by remember { mutableStateOf(state.elements().getCharacterTemplateStorage().getOrThrow(id)) }

    LaunchedEffect(id) {
        template = state.elements().getCharacterTemplateStorage().getOrThrow(id)
    }

    ElementDetails(
        state,
        state.clients.characterTemplate,
        template,
        onDelete = onDelete,
    ) {
        ShowStatblockLookup(state, template.statblock)
        ShowAttacks(state, template.attacks)
    }
}