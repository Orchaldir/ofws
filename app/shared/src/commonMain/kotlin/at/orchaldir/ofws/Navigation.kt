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
import at.orchaldir.ofws.ui.UserEditor
import at.orchaldir.ofws.ui.UserScreen
import at.orchaldir.ofws.ui.rpg.StatisticEditor
import at.orchaldir.ofws.ui.rpg.StatisticScreen
import at.orchaldir.ofws.utils.SelectValue
import at.orchaldir.ofws.utils.SpacedColumn
import kotlinx.serialization.Serializable
import ofws.app.shared.generated.resources.Res
import ofws.app.shared.generated.resources.element_plural_statistic
import ofws.app.shared.generated.resources.element_plural_user
import com.hyperether.resources.stringResource
import com.hyperether.resources.AppLocale
import com.hyperether.resources.currentLanguage

@Serializable
sealed interface NavRoute

@Serializable
sealed interface StatisticNavRoute : NavRoute {
    @Serializable
    data object All : StatisticNavRoute

    @Serializable
    data class Edit(val statistic: Statistic) : StatisticNavRoute
}

@Serializable
sealed interface UserNavRoute : NavRoute {
    @Serializable
    data object All : UserNavRoute

    @Serializable
    data class Edit(val user: User) : UserNavRoute
}

@Composable
fun BasicNavigation() {
    val backStack = remember { mutableStateListOf<NavRoute>(UserNavRoute.All) }
    val httpClient = createHttpClient()
    val navRoutes = listOf(
        Pair(StatisticNavRoute.All, stringResource(Res.string.element_plural_statistic)),
        Pair(UserNavRoute.All, stringResource(Res.string.element_plural_user)),
    ).sortedBy { it.second }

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
                    Spacer(modifier = Modifier.weight(1f))
                    SelectValue(
                        AppLocale.entries,
                        AppLocale.DEFAULT,
                        { it.nativeName }
                    ) {
                        currentLanguage.value = it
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
                            { backStack.add(StatisticNavRoute.Edit(it)) }
                        )
                    }
                    entry<StatisticNavRoute.Edit> { edit ->
                        StatisticEditor(
                            httpClient,
                            edit.statistic,
                            { backStack.add(StatisticNavRoute.All) },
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