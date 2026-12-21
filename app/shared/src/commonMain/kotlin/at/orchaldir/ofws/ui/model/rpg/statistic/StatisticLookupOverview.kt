package at.orchaldir.ofws.ui.model.rpg.statistic

import androidx.compose.runtime.Composable
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.rpg.statblock.Statblock
import at.orchaldir.ofws.model.rpg.statistic.AbsoluteStatisticLimit
import at.orchaldir.ofws.selector.getStatisticsBasedOn
import at.orchaldir.ofws.ui.utils.SpacedColumn
import at.orchaldir.ofws.ui.utils.SpacedLazyColumn
import at.orchaldir.ofws.ui.utils.SpacedMainColumn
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

    SpacedMainColumn {
        statistics.forEach { statistic ->
            val dependents = state.elements().getStatisticsBasedOn(statistic.id)
                .sortedBy { it.name.text }

            if (dependents.isEmpty()) {
                return@forEach
            }

            val columns = mutableListOf<TableColumn<Int>>(
                IntTableColumn(statistic.name.text) {  it },
            )
            val baseValue = Statblock().resolve(state.elements(), statistic) ?: 0

            dependents.forEach { dependent ->
                val column = IntTableColumn<Int>(dependent.name.text) {
                    Statblock(statistic.id, it - baseValue).resolve(state.elements(), dependent)
                }
                columns.add(column)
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