package at.orchaldir.ofws.model.rpg.statblock

import at.orchaldir.ofws.assertIllegalArgument
import at.orchaldir.ofws.model.STATISTIC_ID_0
import at.orchaldir.ofws.model.STATISTIC_ID_UNKNOWN
import at.orchaldir.ofws.model.STATISTIC_TYPE_ID_0
import at.orchaldir.ofws.model.ServerState
import at.orchaldir.ofws.model.rpg.statistic.AbsoluteStatisticLimit
import at.orchaldir.ofws.model.rpg.statistic.Statistic
import at.orchaldir.ofws.model.rpg.statistic.StatisticId
import at.orchaldir.ofws.model.rpg.statistic.StatisticType
import at.orchaldir.ofws.model.utils.math.RangeInt
import at.orchaldir.ofws.utils.Storage
import kotlin.test.Test

class StatblockValidateTest {

    private val statistic = Statistic(
        STATISTIC_ID_0,
        STATISTIC_TYPE_ID_0,
        limit = AbsoluteStatisticLimit(RangeInt(4, 6))
    )
    private val type = StatisticType(STATISTIC_TYPE_ID_0)
    private val state = ServerState(listOf(Storage(statistic), Storage(type)))

    @Test
    fun `Validate a known statistic`() {
        valid(STATISTIC_ID_0, 5)
    }

    @Test
    fun `Validate an unknown statistic`() {
        invalid(STATISTIC_ID_UNKNOWN, 7, "Requires unknown Statistic test_99!")
    }

    @Test
    fun `Validate statistic limits`() {
        invalid(STATISTIC_ID_0, 3, "The value (3) for Statistic test_0 is too small!")
        valid(STATISTIC_ID_0, 4)
        valid(STATISTIC_ID_0, 5)
        valid(STATISTIC_ID_0, 6)
        invalid(STATISTIC_ID_0, 7, "The value (7) for Statistic test_0 is too large!")
    }

    private fun valid(id: StatisticId, value: Int) {
        val statblock = Statblock(mapOf(id to value))

        statblock.validate(state)
    }

    private fun invalid(id: StatisticId, value: Int, message: String) {
        val statblock = Statblock(mapOf(id to value))

        assertIllegalArgument(message) { statblock.validate(state) }
    }
}