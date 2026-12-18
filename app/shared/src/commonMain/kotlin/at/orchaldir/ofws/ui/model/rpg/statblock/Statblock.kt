package at.orchaldir.ofws.ui.model.rpg.statblock

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.rpg.statblock.Statblock
import at.orchaldir.ofws.model.rpg.statistic.FixedStatisticCost
import at.orchaldir.ofws.model.rpg.statistic.GurpsSkillCost
import at.orchaldir.ofws.model.rpg.statistic.StatisticCost
import at.orchaldir.ofws.model.rpg.statistic.StatisticCostType.Fixed
import at.orchaldir.ofws.model.rpg.statistic.StatisticCostType.GurpsSkill
import at.orchaldir.ofws.model.rpg.statistic.StatisticCostType.Undefined
import at.orchaldir.ofws.model.rpg.statistic.StatisticCostType.entries
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.model.rpg.statistic.UndefinedStatisticCost
import at.orchaldir.ofws.selector.getStatisticsOfType
import at.orchaldir.ofws.ui.utils.SelectInt
import at.orchaldir.ofws.ui.utils.SelectValue
import at.orchaldir.ofws.ui.utils.ShowDetails
import at.orchaldir.ofws.ui.utils.SkipZero
import at.orchaldir.ofws.ui.utils.nameColumn
import at.orchaldir.ofws.ui.utils.skipZeroColumn
import at.orchaldir.ofws.utils.sort
import com.mamon.tablekmp.component.Table
import com.mamon.tablekmp.model.TableColors
import com.mamon.tablekmp.model.TableColumn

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

    if (sorted.isEmpty()) {
        return
    }

    Table(
        items = sorted,
        columns = listOf(
            nameColumn(),
            skipZeroColumn("Modifier") {
                statblock.statistics[it.id]
            },
        ),
        colors = TableColors(
            headerContainerColor = Color.Gray,
        ),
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
            val statistics = state.elements().getStatisticsOfType(statisticType)
            val sorted = statistics.sort()

            Table(
                items = sorted,
                columns = listOf(
                    nameColumn(),
                    TableColumn("Modifier") {
                        SelectInt(
                            statisticMap[it.id] ?: 0,
                            null,
                            -100,
                            +100,
                        ) { newValue ->
                            statisticMap += it.id to newValue
                            update()
                        }
                    },
                ),
                colors = TableColors(
                    headerContainerColor = Color.Gray,
                ),
            )
        }
    }
}
