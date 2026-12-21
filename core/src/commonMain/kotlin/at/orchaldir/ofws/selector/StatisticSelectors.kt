package at.orchaldir.ofws.selector

import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.model.rpg.statistic.StatisticTypeId
import at.orchaldir.ofws.utils.ElementState

fun ElementState.getStatisticsBasedOn(statistic: StatisticId) = getStatisticStorage()
    .getAll()
    .filter { it.base.isBasedOn(statistic) }

fun ElementState.getStatisticsOfType(type: StatisticType) = getStatisticsOfType(type.id)

fun ElementState.getStatisticsOfType(type: StatisticTypeId) = getStatisticStorage()
    .getAll()
    .filter { it.type == type }

