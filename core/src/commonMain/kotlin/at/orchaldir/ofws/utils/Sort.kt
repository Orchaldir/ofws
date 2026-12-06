package at.orchaldir.ofws.utils

import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.utils.SortStatistic

// statistic

fun sortStatistics(
    statistics: Collection<Statistic>,
    sort: SortStatistic = SortStatistic.Name,
) = statistics
    .sortedWith(
        when (sort) {
            SortStatistic.Name -> compareBy { it.name.text }
            SortStatistic.Type -> compareBy { it.data.getType() }
        })