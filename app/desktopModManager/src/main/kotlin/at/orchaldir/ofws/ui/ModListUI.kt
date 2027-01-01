package at.orchaldir.ofws.ui

import androidx.compose.runtime.Composable
import at.orchaldir.ofws.model.ModMetaData
import at.orchaldir.ofws.ui.utils.SpacedMainColumn
import at.orchaldir.ofws.ui.utils.table.IntTableColumn
import at.orchaldir.ofws.ui.utils.table.NameTableColumn
import at.orchaldir.ofws.ui.utils.table.NotEmptyStringTableColumn
import at.orchaldir.ofws.ui.utils.table.Table

@Composable
fun ModListUI(mods: List<ModMetaData>) {
    SpacedMainColumn {
        ShowModListUI(mods)
    }
}

@Composable
fun ShowModListUI(mods: List<ModMetaData>) = Table(
    mods,
    listOf(
        NameTableColumn("Mod") { it.name },
        NotEmptyStringTableColumn("Short") { it.short },
        IntTableColumn("Model Version") { it.modelVersion },
    ),
)
