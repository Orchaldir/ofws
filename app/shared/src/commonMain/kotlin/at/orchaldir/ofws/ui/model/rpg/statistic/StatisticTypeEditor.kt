package at.orchaldir.ofws.ui.model.rpg.statistic

import androidx.compose.runtime.*
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.model.rpg.statistic.StatisticTypeId
import at.orchaldir.ofws.ui.utils.ElementEditor

@Composable
fun StatisticTypeEditor(
    state: GuiState,
    id: StatisticTypeId,
) {
    var type by remember { mutableStateOf(state.elements().getStatisticTypeStorage().getOrThrow(id)) }
    var limit by remember { mutableStateOf(type.limit) }

    ElementEditor(
        state,
        state.clients.statisticType,
        type,
        { name ->
            StatisticType(
                type.id,
                name,
                limit,
            )
        },
    ) {
        EditStatisticLimit(limit) {
            limit = it
        }
    }
}