package at.orchaldir.ofws.utils

import at.orchaldir.ofws.model.character.CharacterTemplate
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.model.user.User
import at.orchaldir.ofws.model.utils.SortCharacterTemplate
import at.orchaldir.ofws.model.utils.SortStatistic
import at.orchaldir.ofws.model.utils.SortStatisticType
import at.orchaldir.ofws.model.utils.SortUser

// character template

fun List<CharacterTemplate>.sort(
    sort: SortCharacterTemplate = SortCharacterTemplate.Name,
) = sortedWith(
    when (sort) {
        SortCharacterTemplate.Name -> compareBy { it.name.text }
    })

// statistic

fun List<Statistic>.sort(
    sort: SortStatistic = SortStatistic.Name,
) = sortedWith(
    when (sort) {
        SortStatistic.Name -> compareBy { it.name.text }
        SortStatistic.Type -> compareBy<Statistic> { it.type.identifier }
            .thenBy { it.name.text }
    })

// statistic type

fun List<StatisticType>.sort(
    sort: SortStatisticType = SortStatisticType.Name,
) = sortedWith(
    when (sort) {
        SortStatisticType.Name -> compareBy { it.name.text }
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