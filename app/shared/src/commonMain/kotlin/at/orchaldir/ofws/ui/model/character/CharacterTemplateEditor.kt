package at.orchaldir.ofws.ui.model.character

import androidx.compose.runtime.*
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.character.CharacterTemplate
import at.orchaldir.ofws.model.character.CharacterTemplateId
import at.orchaldir.ofws.ui.utils.ElementEditor

@Composable
fun CharacterTemplateEditor(
    state: GuiState,
    id: CharacterTemplateId,
) {
    var user by remember { mutableStateOf(state.elements().getCharacterTemplateStorage().getOrThrow(id)) }

    LaunchedEffect(id) {
        user = state.elements().getCharacterTemplateStorage().getOrThrow(id)
    }

    CharacterTemplateEditor(
        state,
        user,
    )
}

@Composable
private fun CharacterTemplateEditor(
    state: GuiState,
    template: CharacterTemplate,
) {
    ElementEditor(
        state,
        state.clients.characterTemplate,
        template,
        { name ->
            CharacterTemplate(
                template.id,
                name,
            )
        },
    )
}