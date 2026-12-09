package at.orchaldir.ofws.ui.model.rpg

import androidx.compose.runtime.*
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.network.StatisticTypeClient
import at.orchaldir.ofws.ui.utils.ElementDetails
import io.ktor.client.*

@Composable
fun StatisticTypeDetails(
    client: HttpClient,
    type: StatisticType,
    onBack: () -> Unit,
    onDelete: () -> Unit,
    onEdit: () -> Unit,
) {
    val typeClient = StatisticTypeClient(client)
    var current by remember { mutableStateOf(type) }

    ElementDetails(
        typeClient,
        current,
        onBack = onBack,
        onDelete = onDelete,
        onEdit = onEdit
    )
}