package at.orchaldir.ofws

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.Navigator
import at.orchaldir.ofws.model.character.CharacterTemplateId
import at.orchaldir.ofws.model.rpg.combat.DamageTypeId
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.model.rpg.statistic.StatisticTypeId
import at.orchaldir.ofws.model.user.UserId
import at.orchaldir.ofws.network.createHttpClient
import at.orchaldir.ofws.ui.model.UserDetails
import at.orchaldir.ofws.ui.model.UserEditor
import at.orchaldir.ofws.ui.model.UserScreen
import at.orchaldir.ofws.ui.model.character.CharacterTemplateDetails
import at.orchaldir.ofws.ui.model.character.CharacterTemplateEditor
import at.orchaldir.ofws.ui.model.character.CharacterTemplateScreen
import at.orchaldir.ofws.ui.model.rpg.combat.DamageTypeDetails
import at.orchaldir.ofws.ui.model.rpg.combat.DamageTypeEditor
import at.orchaldir.ofws.ui.model.rpg.combat.DamageTypeScreen
import at.orchaldir.ofws.ui.model.rpg.statistic.*
import at.orchaldir.ofws.ui.utils.SpacedColumn
import at.orchaldir.ofws.utils.Id

@Composable
fun BasicNavigation() {
    val navRoutes = listOf(
        Pair(ElementNavRoute.All<CharacterTemplateId>(), "Character Templates"),
        Pair(ElementNavRoute.All<DamageTypeId>(), "Damage Types"),
        Pair(ElementNavRoute.All<StatisticId>(), "Statistics"),
        Pair(LookupStatisticOverview, "Statistics Lookup Overview"),
        Pair(ElementNavRoute.All<StatisticTypeId>(), "Statistic Types"),
        Pair(ElementNavRoute.All<UserId>(), "Users"),
    )
    val backStack = remember { mutableStateListOf(navRoutes[0].first) }
    val navigator = Navigator(
        { backStack.add(it) },
        { backStack.removeLast() },
    )
    val state = GuiState(createHttpClient(), navigator)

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
                    addElementNavRoutes(
                        state,
                        backStack,
                        ::CharacterTemplateScreen,
                        ::CharacterTemplateDetails,
                        ::CharacterTemplateEditor,
                    )
                    addElementNavRoutes(
                        state,
                        backStack,
                        ::DamageTypeScreen,
                        ::DamageTypeDetails,
                        ::DamageTypeEditor,
                    )
                    addElementNavRoutes(
                        state,
                        backStack,
                        ::StatisticScreen,
                        ::StatisticDetails,
                        ::StatisticEditor,
                    )
                    addElementNavRoutes(
                        state,
                        backStack,
                        ::StatisticTypeScreen,
                        ::StatisticTypeDetails,
                        ::StatisticTypeEditor,
                    )
                    addElementNavRoutes(
                        state,
                        backStack,
                        ::UserScreen,
                        ::UserDetails,
                        ::UserEditor,
                    )
                },
            )
        }
    )
}

@Composable
private fun <ID: Id> EntryProviderScope<NavRoute>.addElementNavRoutes(
    state: GuiState,
    backStack: SnapshotStateList<NavRoute>,
    screen: @Composable (GuiState) -> Unit,
    details: @Composable (GuiState, ID, () -> Unit) -> Unit,
    editor: @Composable (GuiState, ID) -> Unit,
) {
    entry<ElementNavRoute.All<ID>> {
        screen(state)
    }
    entry<ElementNavRoute.Details<ID>> { details ->
        details(
            state,
            details.id,
            { backStack.add(ElementNavRoute.All<ID>()) },
        )
    }
    entry<ElementNavRoute.Edit<ID>> { edit ->
        editor(state, edit.id)
    }
}
