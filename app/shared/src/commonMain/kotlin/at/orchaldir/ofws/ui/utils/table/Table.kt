package at.orchaldir.ofws.ui.utils.table

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ExperimentalGridApi
import androidx.compose.foundation.layout.Grid
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment.Companion.CenterStart
import androidx.compose.ui.text.font.FontWeight
import at.orchaldir.ofws.ui.utils.SortableAscendingIconButton
import at.orchaldir.ofws.ui.utils.SortableDescendingIconButton
import at.orchaldir.ofws.ui.utils.SortableIconButton
import at.orchaldir.ofws.ui.utils.SpacedRow

@OptIn(ExperimentalGridApi::class)
@Composable
fun <T> Table(
    items: List<T>,
    columns: List<TableColumn<T>>,
    isSortable: Boolean = true,
    config: TableConfig = TableConfig(),
) {
    var sortIndex by remember {
        val firstIndex = if (isSortable) {
            columns.withIndex()
                .firstOrNull { it.value.isSortable() }
                ?.index
        } else {
            null
        }

        mutableStateOf(firstIndex)
    }
    var isAscending by remember { mutableStateOf(true) }
    val totalWeight: Float = columns
        .map { it.weight() }
        .sum()
    val header = config.getCellModifier(true)
    val body = config.getCellModifier(false)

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
        columns.withIndex().forEach { (index, column) ->
            if (isSortable && column.isSortable()) {
                SpacedRow(header) {
                    Text(column.name(), fontWeight = FontWeight.Bold)

                    if (sortIndex == index) {
                        if (isAscending) {
                            SortableAscendingIconButton {
                                isAscending = false
                            }
                        } else {
                            SortableDescendingIconButton {
                                isAscending = true
                            }
                        }
                    } else {
                        SortableIconButton {
                            sortIndex = index
                            isAscending = true
                        }
                    }
                }
            } else {
                Box(header, CenterStart) {
                    Text(column.name(), fontWeight = FontWeight.Bold)
                }
            }
        }

        val sorted = if (sortIndex != null) {
            val ascending = columns[sortIndex!!].sort(items)

            if (isAscending) {
                ascending
            } else {
                ascending.reversed()
            }
        } else {
            items
        }

        sorted.forEach { item ->
            columns.forEach { column ->
                Box(body, CenterStart) {
                    column.composable(item)
                }
            }
        }
    }
}