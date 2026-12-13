package at.orchaldir.ofws.ui.model.rpg

import androidx.compose.runtime.*
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.model.rpg.statistic.StatisticTypeId
import at.orchaldir.ofws.ui.utils.ElementEditor

@Composable
fun StatisticTypeEditor(
    state: GuiState,
    id: StatisticTypeId,
    onBack: () -> Unit,
) {
    var type by remember { mutableStateOf(state.elements().getStatisticTypeStorage().getOrThrow(id)) }

    LaunchedEffect(id) {
        type = state.elements().getStatisticTypeStorage().getOrThrow(id)
    }

    ElementEditor(
        state,
        state.clients.statisticType,
        type,
        { name ->
            StatisticType(
                type.id,
                name,
            )
        },
        { onBack() },
        onBack,
    )
}