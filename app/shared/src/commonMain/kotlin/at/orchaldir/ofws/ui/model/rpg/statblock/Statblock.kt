package at.orchaldir.ofws.ui.model.rpg.statblock

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.rpg.statblock.Statblock
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.selector.getStatisticsOfType
import at.orchaldir.ofws.ui.utils.ShowDetails
import at.orchaldir.ofws.ui.utils.nameColumn
import at.orchaldir.ofws.ui.utils.skipZeroColumn
import at.orchaldir.ofws.utils.sort
import com.mamon.tablekmp.component.Table
import com.mamon.tablekmp.model.TableColors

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
