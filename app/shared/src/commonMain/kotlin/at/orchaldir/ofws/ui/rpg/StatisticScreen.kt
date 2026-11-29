package at.orchaldir.ofws.ui.rpg

import androidx.compose.foundation.layout.Row
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.tooling.preview.Preview
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.network.StatisticClient
import at.orchaldir.ofws.ui.utils.DisplayUnitOfMeasurement
import at.orchaldir.ofws.utils.DeleteIconButton
import at.orchaldir.ofws.utils.EditIconButton
import at.orchaldir.ofws.utils.SpacedColumn
import com.hyperether.resources.pluralStringResource
import com.mamon.tablekmp.component.Table
import com.mamon.tablekmp.model.TableColors
import com.mamon.tablekmp.model.TableColumn
import io.ktor.client.*
import kotlinx.coroutines.launch
import ofws.app.shared.generated.resources.Res
import ofws.app.shared.generated.resources.action
import ofws.app.shared.generated.resources.base_value
import ofws.app.shared.generated.resources.cost
import ofws.app.shared.generated.resources.name
import ofws.app.shared.generated.resources.type
import ofws.app.shared.generated.resources.unit_of_measurement

@Composable
fun StatisticScreen(
    client: HttpClient,
    onEdit: (Statistic) -> Unit,
) {
    val statisticClient = remember { StatisticClient(client) }
    var statistics by remember { mutableStateOf(emptyList<Statistic>()) }
    val scope = rememberCoroutineScope()
    val textActions = pluralStringResource(Res.plurals.action, 2)
    val textBaseValue = pluralStringResource(Res.plurals.base_value, 1)
    val textCost = pluralStringResource(Res.plurals.cost, 1)
    val textName = pluralStringResource(Res.plurals.name, 1)
    val textType = pluralStringResource(Res.plurals.type, 1)
    val textUnits = pluralStringResource(Res.plurals.unit_of_measurement, 1)
    val columns = listOf<TableColumn<Statistic>>(
        TableColumn(textName) { Text(it.name.text) },
        TableColumn(textType) { Text(it.data.getType().name) },
        TableColumn(textCost) { DisplayStatisticCost(it.data.cost(), false) },
        TableColumn(textBaseValue) { DisplayStatisticBasedValue(statistics, it.data.baseValue()) },
        TableColumn(textUnits) { DisplayUnitOfMeasurement(it.data.unit(), false) },
        TableColumn(textActions) { statistic ->
            Row {
                EditIconButton {
                    scope.launch {
                        onEdit(statistic)
                    }
                }
                DeleteIconButton {
                    scope.launch {
                        statisticClient.delete(statistic)
                        statistics = statisticClient.getAll()
                    }
                }
            }
        },
    )

    LaunchedEffect(Unit) {
        statistics = statisticClient.getAll()
    }

    SpacedColumn {
        FloatingActionButton(
            onClick = {
                scope.launch {
                    val id = statisticClient.create()
                    statistics = statisticClient.getAll()
                }
            },
        ) {
            Icon(painter = rememberVectorPainter(Icons.Rounded.Add), "Add User")
        }

        Table(
            items = statistics,
            columns = columns,
            colors = TableColors(
                headerContainerColor = Color.Gray,
            ),
        )
    }
}