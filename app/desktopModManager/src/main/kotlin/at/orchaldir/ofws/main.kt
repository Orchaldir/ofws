package at.orchaldir.ofws

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import at.orchaldir.ofws.model.ModManagerTab
import at.orchaldir.ofws.ui.ModListUI
import at.orchaldir.ofws.utils.loadMods
import mu.KotlinLogging

private val logger = KotlinLogging.logger {}

fun main(args: Array<String>) = application {
    logger.info { "Command line args: ${args.contentToString()}" }

    val dataPath = args[0]

    logger.info { "dataPath=$dataPath" }

    val mods = loadMods(dataPath)
    //val navController = rememberNavController()
    val startDestination = ModManagerTab.Mods
    var selectedIndex by rememberSaveable { mutableIntStateOf(startDestination.ordinal) }

    Window(
        onCloseRequest = ::exitApplication,
        title = "Mod Manager",
    ) {
        MaterialTheme {
            ModListUI(mods)
            /*
            Scaffold() { contentPadding ->
                PrimaryTabRow(selectedTabIndex = selectedIndex, modifier = Modifier.padding(contentPadding)) {
                    ModManagerTab.entries.forEachIndexed { index, tab ->
                        Tab(
                            selected = selectedIndex == index,
                            onClick = {
                                navController.navigate(route = tab)
                                selectedIndex = index
                            },
                            text = {
                                Text(tab.nameWithSpaces())
                            },
                        )
                    }
                }
                //AppNavHost(navController, startDestination)
            }
            */
        }
    }
}
