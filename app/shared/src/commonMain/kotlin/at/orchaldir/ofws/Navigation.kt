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
    val backStack = remember { mutableStateListOf<NavRoute>(UserNavRoute.All) }
    val navigator = Navigator(
        { backStack.add(it) },
        { backStack.removeLast() },
    )
    val state = GuiState(createHttpClient(), navigator)
    val navRoutes = listOf(
        Pair(ElementNavRoute.All<CharacterTemplateId>(), "Character Templates"),
        Pair(DamageTypeNavRoute.All, "Damage Types"),
        Pair(StatisticNavRoute.All, "Statistics"),
        Pair(StatisticNavRoute.LookupOverview, "Statistics Lookup Overview"),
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
                    addElementNavRoutes(
                        state,
                        backStack,
                        ::CharacterTemplateScreen,
                        ::CharacterTemplateDetails,
                        ::CharacterTemplateEditor,
                    )
                    addDamageTypeNavRoutes(state, backStack)
                    addStatisticNavRoutes(state, backStack)
                    addStatisticTypeNavRoutes2(state, backStack)
                    addUserNavRoutes(state, backStack)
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

@Composable
private fun EntryProviderScope<NavRoute>.addDamageTypeNavRoutes(
    state: GuiState,
    backStack: SnapshotStateList<NavRoute>,
) {
    entry<DamageTypeNavRoute.All> {
        DamageTypeScreen(state)
    }
    entry<DamageTypeNavRoute.Details> { details ->
        DamageTypeDetails(
            state,
            details.id,
            { backStack.add(DamageTypeNavRoute.All) },
        )
    }
    entry<DamageTypeNavRoute.Edit> { edit ->
        DamageTypeEditor(state, edit.id)
    }
}

@Composable
private fun EntryProviderScope<NavRoute>.addStatisticNavRoutes(
    state: GuiState,
    backStack: SnapshotStateList<NavRoute>,
) {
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
    entry<StatisticNavRoute.LookupOverview> {
        StatisticLookupOverview(state)
    }
}


@Composable
private fun EntryProviderScope<NavRoute>.addStatisticTypeNavRoutes2(
    state: GuiState,
    backStack: SnapshotStateList<NavRoute>,
) {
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
}

@Composable
private fun EntryProviderScope<NavRoute>.addUserNavRoutes(
    state: GuiState,
    backStack: SnapshotStateList<NavRoute>,
) {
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
}