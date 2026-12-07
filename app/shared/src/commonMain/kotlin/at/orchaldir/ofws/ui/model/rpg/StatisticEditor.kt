package at.orchaldir.ofws.ui.model.rpg

import androidx.compose.runtime.*
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.network.StatisticClient
import at.orchaldir.ofws.ui.utils.ElementEditor
import io.ktor.client.*
import kotlinx.coroutines.launch

@Composable
fun StatisticEditor(
    client: HttpClient,
    statistic: Statistic,
    onBack: () -> Unit,
) {
    val statisticClient = StatisticClient(client)
    val scope = rememberCoroutineScope()
    var others by remember { mutableStateOf(emptyList<Statistic>()) }
    var data by remember { mutableStateOf(statistic.data) }

    LaunchedEffect(statistic.id) {
        val statistics = statisticClient.getAll()

        others = statistics.filter { it.id != statistic.id }
    }

    ElementEditor(
        statistic,
        { name ->
            scope.launch {
                val newStatistic = Statistic(
                    statistic.id,
                    name,
                    data,
                )

                statisticClient.update(newStatistic)

                onBack()
            }
        },
        onBack,
    ) {
        EditStatisticData(others, data) {
            data = it
        }
    }
}