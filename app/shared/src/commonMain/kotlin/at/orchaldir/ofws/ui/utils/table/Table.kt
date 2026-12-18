package at.orchaldir.ofws.ui.utils.table

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ExperimentalGridApi
import androidx.compose.foundation.layout.Grid
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment.Companion.CenterStart
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight

@OptIn(ExperimentalGridApi::class)
@Composable
fun <T> TableNew(
    items: List<T>,
    columns: List<TableColumnNew<T>>,
    config: TableConfigNew = TableConfigNew(),
) {
    val totalWeight: Float = columns
        .map { it.weight() }
        .sum()
    val header = Modifier
        .fillMaxSize()
        .background(config.headerBackground)
        .border(config.borderWidth, config.borderColor)
        .padding(start = config.paddingFront)
    val body = Modifier
        .fillMaxSize()
        .border(config.borderWidth, config.borderColor)
        .padding(start = config.paddingFront)

    Grid(
        config = {
            columns.forEach {
                column(it.weight() / totalWeight)
            }

            row(config.headerHeight)
            repeat(items.size) {
                row(config.rowHeight)
            }
        },
    ) {
        columns.forEach { column ->
            Box(header, CenterStart) {
                Text(column.name(), fontWeight = FontWeight.Bold)
            }
        }

        items.forEach { item ->
            columns.forEach { column ->
                Box(body, CenterStart) {
                    column.composable(item)
                }
            }
        }
    }
}