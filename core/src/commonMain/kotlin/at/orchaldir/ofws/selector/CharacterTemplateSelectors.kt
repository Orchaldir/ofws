package at.orchaldir.ofws.selector

import at.orchaldir.ofws.model.character.CharacterTemplateId
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.utils.ElementState

fun ElementState.getCharacterTemplatesWith(statistic: StatisticId) = getCharacterTemplateStorage()
    .getAll()
    .filter { it.statblock.contains(statistic) }

fun ElementState.getCharacterTemplatesUsing(template: CharacterTemplateId) = getCharacterTemplateStorage()
    .getAll()
    .filter { it.statblock.contains(template) }

