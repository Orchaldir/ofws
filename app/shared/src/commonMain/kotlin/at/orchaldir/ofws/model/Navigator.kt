package at.orchaldir.ofws.model

import at.orchaldir.ofws.NavRoute
import at.orchaldir.ofws.StatisticNavRoute
import at.orchaldir.ofws.StatisticTypeNavRoute
import at.orchaldir.ofws.UserNavRoute
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.model.rpg.statistic.StatisticTypeId
import at.orchaldir.ofws.model.user.UserId
import at.orchaldir.ofws.utils.Id

data class Navigator(val update: (NavRoute) -> Unit) {

    fun edit(id: StatisticId) = update(StatisticNavRoute.Edit(id))
    fun edit(id: StatisticTypeId) = update(StatisticTypeNavRoute.Edit(id))
    fun edit(id: UserId) = update(UserNavRoute.Edit(id))

    fun editElement(id: Id) = when (id) {
        is StatisticId -> edit(id)
        is StatisticTypeId -> edit(id)
        is UserId -> edit(id)
        else -> error("Unsupported element type ${id.type()}!")
    }

    fun showDetails(id: StatisticId) = update(StatisticNavRoute.Details(id))
    fun showDetails(id: StatisticTypeId) = update(StatisticTypeNavRoute.Details(id))
    fun showDetails(id: UserId) = update(UserNavRoute.Details(id))

    fun showElementDetails(id: Id) = when (id) {
        is StatisticId -> showDetails(id)
        is StatisticTypeId -> showDetails(id)
        is UserId -> showDetails(id)
        else -> error("Unsupported element type ${id.type()}!")
    }

}
