package at.orchaldir.ofws.ui.model.rpg.statistic

import androidx.compose.runtime.*
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.ui.model.utils.DisplayUnitOfMeasurement
import at.orchaldir.ofws.ui.utils.ElementDetails
import at.orchaldir.ofws.ui.utils.ElementDetailsLink
import at.orchaldir.ofws.ui.utils.Field

@Composable
fun StatisticDetails(
    state: GuiState,
    id: StatisticId,
    onDelete: () -> Unit,
) {
    var statistic by remember { mutableStateOf(state.elements().getStatisticStorage().getOrThrow(id)) }

    LaunchedEffect(id) {
        statistic = state.elements().getStatisticStorage().getOrThrow(id)
    }

    ElementDetails(
        state,
        state.clients.statistic,
        statistic,
        onDelete = onDelete,
    ) {
        Field("Type") {
            ElementDetailsLink(state, statistic.type)
        }
        Field("Base Value") {
            DisplayStatisticBasedValue(state, statistic.base)
        }
        Field("Cost") {
            DisplayStatisticCost(statistic.cost)
        }
        Field("Unit") {
            DisplayUnitOfMeasurement(statistic.unit)
        }
        Field("Limit") {
            DisplayStatisticLimit(statistic.limit)
        }
    }
}