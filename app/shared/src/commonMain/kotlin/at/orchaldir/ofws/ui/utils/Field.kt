package at.orchaldir.ofws.ui.utils

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import at.orchaldir.ofws.utils.Element
import at.orchaldir.ofws.utils.Id

@Composable
fun Field(
    label: String,
    content: @Composable () -> Unit,
) = SpacedRow {
    Text("$label:", fontWeight = FontWeight.Bold)
    content()
}

@Composable
fun <T> FieldList(
    label: String,
    list: List<T>,
    content: @Composable (T) -> Unit,
) = SpacedColumn {
    Text("$label:", fontWeight = FontWeight.Bold)

    list.forEach {
        content(it)
    }
}

@Composable
fun <ID : Id, ELEMENT : Element<ID>> FieldElementLinks(
    label: String,
    elements: List<ELEMENT>,
    onClick: (ELEMENT) -> Unit,
) = FieldList(label, elements) {
    ElementLink(it, onClick)
}
