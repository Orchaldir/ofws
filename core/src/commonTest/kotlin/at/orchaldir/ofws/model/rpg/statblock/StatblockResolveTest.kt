package at.orchaldir.ofws.model.rpg.statblock

import at.orchaldir.ofws.assertIllegalArgument
import at.orchaldir.ofws.model.STATISTIC_ID_0
import at.orchaldir.ofws.model.STATISTIC_ID_1
import at.orchaldir.ofws.model.STATISTIC_ID_UNKNOWN
import at.orchaldir.ofws.model.STATISTIC_TYPE_ID_0
import at.orchaldir.ofws.model.rpg.statistic.*
import at.orchaldir.ofws.model.utils.Lookup
import at.orchaldir.ofws.model.utils.LookupEntry
import at.orchaldir.ofws.utils.ElementState
import at.orchaldir.ofws.utils.Storage
import kotlin.test.Test
import kotlin.test.assertEquals

class StatblockResolveTest {

    private val attribute0 = Statistic(STATISTIC_ID_0, STATISTIC_TYPE_ID_0, base = FixedNumber(10))
    private val attribute1 = Statistic(STATISTIC_ID_1, STATISTIC_TYPE_ID_0)
    private val state = ElementState(
        Storage(listOf(attribute0, attribute1))
    )
    val numberLookup = NumberLookup(STATISTIC_ID_0, Lookup(2, LookupEntry(15, 1)))

    @Test
    fun `Resolve an unknown statistic`() {
        val statblock = Statblock()

        assertIllegalArgument("Requires unknown Statistic test_99!") {
            statblock.resolve(state, STATISTIC_ID_UNKNOWN)
        }
    }

    @Test
    fun `Resolve a contained statistic`() {
        val statblock = Statblock(mapOf(STATISTIC_ID_0 to 2))

        assertEquals(12, statblock.resolve(state, STATISTIC_ID_0))
    }

    @Test
    fun `Resolve the default value of a statistic`() {
        assertEquals(10, Statblock().resolve(state, STATISTIC_ID_0))
    }

    @Test
    fun `Resolve a derived statistic`() {
        assertDerivedStatistic(
            StatisticLookup(STATISTIC_ID_0),
            19,
            mapOf(STATISTIC_ID_0 to 5, STATISTIC_ID_1 to 4),
        )
    }

    @Test
    fun `Resolve the default value a derived statistic`() {
        assertDerivedStatistic(StatisticLookup(STATISTIC_ID_0), 10)
    }

    @Test
    fun `Resolve a number lookup`() {
        (1..5).forEach {
            assertNumberLookup(it, 3)
        }

        (6..10).forEach {
            assertNumberLookup(it, 4)
        }
    }

    @Test
    fun `Resolve the default value for a number lookup`() {
        assertNumberLookup(
            mapOf(STATISTIC_ID_1 to 3),
            4,
        )
    }

    private fun assertNumberLookup(input: Int, result: Int) = assertNumberLookup(
        mapOf(STATISTIC_ID_0 to input, STATISTIC_ID_1 to 2),
        result,
    )

    private fun assertNumberLookup(map: Map<StatisticId, Int>, result: Int) = assertDerivedStatistic(
        numberLookup,
        result,
        map,
    )

    @Test
    fun `Resolve a sum`() {
        val base = SumOfValues(
            listOf(
                StatisticLookup(STATISTIC_ID_0),
                FixedNumber(20)
            )
        )

        assertDerivedStatistic(base, 36, mapOf(STATISTIC_ID_0 to 2, STATISTIC_ID_1 to 4))
    }

    @Test
    fun `Resolve a product`() {
        val base = ProductOfValues(
            listOf(
                StatisticLookup(STATISTIC_ID_0),
                FixedNumber(20)
            )
        )

        assertDerivedStatistic(base, 244, mapOf(STATISTIC_ID_0 to 2, STATISTIC_ID_1 to 4))
    }

    @Test
    fun `Resolve a division`() {
        val base = DivisionOfValues(
            StatisticLookup(STATISTIC_ID_0),
            FixedNumber(2),
        )

        assertDerivedStatistic(base, 9, mapOf(STATISTIC_ID_1 to 4))
    }

    private fun assertDerivedStatistic(
        base: StatisticBasedValue,
        result: Int?,
        map: Map<StatisticId, Int> = emptyMap(),
    ) {
        val derived = Statistic(STATISTIC_ID_1, STATISTIC_TYPE_ID_0, base = base)
        val newState = state.updateStorage(Storage(listOf(attribute0, derived)))
        val statblock = Statblock(map)

        assertEquals(result, statblock.resolve(newState, STATISTIC_ID_1))
    }
}