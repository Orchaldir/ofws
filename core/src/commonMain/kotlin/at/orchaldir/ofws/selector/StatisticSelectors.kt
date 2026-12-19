package at.orchaldir.ofws.selector

import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.model.rpg.statistic.StatisticTypeId
import at.orchaldir.ofws.utils.ElementState

fun ElementState.getCharacterTemplateWith(statistic: StatisticId) = getCharacterTemplateStorage()
    .getAll()
    .filter { it.statblock.statistics.containsKey(statistic) }

