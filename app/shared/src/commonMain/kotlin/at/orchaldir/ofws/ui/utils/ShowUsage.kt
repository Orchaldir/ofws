package at.orchaldir.ofws.ui.utils

import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import at.orchaldir.ofws.utils.ElementUsage
import at.orchaldir.ofws.utils.Id

@Composable
fun ShowUsageWithHeader(usage: ElementUsage) {
    if (usage.isEmpty()) {
        return
    }

    Header2("Usage")

    ShowUsage(usage)
}

@Composable
fun ShowUsage(usage: ElementUsage) = SpacedColumn(spacedBy = 20.dp) {
    usage.map.values.forEach { elements ->
        val first = elements.first()

        FieldList(
            (first.id() as Id).plural(),
            elements.toList(),
        ) {
            ShowName(it)
        }
    }
}