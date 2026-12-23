package at.orchaldir.ofws.selector

import at.orchaldir.ofws.model.character.CharacterTemplate
import at.orchaldir.ofws.model.character.CharacterTemplateId
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.model.rpg.statistic.StatisticTypeId
import at.orchaldir.ofws.utils.ElementState
import at.orchaldir.ofws.utils.getDependencies

fun ElementState.getStatisticsBasedOn(statistic: StatisticId) = getStatisticStorage()
    .getAll()
    .filter { it.base.isBasedOn(statistic) }

fun ElementState.getStatisticsOfType(type: StatisticType) = getStatisticsOfType(type.id)

fun ElementState.getStatisticsOfType(type: StatisticTypeId) = getStatisticStorage()
    .getAll()
    .filter { it.type == type }


fun ElementState.getStatisticsForBase(id: StatisticId) = getStatisticStorage()
    .getAll()
    .filter { statistic ->
        val dependencies = getDependencies<StatisticId, Statistic>(this, statistic.id) { it, process ->
            it.base.processStatistics(process)
        }

        !dependencies.contains(id)
    }
