package at.orchaldir.ofws.selector

import at.orchaldir.ofws.model.character.CharacterTemplate
import at.orchaldir.ofws.model.character.CharacterTemplateId
import at.orchaldir.ofws.model.rpg.statblock.ModifyStatblockOfTemplate
import at.orchaldir.ofws.model.rpg.statblock.UndefinedStatblockLookup
import at.orchaldir.ofws.model.rpg.statblock.UniqueStatblock
import at.orchaldir.ofws.model.rpg.statblock.UseStatblockOfTemplate
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.utils.ElementState
import at.orchaldir.ofws.utils.doNothing
import at.orchaldir.ofws.utils.getDependencies

fun ElementState.getCharacterTemplatesWith(statistic: StatisticId) = getCharacterTemplateStorage()
    .getAll()
    .filter { it.statblock.contains(statistic) }

fun ElementState.getCharacterTemplatesBasedOn(template: CharacterTemplateId) = getCharacterTemplateStorage()
    .getAll()
    .filter { it.statblock.contains(template) }

fun ElementState.getCharacterTemplatesForStatblockLookup(id: CharacterTemplateId) = getCharacterTemplateStorage()
    .getAll()
    .filter { template ->
        val dependencies = getDependencies<CharacterTemplateId, CharacterTemplate>(this, template.id) { it, process ->
            when (it.statblock) {
                is ModifyStatblockOfTemplate -> process(it.statblock.template)
                UndefinedStatblockLookup -> doNothing()
                is UniqueStatblock -> doNothing()
                is UseStatblockOfTemplate -> process(it.statblock.template)
            }
        }

        !dependencies.contains(id)
    }

