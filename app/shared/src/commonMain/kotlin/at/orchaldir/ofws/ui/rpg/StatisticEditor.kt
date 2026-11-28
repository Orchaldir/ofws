package at.orchaldir.ofws.ui.rpg

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.absoluteOffset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.network.StatisticClient
import at.orchaldir.ofws.utils.CancelButton
import at.orchaldir.ofws.utils.UpdateButton
import at.orchaldir.ofws.utils.SelectName
import at.orchaldir.ofws.utils.SpacedColumn
import at.orchaldir.ofws.utils.SpacedRow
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
    var name by remember { mutableStateOf(statistic.name) }
    var data by remember { mutableStateOf(statistic.data) }

    LaunchedEffect(statistic.id) {
        val statistics = statisticClient.getAllStatistics()

        others = statistics.filter { it.id != statistic.id }
    }

    SpacedColumn(
        Modifier
            .padding(20.dp)
            .verticalScroll(rememberScrollState()),
    ) {
        Text("Update ${name.text}", fontSize = 20.sp)

        SelectName(name) {
            name = it
        }

        EditStatisticData(others, data) {
            data = it
        }

        SpacedRow {
            UpdateButton {
                scope.launch {
                    val newStatistic = Statistic(
                        statistic.id,
                        name,
                        data,
                    )

                    statisticClient.updateStatistic(newStatistic)

                    onBack()
                }
            }
            CancelButton(onClick = onBack)
        }
    }
}