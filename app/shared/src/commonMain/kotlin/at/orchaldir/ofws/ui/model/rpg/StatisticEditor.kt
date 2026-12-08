package at.orchaldir.ofws.ui.model.rpg

import androidx.compose.runtime.*
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.network.StatisticClient
import at.orchaldir.ofws.network.StatisticTypeClient
import at.orchaldir.ofws.ui.utils.ElementEditor
import at.orchaldir.ofws.ui.utils.SelectValue
import io.ktor.client.*
import kotlinx.coroutines.launch

@Composable
fun StatisticEditor(
    client: HttpClient,
    statistic: Statistic,
    onBack: () -> Unit,
) {
    val statisticClient = StatisticClient(client)
    val typeClient = StatisticTypeClient(client)
    val scope = rememberCoroutineScope()
    var others by remember { mutableStateOf(emptyList<Statistic>()) }
    var types by remember { mutableStateOf(emptyList<StatisticType>()) }
    var type by remember { mutableStateOf(statistic.type) }
    var data by remember { mutableStateOf(statistic.data) }

    LaunchedEffect(statistic.id) {
        val statistics = statisticClient.getAll()

        others = statistics.filter { it.id != statistic.id }
        types = typeClient.getAll()
    }

    ElementEditor(
        statistic,
        { name ->
            scope.launch {
                val newStatistic = Statistic(
                    statistic.id,
                    type,
                    name,
                    data,
                )

                statisticClient.update(newStatistic)

                onBack()
            }
        },
        onBack,
    ) {
        SelectValue(types, type) {
            type = it
        }
        EditStatisticData(others, data) {
            data = it
        }
    }
}