package at.orchaldir.ofws.routes

import at.orchaldir.ofws.model.rpg.statistic.STATISTIC_TYPE
import at.orchaldir.ofws.model.rpg.statistic.STATISTIC_TYPE_TYPE
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.model.rpg.statistic.StatisticTypeId
import io.ktor.resources.*

@Resource("/$STATISTIC_TYPE_TYPE")
class StatisticTypeRoutes {
    @Resource("create")
    class Create(val parent: StatisticTypeRoutes = StatisticTypeRoutes())

    @Resource("delete")
    class Delete(val id: StatisticTypeId, val parent: StatisticTypeRoutes = StatisticTypeRoutes())

    @Resource("all")
    class GetAll(val parent: StatisticTypeRoutes = StatisticTypeRoutes())

    @Resource("get")
    class Get(val id: StatisticTypeId, val parent: StatisticTypeRoutes = StatisticTypeRoutes())
}
