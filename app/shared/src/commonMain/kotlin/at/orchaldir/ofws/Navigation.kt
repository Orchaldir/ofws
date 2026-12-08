package at.orchaldir.ofws

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.user.User
import at.orchaldir.ofws.network.createHttpClient
import at.orchaldir.ofws.ui.model.UserEditor
import at.orchaldir.ofws.ui.model.UserScreen
import at.orchaldir.ofws.ui.model.rpg.StatisticDetails
import at.orchaldir.ofws.ui.model.rpg.StatisticEditor
import at.orchaldir.ofws.ui.model.rpg.StatisticScreen
import at.orchaldir.ofws.ui.model.rpg.StatisticTypeEditor
import at.orchaldir.ofws.ui.model.rpg.StatisticTypeScreen
import at.orchaldir.ofws.ui.utils.SpacedColumn
import kotlinx.serialization.Serializable

@Composable
fun BasicNavigation() {
    val backStack = remember { mutableStateListOf<NavRoute>(UserNavRoute.All) }
    val httpClient = createHttpClient()
    val navRoutes = listOf(
        Pair(StatisticNavRoute.All, "Statistics"),
        Pair(StatisticTypeNavRoute.All, "Statistic Types"),
        Pair(UserNavRoute.All, "Users"),
    )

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
                            httpClient,
                            { backStack.add(StatisticNavRoute.Details(it)) },
                            { backStack.add(StatisticNavRoute.Edit(it)) },
                        )
                    }
                    entry<StatisticNavRoute.Details> { details ->
                        StatisticDetails(
                            httpClient,
                            details.statistic,
                            { backStack.add(StatisticNavRoute.All) },
                            { backStack.add(StatisticNavRoute.Edit(details.statistic)) },
                            { backStack.add(StatisticNavRoute.Edit(details.statistic)) },
                        )
                    }
                    entry<StatisticNavRoute.Edit> { edit ->
                        StatisticEditor(
                            httpClient,
                            edit.statistic,
                            { backStack.add(StatisticNavRoute.Details(edit.statistic)) },
                            { backStack.add(StatisticNavRoute.Details(it)) },
                        )
                    }
                    entry<StatisticTypeNavRoute.All> {
                        StatisticTypeScreen(
                            httpClient,
                            { backStack.add(StatisticTypeNavRoute.Edit(it)) }
                        )
                    }
                    entry<StatisticTypeNavRoute.Edit> { edit ->
                        StatisticTypeEditor(
                            httpClient,
                            edit.type,
                            { backStack.add(StatisticTypeNavRoute.All) },
                        )
                    }
                    entry<UserNavRoute.All> {
                        UserScreen(
                            httpClient,
                            { backStack.add(UserNavRoute.Edit(it)) },
                        )
                    }
                    entry<UserNavRoute.Edit> { edit ->
                        UserEditor(
                            httpClient,
                            edit.user,
                            { backStack.add(UserNavRoute.All) },
                        )
                    }
                },
            )
        }
    )
}