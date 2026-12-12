package at.orchaldir.ofws.ui.utils

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.utils.name.Name
import at.orchaldir.ofws.network.ElementClient
import at.orchaldir.ofws.utils.Element
import at.orchaldir.ofws.utils.Id
import kotlinx.coroutines.launch

@Composable
fun <ID : Id, ELEMENT : Element<ID>> ElementEditor(
    state: GuiState,
    client: ElementClient<ID, ELEMENT>,
    element: ELEMENT,
    update: (Name) -> ELEMENT,
    onUpdate: (ELEMENT) -> Unit,
    onCancel: () -> Unit,
    content: @Composable () -> Unit = { },
) {
    val scope = rememberCoroutineScope()
    var name by remember { mutableStateOf(element.name()) }

    SpacedColumn(
        Modifier
            .padding(20.dp)
            .verticalScroll(rememberScrollState()),
        Alignment.Start,
    ) {
        Text("Edit ${name.text}", fontSize = 20.sp)

        SelectName(name) {
            name = it
        }

        content()

        SpacedRow {
            UpdateButton {
                val newElement = update(name)

                scope.launch {
                    client.update(newElement)
                    state.update(newElement)
                }

                onUpdate(newElement)
            }
            CancelButton(onClick = onCancel)
        }
    }
}