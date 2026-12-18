package at.orchaldir.ofws.ui.utils.table

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ExperimentalGridApi
import androidx.compose.foundation.layout.Grid
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalGridApi::class)
@Composable
fun <T> TableNew(
    items: List<T>,
    columns: List<TableColumnNew<T>>,
    config: TableConfigNew = TableConfigNew(),
) {
    val totalWeight: Float = columns
        .map { it.weight }
        .sum()
    val border = Modifier.fillMaxSize().border(1.dp, config.borderColor)

    Grid(
        config = {
            columns.forEach {
                column(it.weight / totalWeight)
            }

            row(config.headerHeight)
            repeat(items.size) {
                row(config.rowHeight)
            }
        },
    ) {
        columns.forEach { column ->
            Text(column.name, fontWeight = FontWeight.Bold, modifier = border)
        }

        items.forEach { item ->
            columns.forEach { column ->
                Box(border) {
                    column.content(item)
                }
            }
        }
    }
}