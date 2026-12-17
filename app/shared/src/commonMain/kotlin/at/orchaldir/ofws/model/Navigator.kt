package at.orchaldir.ofws.model

import at.orchaldir.ofws.NavRoute
import at.orchaldir.ofws.StatisticNavRoute
import at.orchaldir.ofws.StatisticTypeNavRoute
import at.orchaldir.ofws.UserNavRoute
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.model.rpg.statistic.StatisticTypeId
import at.orchaldir.ofws.model.user.UserId
import at.orchaldir.ofws.utils.Id

data class Navigator(
    private val onUpdate: (NavRoute) -> Unit,
    private val onBack: () -> Unit,
) {
    fun back() = onBack()

    fun edit(id: StatisticId) = onUpdate(StatisticNavRoute.Edit(id))
    fun edit(id: StatisticTypeId) = onUpdate(StatisticTypeNavRoute.Edit(id))
    fun edit(id: UserId) = onUpdate(UserNavRoute.Edit(id))

    fun editElement(id: Id) = when (id) {
        is StatisticId -> edit(id)
        is StatisticTypeId -> edit(id)
        is UserId -> edit(id)
        else -> error("Unsupported element type ${id.type()}!")
    }

    fun showDetails(id: StatisticId) = onUpdate(StatisticNavRoute.Details(id))
    fun showDetails(id: StatisticTypeId) = onUpdate(StatisticTypeNavRoute.Details(id))
    fun showDetails(id: UserId) = onUpdate(UserNavRoute.Details(id))

    fun showElementDetails(id: Id) = when (id) {
        is StatisticId -> showDetails(id)
        is StatisticTypeId -> showDetails(id)
        is UserId -> showDetails(id)
        else -> error("Unsupported element type ${id.type()}!")
    }

}
