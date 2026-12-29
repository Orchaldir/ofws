package at.orchaldir.ofws.selector

import at.orchaldir.ofws.model.character.CharacterTemplate
import at.orchaldir.ofws.model.character.CharacterTemplateId
import at.orchaldir.ofws.model.rpg.combat.DamageTypeId
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.utils.ElementState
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
            it.statblock.processTemplates(process)
        }

        !dependencies.contains(id)
    }

fun ElementState.getCharacterTemplatesUsing(type: DamageTypeId) = getCharacterTemplateStorage()
    .getAll()
    .filter { it.attacks.contains(type) }