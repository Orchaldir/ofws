package at.orchaldir.ofws.ui.model.rpg

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.model.rpg.statistic.StatisticTypeId
import at.orchaldir.ofws.model.utils.SortStatistic
import at.orchaldir.ofws.network.StatisticClient
import at.orchaldir.ofws.network.StatisticTypeClient
import at.orchaldir.ofws.ui.model.utils.DisplayUnitOfMeasurement
import at.orchaldir.ofws.ui.utils.ElementLink
import at.orchaldir.ofws.ui.utils.FilteredElementScreen
import at.orchaldir.ofws.ui.utils.SelectValue
import at.orchaldir.ofws.ui.utils.SelectValues
import at.orchaldir.ofws.ui.utils.ShowName
import at.orchaldir.ofws.utils.sort
import com.mamon.tablekmp.model.TableColumn
import io.ktor.client.*

data class StatisticTableConfig(
    val displayedTypes: Set<StatisticTypeId>,
    val sort: SortStatistic = SortStatistic.Name,
)

@Composable
fun StatisticScreen(
    client: HttpClient,
    onDetails: (Statistic) -> Unit,
    onEdit: (Statistic) -> Unit,
    onTypeDetails: (StatisticType) -> Unit,
) {
    val statisticClient = remember { StatisticClient(client) }
    val typeClient = remember { StatisticTypeClient(client) }
    var types by remember { mutableStateOf(emptyList<StatisticType>()) }

    LaunchedEffect(Unit) {
        types = typeClient.getAll()
    }

    FilteredElementScreen(
        statisticClient,
        onDetails,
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
    ) { statistics ->

        listOf(
            TableColumn("Name") { ShowName(it.name) },
            TableColumn("Type") { ElementLink(types, it.type, onTypeDetails) },
            TableColumn("Cost") { DisplayStatisticCost(it.cost, false) },
            TableColumn("Base Value") { DisplayStatisticBasedValue(statistics, it.base) },
            TableColumn("Unit") { DisplayUnitOfMeasurement(it.unit, false) },
        )
    }
}