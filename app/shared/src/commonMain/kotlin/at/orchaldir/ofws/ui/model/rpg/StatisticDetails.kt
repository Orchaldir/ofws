package at.orchaldir.ofws.ui.model.rpg

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.network.StatisticClient
import at.orchaldir.ofws.ui.utils.ElementDetails
import io.ktor.client.*

@Composable
fun StatisticDetails(
    client: HttpClient,
    statistic: Statistic,
    onBack: () -> Unit,
    onDelete: () -> Unit,
    onEdit: () -> Unit,
) {
    val statisticClient = StatisticClient(client)
    var current by remember { mutableStateOf(statistic) }

    ElementDetails(
        statisticClient,
        current,
        onBack = onBack,
        onDelete = onDelete,
        onEdit = onEdit
    ) {

    }
}