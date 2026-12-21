package at.orchaldir.ofws.ui.model.utils

import androidx.compose.material3.Text
import androidx.compose.runtime.*
import at.orchaldir.ofws.model.utils.Lookup
import at.orchaldir.ofws.model.utils.LookupEntry
import at.orchaldir.ofws.model.utils.math.RangeInt
import at.orchaldir.ofws.ui.utils.AddButton
import at.orchaldir.ofws.ui.utils.AddIconButton
import at.orchaldir.ofws.ui.utils.DeleteIconButton
import at.orchaldir.ofws.ui.utils.SelectInt
import at.orchaldir.ofws.ui.utils.SpacedRow
import at.orchaldir.ofws.ui.utils.table.GenericTableColumn
import at.orchaldir.ofws.ui.utils.table.IntTableColumn
import at.orchaldir.ofws.ui.utils.table.Table
import at.orchaldir.ofws.ui.utils.table.TableColumn

// show

@Composable
fun ShowLookup(
    lookup: Lookup<Int>,
    columnName: String,
) = ShowLookup(
    lookup,
    IntTableColumn(columnName, showZero = true) { it.value },
)

@Composable
fun <T> ShowLookup(
    lookup: Lookup<T>,
    column: TableColumn<LookupEntry<T>>,
) = ShowLookup(
    lookup,
    listOf(column),
)

@Composable
fun <T> ShowLookup(
    lookup: Lookup<T>,
    columns: List<TableColumn<LookupEntry<T>>>,
) = Table(
    lookup.getEntries(),
    listOf(IntTableColumn<LookupEntry<T>>("Until", showZero = true) { it.until }) + columns,
)

// edit

@Composable
fun <T>EditLookup(
    lookup: Lookup<T>,
    column: TableColumn<LookupEntry<T>>,
    defaultValue: T,
    sizeRange: RangeInt = RangeInt(1, 100),
    onChange: (Lookup<T>) -> Unit,
) {
    val canAdd = lookup.canAdd(sizeRange)
    val canDelete = lookup.canRemove(sizeRange)
    val columns = listOf(
        GenericTableColumn("Until") { entry ->
            if (entry.until == Int.MAX_VALUE) {
                Text("Max")
            }
            else {
                val range = lookup.getEditRange(entry.until)

                SelectInt(
                    entry.until,
                    null,
                    range,
                ) { newUntil ->
                    onChange(lookup.replaceUntil(entry.until, newUntil))
                }
            }
        },
        column,
        GenericTableColumn("Actions") { entry ->
            SpacedRow {
                AddIconButton(canAdd && lookup.canInsert(entry.until)) {
                    onChange(lookup.insert(entry.until, defaultValue))
                }
                DeleteIconButton(canDelete) {
                    onChange(lookup.remove(entry.until))
                }
            }

        }
    )

    SpacedRow {
        AddButton(canAdd) {
            onChange(lookup.add(defaultValue))
        }

        Table(
            lookup.getEntries(),
            columns,
        )
    }
}
