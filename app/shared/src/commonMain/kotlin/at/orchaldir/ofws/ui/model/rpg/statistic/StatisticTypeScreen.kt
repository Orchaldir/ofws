package at.orchaldir.ofws.ui.model.rpg.statistic

import androidx.compose.runtime.*
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.ui.utils.ElementScreen
import at.orchaldir.ofws.ui.utils.table.ElementNameTableColumn
import at.orchaldir.ofws.ui.utils.table.GenericTableColumn
import at.orchaldir.ofws.ui.utils.table.IntTableColumn

@Composable
fun StatisticTypeScreen(
    state: GuiState,
) {
    var statistics by remember { mutableStateOf(emptyList<Statistic>()) }

    LaunchedEffect(Unit) {
        statistics = state.elements().getStatisticStorage().getList()
    }

    ElementScreen(
        state,
        state.clients.statisticType,
    ) {
        listOf(
            ElementNameTableColumn(state),
            IntTableColumn("Statistics") {
                statistics.count { statistic -> statistic.type == it.id }
            },
            GenericTableColumn("Limit") {
                DisplayStatisticLimit(it.limit, false)
            },
        )
    }
}