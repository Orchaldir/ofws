package at.orchaldir.ofws.ui.model.rpg.statistic

import androidx.compose.runtime.*
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.rpg.statistic.ONLY_NUMBERS
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.rpg.statistic.StatisticBasedValueType
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.selector.getStatisticsForBase
import at.orchaldir.ofws.ui.model.utils.EditUnitOfMeasurement
import at.orchaldir.ofws.ui.utils.ElementEditor
import at.orchaldir.ofws.ui.utils.SelectElement

@Composable
fun StatisticEditor(
    state: GuiState,
    id: StatisticId,
) {
    var statistic by remember { mutableStateOf(state.elements().getStatisticStorage().getOrThrow(id)) }

    LaunchedEffect(id) {
        statistic = state.elements().getStatisticStorage().getOrThrow(id)
    }

    StatisticEditor(
        state,
        statistic,
    )
}

@Composable
private fun StatisticEditor(
    state: GuiState,
    statistic: Statistic,
) {
    var others by remember { mutableStateOf(emptyList<Statistic>()) }
    var types by remember { mutableStateOf(emptyList<StatisticType>()) }
    var type by remember { mutableStateOf(statistic.type) }
    var cost by remember { mutableStateOf(statistic.cost) }
    var baseValue by remember { mutableStateOf(statistic.base) }
    var unit by remember { mutableStateOf(statistic.unit) }
    var limit by remember { mutableStateOf(statistic.limit) }

    LaunchedEffect(statistic.id) {
        others = state.elements().getStatisticsForBase(statistic.id)
        types = state.elements().getStatisticTypeStorage().getList()
    }

    ElementEditor(
        state,
        state.clients.statistic,
        statistic,
        { name ->
            Statistic(
                statistic.id,
                type,
                name,
                baseValue,
                cost,
                unit,
                limit,
            )
        },
    ) {
        SelectElement(types, type) {
            type = it
        }
        EditStatisticBasedValue(
            others,
            baseValue,
            "Base Value",
            ONLY_NUMBERS,
        ) {
            baseValue = it
        }
        EditStatisticCost("Cost", cost) {
            cost = it
        }
        EditUnitOfMeasurement(unit) {
            unit = it
        }
        EditStatisticLimit(limit) {
            limit = it
        }
    }
}