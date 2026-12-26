package at.orchaldir.ofws.routes

import at.orchaldir.ofws.model.rpg.combat.DAMAGE_TYPE
import at.orchaldir.ofws.model.rpg.combat.DamageTypeId
import at.orchaldir.ofws.model.rpg.statistic.STATISTIC
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import io.ktor.resources.*

@Resource("/$DAMAGE_TYPE")
class DamageTypeRoutes {
    @Resource("create")
    class Create(val parent: DamageTypeRoutes = DamageTypeRoutes())

    @Resource("delete")
    class Delete(val id: DamageTypeId, val parent: DamageTypeRoutes = DamageTypeRoutes())

    @Resource("all")
    class GetAll(val parent: DamageTypeRoutes = DamageTypeRoutes())

    @Resource("get")
    class Get(val id: DamageTypeId, val parent: DamageTypeRoutes = DamageTypeRoutes())
}
