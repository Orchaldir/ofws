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
import at.orchaldir.ofws.ui.model.rpg.*
import at.orchaldir.ofws.ui.utils.SpacedColumn

@Composable
fun BasicNavigation() {
    val backStack = remember { mutableStateListOf<NavRoute>(UserNavRoute.All) }
    val onBack: () -> Unit = { backStack.removeLast() }
    val navigator = Navigator { backStack.add(it) }
    val state = GuiState(createHttpClient(), navigator)
    val navRoutes = listOf(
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
                    entry<StatisticNavRoute.All> {
                        StatisticScreen(
                            state,
                            { backStack.add(StatisticNavRoute.Edit(it)) },
                        )
                    }
                    entry<StatisticNavRoute.Details> { details ->
                        StatisticDetails(
                            state,
                            details.id,
                            onBack,
                            { backStack.add(StatisticNavRoute.All) },
                            { backStack.add(StatisticNavRoute.Edit(details.id)) },
                        )
                    }
                    entry<StatisticNavRoute.Edit> { edit ->
                        StatisticEditor(
                            state,
                            edit.id,
                            onBack,
                            { onBack() },
                        )
                    }
                    entry<StatisticTypeNavRoute.All> {
                        StatisticTypeScreen(
                            state,
                            { backStack.add(StatisticTypeNavRoute.Edit(it)) }
                        )
                    }
                    entry<StatisticTypeNavRoute.Details> { details ->
                        StatisticTypeDetails(
                            state,
                            details.id,
                            onBack,
                            { backStack.add(StatisticTypeNavRoute.All) },
                            { backStack.add(StatisticTypeNavRoute.Edit(details.id)) },
                        )
                    }
                    entry<StatisticTypeNavRoute.Edit> { edit ->
                        StatisticTypeEditor(
                            state,
                            edit.id,
                            onBack,
                        )
                    }
                    entry<UserNavRoute.All> {
                        UserScreen(
                            state,
                            { backStack.add(UserNavRoute.Edit(it)) },
                        )
                    }
                    entry<UserNavRoute.Details> { details ->
                        UserDetails(
                            state,
                            details.id,
                            onBack,
                            { backStack.add(UserNavRoute.All) },
                            { backStack.add(UserNavRoute.Edit(details.id)) },
                        )
                    }
                    entry<UserNavRoute.Edit> { edit ->
                        UserEditor(
                            state,
                            edit.id,
                            { backStack.add(UserNavRoute.All) },
                        )
                    }
                },
            )
        }
    )
}