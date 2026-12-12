package at.orchaldir.ofws.selector

import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.utils.StorageState

fun StorageState.getStatisticsBasedOn(statistic: StatisticId) = getStatisticStorage()
    .getAll()
    .filter { it.base.isBasedOn(statistic) }