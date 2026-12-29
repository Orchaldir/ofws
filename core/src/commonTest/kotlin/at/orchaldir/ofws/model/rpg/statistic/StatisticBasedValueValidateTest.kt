package at.orchaldir.ofws.model.rpg.statistic

import at.orchaldir.ofws.assertIllegalArgument
import at.orchaldir.ofws.model.STATISTIC_ID_0
import at.orchaldir.ofws.model.STATISTIC_ID_UNKNOWN
import at.orchaldir.ofws.model.STATISTIC_TYPE_ID_0
import at.orchaldir.ofws.model.ServerState
import at.orchaldir.ofws.utils.Storage
import kotlin.test.Test

class StatisticBasedValueValidateTest {
    private val type = StatisticType(STATISTIC_TYPE_ID_0)
    private val statistic = Statistic(STATISTIC_ID_0, STATISTIC_TYPE_ID_0)
    private val state = ServerState(listOf(Storage(statistic), Storage(type)))
    private val usedIds = listOf(STATISTIC_ID_0)

    @Test
    fun `A fixed number is valid`() {
        FixedNumber(0).validate(state, usedIds)
    }

    @Test
    fun `Cannot be based on an unknown statistic`() {
        invalid(StatisticLookup(STATISTIC_ID_UNKNOWN), "Requires unknown Statistic test_99!")
    }

    @Test
    fun `Cannot use an unknown statistic for lookup`() {
        invalid(NumberLookup(STATISTIC_ID_UNKNOWN), "Requires unknown Statistic test_99!")
    }

    @Test
    fun `Cannot be based on itself`() {
        invalid(StatisticLookup(STATISTIC_ID_0), "Statistics are based one each other: [test_0, test_0]")
    }

    @Test
    fun `Product requires at least 2 entries`() {
        invalid(ProductOfValues(listOf(FixedNumber(2))), "Product requires at least 2 entries!")
    }

    @Test
    fun `Sum requires at least 2 entries`() {
        invalid(SumOfValues(listOf(FixedNumber(2))), "Sum requires at least 2 entries!")
    }

    private fun invalid(value: StatisticBasedValue, message: String) {
        assertIllegalArgument(message) {
            value.validate(state, usedIds)
        }
    }

}