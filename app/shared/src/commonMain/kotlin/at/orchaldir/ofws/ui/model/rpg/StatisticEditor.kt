package at.orchaldir.ofws.ui.model.rpg

import androidx.compose.runtime.*
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.ui.model.utils.EditUnitOfMeasurement
import at.orchaldir.ofws.ui.utils.ElementEditor
import at.orchaldir.ofws.ui.utils.SelectValue

@Composable
fun StatisticEditor(
    state: GuiState,
    id: StatisticId,
    onCancel: () -> Unit,
    onUpdate: (Statistic) -> Unit,
) {
    var statistic by remember { mutableStateOf(state.elements().getStatisticStorage().getOrThrow(id)) }

    LaunchedEffect(id) {
        statistic = state.elements().getStatisticStorage().getOrThrow(id)
    }

    StatisticEditor(
        state,
        statistic,
        onCancel,
        onUpdate,
    )
}

@Composable
private fun StatisticEditor(
    state: GuiState,
    statistic: Statistic,
    onCancel: () -> Unit,
    onUpdate: (Statistic) -> Unit,
) {
    var others by remember { mutableStateOf(emptyList<Statistic>()) }
    var types by remember { mutableStateOf(emptyList<StatisticType>()) }
    var type by remember { mutableStateOf(statistic.type) }
    var cost by remember { mutableStateOf(statistic.cost) }
    var baseValue by remember { mutableStateOf(statistic.base) }
    var unit by remember { mutableStateOf(statistic.unit) }

    LaunchedEffect(statistic.id) {
        others = state.elements().getStatisticStorage().getAllExcept(statistic)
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
            )
        },
        onUpdate,
        onCancel,
    ) {
        SelectValue(types, type) {
            type = it
        }
        EditStatisticBasedValue(others, baseValue, "Base Value") {
            baseValue = it
        }
        EditStatisticCost("Cost", cost) {
            cost = it
        }
        EditUnitOfMeasurement(unit) {
            unit = it
        }
    }
}