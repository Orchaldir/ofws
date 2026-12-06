package at.orchaldir.ofws.utils

import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.utils.SortStatistic

// statistic

fun List<Statistic>.sort(
    sort: SortStatistic = SortStatistic.Name,
) = sortedWith(
        when (sort) {
            SortStatistic.Name -> compareBy { it.name.text }
            SortStatistic.Type -> compareBy { it.data.getType() }
        })