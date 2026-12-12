package at.orchaldir.ofws.ui.utils

import androidx.compose.foundation.layout.Row
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.network.ElementClient
import at.orchaldir.ofws.utils.Element
import at.orchaldir.ofws.utils.Id
import com.mamon.tablekmp.component.Table
import com.mamon.tablekmp.model.TableColors
import com.mamon.tablekmp.model.TableColumn
import kotlinx.coroutines.launch

@Composable
fun <ID : Id, ELEMENT : Element<ID>> ElementScreen(
    state: GuiState,
    client: ElementClient<ID, ELEMENT>,
    onClick: (ID) -> Unit,
    onEdit: (ID) -> Unit,
    getColumns: (List<ELEMENT>) -> List<TableColumn<ELEMENT>>,
) = FilteredElementScreen(
    state,
    client,
    onClick,
    onEdit,
    0,
    { _, elements -> elements },
    { _, _ -> },
    getColumns,
)

@Composable
fun <ID : Id, ELEMENT : Element<ID>, FC> FilteredElementScreen(
    state: GuiState,
    client: ElementClient<ID, ELEMENT>,
    onClick: (ID) -> Unit,
    onEdit: (ID) -> Unit,
    filterConfig: FC,
    filter: (FC, List<ELEMENT>) -> List<ELEMENT>,
    filterUI: @Composable (FC, (FC) -> Unit) -> Unit,
    getColumns: (List<ELEMENT>) -> List<TableColumn<ELEMENT>>,
) {
    var currentFilterConfig by remember { mutableStateOf(filterConfig) }
    var elements by remember { mutableStateOf(emptyList<ELEMENT>()) }
    var filteredElements by remember { mutableStateOf(emptyList<ELEMENT>()) }
    val scope = rememberCoroutineScope()
    val update: suspend () -> Unit = {
        elements = client.getAll()
        filteredElements = filter(currentFilterConfig, elements)
    }
    val actionsColumn = TableColumn<ELEMENT>("Actions") { element ->
        Row {
            EditIconButton {
                scope.launch {
                    onEdit(element.id())
                }
            }
            DeleteIconButton(state, element) {
                scope.launch {
                    client.delete(element)
                    state.update(element)
                    update()
                }
            }
        }
    }
    val columnsWithActions = getColumns(elements) + actionsColumn

    LaunchedEffect(Unit) {
        update()
    }

    SpacedColumn {
        FloatingActionButton(
            onClick = {
                scope.launch {
                    val id = client.create()
                    state.update(id)
                    update()
                }
            },
        ) {
            Icon(painter = rememberVectorPainter(Icons.Rounded.Add), "Add User")
        }

        filterUI(currentFilterConfig) {
            scope.launch {
                currentFilterConfig = it
                update()
            }
        }

        Table(
            items = filteredElements,
            columns = columnsWithActions,
            colors = TableColors(
                headerContainerColor = Color.Gray,
            ),
            onItemClicked = { onClick(it.id()) },
        )
    }
}