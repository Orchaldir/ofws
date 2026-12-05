package at.orchaldir.ofws.selector

import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.model.State

fun State.getStatisticsBasedOn(statistic: StatisticId) = getStatisticStorage()
    .getAll()
    .filter { it.data.isBasedOn(statistic) }