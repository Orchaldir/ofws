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
import com.mamon.tablekmp.component.Table
import com.mamon.tablekmp.model.TableColors
import com.mamon.tablekmp.model.TableColumn
import kotlinx.coroutines.launch

@Composable
fun <ID : Id, ELEMENT : Element<ID>> ElementScreen(
    client: ElementClient<ID, ELEMENT>,
    onEdit: (ELEMENT) -> Unit,
    filter: (List<ELEMENT>) -> List<ELEMENT> = { it },
    filterUI: @Composable () -> Unit = { },
    getColumns: (List<ELEMENT>) -> List<TableColumn<ELEMENT>>,
) {
    val currentFilter by rememberUpdatedState(filter)
    var elements by remember { mutableStateOf(emptyList<ELEMENT>()) }
    var filteredElements by remember { mutableStateOf(emptyList<ELEMENT>()) }
    val scope = rememberCoroutineScope()
    val update: suspend () -> Unit  by rememberUpdatedState({
        elements = client.getAll()
        filteredElements = currentFilter(elements)
    })
    val actionsColumn = TableColumn<ELEMENT>("Actions") { statistic ->
        Row {
            EditIconButton {
                scope.launch {
                    onEdit(statistic)
                }
            }
            DeleteIconButton {
                scope.launch {
                    client.delete(statistic)
                    update()
                }
            }
        }
    }
    val columnsWithActions = getColumns(elements) + actionsColumn

    LaunchedEffect(currentFilter) {
        update()
    }

    SpacedColumn {
        FloatingActionButton(
            onClick = {
                scope.launch {
                    client.create()
                    update()
                }
            },
        ) {
            Icon(painter = rememberVectorPainter(Icons.Rounded.Add), "Add User")
        }

        filterUI()

        Table(
            items = filteredElements,
            columns = columnsWithActions,
            colors = TableColors(
                headerContainerColor = Color.Gray,
            ),
        )
    }
}