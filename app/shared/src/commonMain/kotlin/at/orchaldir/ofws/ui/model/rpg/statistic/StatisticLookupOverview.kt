package at.orchaldir.ofws.ui.model.rpg.statistic

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.rpg.statistic.AbsoluteStatisticLimit
import at.orchaldir.ofws.model.rpg.statistic.RelativeStatisticLimit
import at.orchaldir.ofws.model.rpg.statistic.UndefinedStatisticLimit
import at.orchaldir.ofws.model.rpg.statistic.UnmodifiableStatistic
import at.orchaldir.ofws.selector.getStatisticsBasedOn
import at.orchaldir.ofws.ui.model.utils.DisplayUnitOfMeasurement
import at.orchaldir.ofws.ui.utils.AddIconButton
import at.orchaldir.ofws.ui.utils.DeleteIconButton
import at.orchaldir.ofws.ui.utils.ElementScreen
import at.orchaldir.ofws.ui.utils.SelectInt
import at.orchaldir.ofws.ui.utils.SpacedRow
import at.orchaldir.ofws.ui.utils.table.GenericTableColumn
import at.orchaldir.ofws.ui.utils.table.IntTableColumn
import at.orchaldir.ofws.ui.utils.table.LinkTableColumn
import at.orchaldir.ofws.ui.utils.table.NameTableColumn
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