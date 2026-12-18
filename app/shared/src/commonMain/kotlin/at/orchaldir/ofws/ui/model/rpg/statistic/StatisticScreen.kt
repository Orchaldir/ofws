package at.orchaldir.ofws.ui.model.rpg.statistic

import androidx.compose.runtime.*
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.model.rpg.statistic.StatisticTypeId
import at.orchaldir.ofws.model.utils.SortStatistic
import at.orchaldir.ofws.ui.model.utils.DisplayUnitOfMeasurement
import at.orchaldir.ofws.ui.utils.*
import at.orchaldir.ofws.utils.sort
import com.mamon.tablekmp.model.TableColumn

data class StatisticTableConfig(
    val sort: SortStatistic = SortStatistic.Name,
)

@Composable
fun StatisticScreen(
    state: GuiState,
) {
    FilteredElementScreen(
        state,
        state.clients.statistic,
        StatisticTableConfig(),
        { config, statistics ->
            statistics
                .sort(config.sort)
        },
        { config, updateConfig ->
            SelectValue(
                SortStatistic.entries,
                config.sort,
            ) {
                updateConfig(config.copy(sort = it))
            }
        }
    ) {
        listOf(
            nameColumn(),
            TableColumn("Type") {
                ElementLink(state, it.type, state.navigator::showDetails)
            },
            TableColumn("Cost") { DisplayStatisticCost(it.cost, false) },
            TableColumn("Base Value") { DisplayStatisticBasedValue(state, it.base) },
            TableColumn("Unit") { DisplayUnitOfMeasurement(it.unit, false) },
        )
    }
}