package at.orchaldir.ofws.ui.model.utils

import androidx.compose.runtime.*
import at.orchaldir.ofws.model.utils.Lookup
import at.orchaldir.ofws.model.utils.LookupEntry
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
    IntTableColumn(columnName) { it.value },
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
    lookup.entries,
    listOf(IntTableColumn<LookupEntry<T>>("Until") { it.until }) + columns,
)

// edit
