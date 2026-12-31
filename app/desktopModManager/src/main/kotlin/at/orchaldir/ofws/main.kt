package at.orchaldir.ofws

import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import at.orchaldir.ofws.model.MODEL_VERSION
import at.orchaldir.ofws.model.ModMetaData
import at.orchaldir.ofws.model.utils.name.Name
import at.orchaldir.ofws.model.utils.name.NotEmptyString
import at.orchaldir.ofws.ui.utils.SpacedMainColumn
import at.orchaldir.ofws.ui.utils.table.NameTableColumn
import at.orchaldir.ofws.ui.utils.table.NotEmptyStringTableColumn
import at.orchaldir.ofws.ui.utils.table.Table

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Mod Manager",
    ) {
        MaterialTheme {
            val mod0 = ModMetaData(Name.init("Mod A"), NotEmptyString.init("a"), MODEL_VERSION)
            val mod1 = ModMetaData(Name.init("Mod B"), NotEmptyString.init("b"), MODEL_VERSION)
            val mods = remember { mutableStateListOf<ModMetaData>(mod0, mod1) }

            SpacedMainColumn {
                Table(
                    mods,
                    listOf(
                        NameTableColumn("Mod") { it.name },
                        NotEmptyStringTableColumn("Short") { it.short },
                    ),
                )
            }
        }
    }
}
