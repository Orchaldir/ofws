package at.orchaldir.ofws

import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import at.orchaldir.ofws.model.ModMetaData
import at.orchaldir.ofws.ui.ShowModList
import at.orchaldir.ofws.ui.utils.SpacedMainColumn
import at.orchaldir.ofws.ui.utils.table.IntTableColumn
import at.orchaldir.ofws.ui.utils.table.NameTableColumn
import at.orchaldir.ofws.ui.utils.table.NotEmptyStringTableColumn
import at.orchaldir.ofws.ui.utils.table.Table
import at.orchaldir.ofws.utils.loadMods
import mu.KotlinLogging

private val logger = KotlinLogging.logger {}

fun main(args: Array<String>) = application {
    logger.info { "Command line args: ${args.contentToString()}" }

    val dataPath = args[0]

    logger.info { "dataPath=$dataPath" }

    val mods = loadMods(dataPath)

    Window(
        onCloseRequest = ::exitApplication,
        title = "Mod Manager",
    ) {
        MaterialTheme {
            ShowModList(mods)
        }
    }
}
