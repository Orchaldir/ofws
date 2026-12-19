package at.orchaldir.ofws.model.rpg.statblock

import at.orchaldir.ofws.model.STATISTIC_ID_0
import at.orchaldir.ofws.model.STATISTIC_ID_1
import at.orchaldir.ofws.model.STATISTIC_TYPE_ID_0
import at.orchaldir.ofws.model.rpg.statistic.FixedNumber
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.utils.ElementState
import at.orchaldir.ofws.utils.Storage
import kotlin.test.Test
import kotlin.test.assertEquals
import at.orchaldir.ofws.assertIllegalArgument
import at.orchaldir.ofws.model.STATISTIC_ID_UNKNOWN
import at.orchaldir.ofws.model.rpg.statistic.DivisionOfValues
import at.orchaldir.ofws.model.rpg.statistic.ProductOfValues
import at.orchaldir.ofws.model.rpg.statistic.StatisticBasedValue
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.model.rpg.statistic.StatisticLookup
import at.orchaldir.ofws.model.rpg.statistic.SumOfValues

class StatblockResolveTest {

    private val attribute0 = Statistic(STATISTIC_ID_0, STATISTIC_TYPE_ID_0, base = FixedNumber(10))
    private val attribute1 = Statistic(STATISTIC_ID_1, STATISTIC_TYPE_ID_0)
    private val state = ElementState(
        Storage(listOf(attribute0, attribute1))
    )

    @Test
    fun `Resolve unknown statistic`() {
        val statblock = Statblock()

        assertIllegalArgument("Requires unknown Statistic test_99!") {
            statblock.resolve(state, STATISTIC_ID_UNKNOWN)
        }
    }

    @Test
    fun `Resolve contained attribute`() {
        val statblock = Statblock(mapOf(STATISTIC_ID_0 to 2))

        assertEquals(12, statblock.resolve(state, STATISTIC_ID_0))
    }

    @Test
    fun `Resolve default value of attribute`() {
        assertEquals(10, Statblock().resolve(state, STATISTIC_ID_0))
    }

    @Test
    fun `Resolve derived attribute`() {
        assertDerivedStatistic(
            StatisticLookup(STATISTIC_ID_0),
            18,
            mapOf(STATISTIC_ID_0 to 5, STATISTIC_ID_1 to 4),
        )
    }

    @Test
    fun `Resolve default value derived attribute`() {
        assertDerivedStatistic(StatisticLookup(STATISTIC_ID_0), 10)
    }

    @Test
    fun `Resolve skill that is a sum`() {
        val base = SumOfValues(
            listOf(
                StatisticLookup(STATISTIC_ID_0),
                FixedNumber(20)
            )
        )

        assertDerivedStatistic(base, 36, mapOf(STATISTIC_ID_0 to 2, STATISTIC_ID_1 to 4))
    }

    @Test
    fun `Resolve skill that is a product`() {
        val base = ProductOfValues(
            listOf(
                StatisticLookup(STATISTIC_ID_0),
                FixedNumber(20)
            )
        )

        assertDerivedStatistic(base, 244, mapOf(STATISTIC_ID_0 to 2, STATISTIC_ID_1 to 4))
    }

    @Test
    fun `Resolve skill that is a division`() {
        val base = DivisionOfValues(
            StatisticLookup(STATISTIC_ID_0),
            FixedNumber(2),
        )

        assertDerivedStatistic(base, 9, mapOf(STATISTIC_ID_1 to 4))
    }

    @Test
    fun `Skills have no default value`() {
        assertDerivedStatistic(FixedNumber(50), null)
    }

    private fun assertDerivedStatistic(
        base: StatisticBasedValue,
        result: Int?,
        map: Map<StatisticId, Int> = emptyMap(),
    ) {
        val derived = Statistic(STATISTIC_ID_1, STATISTIC_TYPE_ID_0)
        val newState = state.updateStorage(Storage(listOf(attribute0, derived)))
        val statblock = Statblock(map)

        assertEquals(result, statblock.resolve(newState, STATISTIC_ID_1))
    }
}