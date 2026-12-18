package at.orchaldir.ofws

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.Navigator
import at.orchaldir.ofws.network.createHttpClient
import at.orchaldir.ofws.ui.model.UserDetails
import at.orchaldir.ofws.ui.model.UserEditor
import at.orchaldir.ofws.ui.model.UserScreen
import at.orchaldir.ofws.ui.model.character.CharacterTemplateDetails
import at.orchaldir.ofws.ui.model.character.CharacterTemplateEditor
import at.orchaldir.ofws.ui.model.character.CharacterTemplateScreen
import at.orchaldir.ofws.ui.model.rpg.statistic.StatisticDetails
import at.orchaldir.ofws.ui.model.rpg.statistic.StatisticEditor
import at.orchaldir.ofws.ui.model.rpg.statistic.StatisticScreen
import at.orchaldir.ofws.ui.model.rpg.statistic.StatisticTypeDetails
import at.orchaldir.ofws.ui.model.rpg.statistic.StatisticTypeEditor
import at.orchaldir.ofws.ui.model.rpg.statistic.StatisticTypeScreen
import at.orchaldir.ofws.ui.utils.SpacedColumn

@Composable
fun BasicNavigation() {
    val backStack = remember { mutableStateListOf<NavRoute>(UserNavRoute.All) }
    val navigator = Navigator(
        { backStack.add(it) },
        { backStack.removeLast() },
    )
    val state = GuiState(createHttpClient(), navigator)
    val navRoutes = listOf(
        Pair(CharacterTemplateNavRoute.All, "Character Templates"),
        Pair(StatisticNavRoute.All, "Statistics"),
        Pair(StatisticTypeNavRoute.All, "Statistic Types"),
        Pair(UserNavRoute.All, "Users"),
    )

    LaunchedEffect(Unit) {
        state.updateAll()
    }

    PermanentNavigationDrawer(
        drawerContent = {
            PermanentDrawerSheet {
                SpacedColumn {
                    Spacer(Modifier.height(12.dp))
                    navRoutes.forEach { (navRoute, text) ->
                        NavigationDrawerItem(
                            label = { Text(text) },
                            selected = backStack == navRoute,
                            onClick = {
                                backStack.add(navRoute)
                            },
                            modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding),
                        )
                    }
                }
            }
        },
        content = {
            NavDisplay(
                backStack = backStack,
                onBack = { backStack.removeLastOrNull() },
                entryProvider = entryProvider {
                    entry<CharacterTemplateNavRoute.All> {
                        CharacterTemplateScreen(state)
                    }
                    entry<CharacterTemplateNavRoute.Details> { details ->
                        CharacterTemplateDetails(
                            state,
                            details.id,
                            { backStack.add(CharacterTemplateNavRoute.All) },
                        )
                    }
                    entry<CharacterTemplateNavRoute.Edit> { edit ->
                        CharacterTemplateEditor(state, edit.id)
                    }
                    entry<StatisticNavRoute.All> {
                        StatisticScreen(state)
                    }
                    entry<StatisticNavRoute.Details> { details ->
                        StatisticDetails(
                            state,
                            details.id,
                            { backStack.add(StatisticNavRoute.All) },
                        )
                    }
                    entry<StatisticNavRoute.Edit> { edit ->
                        StatisticEditor(state, edit.id)
                    }
                    entry<StatisticTypeNavRoute.All> {
                        StatisticTypeScreen(state)
                    }
                    entry<StatisticTypeNavRoute.Details> { details ->
                        StatisticTypeDetails(
                            state,
                            details.id,
                            { backStack.add(StatisticTypeNavRoute.All) },
                        )
                    }
                    entry<StatisticTypeNavRoute.Edit> { edit ->
                        StatisticTypeEditor(state, edit.id)
                    }
                    entry<UserNavRoute.All> {
                        UserScreen(state)
                    }
                    entry<UserNavRoute.Details> { details ->
                        UserDetails(
                            state,
                            details.id,
                            { backStack.add(UserNavRoute.All) },
                        )
                    }
                    entry<UserNavRoute.Edit> { edit ->
                        UserEditor(state, edit.id)
                    }
                },
            )
        }
    )
}