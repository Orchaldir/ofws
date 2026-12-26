package at.orchaldir.ofws.ui.model.rpg.combat

import androidx.compose.runtime.*
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.rpg.combat.DamageType
import at.orchaldir.ofws.model.rpg.combat.DamageTypeId
import at.orchaldir.ofws.ui.utils.ElementEditor

@Composable
fun DamageTypeEditor(
    state: GuiState,
    id: DamageTypeId,
) {
    var type by remember { mutableStateOf(state.elements().getDamageTypeStorage().getOrThrow(id)) }

    ElementEditor(
        state,
        state.clients.damageType,
        type,
        { name ->
            DamageType(
                type.id,
                name,
            )
        },
    )
}