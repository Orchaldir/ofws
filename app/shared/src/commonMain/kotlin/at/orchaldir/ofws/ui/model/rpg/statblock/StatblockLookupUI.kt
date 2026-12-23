package at.orchaldir.ofws.ui.model.rpg.statblock

import androidx.compose.material3.Text
import androidx.compose.runtime.*
import at.orchaldir.ofws.model.CHARACTER_TEMPLATE_ID_UNKNOWN
import at.orchaldir.ofws.model.GuiState
import at.orchaldir.ofws.model.character.CharacterTemplate
import at.orchaldir.ofws.model.character.CharacterTemplateId
import at.orchaldir.ofws.model.rpg.statblock.*
import at.orchaldir.ofws.selector.getStatblock
import at.orchaldir.ofws.ui.utils.*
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

@Composable
fun ShowStatblockLookup(
    state: GuiState,
    lookup: StatblockLookup,
) {
    ShowDetails("Statblock Lookup") {
        Field("Type", lookup.getType())

        when (lookup) {
            is ModifyStatblockOfTemplate -> {
                val base = state.elements().getStatblock(lookup.template)
                val result = lookup.update.applyTo(base)

                FieldElementDetailsLink(state, "Character Template", lookup.template)
                ShowStatblock(state, base, lookup.update, result)
            }

            UndefinedStatblockLookup -> doNothing()
            is UniqueStatblock -> ShowStatblock(state, lookup.statblock)
            is UseStatblockOfTemplate -> FieldElementDetailsLink(state, "Character Template", lookup.template)
        }
    }
}

// edit

@Composable
fun EditStatblockLookup(
    state: GuiState,
    lookup: StatblockLookup,
    availableTemplates: List<CharacterTemplate>,
    onChange: (StatblockLookup) -> Unit,
) {
    var type by remember { mutableStateOf(lookup.getType()) }
    var template by remember {
        val value = when (lookup) {
            is ModifyStatblockOfTemplate -> lookup.template
            is UseStatblockOfTemplate -> lookup.template
            else -> availableTemplates.firstOrNull()?.id
                ?: CHARACTER_TEMPLATE_ID_UNKNOWN
        }
        mutableStateOf(value)
    }
    var statblock by remember {
        val value = when (lookup) {
            is ModifyStatblockOfTemplate -> lookup.update
            is UniqueStatblock -> lookup.statblock
            else -> Statblock()
        }
        mutableStateOf(value)
    }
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
            {
                when (it) {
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
                val base = state.elements().getStatblock(template)

                SelectElement(availableTemplates, template) {
                    template = it
                    update()
                }
                EditStatblock(state, base, statblock) {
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
