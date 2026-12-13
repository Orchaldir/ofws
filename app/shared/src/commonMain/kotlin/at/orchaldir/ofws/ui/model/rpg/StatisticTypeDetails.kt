package at.orchaldir.ofws.ui.model.rpg

import androidx.compose.runtime.*
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.rpg.statistic.StatisticTypeId
import at.orchaldir.ofws.ui.utils.ElementDetails

@Composable
fun StatisticTypeDetails(
    state: GuiState,
    id: StatisticTypeId,
    onBack: () -> Unit,
    onDelete: () -> Unit,
    onEdit: () -> Unit,
) {
    var type by remember { mutableStateOf(state.elements().getStatisticTypeStorage().getOrThrow(id)) }

    LaunchedEffect(id) {
        type = state.elements().getStatisticTypeStorage().getOrThrow(id)
    }

    ElementDetails(
        state,
        state.clients.statisticType,
        type,
        onBack = onBack,
        onDelete = onDelete,
        onEdit = onEdit
    )
}