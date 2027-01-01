package at.orchaldir.ofws.ui.model.rpg.statblock

import androidx.compose.runtime.*
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.rpg.statblock.Statblock
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.selector.getStatisticsOfType
import at.orchaldir.ofws.ui.utils.EditDetails
import at.orchaldir.ofws.ui.utils.SelectInt
import at.orchaldir.ofws.ui.utils.ShowDetails
import at.orchaldir.ofws.ui.utils.table.ElementNameTableColumn
import at.orchaldir.ofws.ui.utils.table.GenericTableColumn
import at.orchaldir.ofws.ui.utils.table.IntTableColumn
import at.orchaldir.ofws.ui.utils.table.Table

// show

@Composable
fun ShowStatblock(
    state: GuiState,
    statblock: Statblock,
) = ShowStatblock(
    state,
    Statblock(),
    statblock,
    statblock,
)

@Composable
fun ShowStatblock(
    state: GuiState,
    base: Statblock,
    update: Statblock,
    result: Statblock,
) = ShowDetails("Statblock") {
    state.elements().getStatisticTypeStorage().getAll().forEach { statisticType ->
        ShowStatistics(state, base, update, result, statisticType)
    }
}

@Composable
private fun ShowStatistics(
    state: GuiState,
    base: Statblock,
    update: Statblock,
    result: Statblock,
    statisticType: StatisticType,
) = Table(
    state.elements().getStatisticsOfType(statisticType),
    listOf(
        ElementNameTableColumn(state, statisticType.name.text),
        IntTableColumn("Base") { base.resolve(state.elements(), it) },
        IntTableColumn("Modifier") { update.statistics[it.id] },
        IntTableColumn("Result") { result.resolve(state.elements(), it) },
    ),
)


// edit

@Composable
fun EditStatblock(
    state: GuiState,
    statblock: Statblock,
    onChange: (Statblock) -> Unit,
) = EditStatblock(
    state,
    Statblock(),
    statblock,
    onChange,
)

@Composable
fun EditStatblock(
    state: GuiState,
    base: Statblock,
    update: Statblock,
    onChange: (Statblock) -> Unit,
) {
    var statisticMap by remember { mutableStateOf(update.statistics) }
    val update: () -> Unit = {
        val newStatblock = Statblock(
            statisticMap.filter { it.value != 0 },
        )

        onChange(newStatblock)
    }
    val currentUpdate = Statblock(statisticMap)

    EditDetails("Statblock") {
        state.elements().getStatisticTypeStorage().getAll().forEach { statisticType ->

            EditStatistics(
                state,
                base,
                currentUpdate,
                currentUpdate.applyTo(base),
                statisticType,
            ) { statistic, newValue ->
                statisticMap += statistic to newValue
                update()
            }
        }
    }
}

@Composable
private fun EditStatistics(
    state: GuiState,
    base: Statblock,
    update: Statblock,
    result: Statblock,
    statisticType: StatisticType,
    onChange: (StatisticId, Int) -> Unit,
) = Table(
    state.elements().getStatisticsOfType(statisticType),
    listOf(
        ElementNameTableColumn(state, statisticType.name.text),
        IntTableColumn("Base") { base.resolve(state.elements(), it) },
        GenericTableColumn("Modifier") { statistic ->
            val baseValue = base.resolve(state.elements(), statistic) ?: 0
            val limit = statistic.getLimit(statisticType)
            val range = limit.getRelativeRange(baseValue, 100)

            SelectInt(
                update.statistics[statistic.id] ?: 0,
                null,
                range,
            ) { newValue ->
                onChange(statistic.id, newValue)
            }
        },
        IntTableColumn("Result") { result.resolve(state.elements(), it) },
    ),
)