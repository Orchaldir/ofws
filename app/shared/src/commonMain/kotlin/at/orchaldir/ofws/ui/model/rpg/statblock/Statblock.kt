package at.orchaldir.ofws.ui.model.rpg.statblock

import androidx.compose.foundation.layout.ExperimentalGridApi
import androidx.compose.foundation.layout.Grid
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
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
import at.orchaldir.ofws.ui.utils.FieldElementLinks
import at.orchaldir.ofws.ui.utils.FieldList
import at.orchaldir.ofws.ui.utils.SelectInt
import at.orchaldir.ofws.ui.utils.SelectValue
import at.orchaldir.ofws.ui.utils.ShowDetails
import at.orchaldir.ofws.ui.utils.ShowName
import at.orchaldir.ofws.ui.utils.SkipZero
import at.orchaldir.ofws.ui.utils.nameColumn
import at.orchaldir.ofws.ui.utils.skipZeroColumn
import at.orchaldir.ofws.utils.sort
import com.mamon.tablekmp.component.Table
import com.mamon.tablekmp.model.TableColors
import com.mamon.tablekmp.model.TableColumn
import kotlin.collections.plus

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

@OptIn(ExperimentalGridApi::class)
@Composable
private fun ShowStatistics(
    state: GuiState,
    statblock: Statblock,
    statisticType: StatisticType,
) {
    val statistics = state.elements().getStatisticsOfType(statisticType)
    val sorted = statistics.sort()

    Grid(
        config = {
            repeat(2) {
                column(100.dp)
            }
            repeat(3) {
                row(100.dp)
            }
        }
    ) {
        Text("1")
        Text("2")
        Text("3")
        Text("4")
        Text("5")
        Text("6")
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

    ShowName(statisticType)

    FieldElementLinks( "List", sorted) {}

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
                    onChange(it.id, newValue)
                }
            },
        ),
        colors = TableColors(
            headerContainerColor = Color.Gray,
        ),
    )
}