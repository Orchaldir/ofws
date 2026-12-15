package at.orchaldir.ofws.ui.utils

import androidx.compose.material3.OutlinedButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.utils.ElementUsage
import at.orchaldir.ofws.utils.Id

@Composable
fun ShowUsageWithHeader(state: GuiState, usage: ElementUsage) {
    if (usage.isEmpty()) {
        return
    }

    Header2("Usage")

    ShowUsage(state, usage)
}

@Composable
fun ShowUsage(state: GuiState, usage: ElementUsage) = SpacedColumn(spacedBy = 20.dp) {
    usage.map.values.forEach { elements ->
        val first = elements.first()

        FieldList(
            (first.id() as Id).plural(),
            elements.toList(),
        ) {
            OutlinedButton(
                onClick = {
                    state.navigator.showElementDetails(it.id() as Id)
                },
            ) {
                ShowName(it)
            }
        }
    }
}