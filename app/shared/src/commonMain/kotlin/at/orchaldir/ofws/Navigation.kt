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
import at.orchaldir.ofws.model.character.CHARACTER_TEMPLATE
import at.orchaldir.ofws.model.character.CharacterTemplateId
import at.orchaldir.ofws.model.rpg.combat.DAMAGE_TYPE
import at.orchaldir.ofws.model.rpg.combat.DamageTypeId
import at.orchaldir.ofws.model.rpg.statistic.STATISTIC
import at.orchaldir.ofws.model.rpg.statistic.STATISTIC_TYPE
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.model.rpg.statistic.StatisticTypeId
import at.orchaldir.ofws.model.user.USER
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
import at.orchaldir.ofws.utils.IDS

@Composable
fun BasicNavigation() {
    val navRoutes = IDS
        .map { Pair(ElementNavRoute.All(it.type()), it.plural()) }
        .toList() + Pair(LookupStatisticOverview, "Statistics Lookup Overview")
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
                    navRoutes
                        .sortedBy { it.second }
                        .forEach { (navRoute, text) ->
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
                    entry<ElementNavRoute.All> { all ->
                        when (all.type) {
                            CHARACTER_TEMPLATE -> CharacterTemplateScreen(state)
                            DAMAGE_TYPE -> DamageTypeScreen(state)
                            STATISTIC -> StatisticScreen(state)
                            STATISTIC_TYPE -> StatisticTypeScreen(state)
                            USER -> UserScreen(state)
                            else -> error("Unsupported element type '${all.type}'!")
                        }
                    }
                    entry<ElementNavRoute.Details<*>> { details ->
                        val onDelete: () -> Unit = { backStack.add(ElementNavRoute.All(details.id.type())) }

                        when (details.id) {
                            is CharacterTemplateId -> CharacterTemplateDetails(state, details.id, onDelete)
                            is DamageTypeId -> DamageTypeDetails(state, details.id, onDelete)
                            is StatisticId -> StatisticDetails(state, details.id, onDelete)
                            is StatisticTypeId -> StatisticTypeDetails(state, details.id, onDelete)
                            is UserId -> UserDetails(state, details.id, onDelete)
                            else -> error("Unsupported element type '${details.id.type()}'!")
                        }
                    }
                    entry<ElementNavRoute.Edit<*>> { edit ->
                        when (edit.id) {
                            is CharacterTemplateId -> CharacterTemplateEditor(state, edit.id)
                            is DamageTypeId -> DamageTypeEditor(state, edit.id)
                            is StatisticId -> StatisticEditor(state, edit.id)
                            is StatisticTypeId -> StatisticTypeEditor(state, edit.id)
                            is UserId -> UserEditor(state, edit.id)
                            else -> error("Unsupported element type '${edit.id.type()}'!")
                        }
                    }
                    entry<LookupStatisticOverview> {
                        StatisticLookupOverview(state)
                    }
                },
            )
        }
    )
}
