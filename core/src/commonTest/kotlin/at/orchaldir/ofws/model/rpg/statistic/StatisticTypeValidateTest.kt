package at.orchaldir.ofws.model.rpg.statistic

import at.orchaldir.ofws.assertIllegalArgument
import at.orchaldir.ofws.model.STATISTIC_TYPE_ID_0
import at.orchaldir.ofws.model.ServerState
import at.orchaldir.ofws.model.utils.math.RangeInt
import at.orchaldir.ofws.utils.Storage
import kotlin.test.Test

class StatisticTypeValidateTest {

    @Test
    fun `Limit is invalid`() {
        val type = StatisticType(
            STATISTIC_TYPE_ID_0,
            limit = RelativeStatisticLimit(RangeInt(10, 5)),
        )
        val state = ServerState(listOf(Storage(type)))

        assertIllegalArgument("Statistic Limit's max must be greater or equal than its min!") {
            type.validate(state)
        }
    }

}