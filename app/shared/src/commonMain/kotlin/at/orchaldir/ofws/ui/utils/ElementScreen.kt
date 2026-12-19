package at.orchaldir.ofws.ui.utils

import androidx.compose.foundation.layout.Row
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.network.ElementClient
import at.orchaldir.ofws.ui.utils.table.GenericTableColumn
import at.orchaldir.ofws.ui.utils.table.TableColumnNew
import at.orchaldir.ofws.ui.utils.table.TableNew
import at.orchaldir.ofws.utils.Element
import at.orchaldir.ofws.utils.Id
import kotlinx.coroutines.launch

@Composable
fun <ID : Id, ELEMENT : Element<ID>> ElementScreen(
    state: GuiState,
    client: ElementClient<ID, ELEMENT>,
    getColumns: (List<ELEMENT>) -> List<TableColumnNew<ELEMENT>>,
) {
    var elements by remember { mutableStateOf(emptyList<ELEMENT>()) }
    val scope = rememberCoroutineScope()
    val update: suspend () -> Unit = {
        elements = client.getAll()
    }
    val actionsColumn = GenericTableColumn<ELEMENT>("Actions") { element ->
        Row {
            EditIconButton {
                scope.launch {
                    state.navigator.editElement(element.id())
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

        TableNew(
            elements,
            columnsWithActions,
        )
    }
}