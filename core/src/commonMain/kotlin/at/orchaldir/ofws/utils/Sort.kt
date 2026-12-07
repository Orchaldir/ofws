package at.orchaldir.ofws.utils

import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.user.User
import at.orchaldir.ofws.model.utils.SortStatistic
import at.orchaldir.ofws.model.utils.SortUser

// statistic

fun List<Statistic>.sort(
    sort: SortStatistic = SortStatistic.Name,
) = sortedWith(
        when (sort) {
            SortStatistic.Name -> compareBy { it.name.text }
            SortStatistic.Type -> compareBy<Statistic> { it.data.getType() }
                .thenBy { it.name.text }
        })

// user

fun List<User>.sort(
    sort: SortUser = SortUser.Name,
) = sortedWith(
    when (sort) {
        SortUser.Name -> compareBy { it.name.text }
        SortUser.Role -> compareBy<User> { it.role }
            .thenBy { it.name.text }
    })