package at.orchaldir.ofws.ui.model.rpg.statistic

import androidx.compose.runtime.Composable
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.rpg.statistic.AbsoluteStatisticLimit
import at.orchaldir.ofws.selector.getStatisticsBasedOn
import at.orchaldir.ofws.ui.utils.SpacedColumn
import at.orchaldir.ofws.ui.utils.table.IntTableColumn
import at.orchaldir.ofws.ui.utils.table.Table
import at.orchaldir.ofws.ui.utils.table.TableColumn


@Composable
fun StatisticLookupOverview(
    state: GuiState,
) {
    val statistics = state.elements()
        .getStatisticStorage()
        .getAll()
        .sortedBy { it.name.text }

    SpacedColumn {
        statistics.forEach { statistic ->
            val dependents = state.elements().getStatisticsBasedOn(statistic.id)
                .sortedBy { it.name.text }

            if (dependents.isEmpty()) {
                return@forEach
            }

            val columns = mutableListOf<TableColumn<Int>>(
                IntTableColumn(statistic.name.text) {  it },
            )

            dependents.forEach { dependent ->
                columns.add(IntTableColumn(dependent.name.text) {  it })
            }

            val type = state.elements().getStatisticTypeStorage().getOrThrow(statistic.type)
            val values = when (val limit = statistic.getLimit(type)) {
                is AbsoluteStatisticLimit -> limit.range.toRange()
                else -> return@forEach
            }

            Table(values.toList(), columns)
        }
    }
}