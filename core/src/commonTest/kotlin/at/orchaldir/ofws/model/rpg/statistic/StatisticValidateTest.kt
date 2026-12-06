package at.orchaldir.ofws.model.rpg.statistic

import at.orchaldir.ofws.assertIllegalArgument
import at.orchaldir.ofws.model.*
import at.orchaldir.ofws.utils.Storage
import kotlin.test.Test

class StatisticValidateTest {
    @Test
    fun `A valid statistic does not throw an exception`() {
        val statistic = Statistic(STATISTIC_ID_0)
        val state = State(Storage(statistic))
        
        statistic.validate(state)
    }

    @Test
    fun `Cannot be based on an unknown statistic`() {
        val statistic = Statistic(STATISTIC_ID_1, data = Attribute(StatisticLookup(STATISTIC_ID_UNKNOWN)))
        val state = State()

        assertIllegalArgument("Requires unknown Statistic test_99!") {
            statistic.validate(state)
        }
    }

    @Test
    fun `Cannot be based on itself`() {
        val statistic = Statistic(STATISTIC_ID_1, data = Attribute(StatisticLookup(STATISTIC_ID_1)))
        val newState = State(Storage(statistic))

        assertIllegalArgument("Statistics are based one each other: [test_1, test_1]") {
            statistic.validate(newState)
        }
    }

    @Test
    fun `Cannot form a dependency circle`() {
        val statistic0 = Statistic(STATISTIC_ID_0, data = Attribute(StatisticLookup(STATISTIC_ID_2)))
        val statistic1 = Statistic(STATISTIC_ID_1, data = Attribute(StatisticLookup(STATISTIC_ID_0)))
        val statistic2 = Statistic(STATISTIC_ID_2, data = Attribute(StatisticLookup(STATISTIC_ID_1)))
        val newState = State(Storage(listOf(statistic0, statistic1, statistic2)))

        assertIllegalArgument("Statistics are based one each other: [test_0, test_2, test_1, test_0]") {
            statistic0.validate(newState)
        }
    }

    @Test
    fun `Product requires at least 2 entries`() {
        val product = ProductOfValues(listOf(FixedNumber(2)))
        val statistic = Statistic(STATISTIC_ID_0, data = Attribute(product))
        val newState = State(Storage(statistic))

        assertIllegalArgument("Product requires at least 2 entries!") {
            statistic.validate(newState)
        }
    }

    @Test
    fun `Sum requires at least 2 entries`() {
        val sum = SumOfValues(listOf(FixedNumber(2)))
        val statistic = Statistic(STATISTIC_ID_0, data = Attribute(sum))
        val newState = State(Storage(statistic))

        assertIllegalArgument("Sum requires at least 2 entries!") {
            statistic.validate(newState)
        }
    }

}