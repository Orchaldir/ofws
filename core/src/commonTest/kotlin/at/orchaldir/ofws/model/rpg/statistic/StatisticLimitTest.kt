package at.orchaldir.ofws.model.rpg.statistic

import at.orchaldir.ofws.model.utils.math.RangeInt
import kotlin.test.Test
import kotlin.test.assertEquals

class StatisticLimitTest {

    val absolute = AbsoluteStatisticLimit(RangeInt(1, 20))

    @Test
    fun `Test with the base inside the absolute limit`() {
        assertEquals(RangeInt(-9, 10), absolute.getRelativeRange(10, 100))
        assertEquals(RangeInt(-10, 9), absolute.getRelativeRange(11, 100))
    }

    @Test
    fun `Test with the base above the absolute limit`() {
        assertEquals(RangeInt(-21, -2), absolute.getRelativeRange(22, 100))
    }

    @Test
    fun `Test with the base below the absolute limit`() {
        assertEquals(RangeInt(3, 22), absolute.getRelativeRange(-2, 100))
    }

    @Test
    fun `Test a relative limit`() {
        val range = RangeInt(-2, 4)
        val limit = RelativeStatisticLimit(range)

        assertEquals(range, limit.getRelativeRange(1, 100))
        assertEquals(range, limit.getRelativeRange(11, 100))
    }

    @Test
    fun `Test an unmodifiable statistic`() {
        val result = RangeInt(0, 0)

        assertEquals(result, UnmodifiableStatistic.getRelativeRange(10, 100))
        assertEquals(result, UnmodifiableStatistic.getRelativeRange(30, 100))
    }

    @Test
    fun `Test an undefined limit`() {
        val result = RangeInt(-100, 100)

        assertEquals(result, UndefinedStatisticLimit.getRelativeRange(10, 100))
        assertEquals(result, UndefinedStatisticLimit.getRelativeRange(30, 100))
    }
}