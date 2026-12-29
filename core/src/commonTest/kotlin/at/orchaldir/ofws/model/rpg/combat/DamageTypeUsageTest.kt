package at.orchaldir.ofws.model.rpg.combat

import at.orchaldir.ofws.assertElementUsage
import at.orchaldir.ofws.model.DAMAGE_TYPE_ID_0
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.utils.Element
import at.orchaldir.ofws.utils.ElementState
import at.orchaldir.ofws.utils.Id
import at.orchaldir.ofws.utils.Storage
import kotlin.test.Test

class DamageTypeUsageTest {
    private val damageType = DamageType(DAMAGE_TYPE_ID_0)

    @Test
    fun `Test an unused damage type`() {
        val state = ElementState(Storage(damageType))

        assertUsage<StatisticId, Statistic>(state, damageType)
    }

    private fun <ID : Id, ELEMENT : Element<ID>> assertUsage(
        state: ElementState,
        damageType: DamageType,
        blockingElement: ELEMENT? = null,
    ) = assertElementUsage(state, damageType, blockingElement)

}