package at.orchaldir.ofws.ui.rpg

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.rpg.statistic.StatisticDataType
import at.orchaldir.ofws.network.StatisticClient
import at.orchaldir.ofws.ui.utils.DisplayUnitOfMeasurement
import at.orchaldir.ofws.utils.ElementScreen
import at.orchaldir.ofws.utils.SelectValue
import com.mamon.tablekmp.model.TableColumn
import io.ktor.client.*

@Composable
fun StatisticScreen(
    client: HttpClient,
    onEdit: (Statistic) -> Unit,
) {
    val statisticClient = remember { StatisticClient(client) }
    var displayedType by remember { mutableStateOf(StatisticDataType.Attribute) }

    ElementScreen(
        statisticClient,
        onEdit,
        { statistics ->
            statistics.filter { it.data.getType() == displayedType }
        },
        {
            SelectValue(
                StatisticDataType.entries,
                displayedType,
            ) {
                displayedType = it
            }
        }
    ) { statistics ->

        listOf(
            TableColumn("Name") { Text(it.name.text) },
            TableColumn("Type") { Text(it.data.getType().name) },
            TableColumn("Cost") { DisplayStatisticCost(it.data.cost(), false) },
            TableColumn("Base Value") { DisplayStatisticBasedValue(statistics, it.data.baseValue()) },
            TableColumn("Unit") { DisplayUnitOfMeasurement(it.data.unit(), false) },
        )
    }
}