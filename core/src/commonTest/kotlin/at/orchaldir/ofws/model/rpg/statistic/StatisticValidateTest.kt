package at.orchaldir.ofws.model.rpg.statistic

import at.orchaldir.ofws.assertIllegalArgument
import at.orchaldir.ofws.model.STATISTIC_ID_0
import at.orchaldir.ofws.model.STATISTIC_ID_1
import at.orchaldir.ofws.model.STATISTIC_ID_UNKNOWN
import at.orchaldir.ofws.model.State
import at.orchaldir.ofws.utils.DeleteResult
import at.orchaldir.ofws.utils.Id
import at.orchaldir.ofws.utils.Storage
import kotlin.test.Test
import kotlin.test.assertEquals

class StatisticValidateTest {
    private val statistic = Statistic(STATISTIC_ID_0)
    private val state = State(
        listOf(
            Storage(statistic),
        )
    )

    @Test
    fun `A valid statistic does not throw an exception`() {
        statistic.validate(state)
    }

    @Test
    fun `Cannot be based on an unknown statistic`() {
        val other = Statistic(STATISTIC_ID_1, data = Attribute(StatisticLookup(STATISTIC_ID_UNKNOWN)))

        assertIllegalArgument("Requires unknown Statistic test_99!") {
            other.validate(state)
        }
    }

    @Test
    fun `Cannot be based on itself`() {
        val other = Statistic(STATISTIC_ID_1, data = Attribute(StatisticLookup(STATISTIC_ID_1)))
        val newState = state.updateStorage(other)

        assertIllegalArgument("Statistics are based one each other: [Statistic test_1, Statistic test_1]") {
            other.validate(newState)
        }
    }

}