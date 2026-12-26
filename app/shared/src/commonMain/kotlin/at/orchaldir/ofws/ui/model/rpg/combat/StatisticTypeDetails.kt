package at.orchaldir.ofws.ui.model.rpg.combat

import androidx.compose.runtime.*
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.rpg.combat.DamageTypeId
import at.orchaldir.ofws.ui.utils.ElementDetails

@Composable
fun DamageTypeDetails(
    state: GuiState,
    id: DamageTypeId,
    onDelete: () -> Unit,
) {
    var type by remember { mutableStateOf(state.elements().getDamageTypeStorage().getOrThrow(id)) }

    LaunchedEffect(id) {
        type = state.elements().getDamageTypeStorage().getOrThrow(id)
    }

    ElementDetails(
        state,
        state.clients.damageType,
        type,
        onDelete = onDelete,
    )
}