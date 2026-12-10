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
import at.orchaldir.ofws.network.StatisticClient
import at.orchaldir.ofws.network.StatisticTypeClient
import at.orchaldir.ofws.ui.utils.ElementScreen
import at.orchaldir.ofws.ui.utils.ShowInt
import at.orchaldir.ofws.ui.utils.ShowName
import com.mamon.tablekmp.model.TableColumn
import io.ktor.client.*

@Composable
fun StatisticTypeScreen(
    client: HttpClient,
    onDetails: (StatisticType) -> Unit,
    onEdit: (StatisticType) -> Unit,
) {
    val statisticClient = remember { StatisticClient(client) }
    val typeClient = remember { StatisticTypeClient(client) }
    var statistics by remember { mutableStateOf(emptyList<Statistic>()) }

    LaunchedEffect(Unit) {
        statistics = statisticClient.getAll()
    }

    ElementScreen(
        typeClient,
        onDetails,
        onEdit,
    ) {
        listOf(
            TableColumn("Name") { ShowName(it.name) },
            TableColumn("Statistics") {
                ShowInt(statistics.count { statistic -> statistic.type == it.id })
            },
        )
    }
}