package at.orchaldir.ofws.ui.model.rpg.statistic

import androidx.compose.runtime.Composable
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.ui.model.utils.DisplayUnitOfMeasurement
import at.orchaldir.ofws.ui.utils.ElementScreen
import at.orchaldir.ofws.ui.utils.table.GenericTableColumn
import at.orchaldir.ofws.ui.utils.table.LinkTableColumn
import at.orchaldir.ofws.ui.utils.table.ElementNameTableColumn


@Composable
fun StatisticScreen(
    state: GuiState,
) {
    ElementScreen(
        state,
        state.clients.statistic,
    ) {
        listOf(
            ElementNameTableColumn(state),
            LinkTableColumn("Type", state) { it.type },
            GenericTableColumn("Cost") {
                DisplayStatisticCost(it.cost, false)
            },
            GenericTableColumn("Base Value") {
                DisplayStatisticBasedValue(state, it.base)
            },
            GenericTableColumn("Unit") {
                DisplayUnitOfMeasurement(it.unit, false)
            },
            GenericTableColumn("Limit") {
                DisplayStatisticLimit(it.limit, false)
            },
        )
    }
}