package at.orchaldir.ofws.model

import at.orchaldir.ofws.NavRoute
import at.orchaldir.ofws.StatisticNavRoute
import at.orchaldir.ofws.StatisticTypeNavRoute
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.model.rpg.statistic.StatisticTypeId

data class Navigator(val update: (NavRoute) -> Unit) {

    fun showDetails(id: StatisticId) = update(StatisticNavRoute.Details(id))
    fun showDetails(id: StatisticTypeId) = update(StatisticTypeNavRoute.Details(id))

}
