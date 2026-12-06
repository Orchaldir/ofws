package at.orchaldir.ofws.selector

import at.orchaldir.ofws.model.State
import at.orchaldir.ofws.model.rpg.statistic.StatisticId

fun State.getStatisticsBasedOn(statistic: StatisticId) = getStatisticStorage()
    .getAll()
    .filter { it.data.isBasedOn(statistic) }