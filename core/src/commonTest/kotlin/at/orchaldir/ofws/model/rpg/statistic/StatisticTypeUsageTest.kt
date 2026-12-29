package at.orchaldir.ofws.model.rpg.statistic

import at.orchaldir.ofws.assertElementUsage
import at.orchaldir.ofws.assertNoElementUsage
import at.orchaldir.ofws.model.STATISTIC_ID_0
import at.orchaldir.ofws.model.STATISTIC_TYPE_ID_0
import at.orchaldir.ofws.model.STATISTIC_TYPE_ID_1
import at.orchaldir.ofws.utils.Element
import at.orchaldir.ofws.utils.ElementState
import at.orchaldir.ofws.utils.ElementUsage
import at.orchaldir.ofws.utils.Id
import at.orchaldir.ofws.utils.Storage
import kotlin.test.Test
import kotlin.test.assertEquals

class StatisticTypeUsageTest {
    private val statistic = Statistic(STATISTIC_ID_0, STATISTIC_TYPE_ID_0)
    private val state = ElementState(Storage(statistic))

    @Test
    fun `Test an unused type`() {
        val type = StatisticType(STATISTIC_TYPE_ID_1)

        assertNoElementUsage(state, type)
    }

    @Test
    fun `A type used by a statistic`() {
        val type = StatisticType(STATISTIC_TYPE_ID_0)

        assertElementUsage(state, type, statistic)
    }

}