package at.orchaldir.ofws.ui.model.rpg.statblock

import androidx.compose.runtime.*
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.rpg.statblock.Statblock
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.selector.getStatisticsOfType
import at.orchaldir.ofws.ui.utils.*
import at.orchaldir.ofws.ui.utils.table.GenericTableColumn
import at.orchaldir.ofws.ui.utils.table.IntTableColumn
import at.orchaldir.ofws.ui.utils.table.NameTableColumn
import at.orchaldir.ofws.ui.utils.table.StringTableColumn
import at.orchaldir.ofws.ui.utils.table.TableColumnNew
import at.orchaldir.ofws.ui.utils.table.TableNew
import at.orchaldir.ofws.utils.sort

// show

@Composable
fun ShowStatblock(
    state: GuiState,
    statblock: Statblock,
) {
    ShowDetails("Statblock") {
        state.elements().getStatisticTypeStorage().getAll().forEach { statisticType ->
            ShowStatistics(state, statblock, statisticType)
        }
    }
}

@Composable
private fun ShowStatistics(
    state: GuiState,
    statblock: Statblock,
    statisticType: StatisticType,
) {
    val statistics = state.elements().getStatisticsOfType(statisticType)
    val sorted = statistics.sort()

    TableNew(
        sorted,
        listOf(
            NameTableColumn(statisticType.name.text, state),
            IntTableColumn("Modifier") { statblock.statistics[it.id] },
        )
    )
}


// edit

@Composable
fun EditStatblock(
    state: GuiState,
    statblock: Statblock,
    onChange: (Statblock) -> Unit,
) {
    var statisticMap by remember { mutableStateOf(statblock.statistics) }
    val update: () -> Unit = {
        val newStatblock = Statblock(
            statisticMap.filter { it.value != 0 },
        )

        onChange(newStatblock)
    }

    ShowDetails("Statblock") {
        state.elements().getStatisticTypeStorage().getAll().forEach { statisticType ->
            EditStatistics(state, statisticMap, statisticType) { statistic, newValue ->
                statisticMap += statistic to newValue
                update()
            }
        }
    }
}

@Composable
private fun EditStatistics(
    state: GuiState,
    statisticMap: Map<StatisticId, Int>,
    statisticType: StatisticType,
    onChange: (StatisticId, Int) -> Unit,
) {
    val statistics = state.elements().getStatisticsOfType(statisticType)
    val sorted = statistics.sort()

    TableNew(
        sorted,
        listOf(
            NameTableColumn(statisticType.name.text, state),
            GenericTableColumn("Modifier") {
                SelectInt(
                    statisticMap[it.id] ?: 0,
                    null,
                    -100,
                    +100,
                ) { newValue ->
                    onChange(it.id, newValue)
                }
            },
        )
    )
}