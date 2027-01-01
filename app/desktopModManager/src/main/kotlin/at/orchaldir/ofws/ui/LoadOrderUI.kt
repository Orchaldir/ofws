package at.orchaldir.ofws.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.toMutableStateList
import at.orchaldir.ofws.model.ModMetaData
import at.orchaldir.ofws.ui.utils.AddIconButton
import at.orchaldir.ofws.ui.utils.DeleteIconButton
import at.orchaldir.ofws.ui.utils.SpacedMainColumn
import at.orchaldir.ofws.ui.utils.table.GenericTableColumn
import at.orchaldir.ofws.ui.utils.table.NameTableColumn
import at.orchaldir.ofws.ui.utils.table.StringTableColumn
import at.orchaldir.ofws.ui.utils.table.Table

@Composable
fun LoadOrderUI(mods: List<ModMetaData>) {
    val loadOrder: List<String> = emptyList()
    val currentLoadOrder = remember { loadOrder.toMutableStateList() }

    SpacedMainColumn {
        Table(
            currentLoadOrder.withIndex().toList(),
            listOf(
                StringTableColumn("Load Order") { it.value },
                GenericTableColumn("Actions") {
                    DeleteIconButton {
                        currentLoadOrder.removeAt(it.index)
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
