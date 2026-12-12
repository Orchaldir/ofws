package at.orchaldir.ofws.ui.utils

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.network.ElementClient
import at.orchaldir.ofws.utils.Element
import at.orchaldir.ofws.utils.Id
import kotlinx.coroutines.launch

@Composable
fun <ID : Id, ELEMENT : Element<ID>> ElementDetails(
    state: GuiState,
    client: ElementClient<ID, ELEMENT>,
    element: ELEMENT,
    onBack: () -> Unit,
    onDelete: () -> Unit,
    onEdit: () -> Unit,
    content: @Composable () -> Unit = { },
) {
    val scope = rememberCoroutineScope()

    SpacedColumn(
        Modifier
            .padding(20.dp)
            .verticalScroll(rememberScrollState()),
    ) {
        Text("${element.id().type()} ${element.name().text}", fontSize = 20.sp)

        content()

        SpacedRow {
            EditButton(true, onEdit)
            DeleteButton(state, element) {
                scope.launch {
                    client.delete(element)
                    onDelete()
                }
            }
            BackButton(onBack)
        }
    }
}