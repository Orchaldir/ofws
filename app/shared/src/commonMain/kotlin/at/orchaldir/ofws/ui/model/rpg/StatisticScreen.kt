package at.orchaldir.ofws.ui.model.rpg

import androidx.compose.runtime.*
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.model.rpg.statistic.StatisticTypeId
import at.orchaldir.ofws.model.utils.SortStatistic
import at.orchaldir.ofws.ui.model.utils.DisplayUnitOfMeasurement
import at.orchaldir.ofws.ui.utils.*
import at.orchaldir.ofws.utils.sort
import com.mamon.tablekmp.model.TableColumn

data class StatisticTableConfig(
    val displayedTypes: Set<StatisticTypeId>,
    val sort: SortStatistic = SortStatistic.Name,
)

@Composable
fun StatisticScreen(
    state: GuiState,
    onEdit: (StatisticId) -> Unit,
) {
    var types by remember { mutableStateOf(emptyList<StatisticType>()) }

    LaunchedEffect(Unit) {
        types = state.elements().getStatisticTypeStorage().getList()
    }

    FilteredElementScreen(
        state,
        state.clients.statistic,
        state.navigator::showDetails,
        onEdit,
        StatisticTableConfig(types.map { it.id }.toSet()),
        { config, statistics ->
            statistics
                .filter { s ->
                    config.displayedTypes.any { s.type == it }
                }
                .sort(config.sort)
        },
        { config, updateConfig ->
            SelectValues(
                types,
                config.displayedTypes,
            ) {
                updateConfig(config.copy(displayedTypes = it))
            }
            SelectValue(
                SortStatistic.entries,
                config.sort,
            ) {
                updateConfig(config.copy(sort = it))
            }
        }
    ) {
        listOf(
            TableColumn("Name") { ShowName(it) },
            TableColumn("Type") {
                ElementLink(types, it.type, state.navigator::showDetails)
            },
            TableColumn("Cost") { DisplayStatisticCost(it.cost, false) },
            TableColumn("Base Value") { DisplayStatisticBasedValue(state, it.base) },
            TableColumn("Unit") { DisplayUnitOfMeasurement(it.unit, false) },
        )
    }
}