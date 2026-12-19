package at.orchaldir.ofws.ui.model.rpg.statistic

import androidx.compose.runtime.*
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.rpg.statistic.StatisticTypeId
import at.orchaldir.ofws.ui.utils.ElementDetails
import at.orchaldir.ofws.ui.utils.Field

@Composable
fun StatisticTypeDetails(
    state: GuiState,
    id: StatisticTypeId,
    onDelete: () -> Unit,
) {
    var type by remember { mutableStateOf(state.elements().getStatisticTypeStorage().getOrThrow(id)) }

    LaunchedEffect(id) {
        type = state.elements().getStatisticTypeStorage().getOrThrow(id)
    }

    ElementDetails(
        state,
        state.clients.statisticType,
        type,
        onDelete = onDelete,
    ) {
        Field("Limit") {
            DisplayStatisticLimit(type.limit)
        }
    }
}