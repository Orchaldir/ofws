package at.orchaldir.ofws.ui.model.rpg

import androidx.compose.runtime.*
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.network.StatisticClient
import at.orchaldir.ofws.network.StatisticTypeClient
import at.orchaldir.ofws.ui.utils.ElementDetails
import at.orchaldir.ofws.ui.utils.ElementLink
import at.orchaldir.ofws.ui.utils.FieldElementLinks
import at.orchaldir.ofws.ui.utils.FieldList
import io.ktor.client.*

@Composable
fun StatisticTypeDetails(
    client: HttpClient,
    type: StatisticType,
    onBack: () -> Unit,
    onDelete: () -> Unit,
    onEdit: () -> Unit,
    onStatisticDetails: (Statistic) -> Unit,
) {
    val statisticClient = remember { StatisticClient(client) }
    val typeClient = StatisticTypeClient(client)
    var statistics by remember { mutableStateOf(emptyList<Statistic>()) }
    var current by remember { mutableStateOf(type) }

    LaunchedEffect(Unit) {
        statistics = statisticClient.getAll()
    }

    ElementDetails(
        typeClient,
        current,
        onBack = onBack,
        onDelete = onDelete,
        onEdit = onEdit
    ) {
        FieldElementLinks(
            "Statistics",
            statistics.filter { it.type == current.id },
            onStatisticDetails,
        )
    }
}