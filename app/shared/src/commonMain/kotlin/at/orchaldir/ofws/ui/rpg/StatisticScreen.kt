package at.orchaldir.ofws.ui.rpg

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.network.StatisticClient
import at.orchaldir.ofws.ui.utils.DisplayUnitOfMeasurement
import at.orchaldir.ofws.utils.ElementScreen
import com.hyperether.resources.pluralStringResource
import com.mamon.tablekmp.model.TableColumn
import io.ktor.client.*
import ofws.app.shared.generated.resources.*

@Composable
fun StatisticScreen(
    client: HttpClient,
    onEdit: (Statistic) -> Unit,
) {
    val statisticClient = remember { StatisticClient(client) }
    val textBaseValue = pluralStringResource(Res.plurals.base_value, 1)
    val textCost = pluralStringResource(Res.plurals.cost, 1)
    val textName = pluralStringResource(Res.plurals.name, 1)
    val textType = pluralStringResource(Res.plurals.type, 1)
    val textUnits = pluralStringResource(Res.plurals.unit_of_measurement, 1)

    ElementScreen(
        statisticClient,
        onEdit,
    ) { statistics ->

        listOf(
            TableColumn(textName) { Text(it.name.text) },
            TableColumn(textType) { Text(it.data.getType().name) },
            TableColumn(textCost) { DisplayStatisticCost(it.data.cost(), false) },
            TableColumn(textBaseValue) { DisplayStatisticBasedValue(statistics, it.data.baseValue()) },
            TableColumn(textUnits) { DisplayUnitOfMeasurement(it.data.unit(), false) },
        )
    }
}