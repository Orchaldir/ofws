package at.orchaldir.ofws.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.toMutableStateList
import at.orchaldir.ofws.model.ModMetaData
import at.orchaldir.ofws.ui.utils.AddIconButton
import at.orchaldir.ofws.ui.utils.DeleteIconButton
import at.orchaldir.ofws.ui.utils.MoveDownIconButton
import at.orchaldir.ofws.ui.utils.MoveUpIconButton
import at.orchaldir.ofws.ui.utils.SpacedMainColumn
import at.orchaldir.ofws.ui.utils.SpacedRow
import at.orchaldir.ofws.ui.utils.table.GenericTableColumn
import at.orchaldir.ofws.ui.utils.table.NameTableColumn
import at.orchaldir.ofws.ui.utils.table.StringTableColumn
import at.orchaldir.ofws.ui.utils.table.Table
import java.util.Collections

@Composable
fun LoadOrderUI(mods: List<ModMetaData>) {
    val loadOrder: List<String> = emptyList()
    val currentLoadOrder = remember { loadOrder.toMutableStateList() }

    SpacedMainColumn {
        Table(
            currentLoadOrder.withIndex().toList(),
            listOf(
                StringTableColumn("Load Order") { it.value },
                GenericTableColumn("Actions") { (index, _) ->
                    SpacedRow {
                        MoveUpIconButton(index > 0) {
                            Collections.swap(currentLoadOrder, index, index - 1)
                        }
                        MoveDownIconButton(index + 1 < currentLoadOrder.size) {
                            Collections.swap(currentLoadOrder, index, index + 1)
                        }
                        DeleteIconButton {
                            currentLoadOrder.removeAt(index)
                        }
                    }
                }
            ),
            false,
        )

        Table(
            mods.filter { !currentLoadOrder.contains(it.name.text) },
            listOf(
                NameTableColumn("Available Mods") { it.name },
                GenericTableColumn("Actions") { mod ->
                    AddIconButton(
                        mod.isValid(),
                        if (mod.isValid()) {
                            null
                        } else {
                            "Invalid model version!"
                        }
                    ) {
                        currentLoadOrder.add(mod.name.text)
                    }
                }
            ),
        )
    }
}
