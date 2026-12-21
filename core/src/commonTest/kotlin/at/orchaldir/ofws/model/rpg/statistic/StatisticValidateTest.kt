package at.orchaldir.ofws.model.rpg.statistic

import at.orchaldir.ofws.assertIllegalArgument
import at.orchaldir.ofws.createStatistic
import at.orchaldir.ofws.model.*
import at.orchaldir.ofws.model.utils.math.RangeInt
import at.orchaldir.ofws.utils.Storage
import kotlin.test.Test

class StatisticValidateTest {
    private val type = StatisticType(STATISTIC_TYPE_ID_0)

    @Test
    fun `A valid statistic does not throw an exception`() {
        val statistic = Statistic(STATISTIC_ID_0, STATISTIC_TYPE_ID_0)
        val state = createState(statistic)

        statistic.validate(state)
    }

    @Test
    fun `Cannot be based on an unknown statistic`() {
        val statistic = createStatistic(STATISTIC_ID_1, StatisticLookup(STATISTIC_ID_UNKNOWN))
        val state = ServerState(Storage(type))

        assertIllegalArgument("Requires unknown Statistic test_99!") {
            statistic.validate(state)
        }
    }

    @Test
    fun `Cannot use an unknown statistic for lookup`() {
        val statistic = createStatistic(STATISTIC_ID_1, NumberLookup(STATISTIC_ID_UNKNOWN))
        val state = ServerState(Storage(type))

        assertIllegalArgument("Requires unknown Statistic test_99!") {
            statistic.validate(state)
        }
    }

    @Test
    fun `Cannot be based on itself`() {
        val statistic = createStatistic(STATISTIC_ID_1, StatisticLookup(STATISTIC_ID_1))

        invalid(statistic, "Statistics are based one each other: [test_1, test_1]")
    }

    @Test
    fun `Cannot form a dependency circle`() {
        val statistic0 = createStatistic(STATISTIC_ID_0, StatisticLookup(STATISTIC_ID_2))
        val statistic1 = createStatistic(STATISTIC_ID_1, StatisticLookup(STATISTIC_ID_0))
        val statistic2 = createStatistic(STATISTIC_ID_2, StatisticLookup(STATISTIC_ID_1))
        val state = ServerState(Storage(listOf(statistic0, statistic1, statistic2)))

        assertIllegalArgument("Statistics are based one each other: [test_0, test_2, test_1, test_0]") {
            statistic0.validate(state)
        }
    }

    @Test
    fun `Product requires at least 2 entries`() {
        val product = ProductOfValues(listOf(FixedNumber(2)))
        val statistic = createStatistic(STATISTIC_ID_0, product)

        invalid(statistic, "Product requires at least 2 entries!")
    }

    @Test
    fun `Sum requires at least 2 entries`() {
        val sum = SumOfValues(listOf(FixedNumber(2)))
        val statistic = createStatistic(STATISTIC_ID_0, sum)

        invalid(statistic, "Sum requires at least 2 entries!")
    }

    @Test
    fun `Limit is invalid`() {
        val statistic = Statistic(
            STATISTIC_ID_0,
            STATISTIC_TYPE_ID_0,
            limit = AbsoluteStatisticLimit(RangeInt(10, 5)),
        )

        invalid(statistic, "Statistic Limit's max must be greater or equal than its min!")
    }

    private fun createState(statistic: Statistic) =
        ServerState(listOf(Storage(statistic), Storage(type)))

    private fun invalid(statistic: Statistic, message: String) {
        val state = createState(statistic)

        assertIllegalArgument(message) {
            statistic.validate(state)
        }
    }

}