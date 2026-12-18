package at.orchaldir.ofws.ui.utils

import androidx.compose.foundation.layout.ExperimentalGridApi
import androidx.compose.foundation.layout.Grid
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalGridApi::class)
@Composable
fun <T> TableNew(
    items: List<T>,
    columns: List<TableColumnNew<T>>,
) {
    val totalWeight: Float = columns
        .map { it.weight }
        .sum()

    Grid(
        config = {
            columns.forEach {
                column(it.weight / totalWeight)
            }
            repeat(items.size + 1) {
                row(100.dp)
            }
        }
    ) {
        columns.forEach { column ->
            Text(column.name)
        }

        items.forEach { item ->
            columns.forEach { column ->
                column.content(item)
            }
        }
    }
}