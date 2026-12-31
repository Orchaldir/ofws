package at.orchaldir.ofws

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import at.orchaldir.ofws.utils.loadMods
import mu.KotlinLogging
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import at.orchaldir.ofws.ui.LoadOrderUI
import at.orchaldir.ofws.ui.ModListUI
import kotlinx.serialization.Serializable

private val logger = KotlinLogging.logger {}

@Serializable
sealed interface ModManagerRoute : NavKey

@Serializable
data object ModListRoute : ModManagerRoute

@Serializable
data object LoadOrderRoute : ModManagerRoute

private enum class ModManagerTab(val label: String, val route: ModManagerRoute) {
    ModList("Mod List", ModListRoute),
    LoadOrder("Load Order", LoadOrderRoute),
}

@OptIn(ExperimentalMaterial3Api::class)
fun main(args: Array<String>) = application {
    logger.info { "Command line args: ${args.contentToString()}" }

    val dataPath = args[0]

    logger.info { "dataPath=$dataPath" }

    val mods = loadMods(dataPath)
    var selectedTab = remember { androidx.compose.runtime.mutableStateOf(ModManagerTab.ModList) }
    val backStack = remember { mutableStateListOf<ModManagerRoute>(ModListRoute) }



    Window(
        onCloseRequest = ::exitApplication,
        title = "Mod Manager",
    ) {
        MaterialTheme {
            Scaffold(
                bottomBar = {
                    NavigationBar {
                        ModManagerTab.entries.forEach { tab ->
                            NavigationBarItem(
                                selected = selectedTab.value == tab,
                                onClick = {
                                    selectedTab.value = tab
                                    backStack.add(tab.route)
                                },
                                icon = {},
                                label = { Text(tab.label) },
                            )
                        }
                    }
                }
            ) { padding ->
                NavDisplay(
                    modifier = Modifier.fillMaxSize(),
                    backStack = backStack,
                    onBack = { backStack.removeLastOrNull() },
                    entryProvider = entryProvider {
                        entry<ModListRoute> {
                            ModListUI(mods)
                        }

                        entry<LoadOrderRoute> {
                            LoadOrderUI(mods)
                        }
                    }
                )
            }
        }
    }
}
