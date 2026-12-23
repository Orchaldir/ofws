package at.orchaldir.ofws.ui.model.rpg.statblock

import androidx.compose.material3.Text
import androidx.compose.runtime.*
import at.orchaldir.ofws.model.CHARACTER_TEMPLATE_ID_UNKNOWN
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.character.CharacterTemplateId
import at.orchaldir.ofws.model.rpg.statblock.ModifyStatblockOfTemplate
import at.orchaldir.ofws.model.rpg.statblock.Statblock
import at.orchaldir.ofws.model.rpg.statblock.StatblockLookup
import at.orchaldir.ofws.model.rpg.statblock.StatblockLookupType
import at.orchaldir.ofws.model.rpg.statblock.UndefinedStatblockLookup
import at.orchaldir.ofws.model.rpg.statblock.UniqueStatblock
import at.orchaldir.ofws.model.rpg.statblock.UseStatblockOfTemplate
import at.orchaldir.ofws.ui.utils.EditDetails
import at.orchaldir.ofws.ui.utils.ElementDetailsLink
import at.orchaldir.ofws.ui.utils.SelectValue
import at.orchaldir.ofws.ui.utils.SelectElement
import at.orchaldir.ofws.ui.utils.SpacedRow
import at.orchaldir.ofws.utils.doNothing

// display

@Composable
fun DisplayStatblockLookup(
    state: GuiState,
    lookup: StatblockLookup,
    showUndefined: Boolean = false,
) {
    when (lookup) {
        is ModifyStatblockOfTemplate -> displayLink(state, "Modify", lookup.template)
        UndefinedStatblockLookup -> if (showUndefined) {
            Text("Undefined")
        }
        is UniqueStatblock -> Text("Unique")
        is UseStatblockOfTemplate -> displayLink(state, "Use", lookup.template)
    }
}

@Composable
private fun displayLink(
    state: GuiState,
    text: String,
    id: CharacterTemplateId,
) {
    SpacedRow {
        Text(text)
        ElementDetailsLink(state, id)
    }
}

// edit

@Composable
fun EditStatblockLookup(
    state: GuiState,
    lookup: StatblockLookup,
    unavailableTemplates: Set<CharacterTemplateId> = emptySet(),
    onChange: (StatblockLookup) -> Unit,
) {
    var type by remember { mutableStateOf(lookup.getType()) }
    val availableTemplates = state.elements()
        .getCharacterTemplateStorage()
        .getAllExcept(unavailableTemplates)
    var template by remember {
        val value = when (lookup) {
            is ModifyStatblockOfTemplate -> lookup.template
            is UseStatblockOfTemplate -> lookup.template
            else -> availableTemplates.firstOrNull()?.id
                ?: CHARACTER_TEMPLATE_ID_UNKNOWN
        }
        mutableStateOf(value)
    }
    var statblock by remember { mutableStateOf(Statblock()) }
    val update: () -> Unit = {
        val data = when (type) {
            StatblockLookupType.ModifyTemplate -> ModifyStatblockOfTemplate(
                template,
                statblock,
            )
            StatblockLookupType.Undefined -> UndefinedStatblockLookup
            StatblockLookupType.Unique -> UniqueStatblock(
                statblock
            )
            StatblockLookupType.UseTemplate -> UseStatblockOfTemplate(template)
        }

        onChange(data)
    }

    EditDetails("Statblock Lookup") {
        SelectValue(
            StatblockLookupType.entries,
            type,
            { it -> when (it) {
                StatblockLookupType.ModifyTemplate, StatblockLookupType.UseTemplate -> availableTemplates.isNotEmpty()
                else -> true
            }
            },
        ) {
            type = it
            update()
        }

        when (type) {
            StatblockLookupType.ModifyTemplate -> {
                SelectElement(state, template) {
                    template = it
                    update()
                }
                EditStatblock(state, statblock) {
                    statblock = it
                    update()
                }
            }
            StatblockLookupType.Undefined -> doNothing()
            StatblockLookupType.Unique -> EditStatblock(state, statblock) {
                statblock = it
                update()
            }
            StatblockLookupType.UseTemplate -> SelectElement(state, template) {
                template = it
                update()
            }
        }
    }
}
