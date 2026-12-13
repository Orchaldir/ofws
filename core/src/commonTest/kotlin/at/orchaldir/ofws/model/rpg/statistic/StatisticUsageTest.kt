package at.orchaldir.ofws.model.rpg.statistic

import at.orchaldir.ofws.createStatistic
import at.orchaldir.ofws.model.STATISTIC_ID_0
import at.orchaldir.ofws.model.STATISTIC_ID_1
import at.orchaldir.ofws.model.STATISTIC_TYPE_ID_0
import at.orchaldir.ofws.utils.ElementState
import at.orchaldir.ofws.utils.ElementUsage
import at.orchaldir.ofws.utils.Storage
import kotlin.test.Test
import kotlin.test.assertEquals

class StatisticUsageTest {
    private val statistic = Statistic(STATISTIC_ID_0, STATISTIC_TYPE_ID_0)

    @Test
    fun `Test an unused statistic`() {
        val state = ElementState(Storage(statistic))

        assertUsage(state, statistic)
    }

    @Test
    fun `A statistic used by another statistic`() {
        val other = createStatistic(STATISTIC_ID_1, StatisticLookup(STATISTIC_ID_0))
        val state = ElementState(Storage(listOf(statistic, other)))

        assertUsage(state, statistic, other)
    }

    private fun assertUsage(state: ElementState, statistic: Statistic, blockingElement: Statistic? = null) {
        assertEquals(
            ElementUsage(STATISTIC_ID_0).addElement(blockingElement),
            statistic.getUsage(state),
        )
    }

}