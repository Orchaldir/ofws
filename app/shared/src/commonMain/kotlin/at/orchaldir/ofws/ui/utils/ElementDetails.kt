package at.orchaldir.ofws.ui.utils

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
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
    content: @Composable () -> Unit = { },
) {
    val scope = rememberCoroutineScope()
    val usage = element.getUsage(state.elements())

    SpacedColumn(
        Modifier
            .padding(20.dp)
            .verticalScroll(rememberScrollState()),
        Alignment.Start,
    ) {
        Header1("${element.id().type()} ${element.name().text}")

        content()

        ShowUsageWithHeader(state, usage)

        SpacedRow {
            EditButton(true, { state.navigator.editElement(element.id()) })
            DeleteButton(state, usage) {
                scope.launch {
                    client.delete(element)
                    onDelete()
                }
            }
            BackButton(onBack)
        }
    }
}