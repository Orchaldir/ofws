package at.orchaldir.ofws.utils

import androidx.compose.foundation.layout.Row
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import at.orchaldir.ofws.network.ElementClient
import com.hyperether.resources.pluralStringResource
import com.mamon.tablekmp.component.Table
import com.mamon.tablekmp.model.TableColors
import com.mamon.tablekmp.model.TableColumn
import kotlinx.coroutines.launch
import ofws.app.shared.generated.resources.Res
import ofws.app.shared.generated.resources.action

@Composable
fun <ID : Id, ELEMENT : Element<ID>> ElementScreen(
    client: ElementClient<ID, ELEMENT>,
    onEdit: (ELEMENT) -> Unit,
    getColumns: (List<ELEMENT>) -> List<TableColumn<ELEMENT>>
) {
    var elements by remember { mutableStateOf(emptyList<ELEMENT>()) }
    val scope = rememberCoroutineScope()
    val textActions = pluralStringResource(Res.plurals.action, 2)
    val actionsColumn = TableColumn<ELEMENT>(textActions) { statistic ->
        Row {
            EditIconButton {
                scope.launch {
                    onEdit(statistic)
                }
            }
            DeleteIconButton {
                scope.launch {
                    client.delete(statistic)
                    elements = client.getAll()
                }
            }
        }
    }
    val columnsWithActions = getColumns(elements) + actionsColumn

    LaunchedEffect(Unit) {
        elements = client.getAll()
    }

    SpacedColumn {
        FloatingActionButton(
            onClick = {
                scope.launch {
                    val id = client.create()
                    elements = client.getAll()
                }
            },
        ) {
            Icon(painter = rememberVectorPainter(Icons.Rounded.Add), "Add User")
        }

        Table(
            items = elements,
            columns = columnsWithActions,
            colors = TableColors(
                headerContainerColor = Color.Gray,
            ),
        )
    }
}