package at.orchaldir.ofws.ui.model.character

import androidx.compose.runtime.*
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.character.CharacterTemplate
import at.orchaldir.ofws.model.character.CharacterTemplateId
import at.orchaldir.ofws.selector.getCharacterTemplatesForStatblockLookup
import at.orchaldir.ofws.ui.model.rpg.statblock.EditStatblock
import at.orchaldir.ofws.ui.model.rpg.statblock.EditStatblockLookup
import at.orchaldir.ofws.ui.utils.ElementEditor

@Composable
fun CharacterTemplateEditor(
    state: GuiState,
    id: CharacterTemplateId,
) {
    var template by remember { mutableStateOf(state.elements().getCharacterTemplateStorage().getOrThrow(id)) }

    LaunchedEffect(id) {
        template = state.elements().getCharacterTemplateStorage().getOrThrow(id)
    }

    CharacterTemplateEditor(
        state,
        template,
    )
}

@Composable
private fun CharacterTemplateEditor(
    state: GuiState,
    template: CharacterTemplate,
) {
    var statblock by remember { mutableStateOf(template.statblock) }
    val templatesForStatblock = state.elements()
        .getCharacterTemplatesForStatblockLookup(template.id)

    ElementEditor(
        state,
        state.clients.characterTemplate,
        template,
        { name ->
            CharacterTemplate(
                template.id,
                name,
                statblock,
            )
        },
    ) {
        EditStatblockLookup(state, statblock, templatesForStatblock) {
            statblock = it
        }
    }
}