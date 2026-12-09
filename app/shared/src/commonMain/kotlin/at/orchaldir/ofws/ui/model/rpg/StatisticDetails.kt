package at.orchaldir.ofws.ui.model.rpg

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.network.StatisticClient
import at.orchaldir.ofws.network.StatisticTypeClient
import at.orchaldir.ofws.ui.model.utils.DisplayUnitOfMeasurement
import at.orchaldir.ofws.ui.utils.ElementDetails
import at.orchaldir.ofws.ui.utils.ElementLink
import at.orchaldir.ofws.ui.utils.Field
import io.ktor.client.*

@Composable
fun StatisticDetails(
    client: HttpClient,
    statistic: Statistic,
    onBack: () -> Unit,
    onDelete: () -> Unit,
    onEdit: () -> Unit,
    onTypeDetails: (StatisticType) -> Unit,
) {
    val statisticClient = StatisticClient(client)
    val typeClient = StatisticTypeClient(client)
    var current by remember { mutableStateOf(statistic) }
    var statistics by remember { mutableStateOf(emptyList<Statistic>()) }
    var types by remember { mutableStateOf(emptyList<StatisticType>()) }

    LaunchedEffect(statistic.id) {
        statistics = statisticClient.getAll()
        types = typeClient.getAll()
    }

    ElementDetails(
        statisticClient,
        current,
        onBack = onBack,
        onDelete = onDelete,
        onEdit = onEdit
    ) {
        Field("Type") {
            ElementLink(types, statistic.type, onTypeDetails)
        }
        Field("Base Value") {
            DisplayStatisticBasedValue(statistics, statistic.base)
        }
        Field("Cost") {
            DisplayStatisticCost(statistic.cost)
        }
        Field("Cost") {
            DisplayUnitOfMeasurement(statistic.unit)
        }
    }
}